package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.crop.biz.InspectBiz;
import com.cnatii.mom.crop.entity.Inspect;
import com.cnatii.mom.crop.mapper.InspectMapper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 裁剪检验 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/crop_inspect")
public class InspectRemote {

    @Resource
    private InspectBiz inspectBiz;


    @PostMapping("/queryList")
    List<InspectViewDto> queryList(@RequestBody InspectQueryDto queryDto){
        List<Inspect> inspects = inspectBiz.queryList(queryDto);
        if (CollUtil.isEmpty(inspects)){
            return null;
        }
        return InspectMapper.INSTANCE.entityList2ViewDtoList(inspects);
    }
}
