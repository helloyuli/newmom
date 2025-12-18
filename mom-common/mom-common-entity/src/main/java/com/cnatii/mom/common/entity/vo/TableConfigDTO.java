package com.cnatii.mom.common.entity.vo;

import com.alibaba.fastjson2.JSONObject;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TableConfigDTO {
    /**
     * 行主键
     */
    private String rowKey;
    /**
     * 是否显示序号
     */
    private Boolean isShowIndex;
    /**
     * 是否隐藏分页
     */
    private Boolean isHidePagination;
    /**
     * 左侧固定列数
     */
    private Integer leftFixedColNum;
    /**
     * 是否动态操作
     */
    private Boolean isDynamicOperation;
    /**
     * 是否隐藏操作列
     */
    private Boolean isHideOperation;
    /**
     * 容器样式
     */
    private String wrapperClassName;
    /**
     * 表格列信息
     */
    private List<ColumnsDTO> columns;
    /**
     * 数据源
     */
    private List<JSONObject> dataSource;
}
