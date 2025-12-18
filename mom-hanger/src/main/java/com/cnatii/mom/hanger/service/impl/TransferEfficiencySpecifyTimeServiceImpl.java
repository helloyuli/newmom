package com.cnatii.mom.hanger.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.hanger.dto.add.TransferEfficiencySpecifyTimeAddDto;
import com.cnatii.mom.common.hanger.dto.modify.TransferEfficiencySpecifyTimeModifyDto;
import com.cnatii.mom.common.hanger.dto.query.TransferEfficiencySpecifyTimeQueryDto;
import com.cnatii.mom.common.hanger.dto.view.TransferEfficiencySpecifyTimeViewDto;
import com.cnatii.mom.hanger.biz.TransferEfficiencySpecifyTimeBiz;
import com.cnatii.mom.hanger.entity.TransferEfficiencySpecifyTime;
import com.cnatii.mom.hanger.mapper.TransferEfficiencySpecifyTimeMapper;
import com.cnatii.mom.hanger.service.TransferEfficiencySpecifyTimeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 转款效率指定时间表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-08-19
 */
@Service
public class TransferEfficiencySpecifyTimeServiceImpl implements TransferEfficiencySpecifyTimeService {


    @Resource
    private TransferEfficiencySpecifyTimeBiz biz;


    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/20 13:57:11
     */
    @Override
    public Boolean add(TransferEfficiencySpecifyTimeAddDto addDto) {
        // 单选天
        if (CollUtil.isNotEmpty(addDto.getRecordDaysList())){
            if (addDto.getRecordDaysList().size() != new HashSet<>(addDto.getRecordDaysList()).size()) {
                // 存在重复数据
                throw new ServiceException("单选天存在重复数据！");
            }
            addDto.setRecordDays(StrUtil.join(",", addDto.getRecordDaysList()));
        }
        if (addDto.getStartDay()!=null && addDto.getEndDay()!=null){
            if (addDto.getStartDay() >= addDto.getEndDay()){
                // 开始时间大于结束时间
                throw new ServiceException("时间范围有误哦！");
            }
        }
        return biz.add(addDto);
    }

