package com.cnatii.mom.common.lower.dto.query;

import com.cnatii.mom.common.lower.dto.view.LowerCodePageButtonViewDto;
import com.cnatii.mom.common.lower.dto.view.LowerCodePageHeaderViewDto;
import lombok.Data;

import java.util.List;

/**
 * 公共表格渲染查询参数类
 *
 * @author WangY
 * @date 2023/08/31
 */
@Data
public class QueryCommonTableDto {

    /**
     * 表格主键
     */
    private String tableId;

    /**
     * 反式代码
     */
    private String transCode;

    /**
     * 请求参数实体
     */
    private transient Object param;


    /**
     * 行内按钮元素
     */
    private List<LowerCodePageButtonViewDto> rowButtonList;

    /**
     * 所有需要查询的表头数据
     */
    private List<LowerCodePageHeaderViewDto> headerList;

    /**
     * 用户序号
     */
    private Long userId;

    /**
     * 租户号
     */
    private Long tenantId;

}
