package com.cnatii.mom.common.data.dto.view;

import lombok.Data;

import java.util.List;

/**
 * 款式工序分析基础数据展示对象
 *
 * @author WangY
 * @date 2024/04/02
 */
@Data
public class DataProcessLibInfoDataViewDto {


    /**
     * 部件列表
     */
    private List<DataComponentViewDto> componentList;

    /**
     * 工段列表
     * */
    private List<DataWorkshopViewDto> workshopList;

    /**
     * 针布类别
     * */
    private List<ClothingTypeViewDto> clothingTypeList;

    /**
     * 机种列表
     * */
    private List<DataDeviceTypeViewDto> deviceTypeList;

    /**
     * 工序等级列表
     * */
    private List<DataProcessLevelViewDto> processLevelList;
}
