package com.cnatii.mom.common.crop.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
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
public class InstructFormPrintExtractQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;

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
     * 菲票包码ID
     */
    private List<String> instructFormPrintIdList;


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
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
