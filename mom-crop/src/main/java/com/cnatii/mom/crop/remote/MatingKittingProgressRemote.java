package com.cnatii.mom.crop.remote;

import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.biz.MatingKittingProgressBiz;
import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.cnatii.mom.crop.mapper.MatingKittingProgressMapper;
import com.cnatii.mom.crop.service.MatingKittingProgressService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 配套齐套进度记录表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/crop_mating_kitting_progress")
public class MatingKittingProgressRemote {

    @Resource
    private MatingKittingProgressService service;

    @Resource
    private MatingKittingProgressBiz biz;

    @PostMapping("/batchAdd")
    public Boolean batchAdd(@RequestBody List<MatingKittingProgressAddDto> batchAdd){
        return service.batchAdd(batchAdd);
    }

    @PostMapping("/batchModifyOrderNum")
    Boolean batchModifyOrderNum(@RequestBody List<MatingKittingProgressModifyDto> batchModify){
        return service.batchModifyOrderNum(batchModify);
    }

    /**
     * 批量修改数量
     * @param batchModify
     * @return
     */
    @PostMapping("/batchModifyNum")
    Boolean batchModifyNum(@RequestBody List<MatingKittingProgressModifyDto> batchModify){
        return service.batchModifyNum(batchModify);
    }

    @PostMapping("/queryList")
    List<MatingKittingProgressViewDto> queryList(@RequestBody MatingKittingProgressQueryDto queryDto){
        List<MatingKittingProgress> kittingProgresses = biz.queryList(queryDto);
        if (kittingProgresses == null){
            return null;
        }
        return MatingKittingProgressMapper.INSTANCE.entityList2ViewDtoList(kittingProgresses);
    }
}
