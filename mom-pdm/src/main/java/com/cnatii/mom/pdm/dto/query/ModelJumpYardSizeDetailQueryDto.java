package com.cnatii.mom.pdm.dto.query;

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
 * 跳码配置基础码详情表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelJumpYardSizeDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 跳码主表ID
     */
    private String jumpYardId;


    /**
     * 跳码基础尺码主键
     */
    private String jumpYardSizeId;

    /**
     * 跳码基础尺码主键
     */
    private List<String> jumpYardSizeIdList;


    /**
     * 尺码
     */
    private String sizeLabel;


    /**
     * 尺码数据
     */
    private String sizeData;


    /**
     * 尺码类型：1-正常尺码 2-基础尺码
     */
    private Integer sizeType;

    /**
     * 排序号
     */
    private Integer sortNum;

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
