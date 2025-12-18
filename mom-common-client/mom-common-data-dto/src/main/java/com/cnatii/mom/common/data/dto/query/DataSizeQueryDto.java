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
 * 尺码表DTO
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
public class DataSizeQueryDto extends CommonQueryDto implements Serializable {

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
     * 尺码主键
     */
    private String id;

    /**
     * 尺码主键列表
     */
    private List<String> idList;

    /**
     * 尺码名称
     */
    private String name;

    /**
     * 尺码名称列表
     */
    private List<String> nameList;

    /**
     * 尺码类型
     */
    private String sizeType;

    /**
     * 尺码类型集合
     */
    private List<String> sizeTypeList;

    /**
     * 精准匹配
     */
    private String eqSizeType;

    /**
     * 尺码类型的枚举主键
     */
    private String sizeTypeDictId;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 排序字段
     */
    @Builder.Default
    @QueryWrapperConfig(ignore = true)
    private String orderByField = "id";

    /**
     * 是否正序
     */
    @Builder.Default
    @QueryWrapperConfig(ignore = true)
    private Boolean isAsc = false;
    
    /**
     * 特殊码标志(0-否,1-是)
     */
    private Integer specialFlag;

    // 基础尺码标识 0 否 1 是
    private Integer basicSizeFlag;

}
