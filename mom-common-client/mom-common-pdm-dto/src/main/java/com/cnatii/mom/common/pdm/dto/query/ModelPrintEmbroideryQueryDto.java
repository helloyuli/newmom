package com.cnatii.mom.common.pdm.dto.query;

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
 * 款式印绣花表DTO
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
public class ModelPrintEmbroideryQueryDto extends CommonQueryDto implements Serializable {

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
     * 不包含主键
     */
    private String neId;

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
     * 款式主键
     */
    private List<String> modelIdList;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 印绣花类型
     */
    private String printEmbroideryType;


    /**
     * 印绣花编号
     */
    private String printEmbroideryNo;

    /**
     * 印绣花编号
     */
    private List<String> printEmbroideryNoList;


    /**
     * 印绣花工艺要求
     */
    private String printEmbroiderySpecification;


    /**
     * 印绣花尺寸
     */
    private String printEmbroiderySize;


    /**
     * 适用部位
     */
    private String usePart;

    /**
     * 部位代码
     */
    private String partCode;

    /**
     * 印绣花厂
     */
    private String customerName;


    /**
     * 印绣花跳码要求
     */
    private String printEmbroideryJumpYardSpecification;


    /**
     * 所属色组
     */
    private String belongColorGroup;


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

}
