package com.wenhao.aiservice.aiservicedesk.service;

import com.wenhao.aiservice.aiservicedesk.dto.CreateTicketCommentRequest;
import com.wenhao.aiservice.aiservicedesk.dto.CreateTicketRequest;
import com.wenhao.aiservice.aiservicedesk.dto.TicketDetailResponse;
import com.wenhao.aiservice.aiservicedesk.dto.TicketCommentResponse;
import com.wenhao.aiservice.aiservicedesk.dto.TicketResponse;
import com.wenhao.aiservice.aiservicedesk.dto.UpdateTicketStatusRequest;
import com.wenhao.aiservice.aiservicedesk.entity.AiFeedback;
import com.wenhao.aiservice.aiservicedesk.entity.Category;
import com.wenhao.aiservice.aiservicedesk.entity.Ticket;
import com.wenhao.aiservice.aiservicedesk.entity.TicketComment;
import com.wenhao.aiservice.aiservicedesk.entity.User;
import com.wenhao.aiservice.aiservicedesk.enums.TicketPriority;
import com.wenhao.aiservice.aiservicedesk.enums.TicketStatus;
import com.wenhao.aiservice.aiservicedesk.repository.AiFeedbackRepository;
import com.wenhao.aiservice.aiservicedesk.repository.CategoryRepository;
import com.wenhao.aiservice.aiservicedesk.repository.TicketCommentRepository;
import com.wenhao.aiservice.aiservicedesk.repository.TicketRepository;
import com.wenhao.aiservice.aiservicedesk.repository.UserRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketCommentRepository ticketCommentRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final AiFeedbackRepository aiFeedbackRepository;

    @Transactional
    public TicketResponse createTicket(CreateTicketRequest request) {
        User requester = findUser(request.getRequesterId(), "提交人不存在");
        Category category = findCategoryIfPresent(request.getCategoryId());
        AiFeedback sourceFeedback = findAiFeedbackIfPresent(request.getSourceAiFeedbackId());
        if (sourceFeedback != null && ticketRepository.existsBySourceAiFeedbackId(sourceFeedback.getId())) {
            throw new IllegalArgumentException("该 AI 反馈已经转成工单");
        }

        Ticket ticket = Ticket.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .category(category)
                .priority(request.getPriority() == null ? TicketPriority.MEDIUM : request.getPriority())
                .status(TicketStatus.PENDING)
                .requester(requester)
                .sourceAiFeedback(sourceFeedback)
                .build();

        Ticket savedTicket = ticketRepository.save(ticket);
        if (sourceFeedback != null) {
            sourceFeedback.setConvertedToTicket(true);
            aiFeedbackRepository.save(sourceFeedback);
        }
        return TicketResponse.from(savedTicket);
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(TicketResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public TicketDetailResponse getTicketById(Long id) {
        Ticket ticket = findTicket(id);
        List<TicketCommentResponse> comments = ticketCommentRepository.findByTicketIdOrderByCreatedAtAsc(id)
                .stream()
                .map(TicketCommentResponse::from)
                .toList();
        return TicketDetailResponse.builder()
                .ticket(TicketResponse.from(ticket))
                .comments(comments)
                .build();
    }

    @Transactional
    public TicketResponse updateTicketStatus(Long id, UpdateTicketStatusRequest request) {
        Ticket ticket = findTicket(id);
        ticket.setStatus(request.getStatus());

        if (request.getAssigneeId() != null) {
            ticket.setAssignee(findUser(request.getAssigneeId(), "处理人不存在"));
        }

        if (request.getStatus() == TicketStatus.RESOLVED && ticket.getResolvedAt() == null) {
            ticket.setResolvedAt(LocalDateTime.now());
        }

        return TicketResponse.from(ticketRepository.save(ticket));
    }

    @Transactional
    public TicketCommentResponse addComment(Long ticketId, CreateTicketCommentRequest request) {
        Ticket ticket = findTicket(ticketId);
        User author = findUser(request.getAuthorId(), "评论人不存在");

        TicketComment comment = TicketComment.builder()
                .ticket(ticket)
                .author(author)
                .content(request.getContent())
                .internal(request.getInternal() == null ? false : request.getInternal())
                .build();

        return TicketCommentResponse.from(ticketCommentRepository.save(comment));
    }

    private Ticket findTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("工单不存在"));
    }

    private User findUser(Long id, String message) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(message));
    }

    private Category findCategoryIfPresent(Long id) {
        if (id == null) {
            return null;
        }
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("分类不存在"));
    }

    private AiFeedback findAiFeedbackIfPresent(Long id) {
        if (id == null) {
            return null;
        }
        return aiFeedbackRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("AI 反馈不存在"));
    }
}
