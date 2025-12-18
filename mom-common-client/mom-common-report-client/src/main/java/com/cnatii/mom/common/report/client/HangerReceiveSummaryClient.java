package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.dto.query.HangerReceiveSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.HangerReceiveSummaryViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/hangerReceiveSummary", contextId = "HangerReceiveSummaryClient")
public interface HangerReceiveSummaryClient {
    /**
     * 添加或更新
     *
     * @param list
     * @return
     */
    @PostMapping("/addOrUpdate")
    void addOrUpdate(@RequestBody List<HangerReceiveSummaryViewDto> list);


    /**
     * 查询列表
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    List<HangerReceiveSummaryViewDto> queryList(@RequestBody HangerReceiveSummaryQueryDto queryDto);

}
