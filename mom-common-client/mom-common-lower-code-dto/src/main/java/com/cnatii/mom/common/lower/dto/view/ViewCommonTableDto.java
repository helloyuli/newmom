package com.cnatii.mom.common.lower.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 公共表格渲染展现实体类
 *
 * @author WangY
 * @date 2023/08/31
 */
@Data
public class ViewCommonTableDto {

    /**
     * 表格设置
     */
    private transient Object tableConfig;

    /**
     * 列表-页面按钮区域列表对象
     */
    private List<LowerCodePageButtonViewDto> buttonArea;

    /**
     * 列表-页面搜索条件列表对象
     */
    private List<LowerCodePageSearchViewDto> searchArea;

}
