package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.dto.view.AccountMenuViewDto;
import com.cnatii.mom.common.product.dto.modify.InstructSettingCropMergeModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructSettingCropMergeQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructSettingCropMergeViewDto;
import com.cnatii.mom.product.biz.InstructSettingCropMergeBiz;
import com.cnatii.mom.product.entity.InstructSettingCropMerge;
import com.cnatii.mom.product.service.InstructSettingCropMergeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * <p>
 * 工作指令单裁剪信息合并表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@Service
@RequiredArgsConstructor
public class InstructSettingCropMergeServiceImpl implements InstructSettingCropMergeService {

    @Resource
    private InstructSettingCropMergeBiz biz;


    /**
     * 查询可以合并信息
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link InstructSettingCropMergeViewDto }>
     * @author lifuhao
     * @date 2025/06/06 14:42:03
     */
    @Override
    public List<InstructSettingCropMerge> queryInformationThatCanBeMerged(InstructSettingCropMergeQueryDto queryDto) {

        // 先查询全部的数据 过滤掉当前分组号下的数据
        List<InstructSettingCropMerge> instructSettingCropMerges = biz.queryList(InstructSettingCropMergeQueryDto.builder().instructSettingSortId(queryDto.getInstructSettingSortId()).articleNo(queryDto.getArticleNo()).build());

        if (CollUtil.isEmpty(instructSettingCropMerges)){
            return null;
        }
        // 要合并的目标数据 当前分组号下的数据
        List<InstructSettingCropMerge> sourceList = instructSettingCropMerges.stream().filter(s -> queryDto.getSequentialGrouping().equals(s.getSequentialGrouping())).toList();

        List<InstructSettingCropMerge> resultList = new ArrayList<>();
        Map<Integer, List<InstructSettingCropMerge>> targetMap = instructSettingCropMerges
                .stream()
                .filter(s -> !queryDto.getSequentialGrouping().equals(s.getSequentialGrouping()))
                .collect(Collectors.groupingBy(InstructSettingCropMerge::getSequentialGrouping));
        targetMap.forEach((k, v) -> {
            if (sourceList.size() == v.size()) {
                List<String> sourceStrList = sourceList.stream().map(s -> s.getCropNum() + s.getMeasures() + s.getMarkerLength() + s.getMarkerProp()).sorted(Comparator.comparing(String::toString)).toList();
                List<String> targetStrList = v.stream().map(s -> s.getCropNum() + s.getMeasures() + s.getMarkerLength() + s.getMarkerProp()).sorted(Comparator.comparing(String::toString)).toList();
                if (sourceStrList.equals(targetStrList)) {
                    List<String> idList = v.stream().map(InstructSettingCropMerge::getId).toList();
                    for (InstructSettingCropMerge instructSettingCropMerge : v) {
                        instructSettingCropMerge.setId(String.join(",", idList));
                    }
                    resultList.addAll(v);
                }
            }
        });
        return resultList;
    }

    /**
     * 合并提交
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/06/06 14:42:00
     */
    @Override
    public Boolean mergeCommit(InstructSettingCropMergeModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getIdList()) || CollUtil.isEmpty(modifyDto.getMergeTargetIds()) || StrUtil.isBlank(modifyDto.getInstructSettingSortId())){
            return false;
        }

        Set<String> mergeTargetIds = new HashSet<>();
        for (String mergeTargetId : modifyDto.getMergeTargetIds()) {
            String[] split = mergeTargetId.split(",");
            mergeTargetIds.addAll(Arrays.asList(split));
        }
        modifyDto.setMergeTargetIds(mergeTargetIds.stream().toList());

        List<InstructSettingCropMerge> instructSettingCropMerges = biz.queryList(InstructSettingCropMergeQueryDto.builder()
                .instructSettingSortId(modifyDto.getInstructSettingSortId())
                .articleNo(modifyDto.getArticleNo()).build());
        if (CollUtil.isEmpty(instructSettingCropMerges)){
            return false;
        }

        List<InstructSettingCropMerge> sourceList = instructSettingCropMerges.stream().filter(s -> modifyDto.getIdList().contains(s.getId())).toList();
        List<InstructSettingCropMerge> targetList = instructSettingCropMerges.stream().filter(s -> modifyDto.getMergeTargetIds().contains(s.getId())).toList();
        Map<Integer, List<InstructSettingCropMerge>> targetMap = targetList.stream().collect(Collectors.groupingBy(InstructSettingCropMerge::getSequentialGrouping));
        AtomicInteger targetStorey = new AtomicInteger();
        AtomicInteger realityNum = new AtomicInteger();
        AtomicInteger maxNum = new AtomicInteger();
        targetMap.forEach((k, v) -> {
            targetStorey.addAndGet(v.get(0).getStorey());
            realityNum.addAndGet(v.get(0).getRealityNum());
            maxNum.addAndGet(v.get(0).getMaxNum());
        });
        for (InstructSettingCropMerge instructSettingCropMerge : sourceList) {
            instructSettingCropMerge.setStorey(instructSettingCropMerge.getStorey() + targetStorey.get());
            instructSettingCropMerge.setRealityNum(instructSettingCropMerge.getRealityNum() + realityNum.get());
            instructSettingCropMerge.setMaxNum(instructSettingCropMerge.getMaxNum() + maxNum.get());
        }
        biz.updateBatchById(sourceList);

        // 合并裁剪目标信息 删除
        UpdateWrapper<InstructSettingCropMerge> updateWrapper = new UpdateWrapper<>();
        updateWrapper.in("id", modifyDto.getMergeTargetIds());
        updateWrapper.set("del_flag", 1);
        biz.update(updateWrapper);

        // 最后更新分组号
        List<InstructSettingCropMerge> newList = biz.queryList(InstructSettingCropMergeQueryDto.builder()
                .instructSettingSortId(modifyDto.getInstructSettingSortId())
                .articleNo(modifyDto.getArticleNo()).build());
        if (CollUtil.isNotEmpty(newList)){
            LinkedHashMap<Integer, List<InstructSettingCropMerge>> newMap = newList.stream()
                    .sorted(Comparator.comparing(InstructSettingCropMerge::getNum))
                    .collect(Collectors.groupingBy(InstructSettingCropMerge::getSequentialGrouping,LinkedHashMap::new, Collectors.toList()));
            AtomicInteger num = new AtomicInteger(1);
            newMap.forEach((k, v) -> {
                for (InstructSettingCropMerge instructSettingCropMerge : v) {
                    instructSettingCropMerge.setSequentialGrouping(num.get());
                    instructSettingCropMerge.setNum(num.get());
                    instructSettingCropMerge.setSort(num.get());
                }
                num.addAndGet(1);
            });
            biz.updateBatchById(newList);
        }


        return true;
    }
}
