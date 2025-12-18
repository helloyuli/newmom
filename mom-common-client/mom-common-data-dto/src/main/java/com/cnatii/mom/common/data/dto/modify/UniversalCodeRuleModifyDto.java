package com.cnatii.mom.common.data.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 通用代码生成规则DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class UniversalCodeRuleModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户ID
     */
    private String tenantId;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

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
