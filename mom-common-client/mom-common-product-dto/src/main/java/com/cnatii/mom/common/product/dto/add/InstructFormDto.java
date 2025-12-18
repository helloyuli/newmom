package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 工作指令单表DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InstructFormDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工作指令单主键
     */
    private String id;

    /**
     * 1 启用,0 禁用
     */
    private Integer status;

}
