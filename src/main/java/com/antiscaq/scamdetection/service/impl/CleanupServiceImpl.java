package com.antiscaq.scamdetection.service.impl;

import com.antiscaq.scamdetection.common.enums.ReportStatus;
import com.antiscaq.scamdetection.repository.PhoneReportRepository;
import com.antiscaq.scamdetection.service.CleanupService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

//@Service
//@RequiredArgsConstructor
//@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
//public class CleanupServiceImpl implements CleanupService {
//    PhoneReportRepository reportRepository;
//
//    @Override
//    @Scheduled(cron = "${cron.cleanup.report}")
//    public void deleteInvalidReports() {
//        LocalDateTime cutoff = LocalDateTime.now().minusDays(7);
//        reportRepository.deleteByStatusAndUpdatedAtBefore(ReportStatus.INVALID, cutoff);
//    }
//}
