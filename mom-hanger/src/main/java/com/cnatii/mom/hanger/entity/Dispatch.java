package com.cnatii.mom.hanger.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 派工主表
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class Dispatch extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 部门主键
     */
    private String deptId;


    /**
     * 部门名称
     */
    private String deptName;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;


    /**
     * 款式分类主键
     */
    private String styleClassifyId;


    /**
     * 款式分类名称
     */
    private String styleClassifyName;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色
     */
    private String color;


    /**
     * 状态(0-未派工,1-已派工,2-已完成)
     */
    private Integer status;


    /**
     * 开始生产日期
     */
    private LocalDateTime productStartDate;


    /**
     * 结束生产日期
     */
    private LocalDateTime productEndDate;


    /**
     * 品牌主键
     * */
    private String brandId;

    /**
     * 品牌名称
     * */
    private String brandName;

    /**
     * 季度编码
     * */
    private String quarterCode;

    /**
     * 季度名称
     * */
    private String quarterName;

    /**
     * 查询参数(款号，品名，货号)
     * */
    private String selectParam;
}
