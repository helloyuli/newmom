package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.fallback.CarrierLogClientFallback;
import com.cnatii.mom.common.hanger.client.fallback.HangerDataClearingClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 吊挂垃圾数据清理
 * </p>
 *
 * @author liyang
 * @since 2023-11-29
 */
@FeignClient(value = "${application.hanger.name}", path = "/remote/hangerDataClearing", contextId = "HangerDataClearingClient", fallback = HangerDataClearingClientFallback.class)
public interface HangerDataClearingClient {


    @PostMapping("/cleanHangerCarrierLog")
    Boolean cleanHangerCarrierLog(@RequestBody String jobParam);

    @PostMapping("/cleanHangerDoneLog")
    Boolean cleanHangerDoneLog(@RequestBody String jobParam);


    @PostMapping("/cleanHangerSingleFlow")
    Boolean cleanHangerSingleFlow(@RequestBody String jobParam);

}
