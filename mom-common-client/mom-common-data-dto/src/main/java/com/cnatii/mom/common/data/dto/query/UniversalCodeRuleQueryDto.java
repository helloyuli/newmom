package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 通用代码生成规则DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UniversalCodeRuleQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 规则编号
     */
    private String code;


    /**
     * 规则名称
     */
    private String name;


    /**
     * 前缀符号
     */
    private String prefixSymbol;

}
