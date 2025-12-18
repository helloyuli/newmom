package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataSizeClient;
import com.cnatii.mom.common.data.client.DataStyleClassifyClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataSizeViewDto;
import com.cnatii.mom.common.data.dto.view.DataStyleClassifyViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.add.SizeGroupMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailDataQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SizeGroupViewDto;
import com.cnatii.mom.pdm.biz.SizeGroupBiz;
import com.cnatii.mom.pdm.biz.SizeGroupDetailBiz;
import com.cnatii.mom.pdm.biz.SizeGroupDetailDataBiz;
import com.cnatii.mom.pdm.biz.SizeGroupMeasureBiz;
import com.cnatii.mom.pdm.entity.SizeGroup;
import com.cnatii.mom.pdm.entity.SizeGroupDetail;
import com.cnatii.mom.pdm.entity.SizeGroupDetailData;
import com.cnatii.mom.pdm.entity.SizeGroupMeasure;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.SizeGroupMapper;
import com.cnatii.mom.pdm.mapper.SizeGroupMeasureMapper;
import com.cnatii.mom.pdm.service.SizeGroupService;
import com.cnatii.mom.pdm.vo.output.SizeGroupGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式尺寸库 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class SizeGroupServiceImpl implements SizeGroupService {

    private final SizeGroupBiz biz;
    private final SizeGroupDetailBiz sizeGroupDetailBiz;
    private final SizeGroupDetailDataBiz sizeGroupDetailDataBiz;
    private final SizeGroupMeasureBiz sizeGroupMeasureBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private  DataSizeClient dataSizeClient;


    @Override
    public Boolean delete(String id) {

        List<SizeGroupDetail> sizeGroupDetails = sizeGroupDetailBiz.queryList(SizeGroupDetailQueryDto.builder().sizeGroupId(id).build());
        if (CollUtil.isNotEmpty(sizeGroupDetails)){
            List<String> sizeGroupDetailIdList = sizeGroupDetails.stream().map(SizeGroupDetail::getId).toList();
            sizeGroupDetailBiz.removeBatchByIds(sizeGroupDetailIdList);
        }

        List<SizeGroupDetailData> groupDetailDataList = sizeGroupDetailDataBiz.queryList(SizeGroupDetailDataQueryDto.builder().sizeGroupId(id).build());
        if (CollUtil.isNotEmpty(groupDetailDataList)){
            List<String> sizeGroupDetailDataIdList = groupDetailDataList.stream().map(SizeGroupDetailData::getId).toList();
            sizeGroupDetailDataBiz.removeBatchByIds(sizeGroupDetailDataIdList);
        }

        return biz.delete(id);
    }

    /**
     * 新增尺寸库
     * @param addDto
     * @return
     */
    @Override
    public Boolean add(SizeGroupAddDto addDto) {

        SizeGroup info = SizeGroupMapper.INSTANCE.addDto2Entity(addDto);
        info.setId(IdUtil.getSnowflakeNextIdStr());

        //校验获取尺码数据
        List<SizeGroupMeasureAddDto> groupMeasureList = addDto.getSizeGroupMeasureList();
        if (CollUtil.isEmpty(groupMeasureList)){
            throw new ServiceException("尺码未选择");
        }
        //处理尺码数据
        addModelSizeList(addDto.getSizeGroupMeasureList(),info);
        //新增数据初始化
        initSaveOrUpdate(info);
        return biz.save(info);
    }

    /**
     * 修改尺寸库
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean update(SizeGroupModifyDto modifyDto) {
        SizeGroup info = SizeGroupMapper.INSTANCE.modifyDto2Entity(modifyDto);

        //校验获取尺码数据
        List<SizeGroupMeasureAddDto> groupMeasureList = modifyDto.getSizeGroupMeasureList();
        if (CollUtil.isEmpty(groupMeasureList)){
            throw new ServiceException("尺码未选择");
        }

        //处理尺码数据
        addModelSizeList(modifyDto.getSizeGroupMeasureList(),info);

        initSaveOrUpdate(info);
        return biz.updateById(info);
    }

    /**
     * 根据款式尺寸库ID查询款式尺寸库详情
     * @param id
     * @return
     */
    @Override
    public SizeGroupGetVo queryById(String id) {
        SizeGroup info = biz.queryById(id);
        if (ObjectUtil.isEmpty(info)){
            return null;
        }
        SizeGroupGetVo sizeGroupGetVo = SizeGroupMapper.INSTANCE.entity2Vo(info);

        //查询尺码数据
        SizeGroupMeasureQueryDto measureQueryDto = SizeGroupMeasureQueryDto.builder().sizeGroupId(id).build();
        measureQueryDto.setSortColumn("+sort");
        List<SizeGroupMeasure> sizeGroupMeasures = sizeGroupMeasureBiz.queryList(measureQueryDto);
        if (CollUtil.isNotEmpty(sizeGroupMeasures)){
            sizeGroupGetVo.setSizeGroupMeasureList(SizeGroupMeasureMapper.INSTANCE.entityList2VoList(sizeGroupMeasures));
        }

        return sizeGroupGetVo;
    }

    /**
     * 分页查询款式尺寸库
     * @param querySizeGroupDto
     * @return
     */
    @Override
    public RestResult<List<SizeGroupGetVo>> querySizeGroupPage(SizeGroupQueryDto querySizeGroupDto) {


        //2、查询处理
        PageInfo<SizeGroupViewDto> pageInfo = biz.querySizeGroupPage(querySizeGroupDto);

        if (pageInfo == null){
            return RestResult.success(null);
        }
        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        List<SizeGroupGetVo> getVoList = SizeGroupMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        //初始化返回数据
        initResult(getVoList);


        return RestResult.success(getVoList,page);
    }



    /**
     * 不分页查询接口
     * @param querySizeGroupDto
     * @return
     */
    @Override
    public RestResult<List<SizeGroupGetVo>> queryList(SizeGroupQueryDto querySizeGroupDto) {

        List<SizeGroup> sizeGroups = biz.queryList(querySizeGroupDto);
        if (CollUtil.isEmpty(sizeGroups)){
            return RestResult.success(null);
        }
        List<SizeGroupGetVo> getVoList = SizeGroupMapper.INSTANCE.entityList2VoList(sizeGroups);
        //初始化返回数据
        initResult(getVoList);
        return RestResult.success(getVoList);
    }


    /**
     * 初始化尺寸表基础信息
     * @param info
     */
    private void initSaveOrUpdate(SizeGroup info) {
        //品名
        DataStyleClassifyViewDto dataStyleClassifyViewDto = dataStyleClassifyClient.queryById(info.getStyleClassifyId());
        if (ObjectUtil.isNotEmpty(dataStyleClassifyViewDto)) {
            info.setStyleClassifyName(dataStyleClassifyViewDto.getName());
        }
        //品牌
        DataBrandViewDto dataBrandViewDto = dataBrandClient.queryById(info.getBrandId());
        if (ObjectUtil.isNotEmpty(dataBrandViewDto)) {
            info.setBrandName(dataBrandViewDto.getBrandName());
        }
        //性别
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto2 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.GENDER.getCode()).dictCode(info.getSexCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto2)) {
            info.setSexName(dataDictionaryDetailViewDto2.getDictName());
        }
        //上下装
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto3 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.CLOTHING_TYPE.getCode()).dictCode(info.getUdClothingCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto3)) {
            info.setUdClothingName(dataDictionaryDetailViewDto3.getDictName());
        }
        //针梭织
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto4 = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.KNITTING.getCode()).dictCode(info.getKnitWovenCode()).build());
        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto4)) {
            info.setKnitWovenName(dataDictionaryDetailViewDto4.getDictName());
        }

    }


    /**
     * 处理新增款式尺码信息
     *
     * @param groupMeasureList 新增尺寸库尺码dto
     * @param info   info
     */
    private void addModelSizeList(List<SizeGroupMeasureAddDto> groupMeasureList, SizeGroup info) {

        //查询历史尺码,如果有则全部先删除
        List<SizeGroupMeasure> sizeGroupMeasures = sizeGroupMeasureBiz.queryList(SizeGroupMeasureQueryDto.builder().sizeGroupId(info.getId()).build());
        if (CollUtil.isNotEmpty(sizeGroupMeasures)){
            sizeGroupMeasureBiz.removeBatchByIds(sizeGroupMeasures.stream().map(SizeGroupMeasure::getId).toList());
        }

        //基础数据-尺码id
        List<String> dataSizeIdList = groupMeasureList.stream().map(SizeGroupMeasureAddDto::getDataSizeId).distinct().toList();
        //尺码映射
        Map<String, DataSizeViewDto> dataSizeViewDtoMap = dataSizeClient.queryMapByIds(dataSizeIdList);
        if (dataSizeViewDtoMap == null) {
            return;
        }
        int sort = 1;
        HashSet<String> hashSet = new HashSet<>();
        for (SizeGroupMeasureAddDto groupMeasureAddDto : groupMeasureList) {
            DataSizeViewDto dataSizeViewDto = dataSizeViewDtoMap.get(groupMeasureAddDto.getDataSizeId());
            if (dataSizeViewDto != null) {
                groupMeasureAddDto.setSizeGroupId(info.getId());
                groupMeasureAddDto.setSizeDetailCode(dataSizeViewDto.getSizeType());
                //新增尺码类型到set集合,最后校验多少种尺码类型，只能传一种类型
                hashSet.add(dataSizeViewDto.getSizeType());
                groupMeasureAddDto.setSizeDetailName(dataSizeViewDto.getSizeTypeName());
                groupMeasureAddDto.setDataSizeName(dataSizeViewDto.getName());
                groupMeasureAddDto.setSort(sort);
                sort++;
            }
        }
        if (hashSet.size() > 1) {
            throw new CheckedException("款式尺码类型只能选择一种");
        }
        sizeGroupMeasureBiz.batchAdd(groupMeasureList);

        //获取尺码名称拼接
        info.setMeasureList(groupMeasureList.stream().map(SizeGroupMeasureAddDto::getDataSizeName).collect(Collectors.joining(",")));
    }

    /**
     * 初始化返回数据
     * @param getVoList
     */
    private void initResult(List<SizeGroupGetVo> getVoList) {
        getVoList.forEach(getVo -> {
            //查询尺码数据
            SizeGroupMeasureQueryDto measureQueryDto = SizeGroupMeasureQueryDto.builder().sizeGroupId(getVo.getId()).build();
            measureQueryDto.setSortColumn("+sort");
            List<SizeGroupMeasure> sizeGroupMeasures = sizeGroupMeasureBiz.queryList(measureQueryDto);
            if (CollUtil.isNotEmpty(sizeGroupMeasures)) {
                getVo.setSizeGroupMeasureList(SizeGroupMeasureMapper.INSTANCE.entityList2VoList(sizeGroupMeasures));
            }
        });
    }

}
