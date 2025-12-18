package com.cnatii.mom.crop.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.QualityTestTypeAddDto;
import com.cnatii.mom.common.crop.dto.modify.QualityTestTypeModifyDto;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.crop.biz.QualityTestTypeBiz;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.service.QualityTestTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * <p>
 * 质检分类 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Service
public class QualityTestTypeServiceImpl implements QualityTestTypeService {


    private final QualityTestTypeBiz biz;
    private final DataWorkshopClient workshopClient;

    @Autowired
    public QualityTestTypeServiceImpl(QualityTestTypeBiz biz, DataWorkshopClient workshopClient) {
        this.biz = biz;
        this.workshopClient = workshopClient;
    }


    /**
     * 创建质检分类
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean createQualityTestType(QualityTestTypeAddDto addDto) {
        checkCode(addDto.getCode(), addDto.getWorkshopId(), null);
        return biz.add(addDto);
    }

    /**
     * 更新质检分类
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateQualityTestType(QualityTestTypeModifyDto modifyDto) {
        checkCode(modifyDto.getCode(), modifyDto.getWorkshopId(), modifyDto.getId());
        return biz.update(modifyDto);
    }

    @Override
    public List<QualityTestType> queryList(QualityTestTypeQueryDto queryQualityTestTypeDto) {
        List<QualityTestType> qualityTestTypes = biz.queryList(queryQualityTestTypeDto);
        if (CollUtil.isEmpty(qualityTestTypes)) {
            return null;
        }
        List<String> workshopIdList = qualityTestTypes.stream().map(QualityTestType::getWorkshopId).filter(Objects::nonNull).collect(Collectors.toList());
        List<DataWorkshopViewDto> dataWorkshopViewDtoList = workshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
        if (CollUtil.isNotEmpty(dataWorkshopViewDtoList)) {
            Map<String, String> map = dataWorkshopViewDtoList.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, DataWorkshopViewDto::getName));
            qualityTestTypes.forEach(item -> item.setWorkshopName(map.get(item.getWorkshopId())));
        }
        return qualityTestTypes;
    }


    /**
     * 校验代码
     *
     * @param code 密码
     * @param neId ne id
     */
    private void checkCode(String code, String workshopId, String neId) {
        List<QualityTestType> qualityTestTypes = biz.queryList(QualityTestTypeQueryDto.builder().eqCode(code).neId(neId).build());
        if (CollUtil.isNotEmpty(qualityTestTypes)) {
            throw new ServiceException("质检分类代码重复");
        }
        List<QualityTestType> qualityTestTypeList = biz.queryList(QualityTestTypeQueryDto.builder().eqWorkshopId(workshopId).neId(neId).build());
        if (CollUtil.isNotEmpty(qualityTestTypeList)) {
            throw new ServiceException("关联工段重复");
        }
    }
}
