package com.cnatii.mom.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * DTO
 * </p>
 *
 * @author zhuangwj
 * @since 2023-10-25
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class DeptMapQueryDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;

    private String id;
    private String productLineId;
    /**
    * 精准匹配
    */
    private String  eqProductLineId;
    private String productLineCode;
    /**
    * 精准匹配
    */
    private String  eqProductLineCode;
    private String productLineName;
    /**
    * 精准匹配
    */
    private String  eqProductLineName;
    private String wageCode;
    /**
    * 精准匹配
    */
    private String  eqWageCode;
    private String wageName;
    /**
    * 精准匹配
    */
    private String  eqWageName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
