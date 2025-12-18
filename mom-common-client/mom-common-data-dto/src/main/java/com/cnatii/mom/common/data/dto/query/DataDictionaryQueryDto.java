package com.cnatii.mom.common.data.dto.query;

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
 * 数据字典表DTO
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
public class DataDictionaryQueryDto implements Serializable {

    @Serial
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
     * 数据字典表主键
     */
    private String id;

    /**
     * 不等于的数据字典主键
     */
    private String neId;

    /**
     * 数据字典表主键列表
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
     * 字典代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 字典代码集合
     */
    private List<String> codeList;

    /**
     * 字典名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 是否为系统默认
     */
    private String defaultFlag;

}
