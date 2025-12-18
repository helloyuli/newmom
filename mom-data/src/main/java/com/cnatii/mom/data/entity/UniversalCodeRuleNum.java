package com.cnatii.mom.data.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 单号记录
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
public class UniversalCodeRuleNum extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 编码规则 ID
     */
    private String codeRuleId;


    /**
     * 编码序列标识号：根据编码模板生成的不包括自增序列的字符串
     */
    private String codeMk;


    /**
     * 自增序列，默认从1开始
     */
    private Long num;


}
