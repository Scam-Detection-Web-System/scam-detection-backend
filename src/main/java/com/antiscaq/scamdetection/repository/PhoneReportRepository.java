package com.antiscaq.scamdetection.repository;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.domain.PhoneReport;
import com.antiscaq.scamdetection.dto.projection.PhoneReportProjection;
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

    @Query(value = """
    SELECT 
        phone_number as phoneNumber,
        COUNT(*) as totalReports,
        MIN(created_at) as firstCreatedAt
    FROM phone_reports
    WHERE status = :status
    GROUP BY phone_number
    ORDER BY
        CASE 
            WHEN :status = 'VALID' AND COUNT(*) >= 5 THEN 0
            ELSE 1
        END,
        totalReports DESC,
        firstCreatedAt ASC
""",
            countQuery = """
    SELECT COUNT(DISTINCT phone_number)
    FROM phone_report
    WHERE status = :status
""", nativeQuery = true)
    Page<PhoneReportProjection> getGroupedReports(@Param("status") String status, Pageable pageable);

}
