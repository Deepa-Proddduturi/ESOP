package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {
    public AppResponseDTO processUploadGrant( List<GrantDTO> dtoList);
    public AppResponseDTO processGetGrant();
    public AppResponseDTO processGetGrantById(BigInteger altkey);
    public AppResponseDTO processFindByPlanId(BigInteger planId);
    public AppResponseDTO processGetByPlanIdAndByGrantStatusAndAllocationStatus( BigInteger planId,
                                                                               String grantStatus,
                                                                               String allocationStatus);
    public AppResponseDTO processApproveGrants(List<BigInteger>altKeyList);
    public AppResponseDTO processAcceptGrants(List<BigInteger>altKeyList);
}
