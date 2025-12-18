package com.cnatii.mom.common.data.dto.query;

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
public class DataUnitQueryDto extends CommonQueryDto implements Serializable {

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
     * 计量单位主键
     */
    private String id;

    /**
     * 不等于的计量单位主键
     * */
    private String neId;

    /**
     * 计量单位主键列表
     */
    private List<String> idList;

    /**
     * 单位代码
     */
    private String code;
    /**
     * 精准匹配
     */
    private String eqCode;

    /**
     * 单位名称
     */
    private String name;
    private List<String> nameList;
    /**
     * 精准匹配
     */
    private String eqName;

    /**
     * 单位符号
     */
    private String symbol;

    /**
     * 是否禁用(0-否,1-是)
     */
    private Boolean disableStatus;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
