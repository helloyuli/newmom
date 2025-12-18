package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.ReceiveLogClientFallback;
import com.cnatii.mom.common.hanger.dto.query.ReceiveLogQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ReceiveLogViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 领裁日志 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-12-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/receiveLog", contextId = "ReceiveLogClient", fallback = ReceiveLogClientFallback.class)
public interface ReceiveLogClient {
    /**
     * 获取列表
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getList")
    List<ReceiveLogViewDto> getList(@RequestBody ReceiveLogQueryDto queryDto);

    /**
     * 查询领裁数量
     *
     * @param lineId    产线ID
     * @param articleNo 货号
     * @return 领裁数量
     */
    @GetMapping("/querySum")
    Integer querySum(@RequestParam("lineId") String lineId, @RequestParam("articleNo") String articleNo);

}
