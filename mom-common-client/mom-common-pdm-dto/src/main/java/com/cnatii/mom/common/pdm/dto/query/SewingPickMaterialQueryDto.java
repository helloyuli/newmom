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
 * 领料缝制表DTO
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
public class SewingPickMaterialQueryDto extends CommonQueryDto implements Serializable {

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
     * 款式id
     */
    private String modelId;

    /**
     * 款式id列表
     */
    private List<String> modelIdList;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 款条码主键
     */
    private String modelBarcodeId;
    /**
     * 款条码主键列表
     */
    private List<String> modelBarcodeIdList;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;
    /**
     * 打样任务id列表
     */
    private List<String> sampleingTaskIdList;


    /**
     * 物料人id
     */
    private String materialIssurerId;


    /**
     * 物料人姓名
     */
    private String materialIssurerName;


    /**
     * 领取数量
     */
    private Integer pickNum;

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
     * 创建时间
     */
    private LocalDateTime createTime;
    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
