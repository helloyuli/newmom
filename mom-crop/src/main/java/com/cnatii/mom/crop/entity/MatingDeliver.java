package com.cnatii.mom.crop.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 配套交接表
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class MatingDeliver extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
