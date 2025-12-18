package com.cnatii.mom.common.crop.dto.query;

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
 * 裁剪任务床次唛架DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormBedNumQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 裁剪指令单id
     */
    private String productInstructCropId;


    /**
     * 裁剪指令单号
     */
    private String productInstructCropCode;


    /**
     * 唛架主表id
     */
    private String productMarkerPropId;


    /**
     * 唛架主表id
     */
    private List<String> productMarkerPropIdList;



    /**
     * 裁剪任务单主表id
     */
    private String cropInstructFormMarkerPropId;

    /**
     * 裁剪任务单主表id
     */
    private List<String> cropInstructFormMarkerPropIdList;


    /**
     * 裁剪任务床次唛架表主键
     */
    private String cropInstructFormBedId;
    /**
     * 裁剪任务床次唛架表主键
     */
    private List<String> cropInstructFormBedIdList;


    /**
     * 唛架床次
     */
    private Integer markerBedNum;

    /**
     * 货号
     */
    private String articleNo;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 唛架配比
     */
    private Integer sizeMarker;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
