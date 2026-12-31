package in.harshalkhade.apihub.management.controller;

import in.harshalkhade.apihub.management.dto.requestDto.TenantOrganizationRequest;
import in.harshalkhade.apihub.management.dto.responseDto.OrganizationResponse;
import in.harshalkhade.apihub.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tenant/organization")
public class TenantOrganizationController {

    private final OrganizationService organizationService;

    public TenantOrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    // 1. GET Organization
    @GetMapping
    public ResponseEntity<OrganizationResponse> getOwnOrganization() {
        return ResponseEntity.ok(organizationService.getOwnOrganization());
    }


    // 2. Update Organization - Only name changes allowed
    @PutMapping
    public ResponseEntity<OrganizationResponse> updateOwnOrganization(
            @Valid @RequestBody TenantOrganizationRequest request ) {
        return ResponseEntity.ok(organizationService.updateOwnOrganization(request));
    }
}
