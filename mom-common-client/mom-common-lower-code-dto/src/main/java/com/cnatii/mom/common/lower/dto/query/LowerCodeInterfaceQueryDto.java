package com.cnatii.mom.common.lower.dto.query;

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
 * 页面接口表DTO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class LowerCodeInterfaceQueryDto implements Serializable {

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
     * 接口表主键
     */
    private String id;

    /**
     * 接口表主键列表
     */
    private List<String> idList;

    /**
     * 模块表主键
     */
    private String modelId;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 地址
     */
    private String url;
    /**
     * 精准匹配
     */
    private String eqUrl;

    /**
     * 备注
     */
    private String memo;
    /**
     * 精准匹配
     */
    private String eqMemo;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 修改人
     */
    private String updater;
    /**
     * 精准匹配
     */
    private String eqUpdater;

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
