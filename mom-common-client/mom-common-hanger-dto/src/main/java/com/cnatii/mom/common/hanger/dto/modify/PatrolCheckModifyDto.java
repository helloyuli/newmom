package com.cnatii.mom.common.hanger.dto.modify;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PatrolCheckModifyDto implements Serializable {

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
     * 车间
     */
    private String workShopId;

    /**
     * 车间
     */
    private String workShopName;

    /**
     * 部门
     */
    private String deptId;

    /**
     * 部门
     */
    private String deptName;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
     * 套装标识单个
     */
    private String suit;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String color;

    /**
     * 检验数
     */
    private Integer checkNumber;

    /**
     * 不良数
     */
    private Integer badNumber;

    /**
     * 备注
     */
    private String remark;

    /**
     * 耗时（分钟数）
     */
    private Integer timeConsuming;

    /**
     * 工艺核对
     */
    private String processVerification;

}
