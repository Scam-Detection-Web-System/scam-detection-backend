package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.domain.PhoneReport;
import com.antiscaq.scamdetection.dto.projection.PhoneReportProjection;
import com.antiscaq.scamdetection.dto.response.PhoneReportGroupResponse;
import com.antiscaq.scamdetection.dto.response.TopReportedPhoneResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PhoneReportRepository extends JpaRepository<PhoneReport, String> {
    // entityField_nestedField
    boolean existsByUser_UserIdAndPhoneNumber(String userId, String phoneNumber);
    long countByUser_UserIdAndCreatedAtBetween(String userId, LocalDateTime start, LocalDateTime end);
    void deleteByStatusAndUpdatedAtBefore(ReportStatus status, LocalDateTime time);
    List<PhoneReport> findByStatus(ReportStatus status);

    List<PhoneReport> findByUser_UserId(String userId);

    long countByPhoneNumber(String phoneNumber);
    long countByPhoneNumberAndStatus(String phoneNumber, ReportStatus status);

    long count();
    long countByCreatedAtAfter(LocalDateTime time);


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

    @Query("""
    SELECT new com.antiscaq.scamdetection.dto.response.TopReportedPhoneResponse(
        pr.phoneNumber,
        COUNT(pr.reportId),
        MAX(pr.createdAt)
    )
    FROM PhoneReport pr
    GROUP BY pr.phoneNumber
    ORDER BY COUNT(pr.reportId) DESC
""")
    List<TopReportedPhoneResponse> getTopReportedPhones(Pageable pageable);
}
