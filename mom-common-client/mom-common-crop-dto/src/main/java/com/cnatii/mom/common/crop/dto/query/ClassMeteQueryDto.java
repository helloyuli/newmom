package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 裁剪班组分配DTO
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ClassMeteQueryDto implements Serializable {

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
    * 精准匹配
    */
    private String  eqTenantId;

    /**
     * 款式主键
     */
    private String modelId;
    /**
    * 精准匹配
    */
    private String  eqModelId;

    /**
     * 款号
     */
    private String modelCode;
    /**
    * 精准匹配
    */
    private String  eqModelCode;

    /**
     * 货号
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String articleNo;
    /**
    * 精准匹配
    */
    private String  eqArticleNo;

    /**
     * 颜色
     */
    private String itemColour;
    /**
    * 精准匹配
    */
    private String  eqItemColour;

    /**
     * 数量
     */
    private Integer number;

    /**
     * 裁剪计划id
     */
    private String cropPlanId;
    private List<String> cropPlanIdList;
    /**
    * 精准匹配
    */
    private String  eqCropPlanId;

    /**
     * 裁剪计划单号
     */
    private String cropPlanNo;
    /**
    * 精准匹配
    */
    private String  eqCropPlanNo;

    /**
     * 裁次数量
     */
    private Integer cropNumber;

    /**
     * 上市时间
     */
    private LocalDateTime launchTime;

    /**
     * 裁片需求时间
     */
    private LocalDateTime cropNeedTime;

    /**
     * 状态:0待分配,1已分配
     */
    private Byte status;

    /**
     * 部门主键
     */
    private String deptId;
    /**
    * 精准匹配
    */
    private String  eqDeptId;

    /**
     * 部门名字
     */
    private String deptName;
    /**
    * 精准匹配
    */
    private String  eqDeptName;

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
     * 款式编码或者货号
     */
    @QueryWrapperConfig(ignore = true)
    private String keyword;

    /**
     * 品名id
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyId;

    /**
     * 款式id
     */
    private List<String> modelIdList;
    /**
     * 阶段code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 货号-模糊
     */
    @QueryWrapperConfig(field = "article_no", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String likeArticleNo;

}
