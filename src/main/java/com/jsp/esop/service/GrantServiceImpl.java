package com.jsp.esop.service;
import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GrantServiceImpl implements GrantService {
    @Autowired
    private final GrantRepository grantRepository;


    public GrantServiceImpl(GrantRepository grantRepository) {
        this.grantRepository = grantRepository;
    }

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> dtoList) {
        AppResponseDTO appResponseDTO =null;

       try{
            List<GrantEntity> grantEntityList = dtoList.stream().
                    map(GrantEntity::new).collect(Collectors.toList());
            grantEntityList = grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);
        }
        catch (Exception e) {
            return new AppResponseDTO("500", e.getMessage(), "FAILED", null);
        }
        return appResponseDTO;
    }

        /*try {
            List<GrantEntity> entityList = new ArrayList<>();

            for (GrantDTO dto : )
            {
                GrantEntity grantEntity = new GrantEntity();
                grantEntity.setEmpId(dto.getEmpId());
                grantEntity.setFrequency(dto.getFrequency());
                grantEntity.setGrantNumber(dto.getGrantNumber());
                grantEntity.setGrantPrice(dto.getGrantPrice());
                grantEntity.setPlanId(dto.getPlanId());
                entityList.add(grantEntity);
            }
            List<GrantEntity> savedEntites = grantRepository.saveAll(entityList);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", savedEntites);
        }
        catch (Exception e) {
            return new AppResponseDTO("500", e.getMessage(), "FAILED", null);
        }
        return appResponseDTO;
    }*/

    @Override
    public AppResponseDTO processGetGrant() {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.findAll();
            appResponseDTO  = new AppResponseDTO("200",null,"SUCESS",grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500",e.getMessage(),"FAILURE",null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantById(BigInteger altkey) {
        AppResponseDTO appResponseDTO = null;
        try{
            Optional<GrantEntity> grantEntityOptional = grantRepository.findById(altkey);
            appResponseDTO = new AppResponseDTO("200",null,"SUCCES",grantEntityOptional.get());
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;

    }

    @Override
    public AppResponseDTO processFindByPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try{
            List<GrantEntity> grantEntityList = grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200",null,"SUCESS",grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;

    }


    @Override
    public AppResponseDTO processGetByPlanIdAndByGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus) {
        AppResponseDTO appResponseDTO = null;
        try{
            List<GrantEntity> grantEntityList = grantRepository.getGrantByPlanIdAndGrantStatusAndAllocationStatus(planId,grantStatus,allocationStatus);
            appResponseDTO = new AppResponseDTO("200",null,"SUCESS",grantEntityList);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processApproveGrants(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO = null;
        try{
           grantRepository.updateGrantStatusByAltkey("APPROVED", new Date(),altKeyList);
            appResponseDTO = new AppResponseDTO("200",null,"SUCESS",null);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processAcceptGrants(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO = null;
        try{
            grantRepository.updateIsAcceptedByAltkey("Yes",new Date(), altKeyList);
            appResponseDTO = new AppResponseDTO("200",null,"SUCESS",null);
        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "Failure",null);
        }
        return appResponseDTO;
    }


}
