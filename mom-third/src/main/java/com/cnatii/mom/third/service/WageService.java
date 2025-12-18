package com.cnatii.mom.third.service;

import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageBpPersonSalaryDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRouteInfoDto;
import com.cnatii.mom.common.third.dto.wage.ThirdWageRoutePriceDto;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface WageService {
    /**
     * 上传报工
     * 这边需要注意ThirdWageClient使用的模型是ThirdWageApproveViewDto
     */

    void pushWageDailyOutput(List<YieldApproveViewDto> dataList);

    /**
     * 上传员工工资
     */

    void pushWageBpPersonSalary(String tenantId, List<ThirdWageBpPersonSalaryDto> dataList);

    /**
     * 删除员工工资
     */

    void deleteWageBpPersonSalary(String tenantId, List<String> idList);

    /**
     * * 上传工序
     *
     * @param list 工序信息
     */
    void pushWageRouteInfo(String tenantId, List<ThirdWageRouteInfoDto> list);

    /**
     * * 上传工价
     *
     * @param list 工价信息
     * @return 是否成功
     */
    void pushWageRoutePrice(String tenantId, List<ThirdWageRoutePriceDto> list);

}
