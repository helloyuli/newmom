package com.cnatii.mom.common.data.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 计量单位DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataUnitViewDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 计量单位主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 单位代码
     */
    private String code;

    /**
     * 单位名称
     */
    private String name;

    /**
     * 采购单位列表
     */
    private List<String> purchaseUnitList;


    /**
     * 单位符号
     */
    private String symbol;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;


    /**
     * 排序
     */
    private Integer sort;

    /**
     * 来源
     */
    private String source;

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
     * */
    private String createName;

    /**
     * 修改人名称
     * */
    private String updateName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;



    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;


    /**
     * 是否可以操作,前端所需字段
     */
    private Boolean needOperation;

    /**
     * 来源名称
     */
    private String sourceName;

    /**
     * 编辑按钮控制
     */
    private Integer btnsStatus;
}
