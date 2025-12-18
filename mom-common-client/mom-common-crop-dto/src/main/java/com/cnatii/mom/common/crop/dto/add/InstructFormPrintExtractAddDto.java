package com.cnatii.mom.common.crop.dto.add;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 裁片抽包记录DTO
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormPrintExtractAddDto implements Serializable {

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
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 尺码排序
     */
    private String measuresSort;

    /**
     * 颜色
     */
    private String color;

    /**
     * 布种
     */
    private String partCode;

    /**
     * 品名
     */
    private String styleClassifyName;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 国家主键
     */
    private String countryId;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 国家名称
     */
    private String countryName;

    /**
     * 菲票包码ID
     */
    private String instructFormPrintId;

    /**
     * 0 小包, 1大包,2 卷包
     */
    private Integer printType;


    /**
     * 件数
     */
    private Integer number;

    /**
     * 编码
     */
    private String code;

    /**
     * 包次
     */
    private String pgNumber;

    /**
     * 抽取件数
     */
    private Integer extractNumber;

    /**
     * 抽包编号
     */
    private String extractCode;

    /**
     * 备注
     */
    private String memo;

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
     * 扫码编号列表
     */
    private List<Integer> printCodeList;

    /**
     * 抽包编号列表
     */
    private List<Integer> extractCodeList;

}
