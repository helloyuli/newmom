package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.dto.add.YieldApproveAddDto;
import com.cnatii.mom.common.report.dto.query.YieldApproveQueryDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveGetUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveOutLineUndoneDto;
import com.cnatii.mom.common.report.dto.view.YieldApproveViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/yieldApprove", contextId = "reportYieldApproveClient")
public interface ReportYieldApproveClient {

    /**
     * 自动提交产量
     */
    @PostMapping("/autoCommit")
    void autoCommit();

    /**
     * 处理线外已上报但又有未提交的顺序号
     *
     * @param tenantId
     * @return
     */
    @PostMapping("/deleteOutLineSubmitPrintNextId")
    List<YieldApproveOutLineUndoneDto> deleteOutLineSubmitPrintNextId(@RequestBody String tenantId);

    @PostMapping("/getOutLineUndoneList")
    List<YieldApproveOutLineUndoneDto> getOutLineUndoneList(@RequestBody String tenantId);

    /**
     * 获取撤消列表
     *
     * @param tenantId 租户id
     * @return {@link List }<{@link YieldApproveGetUndoneDto }>
     */
    @PostMapping("/getUndoneList")
    List<YieldApproveGetUndoneDto> getUndoneList(@RequestBody String tenantId);

    /**
     * 查询列表
     *
     * @param queryYieldApproveDto
     * @return
     */
    @PostMapping("/queryList")
    List<YieldApproveViewDto> queryList(@RequestBody YieldApproveQueryDto queryYieldApproveDto);

    /**
     * 查询列表
     *
     * @param queryYieldApproveDto
     * @return
     */
    @PostMapping("/queryList")
    List<YieldApproveViewDto> queryList(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody YieldApproveQueryDto queryYieldApproveDto);

    /**
     * @param ids
     * @return
     */
    @PostMapping("/batchUpdateApproveStatusEnd")
    void batchUpdateApproveStatusEnd(@RequestBody List<String> ids);


    /**
     * 批量添加
     *
     * @param list
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<YieldApproveAddDto> list);

}
