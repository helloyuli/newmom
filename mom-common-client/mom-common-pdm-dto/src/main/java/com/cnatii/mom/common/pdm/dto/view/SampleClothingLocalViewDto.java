package com.cnatii.mom.common.pdm.dto.view;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 样衣库位表DTO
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
public class SampleClothingLocalViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 库位主键
     */
    private String localId;

    /**
     * 库位代码
     */
    private String localCode;

    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 款式id
     */
    private String modelId;
    /**
     * 款式code
     */
    private String modelCode;
    /**
     * 样衣状态 1-在库 2-出库 3-借出
     */
    private Integer status;

    /**
     * 样衣状态名称
     * */
    private String statusName;

    /**
     * 出库备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 装箱码
     */
    private String packingCode;

}
