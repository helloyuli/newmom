package com.cnatii.mom.common.hanger.dto.add;

import lombok.Data;

/**
 * 对日志进行批量添加对象
 *
 * @author WangY
 * @date 2025/03/04
 */
@Data
public class RankLogBatchAddDto {


    /**
     * 人机排位主键
     */
    private String rankId;


    /**
     * 修改字段
     */
    private String changeField;


    /**
     * 更改前
     */
    private String changeBefore;


    /**
     * 更改后
     */
    private String changeAfter;
}
