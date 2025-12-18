package com.cnatii.mom.data.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataSizeQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.data.biz.SizeBiz;
import com.cnatii.mom.data.entity.Size;
import com.cnatii.mom.data.mapper.SizeMapper;
import com.cnatii.mom.data.service.SizeService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 尺码 feign控制器
 *
 * @author WangY
 * @date 2023/09/22
 */
@RestController
@RequestMapping("/remote/size")
public class SizeRemote {

    private final SizeService service;
    @Resource
    private SizeBiz sizeBiz;

    @Autowired
    public SizeRemote(SizeService service) {
        this.service = service;
    }

    /**
     * 同步SAP数据
     */
    @PostMapping("/syncSap")
    public void syncSap() {
        service.syncSap();
    }

    @PostMapping("/querySizeList")
    public List<DataSizeViewDto> querySizeList(@RequestBody DataSizeQueryDto queryDto) {
        List<DataSizeViewDto> dataSizeViewDtoList = service.querySizeList(queryDto);
        if (CollUtil.isEmpty(dataSizeViewDtoList)) {
            return null;
        }
        return dataSizeViewDtoList;
    }


    @PostMapping("/queryMapByIds")
    public Map<String, DataSizeViewDto> queryMapByIds(@RequestBody List<String> ids) {
        List<DataSizeViewDto> dataSizeViewDtoList = service.querySizeList(DataSizeQueryDto.builder().idList(ids).build());
        if (CollUtil.isEmpty(dataSizeViewDtoList)) {
            return null;
        }
        return dataSizeViewDtoList.stream().collect(Collectors.toMap(DataSizeViewDto::getId, Function.identity()));
    }

    /**
     * 获取所有排序后的尺码名称
     *
     * @return
     */
    @GetMapping(value = "/all-size/sort")
    public List<String> getAllSizeNameBySort() {
        List<Size> sizeList = sizeBiz.queryList(DataSizeQueryDto.builder().orderByField("sort").isAsc(true).build());
        return sizeList.stream().map(Size::getName).toList();
    }


    @PostMapping("/queryTestList")
    public List<DataSizeViewDto> queryTestList(@RequestBody DataSizeQueryDto queryDto){
        List<Size> sizes = sizeBiz.queryList(queryDto);
        return SizeMapper.INSTANCE.entityList2ViewDtoList(sizes);
    }

}
