package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

/**
 * <p>
 * 同安吊挂产量明细 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/taHanger", contextId = "TaHangerDataClient")
public interface TaHangerDataClient {

    /**
     * 批量汇总产量明细数据到MySQL（YieldDay和YieldHour）
     * ES存储已在mom-third模块完成，hanger模块从ES查询数据并汇总
     *
     * @param jobTenantId 租户ID
     * @param preLastId     最后一条记录ID
     * @return 是否成功
     */
    @PostMapping("/batchSummarizeWorkDetail")
    Integer batchSummarizeWorkDetail(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody int preLastId);
}

