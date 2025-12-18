package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.DeptClientFallback;
import com.cnatii.mom.common.product.dto.view.DeptMapViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * <p>
 * 报工汇总表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/deptMap", contextId = "DeptMapClient", fallback = DeptClientFallback.class)
public interface DeptMapClient {

    /**
     * 查询所有款式部位信息
     *
     * @return
     */
    @GetMapping(value = "/queryALL")
    List<DeptMapViewDto> queryALL();

}
