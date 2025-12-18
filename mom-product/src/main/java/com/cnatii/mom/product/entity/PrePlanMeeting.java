package com.cnatii.mom.product.entity;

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
 * 产前计划会议表
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanMeeting extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 基础数据品牌-主键
     */
    private String brandId;


    /**
     * 品牌-name
     */
    private String brandName;


    /**
     * 季度-字典表详情-name
     */
    private String quarterDictionaryDetailName;


    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;



    /**
     * 会议编号
     */
    private String meetNo;

    /**
     * 款号品名组合字段
     * */
    private String modelCodeClassifyName;

    /**
     * 会议编号-数字
     * */
    private Integer meetIntNo;


    /**
     * 会议时间
     */
    private LocalDateTime meetTime;


    /**
     * 会议地点
     */
    private String meetAddr;


    /**
     * 会议参与人(名称:工号,名称:工号)
     */
    private String meetJoinUser;

    /**
     * 会议参与人名称
     * */
    private String meetJoinUserName;

    /**
     * 会议状态(0-待开始,1-已完成)
     * */
    private Integer meetStatus;

    /**
     * 套装标志
     * */
    private String suit;

    /**
     * 备注
     */
    private String remark;


}
