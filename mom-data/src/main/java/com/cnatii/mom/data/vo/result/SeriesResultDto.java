package com.cnatii.mom.data.vo.result;

import lombok.Data;

/**
 * 系列查询结果对象
 *
 * @author WangY
 * @date 2023/09/16
 */
@Data
public class SeriesResultDto {

    /**
     * 系列主键
     */
    private String id;

    /**
     * 主题主键
     */
    private String topicId;

    /**
     * 代码
     */
    private String code;

    /**
     * 名称
     */
    private String name;

}
