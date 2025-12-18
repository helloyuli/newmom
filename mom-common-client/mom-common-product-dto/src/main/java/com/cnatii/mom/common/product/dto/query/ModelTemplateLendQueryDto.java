package com.cnatii.mom.common.product.dto.query;

import lombok.*;
import lombok.experimental.Accessors;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.io.Serial;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 模板管理出借记录表DTO
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelTemplateLendQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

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
     * 款式模板主键
     */
    private String templateId;

    /**
     * 款式模板主键列表
     * */
    private List<String> templateIdList;

    /**
     * 出借日期
     */
    private LocalDateTime lendDate;

    /**
     * 出借人
     */
    private String lendPerson;


    /**
     * 出借/归还人名称
     */
    private String lendPersonName;


    /**
     * 出借类型(0-出借,1-归还)
     */
    private Integer lendType;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
