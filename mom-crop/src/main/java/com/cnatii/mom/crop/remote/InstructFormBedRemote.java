package com.cnatii.mom.crop.remote;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.spring.util.BeanFactoryUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedModifyDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.crop.biz.InstructFormBedBiz;
import com.cnatii.mom.crop.biz.InstructFormBedNumBiz;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.mapper.InstructFormBedMapper;
import com.cnatii.mom.crop.mapper.InstructFormMarkerPropMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * <p>
 * 裁剪任务主表(布种) 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/crop_instruct_form_bed")
//@AllArgsConstructor
public class InstructFormBedRemote {


    private final InstructFormBedBiz instructFormBedBiz;
    private final InstructFormBedNumBiz instructFormBedNumBiz;

    @PostMapping("/queryList")
    List<InstructFormBedViewDto> queryList(@RequestBody InstructFormBedQueryDto formBedQueryDto){
        List<InstructFormBed> instructFormBeds = instructFormBedBiz.queryList(formBedQueryDto);
        return InstructFormBedMapper.INSTANCE.entityList2ViewDtoList(instructFormBeds);
    }

    @PostMapping("/saveOrUpdateSync")
    Boolean saveOrUpdateSync(@RequestBody InstructFormBedModifyDto bedModifyDto){

        if (CollUtil.isNotEmpty(bedModifyDto.getAddFormBedList())){
            instructFormBedBiz.batchAdd(bedModifyDto.getAddFormBedList());
        }
        if (CollUtil.isNotEmpty(bedModifyDto.getUpdateFormBedList())){
            List<InstructFormBed> instructFormBeds = BeanUtil.copyToList(bedModifyDto.getUpdateFormBedList(), InstructFormBed.class);
            instructFormBedBiz.updateBatchById(instructFormBeds);
        }
        if (CollUtil.isNotEmpty(bedModifyDto.getDeleteFormBedIdList())){
            instructFormBedBiz.removeBatchByIds(bedModifyDto.getDeleteFormBedIdList());
        }
        if (CollUtil.isNotEmpty(bedModifyDto.getAddFormBedNumList())){
            instructFormBedNumBiz.batchAdd(bedModifyDto.getAddFormBedNumList());
        }
        if (CollUtil.isNotEmpty(bedModifyDto.getDeleteFormBedNumIdList())){
            instructFormBedNumBiz.removeBatchByIds(bedModifyDto.getDeleteFormBedNumIdList());
        }
        return true;
    }
}
