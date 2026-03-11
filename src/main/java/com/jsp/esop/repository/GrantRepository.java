package com.jsp.esop.repository;
import com.jsp.esop.entity.GrantEntity;
import jakarta.transaction.Transactional;
import org.aspectj.weaver.ast.And;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {

    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity> getGrantsByPlanId(BigInteger planId);


    @Query(value = "from GrantEntity where planId =: pId and "+ "grantStatus=:gs and allocationStatus=:as")
    List<GrantEntity> getGrantByPlanIdAndGrantStatusAndAllocationStatus (@Param("pId") BigInteger planId,
                                                                            @Param("gs") String grantStatus,
                                                                            @Param("as") String allocationStatus);
@Modifying
@Transactional
    @Query(value = "update GrantEntity set grantStatus=:grantStatus,"+"grantdate=:grantdate where" +" altkey IN:altkeyList")

    void updateGrantStatusByAltkey(String grantStatus, Date grantdate, List<BigInteger>altkeyList);

    @Modifying
    @Transactional
    @Query(value = "update GrantEntity set isAccepted=:ia,"+"acceptedDate=:ad where" +" altkey IN:list")

    void updateIsAcceptedByAltkey(@Param("ia") String isAccepted,
                                      @Param("ad") Date acceptedDate,
                                      @Param("list") List<BigInteger> altkeyList);
}
