package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * <p>
 * 固定薪及非福利性补贴 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
public interface WelfareSubsidiesService {

    void importExcel(String month, MultipartFile file);

    void exportExcel(WelfareSubsidiesQueryDto queryDto, HttpServletResponse response);
}
