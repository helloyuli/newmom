package com.cnatii.mom.common.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ColumnsDTO {
    /**
     * 列标题
     */
    private String title;
    /**
     * 列名
     */
    private String dataIndex;
    /**
     * 列宽
     */
    private Integer width;

    /**
     * 过滤器
     */
    private Boolean filter;

    /**
     * 左固定left
     */
    private String fixed;
    /**
     * 多表头配置
     */
    private List<ChildrenDTO> children;


}