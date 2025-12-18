package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式基础信息-关联尺码DTO
 * </p>
 *
 * @author hcy
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSizeQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 款式尺码Id
     */
    private String id;

    /**
     * 款式尺码Id列表
     */
    private List<String> idList;

    /**
     * 租户号
     */
    private String tenantId;
    /**
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 款式基础信息主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款式主键列表
     * */
    private List<String> modelIdList;

    /**
     * 尺码类型-字典表详情-name
     */
    private String sizeDictionaryDetailName;
    /**
    * 精准匹配
    */
    private String  eqSizeDictionaryDetailName;

    /**
     * 尺码类型-字典表详情-code
     */
    private String sizeDictionaryDetailCode;
    /**
    * 精准匹配
    */
    private String  eqSizeDictionaryDetailCode;

    /**
     * 基础数据-尺码id
     */
    private String dataSizeId;
    /**
    * 精准匹配
    */
    private String  eqDataSizeId;

    /**
     * 基础数据-尺码name
     */
    private String dataSizeName;
    /**
     * 基础数据-尺码name列表
     */
    private List<String> dataSizeNameList;
    /**
    * 精准匹配
    */
    private String  eqDataSizeName;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 创建人
     */
    private String creator;
    /**
    * 精准匹配
    */
    private String  eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
    * 精准匹配
    */
    private String  eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
    * 精准匹配
    */
    private String  eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
    * 精准匹配
    */
    private String  eqUpdateName;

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
     * 双周计划排序
     */
    private Integer biweeklySort;
}
