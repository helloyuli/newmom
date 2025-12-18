package com.cnatii.mom.common.data.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 数据字典详情表DTO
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
public class DataDictionaryDetailQueryDto extends CommonQueryDto implements Serializable {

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
     * 数据字典详情表主键
     */
    private String id;

    /**
     * 不属于数据字典详情主键
     */
    private String neId;

    /**
     * 数据字典详情表主键列表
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
     * 数据字典code
     */
    private String dictionaryCode;

    /**
     * 数据字典code列表
     */
    private List<String> dictionaryCodeList;

    /**
     * 精准匹配
     */
    private String eqDictionaryId;

    /**
     * 编码
     */
    private String dictCode;

    /**
     * 编码 list
     */
    private List<String> dictCodeList;

    /**
     * 名称
     */
    private String dictName;

    /**
     * 名称列表
     */
    private List<String> dictNameList;

    /**
     * 精准匹配
     */
    private String eqDictName;

    /**
     * 排序
     */
    private Integer dictSort;

    /**
     * 备注
     */
    private String memo;

    /**
     * 备注不等于
     */
    @QueryWrapperConfig(field = "memo", queryWrapperEnum = QueryWrapperEnum.NE)
    private String noMemo;

    /**
     * 精准匹配
     */
    private String eqMemo;

    /**
     * 默认标志
     */
    private Boolean defaultFlag;

    @Override
    public void setSortColumn(String sortColumn) {
        super.setSortColumn(sortColumn);
    }
}
