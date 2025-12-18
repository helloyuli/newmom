package com.cnatii.mom.common.crop.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 包次部位DTO
 * </p>
 *
 * @author fyname
 * @since 2023-10-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
@Builder
public class InstructPackageCuttingQueryDto extends CommonQueryDto implements Serializable {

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
     * 包次部位主键
     */
    private String id;

    /**
     * 包次部位主键列表
     */
    private List<String> idList;

    /**
     * 款式部位主键列表
     */
    private List<String> modelPartIdList;

    /**
     * 租户id
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 裁剪指令单包次打印记录主键
     */
    private String instructFormPrintId;
    /**
     * 精准匹配
     */
    private String eqInstructFormPrintId;

    /**
     * 款式部位主键
     */
    private String modelPartId;
    /**
     * 精准匹配
     */
    private String eqModelPartId;

    /**
     * 款式部位编码
     */
    private String modelPartCode;
    /**
     * 精准匹配
     */
    private String eqModelPartCode;

    /**
     * 款式部位名称
     */
    private String modelPartName;
    /**
     * 精准匹配
     */
    private String eqModelPartName;

    /**
     * 非票打印图片地址
     */
    private String printUrl;
    /**
     * 精准匹配
     */
    private String eqPrintUrl;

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

}
