package com.antiscaq.scamdetection.mapper;

import com.antiscaq.scamdetection.domain.PhoneReport;
import com.antiscaq.scamdetection.dto.request.PhoneReportRequest;
import com.antiscaq.scamdetection.dto.request.ReportUpdateStatusRequest;
import com.antiscaq.scamdetection.dto.response.PhoneReportResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PhoneReportMapper {
    PhoneReport toPhoneReport(PhoneReportRequest request);

    @Mapping(source = "user.userId", target = "userId")
    @Mapping(source = "predictionResult", target = "predictionResult")
    PhoneReportResponse toPhoneReportResponse(PhoneReport phoneReport);

//    void updateReportStatus(@MappingTarget PhoneReport phoneReport, ReportUpdateStatusRequest request);
}
