package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_mating_statistic_detail", contextId = "MatingStatisticDetailClient")
public interface MatingStatisticDetailClient {

    /**
     * 添加或更新
     *
     * @param addList
     * @return
     */
    @PostMapping("/addOrUpdate")
    Boolean addOrUpdate(@RequestBody List<MatingStatisticDetailAddDto> addList);
}
