package com.cnatii.mom.data.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.data.dto.query.DataChinaAreaQueryDto;
import com.cnatii.mom.common.data.dto.view.DataChinaAreaViewDto;
import com.cnatii.mom.common.enums.data.AreaLevel;
import com.cnatii.mom.data.biz.ChinaAreaBiz;
import com.cnatii.mom.data.entity.ChinaArea;
import com.cnatii.mom.data.mapper.ChinaAreaMapper;
import com.cnatii.mom.data.service.ChinaAreaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 中国城市四级信息表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-12
 */
@Service
public class ChinaAreaServiceImpl implements ChinaAreaService {


    private final ChinaAreaBiz areaBiz;

    @Autowired
    public ChinaAreaServiceImpl(ChinaAreaBiz areaBiz) {
        this.areaBiz = areaBiz;
    }


    /**
     * 查询省市区的树型结构数据    实现方法
     *
     * @return {@link List}<{@link DataChinaAreaViewDto}>
     */
    @Override
    public List<DataChinaAreaViewDto> queryTree() {

        List<ChinaArea> chinaAreas = areaBiz.queryList(DataChinaAreaQueryDto.builder().build());
        if (CollUtil.isEmpty(chinaAreas)) {
            return null;
        }
        List<DataChinaAreaViewDto> areaViewDtoList = initTreeResult(ChinaAreaMapper.INSTANCE.entityList2ViewDtoList(chinaAreas));
        return areaViewDtoList;
    }

    /**
     * 初始化树
     *
     * @param viewDtoList 查看dto列表
     * @return {@link List}<{@link DataChinaAreaViewDto}>
     */
    private List<DataChinaAreaViewDto> initTreeResult(List<DataChinaAreaViewDto> viewDtoList) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //区域所属下的map
            Map<Integer, List<DataChinaAreaViewDto>> levelMap = viewDtoList.stream().collect(Collectors.groupingBy(DataChinaAreaViewDto::getLevel));
            if (CollUtil.isNotEmpty(levelMap)) {
                List<DataChinaAreaViewDto> provinceList = levelMap.get(AreaLevel.PROVINCE.getCode());
                List<DataChinaAreaViewDto> cityList = levelMap.get(AreaLevel.CITY.getCode());
                List<DataChinaAreaViewDto> areaList = levelMap.get(AreaLevel.AREA.getCode());
                List<DataChinaAreaViewDto> streetList = levelMap.get(AreaLevel.STREET.getCode());
                for (DataChinaAreaViewDto provinceDto : provinceList) {
                    if (CollUtil.isNotEmpty(cityList)) {
                        List<DataChinaAreaViewDto> tmpCityList = cityList.stream().filter(i -> Objects.equals(provinceDto.getCode(), i.getProvinceCode())).toList();
                        if (CollUtil.isNotEmpty(tmpCityList)) {
                            for (DataChinaAreaViewDto cityDto : tmpCityList) {
                                if (CollUtil.isNotEmpty(areaList)) {
                                    List<DataChinaAreaViewDto> tmpAreaList = areaList.stream().filter(i -> Objects.equals(cityDto.getCode(), i.getCityCode())).toList();
                                    if (CollUtil.isNotEmpty(tmpAreaList)) {
                                        for (DataChinaAreaViewDto areaViewDto : tmpAreaList) {
                                            if (CollUtil.isNotEmpty(streetList)) {
                                                List<DataChinaAreaViewDto> tmpStreetList = streetList.stream().filter(i -> Objects.equals(areaViewDto.getCode(), i.getAreaCode())).toList();
                                                areaViewDto.setChildren(tmpStreetList);
                                            }
                                        }
                                    }
                                    cityDto.setChildren(tmpAreaList);
                                }
                            }
                        }
                        provinceDto.setChildren(tmpCityList);
                    }
                }
                return provinceList;
            }

        }
        return null;
    }
}
