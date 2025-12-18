package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式-加工方案-裁片流向状态表DTO
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelWorkshopCourseQueryDto extends CommonQueryDto implements Serializable {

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
     * tenantId
     */
    private String tenantId;

    /**
     * 款式加工方案裁片流向主键
     */
    private String id;

    /**
     * 款式加工方案裁片流向主键列表
     */
    private List<String> idList;

    /**
     * 款式基础信息主键
     */
    private String modelId;

    /**
     * 款式id列表
     */
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款式加工方案主键
     */
    private String workSchemeId;
    /**
     * 精准匹配
     */
    private String eqWorkSchemeId;

    /**
     * 款式裁片主键
     */
    private String modelPartId;
    private List<String> modelPartIdList;

    /**
     * 布种名称(布种)
     */
    private String partCode;
    /**
     * 精准匹配
     */
    private String eqPartCode;

    /**
     * 裁剪名称(裁片明细)
     */
    private String partName;

    /**
     * 包装备注
     */
    private String packageMemo;
    /**
     * 精准匹配
     */
    private String eqPackageMemo;

    /**
     * 状态(1-是, 0-否)
     */
    private Boolean status;

    /**
     * 基础数据工段主键
     */
    private String dataWorkshopId;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopId;

    /**
     * 加工方案工段id
     */
    private List<String> dataWorkshopIdList;

    /**
     * 基础数据工段code
     */
    private String dataWorkshopCode;
    private List<String> dataWorkshopCodeList;

    /**
     * 基础数据工段名称
     */
    private String dataWorkshopName;

    /**
     * 基础数据工段-简称(缩写)
     */
    private String dataWorkshopAbbreviation;
    /**
     * 精准匹配
     */
    private String eqDataWorkshopAbbreviation;

    /**
     * 展示打菲状态
     */
    private Boolean showStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 分配责任负责人
     */
    private String accountUserId;
}
