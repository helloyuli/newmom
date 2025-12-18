package com.cnatii.mom.common.data.dto.query;

import lombok.Data;

import java.util.List;

/**
 * 款式工序分析基础数据查询对象
 *
 * @author WangY
 * @date 2024/04/02
 */
@Data
public class DataProcessLibInfoDataQueryDto {

    /**
     * 部件名称列表
     * */
    private List<String> componentNameList;

    /**
     * 工段名称列表
     * */
    private List<String> workShopNameList;

    /**
     * 针布类别名称列表
     * */
    private List<String> clothingTypeNameList;

    /**
     * 机种名称列表
     * */
    private List<String> machineTypeNameList;

    /**
     * 工序等级名称列表
     * */
    private List<String> processLevelNameList;

    /**
     * 针步类别主键列表
     * */
    private List<String> clothingTypeIdList;

    /**
     * 部件主键列表
     * */
    private List<String> componentIdList;
}
