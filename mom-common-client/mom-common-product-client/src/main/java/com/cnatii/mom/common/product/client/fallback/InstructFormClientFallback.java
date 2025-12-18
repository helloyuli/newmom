package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.InstructFormClient;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 工作指令单表
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@Component
public class InstructFormClientFallback implements InstructFormClient {

    @Override
    public Boolean updateUsed(InstructFormModifyDto instructFormModifyDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public InstructFormViewDto queryByModel(InstructFormQueryDto queryInstructFormDto) {
        throw new RuntimeException("访问接口异常");
    }
}
