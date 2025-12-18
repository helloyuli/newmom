package com.cnatii.mom.data.vo.result;

import lombok.Data;

/**
 * 所属板块查询结果对象
 *
 * @author WangY
 * @date 2023/09/16
 */
@Data
public class BusinessPieceResultDto {

    /**
     * 所属板块主键
     */
    private String id;

    /**
     * 系列主键
     */
    private String seriesId;

    /**
     * 代码
     */
    private String code;

    /**
     * 名称
     */
    private String name;

}
