package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.InstructFormMarkerPropAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormMarkerPropModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormMarkerPropViewDto;
import com.cnatii.mom.crop.biz.InstructFormBedBiz;
import com.cnatii.mom.crop.biz.InstructFormBedNumBiz;
import com.cnatii.mom.crop.biz.InstructFormMarkerPropBiz;
import com.cnatii.mom.crop.entity.InstructFormBed;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.entity.InstructFormMarkerProp;
import com.cnatii.mom.crop.mapper.InstructFormBedNumMapper;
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
@RequestMapping("/remote/crop_instruct_form_bed_num")
public class InstructFormBedNumRemote {

    private final InstructFormBedNumBiz instructFormBedNumBiz;

    @PostMapping("/queryList")
    List<InstructFormBedNumViewDto> queryList(@RequestBody InstructFormBedNumQueryDto formBedNumQueryDto){

        List<InstructFormBedNum> instructFormBedNums = instructFormBedNumBiz.queryList(formBedNumQueryDto);
        return InstructFormBedNumMapper.INSTANCE.entityList2ViewDtoList(instructFormBedNums);
    }
}
