package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款条码码表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelBarcodeQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式主键列表
     */
    private List<String> modelIdList;


    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 款式代码-模糊
     */
    @QueryWrapperConfig(field = "model_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeModelCode;


    /**
     * 颜色组主键
     */
    private String colorGroupId;


    /**
     * 颜色名称
     */
    private String colorName;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 货号
     */
    private List<String> articleNoList;

    /**
     * 尺码
     */
    private String measure;


    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 入库状态(0-否 1-是)
     */
    private Boolean stockStuts;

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

    /**
     * 打样任务id
     */
    private String sampleingTaskId;

    /**
     * 打样任务id集合
     */
    private List<String> sampleingTaskIdList;

    /**
     * 是否追单(0:否 1:是)
     */
    private Boolean chaseOrder;

    /**
     * 分配人员
     */
    private String assignEmployees;


    /**
     * 分配人员
     */
    private List<String> assignEmployeesList;

    /**
     * 分配时间
     */
    private LocalDateTime allocateTime;

}
