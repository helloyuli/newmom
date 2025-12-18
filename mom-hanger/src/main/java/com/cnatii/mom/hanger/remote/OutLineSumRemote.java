package com.cnatii.mom.hanger.remote;

/**
 * 线外统计feign控制器
 *
 * @author WangY
 * @date 2025/03/22
 */

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.add.OutLineSumBatchModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OutlineSumQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OutlineSumViewDto;
import com.cnatii.mom.hanger.biz.OutlineSumBiz;
import com.cnatii.mom.hanger.entity.OutlineSum;
import com.cnatii.mom.hanger.mapper.OutlineSumMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @Description: 质检
 * @Author: sxm
 * @Date: 2024/4/8 10:05
 */
@RestController
@Slf4j
@RequestMapping("/remote/hanger_outline_sum")
public class OutLineSumRemote {


    @Resource
    private OutlineSumBiz outlineSumBiz;

    /**
     * 批量修改
     *
     * @param modifyDto 修改数据
     */
    @PostMapping("/batchModify")
    public void batchModify(@RequestBody OutLineSumBatchModifyDto modifyDto){
        if (CollUtil.isNotEmpty(modifyDto.getAddList())) {
            outlineSumBiz.batchAdd(modifyDto.getAddList());
        }
        if (CollUtil.isNotEmpty(modifyDto.getModifyDtoList())) {
            List<OutlineSum> outlineSums = OutlineSumMapper.INSTANCE.modifyDtoList2Entity(modifyDto.getModifyDtoList());
            outlineSumBiz.updateBatchById(outlineSums);
        }
    }


    /**
     * 查询线外报工统计列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OutlineSumViewDto }>
     */
    @PostMapping("/queryList")
    public List<OutlineSumViewDto> queryList(@RequestBody OutlineSumQueryDto queryDto){
        List<OutlineSum> outlineSums = outlineSumBiz.queryList(queryDto);
        return OutlineSumMapper.INSTANCE.entityList2ViewDtoList(outlineSums);
    }

}