    /**
     * 查询传输效率指定时间页
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询传输效率指定时间dto
     * @return {@link PageInfo }<{@link TransferEfficiencySpecifyTimeViewDto }>
     * @author lifuhao
     * @date 2024/08/21 09:55:23
     */
    @Override
    public PageInfo<TransferEfficiencySpecifyTimeViewDto> queryTransferEfficiencySpecifyTimePage(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {
        PageInfo<TransferEfficiencySpecifyTimeViewDto> transferEfficiencySpecifyTimeViewDtoPageInfo = biz.queryTransferEfficiencySpecifyTimePage(queryTransferEfficiencySpecifyTimeDto);


        if (transferEfficiencySpecifyTimeViewDtoPageInfo == null){
            return null;
        }

        return transferEfficiencySpecifyTimeViewDtoPageInfo;
    }

    /**
     * 查询列表
     *
     * @param queryTransferEfficiencySpecifyTimeDto 查询传输效率指定时间dto
     * @return {@link List }<{@link TransferEfficiencySpecifyTimeViewDto }>
     * @author lifuhao
     * @date 2024/08/21 09:56:40
     */
    @Override
    public List<TransferEfficiencySpecifyTimeViewDto> queryList(TransferEfficiencySpecifyTimeQueryDto queryTransferEfficiencySpecifyTimeDto) {
        List<TransferEfficiencySpecifyTime> transferEfficiencySpecifyTimes = biz.queryList(queryTransferEfficiencySpecifyTimeDto);
        if (CollUtil.isEmpty(transferEfficiencySpecifyTimes)){
            return new ArrayList<>();
        }
        List<TransferEfficiencySpecifyTimeViewDto> transferEfficiencySpecifyTimeViewDtos = TransferEfficiencySpecifyTimeMapper.INSTANCE.entityList2ViewDtoList(transferEfficiencySpecifyTimes);
        for (TransferEfficiencySpecifyTimeViewDto transferEfficiencySpecifyTimeViewDto : transferEfficiencySpecifyTimeViewDtos) {
            if (transferEfficiencySpecifyTimeViewDto.getTimeType()==1){
                //单选天
                StringBuffer sbf = new StringBuffer();
                if (StrUtil.isNotBlank(transferEfficiencySpecifyTimeViewDto.getRecordDays())){
                    List<String> recordDaysList = StrUtil.split(transferEfficiencySpecifyTimeViewDto.getRecordDays(), ",");
                    for (int i = 0; i < recordDaysList.size(); i++) {
                        sbf.append("第"+recordDaysList.get(i)+"天");
                        if (i != recordDaysList.size()-1){
                            sbf.append(",");
                        }
                    }
                }
                transferEfficiencySpecifyTimeViewDto.setTitle(sbf.toString());
            }
            if (transferEfficiencySpecifyTimeViewDto.getTimeType()==0){
                //时间范围
                StringBuffer sbf = new StringBuffer();
                if (transferEfficiencySpecifyTimeViewDto.getStartDay()!=null && transferEfficiencySpecifyTimeViewDto.getEndDay()!=null){
                    sbf.append("第"+transferEfficiencySpecifyTimeViewDto.getStartDay()+"天至第"+transferEfficiencySpecifyTimeViewDto.getEndDay()+"天");
                }
                transferEfficiencySpecifyTimeViewDto.setTitle(sbf.toString());
            }
            List<String> displayedList = new ArrayList<>();
            if (transferEfficiencySpecifyTimeViewDto.getWorkingHoursShow()){
                displayedList.add("1");
            }
            if (transferEfficiencySpecifyTimeViewDto.getOutputHoursShow()){
                displayedList.add("2");
            }
            if (transferEfficiencySpecifyTimeViewDto.getEfficiencyShow()){
                displayedList.add("3");
            }
            transferEfficiencySpecifyTimeViewDto.setDisplayedList(displayedList);

        }

        return transferEfficiencySpecifyTimeViewDtos;
    }

    /**
     * 更新
     *
     * @param modifyDtos 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/08/21 19:04:07
     */
    @Override
    public Boolean update(List<TransferEfficiencySpecifyTimeModifyDto> modifyDtos) {
        if (CollUtil.isEmpty(modifyDtos)){
            return Boolean.FALSE;
        }
        List<TransferEfficiencySpecifyTime> transferEfficiencySpecifyTimes = biz.queryList(TransferEfficiencySpecifyTimeQueryDto.builder().build());
        List<String> dbIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(transferEfficiencySpecifyTimes)){
            dbIdList = transferEfficiencySpecifyTimes.stream().map(TransferEfficiencySpecifyTime::getId).collect(Collectors.toList());
        }

        // 要新增的数据
        List<TransferEfficiencySpecifyTimeModifyDto> addDtos = modifyDtos.stream().filter(s -> s.getId() == null).collect(Collectors.toList());
        // 要更新的数据
        List<TransferEfficiencySpecifyTimeModifyDto> updateDtos = modifyDtos.stream().filter(s -> s.getId() != null).collect(Collectors.toList());
        // 要删除的数据
        List<String> deleteIdList = dbIdList.stream().filter(s -> !updateDtos.stream().anyMatch(t -> t.getId().equals(s))).collect(Collectors.toList());

        // 处理新增逻辑
        for (TransferEfficiencySpecifyTimeModifyDto addDto : addDtos) {
            // 单选天
            checkDay(addDto);
            initShowInfo(addDto);
        }

        // 处理修改逻辑
        for (TransferEfficiencySpecifyTimeModifyDto updateDto : updateDtos) {
            initShowInfo(updateDto);
        }


        List<TransferEfficiencySpecifyTimeAddDto> transferEfficiencySpecifyTimeAddDtos = TransferEfficiencySpecifyTimeMapper.INSTANCE.postVoList2DtoList(addDtos);
        List<TransferEfficiencySpecifyTime> updateTransferEfficiencySpecifyTimes = TransferEfficiencySpecifyTimeMapper.INSTANCE.modifyDtoList2EntityList(updateDtos);

        if (CollUtil.isNotEmpty(transferEfficiencySpecifyTimeAddDtos)){
            biz.batchAdd(transferEfficiencySpecifyTimeAddDtos);
        }
        if (CollUtil.isNotEmpty(updateTransferEfficiencySpecifyTimes)){
            biz.updateBatchById(updateTransferEfficiencySpecifyTimes);
        }
        if (CollUtil.isNotEmpty(deleteIdList)){
            deleteIdList.forEach(s -> biz.delete(s));
        }

        return Boolean.TRUE;
    }

    private static void initShowInfo(TransferEfficiencySpecifyTimeModifyDto addDto) {
        if (CollUtil.isNotEmpty(addDto.getDisplayedList())){
            List<String> displayedList = addDto.getDisplayedList();
            addDto.setWorkingHoursShow(displayedList.contains("1")?Boolean.TRUE:Boolean.FALSE);
            addDto.setOutputHoursShow(displayedList.contains("2")?Boolean.TRUE:Boolean.FALSE);
            addDto.setEfficiencyShow(displayedList.contains("3")?Boolean.TRUE:Boolean.FALSE);
        }
    }

    private static void checkDay(TransferEfficiencySpecifyTimeModifyDto addDto) {
        if (CollUtil.isNotEmpty(addDto.getRecordDaysList())){
            if (addDto.getRecordDaysList().size() != new HashSet<>(addDto.getRecordDaysList()).size()) {
                // 存在重复数据
                throw new ServiceException("单选天存在重复数据！");
            }
            addDto.setRecordDays(StrUtil.join(",", addDto.getRecordDaysList()));
        }
        if (addDto.getStartDay()!=null && addDto.getEndDay()!=null){
            if (addDto.getStartDay() >= addDto.getEndDay()){
                // 开始时间大于结束时间
                throw new ServiceException("时间范围有误哦！");
            }
        }
    }
}
