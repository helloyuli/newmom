package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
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
 * 库位维护表DTO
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
public class WarehouseLocalQueryDto extends CommonQueryDto implements Serializable {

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
     * 库位代码
     */
    private String localCode;
    private List<String> localCodeList;


    /**
     * 库位名称
     */
    private String localName;


    /**
     * 仓库主键
     */
    private String warehouseId;

    @QueryWrapperConfig(ignore = true)
    private String warehouseCode;


    /**
     * 库区主键
     */
    private String areaId;
    private String areaCode;
    private List<String> areaIdList;


    /**
     * 最小库存量
     */
    private Integer minInventory;

    /**
     * 最大库存量
     */
    private Integer maxInventory;

    /**
     * 单位编码
     */
    private String unitCode;


    /**
     * 单位名称
     */
    private String unitName;


    /**
     * 状态(0-禁用,1-启用)
     */
    private Boolean status;

    /**
     * 备注
     */
    private String memo;


    /**
     * 二维码图片地址
     */
    private String imgUrl;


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
