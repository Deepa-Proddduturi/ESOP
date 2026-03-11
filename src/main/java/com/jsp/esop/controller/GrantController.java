package com.jsp.esop.controller;
import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigInteger;
import java.util.List;
@RestController
public class GrantController {

    @Autowired
    private GrantService grantService;
    @RequestMapping(value ="/uploadGrant")
    public @ResponseBody AppResponseDTO uploadGrant(@RequestBody List<GrantDTO>dtoList)
    {
        return grantService.processUploadGrant(dtoList);
    }

    @RequestMapping(value = "/getGrant")
    public @ResponseBody AppResponseDTO getGrant(){
        return grantService.processGetGrant();
    }


    @RequestMapping(value = "/getGrant/{alt_key}")
    public @ResponseBody AppResponseDTO getGrantById(@PathVariable("alt_key") BigInteger alt_key)
    {
        return grantService.processGetGrantById(alt_key);
    }

    @RequestMapping(value = "/getGrantById/{planId}")
    public @ResponseBody AppResponseDTO getGrantByPlanId(@PathVariable("planId") BigInteger planId)
    {
        return grantService.processGetGrantById(planId);
    }

    @RequestMapping(value = "getById/{pId}/{gs}/{as}")
        public @ResponseBody AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(@PathVariable("pId") BigInteger planId,
                                                                                             @PathVariable("gs") String grantStatus,
                                                                                             @PathVariable("as") String allocationStatus)
    {
        return grantService.processGetByPlanIdAndByGrantStatusAndAllocationStatus(planId,grantStatus,allocationStatus);
    }

    @RequestMapping(value ="/approveGrants")
    public @ResponseBody AppResponseDTO approveGrant(@RequestBody List<BigInteger> altKeyList)
    {
        return grantService.processApproveGrants(altKeyList);
    }

    @RequestMapping(value ="/acceptGrants")
    public @ResponseBody AppResponseDTO acceptGrant(@RequestBody List<BigInteger> altKeyList)
    {
        return grantService.processAcceptGrants(altKeyList);
    }

}
