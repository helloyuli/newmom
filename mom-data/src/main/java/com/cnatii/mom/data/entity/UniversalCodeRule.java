package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 通用代码生成规则
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class UniversalCodeRule extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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


    /**
     * 日期格式
     */
    private String dateFormat;


    /**
     * 后缀符号
     */
    private String postfixSymbol;


    /**
     * 自增序列位数
     */
    private Integer noDigit;


    /**
     * 编码格式模板：1代表前缀，2代表时间，3代表自增序列，4代表后缀
     */
    private String codeTemplate;


}
