package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 针布类别DTO
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ClothingTypeQueryDto extends CommonQueryDto implements Serializable {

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
     * 计量单位主键
     */
    private String id;

    /**
     * 计量单位主键列表
     */
    private List<String> idList;
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 针布代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 针布名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    @QueryWrapperConfig(ignore = true)
    private String nameCode;

    /**
     * 名称列表
     */
    private List<String> nameList;

    /**
     * 创建人
     */
    private String creator;
    /**
     * 精准匹配
     */
    private String eqCreator;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
