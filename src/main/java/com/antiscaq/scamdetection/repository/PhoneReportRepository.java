package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.domain.PhoneReport;
import com.antiscaq.scamdetection.dto.projection.PhoneReportProjection;
import com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public interface PhoneReportRepository extends JpaRepository<PhoneReport, String> {
    // entityField_nestedField
    boolean existsByUser_UserIdAndPhoneNumber(String userId, String phoneNumber);
    long countByUser_UserIdAndCreatedAtBetween(String userId, LocalDateTime start, LocalDateTime end);
    void deleteByStatusAndUpdatedAtBefore(ReportStatus status, LocalDateTime time);

    @Query("""
    SELECT new com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse(
        pr.phoneNumber, pr.phoneType, pr.carrier, pr.area,
        COUNT(pr))
    FROM PhoneReport pr
    WHERE (:status IS NULL OR pr.status = :status)
    GROUP BY pr.phoneNumber, pr.phoneType, pr.carrier, pr.area
""")
    Page<PhoneReportGroupResponse> getReportGroups(@Param("status") ReportStatus status, Pageable pageable);

    @Query("""
    SELECT new com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse(
        pr.phoneNumber, pr.phoneType, pr.carrier, pr.area,
        COUNT(pr))
    FROM PhoneReport pr
    WHERE pr.status = 'VALID'
    GROUP BY pr.phoneNumber, pr.phoneType, pr.carrier, pr.area
    HAVING COUNT(pr) >= 5
    ORDER BY COUNT(pr) DESC
""")
    Page<PhoneReportGroupResponse> getHotValidReports(Pageable pageable);
}
