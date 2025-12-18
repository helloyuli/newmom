package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 产前计划会议表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-10-17
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class PrePlanMeetingQueryDto extends CommonQueryDto implements Serializable {

    @Serial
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
     * 款式主键
     */
    private String modelId;


    /**
     * 款号
     */
    private String modelCode;

    /**
     * 款号-模糊匹配
     */
    private String likeModelCode;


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
     */
    private String modelCodeClassifyName;

    /**
     * 会议编号-数字
     */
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
     * 会议状态(0-待开始,1-已完成)
     */
    private Integer meetStatus;

    /**
     * 工段主键
     */
    @QueryWrapperConfig(ignore = true)
    private String workshopId;

    /**
     * 备注
     */
    private String remark;
}
