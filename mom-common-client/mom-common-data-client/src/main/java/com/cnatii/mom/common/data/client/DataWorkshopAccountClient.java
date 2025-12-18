package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataWorkshopAccountClientFallback;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 工段用户关联表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/workshopAccount", contextId = "DataWorkshopAccountClient", fallback = DataWorkshopAccountClientFallback.class)
public interface DataWorkshopAccountClient {

    /**
     * 查询列表
     *
     * @param workshopAccountQueryDto 车间帐户查询dto
     * @return {@link List }<{@link WorkshopAccountViewDto }>
     */
    @PostMapping("/queryList")
    List<WorkshopAccountViewDto> queryList(@RequestBody WorkshopAccountQueryDto workshopAccountQueryDto);
}
