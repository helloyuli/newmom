package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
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
 * 收货仓DTO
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
public class DataReceiveWarehouseQueryDto extends CommonQueryDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 排序
     */
    private Integer sort;
    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 收货仓主键
     */
    private String id;
    /**
     * 不等于
     * */
    private String neId;

    /**
     * 收货仓主键列表
     */
    private List<String> idList;

    /**
     * 收货仓代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 收货仓名称
     */
    private String name;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 名称列表
     * */
    @QueryWrapperConfig(field = "name", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> nameList;

    /**
     * 交期提前量(天)
     */
    private Integer advanceDays;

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
