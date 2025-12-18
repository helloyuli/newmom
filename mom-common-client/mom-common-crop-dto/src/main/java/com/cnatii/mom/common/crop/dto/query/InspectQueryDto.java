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
 * 裁剪检验DTO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InspectQueryDto extends CommonQueryDto implements Serializable {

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
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 检验类型:1裁片检验,2印绣花检验
     */
    private Byte type;

    /**
     * 款式主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 工段主键
     */
    private String workshopId;
    /**
     * 工段code
     */
    private String workshopCode;
    /**
     * 工段名称
     */
    private String workshopName;
    /**
     * 尺码
     */
    private String measures;
    /**
     * 款号
     */
    private String modelCode;
    /**
     * 精准匹配
     */
    private String eqModelCode;

    /**
     * 款式基础信息颜色主键
     */
    private String modelColourGroupId;
    /**
     * 精准匹配
     */
    private String eqModelColourGroupId;

    /**
     * 色域信息
     */
    private String colourDetails;
    /**
     * 精准匹配
     */
    private String eqColourDetails;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号模糊匹配
     */
    private String likeArticleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 包次id
     */
    private String instructFormPrintId;
    /**
     * 精准匹配
     */
    private String eqInstructFormPrintId;

    /**
     * 包次id List
     */
    private List<String> instructFormPrintIdList;

    /**
     * 换片编号
     */
    private String inspectSn;
    /**
     * 精准匹配
     */
    private String eqInspectSn;

    /**
     * 状态:0未换片,1已换片
     */
    private Byte status;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建人名称
     */
    private String createName;
    /**
     * 精准匹配
     */
    private String eqCreateName;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

    /**
     * 修改人名称
     */
    private String updateName;
    /**
     * 精准匹配
     */
    private String eqUpdateName;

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
     * 更新时间起
     */
    private LocalDateTime startUpdateTime;

    /**
     * 更新时间止
     */
    private LocalDateTime endUpdateTime;

    /**
     * 布种
     */
    private String partCode;
    /**
     * 裁片名称
     */
    private String modelPartName;

    /**
     * 顺序号
     */
    private String nextId;


    /**
     * 裁剪指令单主键
     */
    private String productInstructCropId;
    /**
     * 裁剪指令单主键
     */
    private List<String> productInstructCropIdList;


    /**
     * 裁剪任务单id
     */
    private String instructFormMarkerPropId;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 款式部位主键
     */
    private List<String> modelPartIdList;

    /**
     * 裁片编码
     */
    private String modelPartCode;

    /**
     * 床次
     */
    private Integer bedNumber;

    /**
     * 裁片验片提交类型:0-正常提交,1-完工提交
     */
    private Boolean submitCompleteType;
}
