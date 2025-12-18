package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataProcessConfigClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemAddDto;
import com.cnatii.mom.common.pdm.dto.add.DevelopProblemItemAddDto;
import com.cnatii.mom.common.pdm.dto.modify.DevelopProblemModifyDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemItemQueryDto;
import com.cnatii.mom.common.pdm.dto.query.DevelopProblemQueryDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemItemViewDto;
import com.cnatii.mom.common.pdm.dto.view.DevelopProblemViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.DevelopProblemBiz;
import com.cnatii.mom.pdm.biz.DevelopProblemItemBiz;
import com.cnatii.mom.pdm.entity.DevelopProblemItem;
import com.cnatii.mom.pdm.mapper.DevelopProblemItemMapper;
import com.cnatii.mom.pdm.service.DevelopProblemService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * <p>
 * 开发问题汇总主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
@RequiredArgsConstructor
public class DevelopProblemServiceImpl implements DevelopProblemService {

    private final DevelopProblemBiz biz;
    private final DevelopProblemItemBiz itembiz;

    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private DataProcessConfigClient dataProcessConfigClient;

    @Resource
    private DataDictionaryDetailClient detailClient;


    /**
     * 新增开发问题汇总主表
     *
     * @param addDto 新增开发问题汇总主表参数
     * @return 新增是否成功
     */
    @Override
    public Boolean add(DevelopProblemAddDto addDto) {

        if (CollUtil.isEmpty(addDto.getDevelopProblemItemList())){
            throw new ServiceException("开发问题明细为空");
        }


        ModelViewDto modelViewDto = productModelClient.queryById(addDto.getModelId());
        if (modelViewDto != null) {
            addDto.setModelCode(modelViewDto.getModelCode());
            addDto.setBrandId(modelViewDto.getBrandId());
            addDto.setBrandName(modelViewDto.getBrandName());
            addDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
            addDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            addDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
            addDto.setQuarterCode(modelViewDto.getQuarterDictionaryDetailCode());
            addDto.setStageCode(modelViewDto.getStageDictionaryDetailCode());
            addDto.setStageName(modelViewDto.getStageDictionaryDetailName());
            addDto.setReproduceTimes(modelViewDto.getReproduceTimes());
        }

        addDto.setId(IdUtil.getSnowflakeNextIdStr());
        Boolean addFlag = biz.add(addDto);

        if (!addFlag){
            throw new ServiceException("保存失败");
        }


        return batchAddItem(addDto.getDevelopProblemItemList(),addDto.getId());
    }

    /**
     * 修改开发问题汇总主表
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(DevelopProblemModifyDto modifyDto) {
        if (CollUtil.isEmpty(modifyDto.getDevelopProblemItemList())){
            throw new ServiceException("开发问题明细为空");
        }

        List<DevelopProblemItem> developProblemItems = itembiz.queryList(DevelopProblemItemQueryDto.builder().developProblemId(modifyDto.getId()).build());
        if (CollUtil.isNotEmpty(developProblemItems)){
            itembiz.removeBatchByIds(developProblemItems);
        }
        return batchAddItem(modifyDto.getDevelopProblemItemList(),modifyDto.getId());
    }

    /**
     * 删除开发问题汇总主表
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {

        Boolean deleteFlag = biz.delete(id);
        List<DevelopProblemItem> developProblemItems = itembiz.queryList(DevelopProblemItemQueryDto.builder().developProblemId(id).build());
        if (CollUtil.isNotEmpty(developProblemItems)){
            itembiz.removeBatchByIds(developProblemItems);
        }
        return deleteFlag;
    }

    @Override
    public PageInfo<DevelopProblemViewDto> queryDevelopProblemPage(DevelopProblemQueryDto queryDevelopProblemDto) {
        PageInfo<DevelopProblemViewDto> viewDtoPageInfo = biz.queryDevelopProblemPage(queryDevelopProblemDto);
        if (viewDtoPageInfo == null){
            return viewDtoPageInfo;
        }

        Map<String, List<DevelopProblemItemViewDto>> listMap = new HashMap<>();
        List<DevelopProblemItem> developProblemItems = itembiz.queryList(DevelopProblemItemQueryDto.builder().developProblemIdList(viewDtoPageInfo.getList().stream().map(DevelopProblemViewDto::getId).toList()).build());
        if (CollUtil.isNotEmpty(developProblemItems)){
            List<DevelopProblemItemViewDto> developProblemItemViewDtos = DevelopProblemItemMapper.INSTANCE.entityList2ViewDtoList(developProblemItems);
            listMap.putAll(developProblemItemViewDtos.stream().collect(Collectors.groupingBy(DevelopProblemItemViewDto::getDevelopProblemId)));
        }

        viewDtoPageInfo.getList().forEach(f -> {
           f.setModelModelViewDtoList(Collections.singletonList(BeanUtil.copyProperties(f, DevelopProblemViewDto.class)));
           f.setDevelopProblemItemList(listMap.get(f.getId()));
           if (f.getReproduceTimes() != null) {
               f.setStageName(f.getStageName() + "(复" + f.getReproduceTimes() + ")");
           }
        });

        return viewDtoPageInfo;
    }


    /**
     * 批量新增开发问题明细
     * @param developProblemItemList
     * @param developProblemId
     * @return
     */
    private Boolean batchAddItem(List<DevelopProblemItemAddDto> developProblemItemList, String developProblemId) {
        //流程配置问题描述优化
        List<String> dataProcessConfigIdList = developProblemItemList.stream().map(DevelopProblemItemAddDto::getDataProcessConfigId).toList();
        List<ProcessConfigViewDto> processConfigViewDtos = dataProcessConfigClient.queryList(ProcessConfigQueryDto
                .builder().idList(dataProcessConfigIdList).build());
        Map<String, String> configMap = new HashMap<>();
        if (CollUtil.isNotEmpty(processConfigViewDtos)) {
            configMap = processConfigViewDtos.stream().collect(Collectors.toMap(ProcessConfigViewDto::getId,
                    ProcessConfigViewDto::getProcessName));
        }

        // 查询数据字典的问题描述
        List<DataDictionaryDetailViewDto> detailViewDtos = detailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.PROBLEM_REASON.getCode()).build());
        Map<String, String> detailMap = new HashMap<>();
        if (CollUtil.isNotEmpty(detailViewDtos)) {
            detailMap = detailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictCode,
                    DataDictionaryDetailViewDto::getDictName, (key1, key2) -> key1));
        }

        for (DevelopProblemItemAddDto item : developProblemItemList) {
            item.setDevelopProblemId(developProblemId);
            if (StrUtil.isNotBlank(item.getDataProcessConfigId())) {
                item.setProcessName(configMap.getOrDefault(item.getDataProcessConfigId(), ""));
            }
            if (StrUtil.isNotBlank(item.getProblemReasonCode())) {
                item.setProblemReasonName(detailMap.getOrDefault(item.getProblemReasonCode(), ""));
            }
        }
        return itembiz.batchAdd(developProblemItemList);
    }

}
