package com.cnatii.mom.hanger.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.add.HangerCrossLineAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCrossLineModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCrossLineQueryDto;
import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCrossLineViewDto;
import com.cnatii.mom.hanger.biz.CrossLineBiz;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.entity.CrossLine;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.service.CrossLineService;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * @author hcy
 */
@Service
public class CrossLineServiceImpl implements CrossLineService {

    private final CrossLineBiz biz;
    private final LineBiz lineBiz;


    @Autowired
    public CrossLineServiceImpl(CrossLineBiz biz, LineBiz lineBiz) {
        this.biz = biz;
        this.lineBiz = lineBiz;
    }

    /**
     * 新增跨线配置
     * @param addDto 新增dto
     * @return 处理结果
     */
    @Override
    public Boolean add(HangerCrossLineAddDto addDto) {
        //1、检验相同跨线设置是否已经存在
        HangerCrossLineQueryDto queryCrossLineDto = HangerCrossLineQueryDto.builder()
                .eqPreLineId(addDto.getPreLineId())
                .eqBackLineId(addDto.getBackLineId()).build();
        List<CrossLine> viewDtoList = biz.queryList(queryCrossLineDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.size() > 0){
            throw new ServiceException("吊挂相同跨线设置已经存在");
        }

        return biz.add(addDto);
    }

    /**
     * 修改跨线配置
     * @param modifyDto 修改dto
     * @return 处理结果
     */
    @Override
    public Boolean update(HangerCrossLineModifyDto modifyDto) {
        //1、检验相同跨线设置是否已经存在
        HangerCrossLineQueryDto queryCrossLineDto = HangerCrossLineQueryDto.builder()
                .eqPreLineId(modifyDto.getPreLineId())
                .eqBackLineId(modifyDto.getBackLineId()).build();
        List<CrossLine> viewDtoList = biz.queryList(queryCrossLineDto);

        if (CollUtil.isNotEmpty(viewDtoList) && viewDtoList.stream()
                .filter(cross -> !StrUtil.equals(cross.getId(), modifyDto.getId()))
                .anyMatch(cross -> StrUtil.equals(cross.getPreLineId(), modifyDto.getPreLineId())
                        && StrUtil.equals(cross.getBackLineId(), modifyDto.getBackLineId()))){
            throw new ServiceException("吊挂相同跨线设置已经存在");
        }

        return biz.update(modifyDto);
    }

    /**
     * 按照条件查询列表
     * @param queryDto 查询dto
     * @return 返回列表
     */
    @Override
    public PageInfo<HangerCrossLineViewDto> queryCrossLinePage(HangerCrossLineQueryDto queryDto) {

        queryInit(queryDto);

        PageInfo<HangerCrossLineViewDto> pageInfo = biz.queryCrossLinePage(queryDto);
        if (pageInfo == null){
            return null;
        }
        List<HangerCrossLineViewDto> list = pageInfo.getList();

        initListResult(list);

        return pageInfo;
    }



    /**
     * 查询条件初始化
     * @param queryDto 查询dto
     */
    private void queryInit(HangerCrossLineQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getLineCode()) || StrUtil.isNotBlank(queryDto.getLineName())){
            List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().lineCode(queryDto.getLineCode()).lineName(queryDto.getLineName()).build());
            if (CollUtil.isNotEmpty(lineList)){
                List<String> lineIdList = lineList.stream().map(Line::getId).toList();
                queryDto.setPreLineIdList(lineIdList);
            }else {
                //随便给一个不存在的数字,就查不到了
                queryDto.setEqPreLineId("0");
            }
        }
    }

    /**
     * 处理列表返回数据
     * @param list 返回列表
     */
    private void initListResult(List<HangerCrossLineViewDto> list) {
        List<String> lineIdList = new ArrayList<>();
        list = list.stream().peek(m -> {
            lineIdList.add(m.getBackLineId());
            lineIdList.add(m.getPreLineId());
        }).collect(Collectors.toList());

        //查产线管理
        Map<String, Line> lineMap = new HashMap<>();
        List<String> lineIdListDistinct = lineIdList.stream().distinct().toList();
        List<Line> lineList = lineBiz.queryList(HangerLineQueryDto.builder().idList(lineIdListDistinct).build());
        if (CollUtil.isNotEmpty(lineList)){
            lineMap = lineList.stream().collect(Collectors.toMap(Line::getId, Function.identity()));
        }

        //回显组装数据
        for (HangerCrossLineViewDto viewDto : list) {

            //产线回显
            Line preLine = lineMap.get(viewDto.getPreLineId());
            Line backLine = lineMap.get(viewDto.getBackLineId());

            if (preLine != null){
                viewDto.setPreLineName(preLine.getLineName());
            }
            if (backLine != null){
                viewDto.setBackLineName(backLine.getLineName());
            }
        }
    }

}
