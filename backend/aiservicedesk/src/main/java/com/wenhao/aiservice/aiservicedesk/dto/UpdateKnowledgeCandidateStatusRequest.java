package com.wenhao.aiservice.aiservicedesk.dto;

import com.wenhao.aiservice.aiservicedesk.enums.KnowledgeCandidateStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateKnowledgeCandidateStatusRequest {

    @NotNull
    private KnowledgeCandidateStatus status;

    private Long reviewedById;
}
