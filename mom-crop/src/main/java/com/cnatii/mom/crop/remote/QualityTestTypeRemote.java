package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.crop.dto.query.QualityTestTypeQueryDto;
import com.cnatii.mom.common.crop.dto.view.QualityTestTypeViewDto;
import com.cnatii.mom.crop.biz.QualityTestTypeBiz;
import com.cnatii.mom.crop.entity.QualityTestType;
import com.cnatii.mom.crop.mapper.QualityTestTypeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Coke
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/cropQualityTestType")
public class QualityTestTypeRemote {

    private final QualityTestTypeBiz qualityTestTypeBiz;

    @PostMapping("/queryList")
    public List<QualityTestTypeViewDto> queryList(@RequestBody QualityTestTypeQueryDto qualityTestTypeQueryDto) {

        List<QualityTestType> qualityTestTypes = qualityTestTypeBiz.queryList(qualityTestTypeQueryDto);
        if (CollectionUtil.isEmpty(qualityTestTypes)) {
            return null;
        }
        return QualityTestTypeMapper.INSTANCE.entityList2ViewDtoList(qualityTestTypes);
    }


}
