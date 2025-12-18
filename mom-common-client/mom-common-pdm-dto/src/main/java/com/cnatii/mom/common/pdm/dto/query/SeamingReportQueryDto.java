package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 缝制报工表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式id
     */
    private String modelId;
    /**
     * 款式id列表
     */
    private List<String> modelIdList;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 款条码主键
     */
    private String modelBarcodeId;

    /**
     * 款条码主键列表
     */
    private List<String> modelBarcodeIdList;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;
    /**
     * 打样任务id列表
     */
    private List<String> sampleingTaskIdList;


    /**
     * 领料表id
     */
    private String pickMaterialId;


    /**
     * 报工人id
     */
    private String reportPersonId;


    /**
     * 报工人名称
     */
    private String reportPersonName;

    /**
     * 报工人名称 (模糊匹配)
     */
    private String likeReportPersonName;

    /**
     * 报工数量
     */
    private Integer reportNum;

    /**
     * 报工审核状态(0-待审核,1-审核通过,2-审核不通过)
     */
    private Byte reportStatus;
    /**
     * 报工审核状态列表
     */
    private List<Byte> reportStatusList;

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
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.GE)
    private LocalDateTime startCreateTime;
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间止
     */
    @QueryWrapperConfig(field = "create_time", queryWrapperEnum = QueryWrapperEnum.LE)
    private LocalDateTime endCreateTime;


    /**
     * 套装标识单个(T1，T2)
     */
    private String suit;


    /**
     * 查询字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> selectColumns;

    /**
     * 分组字段
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> groupByColumns;


    /**
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 品牌id
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;

    /**
     * 品类id
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyId;

    /**
     * 封样任务id
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> preJobIdList;

}
