package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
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
 * 业务板块库DTO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DataBusinessPieceQueryDto extends CommonQueryDto implements Serializable {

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
     * 业务板块表主键
     */
    private String id;

    /**
     * 业务板块表主键列表
     */
    private List<String> idList;

    /**
     * 不等于的业务板块主键
     * */
    private String neId;

    /**
     * 租户号
     */
    private String tenantId;
    /**
     * 精准匹配
     */
    private String eqTenantId;

    /**
     * 业务板块代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 品牌主键
     */
    @QueryWrapperConfig(ignore = true)
    private String brandId;
    /**
     * 排序
     */
    @QueryWrapperConfig(ignore = true)
    private Integer sort;

    /**
     * 业务板块名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 业务板块名称列表
     * */
    private List<String> nameList;

    /**
     * 来源标志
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
