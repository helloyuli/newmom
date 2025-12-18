package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 部件DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataComponentQueryDto extends CommonQueryDto implements Serializable {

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
     * 部件主键
     */
    private String id;

    /**
     * 不等于的部件主键
     */
    private String neId;

    /**
     * 部件主键列表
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
     * 部件代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 代码列表
     * */
    private List<String> codeList;

    /**
     * 部件名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    private List<String> nameList;

    /**
     * 部件类型
     */
    private String type;
    /**
     * 部件说明
     */
    private String explain;
    /**
     * 精准匹配
     */
    private String eqType;
    /**
     * 排序
     */
    private Integer sort;

    /**
     * 来源
     */
    private String source;
    /**
     * 精准匹配
     */
    private String eqSource;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


}
