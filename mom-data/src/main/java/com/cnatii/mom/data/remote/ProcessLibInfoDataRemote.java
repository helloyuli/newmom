package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.DataProcessLibInfoDataViewDto;
import com.cnatii.mom.data.biz.*;
import com.cnatii.mom.data.entity.*;
import com.cnatii.mom.data.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 款式工序分析基础数据获取远程调用方法
 * 注:因为款式工序分析中用到基础数据的方法比较多,需要频繁的feign调用,因此为了性能,这里对基础数据进行一个统一的收集
 *
 * @author WangY
 * @date 2024/04/02
 */
@RestController
@RequestMapping("/remote/processLibInfoData")
public class ProcessLibInfoDataRemote {

    private final ComponentBiz componentBiz;

    private final WorkshopBiz workshopBiz;

    private final ClothingTypeBiz clothingTypeBiz;

    private final DeviceTypeBiz deviceTypeBiz;

    private final ProcessLevelBiz processLevelBiz;

    @Autowired
    public ProcessLibInfoDataRemote(ComponentBiz componentBiz, WorkshopBiz workshopBiz, ClothingTypeBiz clothingTypeBiz, DeviceTypeBiz deviceTypeBiz, ProcessLevelBiz processLevelBiz) {
        this.componentBiz = componentBiz;
        this.workshopBiz = workshopBiz;
        this.clothingTypeBiz = clothingTypeBiz;
        this.deviceTypeBiz = deviceTypeBiz;
        this.processLevelBiz = processLevelBiz;
    }

    /**
     * 获取信息数据
     *
     * @param queryDto 查询dto
     * @return {@link DataProcessLibInfoDataViewDto}
     */
    @PostMapping("/queryInfo")
    public DataProcessLibInfoDataViewDto getInfoData(@RequestBody DataProcessLibInfoDataQueryDto queryDto){
        DataProcessLibInfoDataViewDto returnVo = new DataProcessLibInfoDataViewDto();
        //获取部件信息
        if (CollUtil.isNotEmpty(queryDto.getComponentNameList()) || CollUtil.isNotEmpty(queryDto.getComponentIdList())) {
            List<Component> components = componentBiz.queryList(DataComponentQueryDto.builder()
                    .idList(queryDto.getComponentIdList())
                    .nameList(queryDto.getComponentNameList()).build());
            if (CollUtil.isNotEmpty(components)) {
                returnVo.setComponentList(ComponentMapper.INSTANCE.entityList2ViewDtoList(components));
            }
        }
        //获取工段信息
        if (CollUtil.isNotEmpty(queryDto.getWorkShopNameList())) {
            List<Workshop> workshops = workshopBiz.queryList(DataWorkshopQueryDto.builder().nameList(queryDto.getWorkShopNameList()).build());
            if (CollUtil.isNotEmpty(workshops)) {
                returnVo.setWorkshopList(WorkshopMapper.INSTANCE.entityList2ViewDtoList(workshops));
            }
        }
        //获取针布类别
        if (CollUtil.isNotEmpty(queryDto.getClothingTypeNameList()) || CollUtil.isNotEmpty(queryDto.getClothingTypeIdList())) {
            List<ClothingType> clothingTypes = clothingTypeBiz.queryList(ClothingTypeQueryDto.builder()
                    .idList(queryDto.getClothingTypeIdList())
                    .nameList(queryDto.getClothingTypeNameList()).build());
            if (CollUtil.isNotEmpty(clothingTypes)) {
                returnVo.setClothingTypeList(ClothingTypeMapper.INSTANCE.entityList2ViewDtoList(clothingTypes));
            }
        }
        //机种名称列表
        if (CollUtil.isNotEmpty(queryDto.getMachineTypeNameList())) {
            List<DeviceType> deviceTypes = deviceTypeBiz.queryList(DataDeviceTypeQueryDto.builder().typeNameList(queryDto.getMachineTypeNameList()).build());
            if (CollUtil.isNotEmpty(deviceTypes)) {
                returnVo.setDeviceTypeList(DeviceTypeMapper.INSTANCE.entityList2ViewDtoList(deviceTypes));
            }
        }
        //工序等级
        if (CollUtil.isNotEmpty(queryDto.getProcessLevelNameList())) {
            List<ProcessLevel> processLevels = processLevelBiz.queryList(DataProcessLevelQueryDto.builder().nameList(queryDto.getProcessLevelNameList()).build());
            if (CollUtil.isNotEmpty(processLevels)) {
                returnVo.setProcessLevelList(ProcessLevelMapper.INSTANCE.entityList2ViewDtoList(processLevels));
            }
        }else {
            List<ProcessLevel> processLevels = processLevelBiz.queryList(DataProcessLevelQueryDto.builder().eqName("C").build());
            if (CollUtil.isNotEmpty(processLevels)) {
                returnVo.setProcessLevelList(ProcessLevelMapper.INSTANCE.entityList2ViewDtoList(processLevels));
            }
        }

        return returnVo;
    }

}
