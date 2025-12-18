package com.cnatii.mom.common.crop.dto.add;

import lombok.Data;

import java.util.List;

/**
 * 裁剪分配新增接口对象
 *
 * @author WangY
 * @date 2023/11/11
 */
@Data
public class AllocationCropBedAddDto {

    /**
     * 主键列表
     * */
    private List<String> idList;

    /**
     * 拉布机编码
     * */
    private String spreaderId;

    /**
     * 拉布机名称
     * */
    private String spreaderName;

    /**
     * 拉布计划时间区间
     * */
    private List<String> spreaderTime;

    /**
     * 裁剪计划时间区间
     * */
    private List<String> cropTime;

}
