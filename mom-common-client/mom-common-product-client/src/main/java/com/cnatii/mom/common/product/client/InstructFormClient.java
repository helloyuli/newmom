package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructFormClientFallback;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 工作指令单表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_form", contextId = "InstructFormClient", fallback = InstructFormClientFallback.class)
public interface InstructFormClient {

    /**
     * 使用更新
     *
     * @param instructFormModifyDto 指示表单修改dto
     * @return {@link Boolean }
     */
    @PostMapping("/updateUsed")
    public Boolean updateUsed(@RequestBody InstructFormModifyDto instructFormModifyDto);

    /**
     * 根据条件查询工作指令单表 信息
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表 信息
     */
    @PostMapping("/queryByModel")
    InstructFormViewDto queryByModel(@RequestBody InstructFormQueryDto queryInstructFormDto);

}
