package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工序等级DTO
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
public class DataProcessLevelQueryDto extends CommonQueryDto implements Serializable {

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
     * 工序等级主键
     */
    private String id;

    /**
     * 工序等级主键列表
     */
    private List<String> idList;

    /**
     * 等级名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 名称列表
     * */
    private List<String> nameList;

    /**
     * 系数
     */
    private BigDecimal coefficient;

    /**
     * 来源
     */
    private String source;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
