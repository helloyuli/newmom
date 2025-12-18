package com.cnatii.mom.common.pdm.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣流向日志DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SampleClothingFlowLogAddDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 样衣流转编码
     */
    private String logCode;

    /**
     * 库位主键
     */
    private String localId;

    /**
     * 库位代码
     */
    private String localCode;

    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 款式code
     */
    private String modelCode;

    /**
     * 样衣流转状态1-在库|2-出库|3-借出|4-归还|5-装箱|6-报废
     */
    private Integer status;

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
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;
}
