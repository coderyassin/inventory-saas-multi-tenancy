package org.yascode.inventory_saas.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.yascode.inventory_saas.analytics.application.OutboxProcessingControl;
import org.yascode.inventory_saas.requests.OutboxStatusRequest;
import org.yascode.inventory_saas.responses.OutboxStatusResponse;

@RestController
@RequestMapping("/admin/analytics/outbox")
@RequiredArgsConstructor
@PreAuthorize("hasRole('PLATFORM_ADMIN')")
public class OutboxControlController {

    private final OutboxProcessingControl outboxProcessingControl;

    @GetMapping
    public ResponseEntity<OutboxStatusResponse> getStatus() {
        return ResponseEntity.ok(buildResponse());
    }

    @PatchMapping
    public ResponseEntity<OutboxStatusResponse> updateStatus(
            @RequestBody
            @Valid
            final OutboxStatusRequest request
    ) {
        this.outboxProcessingControl.update(request.getEnabled());
        return ResponseEntity.ok(buildResponse());
    }

    private OutboxStatusResponse buildResponse() {
        return OutboxStatusResponse.builder()
                                   .enabled(this.outboxProcessingControl.isEnabled())
                                   .build();
    }
}
