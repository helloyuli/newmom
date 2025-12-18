package com.cnatii.mom.common.entity.vo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ChildrenDTO {
    /**
     * 标题
     */
    private String title;
    /**
     * 列key
     */
    private String dataIndex;
    /**
     * 列key
     */
    private String key;
    /**
     * 列宽度
     */
    private Integer width;

    /**
     * 过滤器
     */
    private Boolean filter;

    /**
     * 其他数据(可以是任意格式数据，看前端要什么就返什么展示)
     */
    private Object otherData;

    /**
     * 其他数据(可以是任意格式数据，看前端要什么就返什么展示)
     */
    private Object children;

//    private String valueType;
}
