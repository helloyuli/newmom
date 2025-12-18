package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.AgencySalaryClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 研发机构薪资表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_agency_salary", contextId = "AgencySalaryClient", fallback = AgencySalaryClientFallback.class)
public interface AgencySalaryClient {

}
