package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 仓库维护表DTO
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
public class WarehouseQueryDto extends CommonQueryDto implements Serializable {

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
     * 仓库编码
     */
    @QueryWrapperConfig(field = "warehouse_code", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String warehouseCode;


    /**
     * 仓库名称
     */
    @QueryWrapperConfig(field = "warehouse_name", queryWrapperEnum = QueryWrapperEnum.LIKE)
    private String warehouseName;


    /**
     * 仓库容量
     */
    private String warehouseCapacity;


    /**
     * 可用容量
     */
    private String availableCapacity;


    /**
     * 单位编码
     */
    private String unitCode;


    /**
     * 单位名称
     */
    private String unitName;


    /**
     * 状态(1-启用,0-禁用)
     */
    private Boolean status;

    /**
     * 仓库地址
     */
    private String warehouseAddress;


    /**
     * 联系人
     */
    private String contactPerson;


    /**
     * 联系电话
     */
    private String tel;


    /**
     * 备注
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
