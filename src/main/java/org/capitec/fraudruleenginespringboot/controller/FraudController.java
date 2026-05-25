package org.capitec.fraudruleenginespringboot.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.capitec.fraudruleenginespringboot.domain.FraudFlag;
import org.capitec.fraudruleenginespringboot.dto.response.FraudFlagResponse;
import org.capitec.fraudruleenginespringboot.service.FraudService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/fraud")
@RequiredArgsConstructor
public class FraudController {

    private final FraudService fraudService;

    @GetMapping("/flags")
    public ResponseEntity<Page<FraudFlagResponse>> getAllFlags(
            @PageableDefault(size = 20) Pageable pageable) {
        Page<FraudFlagResponse> responses = fraudService.getAllFlags(pageable)
                .map(this::toResponse);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/flags/customer/{customerId}")
    public ResponseEntity<List<FraudFlagResponse>> getFlagsByCustomer(
            @PathVariable String customerId) {
        List<FraudFlagResponse> responses = fraudService
                .getFlagsByCustomer(customerId)
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Long>> getFraudSummary() {
        return ResponseEntity.ok(fraudService.getFraudSummary());
    }

    private FraudFlagResponse toResponse(FraudFlag flag) {
        return FraudFlagResponse.builder()
                .id(flag.getId())
                .transactionId(flag.getTransaction().getId())
                .ruleName(flag.getRuleName())
                .severity(flag.getSeverity())
                .description(flag.getDescription())
                .flaggedAt(flag.getFlaggedAt())
                .build();
    }
}