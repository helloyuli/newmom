package com.cnatii.mom.common.crop.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 配套交接表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class MatingDeliverModifyDto implements Serializable {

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
     * 租户号
     */
    private String tenantId;

    /**
     * 交接单号
     */
    private String matingDeliverCode;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 品类主键
     */
    private String styleClassifyId;

    /**
     * 品类-name
     */
    private String styleClassifyName;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

    /**
     * 季度code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 季度name
     */
    private String quarterDictionaryDetailName;

    /**
     * 阶段code
     */
    private String stageDictionaryDetailCode;

    /**
     * 阶段name
     */
    private String stageDictionaryDetailName;

    /**
     * 工段车间主键
     */
    private String workshopId;

    /**
     * 工段车间code
     */
    private String workshopCode;

    /**
     * 工段车间name
     */
    private String workshopName;

    /**
     * 班组部门主键
     */
    private String deptId;

    /**
     * 班组部门code
     */
    private String deptCode;

    /**
     * 班组部门name
     */
    private String deptName;

    /**
     * 货号主键
     */
    private String colourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 接收人用户id
     */
    private String receiveUserId;

    /**
     * 接收人name
     */
    private String receiveUserName;

    /**
     * 流程审核状态(0:拒绝|1:通过)
     */
    private Boolean processAuditStatus;

    /**
     * 备注
     */
    private String memo;

    /**
     * 审核状态(0:待审核|1:审核中|2:已审核)
     */
    private Integer auditStatus;

    /**
     * 审核流程节点
     */
    private String auditProcessNode;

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
     * 国家主键
     * */
    private String countryId;

    /**
     * 国家代码
     * */
    private String countryCode;

    /**
     * 国家名称
     * */
    private String countryName;

}
