package com.cnatii.mom.product.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.data.client.DataMergingRuleCountryClient;
import com.cnatii.mom.common.data.dto.view.DataMergingRuleCountryViewDto;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.common.product.dto.view.other.CommonSelectDto;
import com.cnatii.mom.product.biz.MarkerPropBatchBiz;
import com.cnatii.mom.product.biz.MarkerPropBiz;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.MarkerPropBatch;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.MarkerPropBatchMapper;
import com.cnatii.mom.product.service.MarkerPropBatchService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.vo.output.MarkerPropBatchGetVoNew;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 唛架配比批次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@Service
public class MarkerPropBatchServiceImpl implements MarkerPropBatchService {

    private final MarkerPropBatchBiz biz;

    private final MarkerPropBiz propBiz;

    private final ModelColourGroupBiz colorBiz;
    private final ModelColourGroupService modelColourGroupService;

    private final ModelBiz modelBiz;
    private final DataMergingRuleCountryClient dataMergingRuleCountryClient;

    @Autowired
    public MarkerPropBatchServiceImpl(MarkerPropBatchBiz biz, MarkerPropBiz propBiz, ModelColourGroupBiz colorBiz, ModelColourGroupService modelColourGroupService, ModelBiz modelBiz,
                                      DataMergingRuleCountryClient dataMergingRuleCountryClient) {
        this.biz = biz;
        this.propBiz = propBiz;
        this.colorBiz = colorBiz;
        this.modelColourGroupService = modelColourGroupService;
        this.modelBiz = modelBiz;
        this.dataMergingRuleCountryClient = dataMergingRuleCountryClient;
    }

    /**
     * 新增唛架批次    实现方法
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean addBatch(MarkerPropBatchAddDto addDto) {
        checkCode(addDto.getBatchNo(), addDto.getStyleId(), null,addDto.getMergingRuleBrandId());
        return biz.add(addDto);
    }


    /**
     * 更新批次   实现方法
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    @Override
    public Boolean updateBatch(MarkerPropBatchModifyDto modifyDto) {
        checkCode(modifyDto.getBatchNo(), modifyDto.getStyleId(), modifyDto.getId(),modifyDto.getMergingRuleBrandId());
        return biz.update(modifyDto);
    }

    /**
     * 删除唛架批次   实现方法
     *
     * @param id id
     * @return {@link Boolean}
     */
    @Override
    public Boolean deleteBatch(String id) {
        List<MarkerProp> markerProps = propBiz.queryList(MarkerPropQueryDto.builder().batchId(id).build());
        if (CollUtil.isNotEmpty(markerProps)) {
            throw new ServiceException("已存在关联的马克配比数据，无法删除");
        }

        return biz.delete(id);
    }

    /**
     * 列表查询唛架批次    实现方法
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link MarkerPropBatchViewDto}>
     */
    @Override
    public List<MarkerPropBatchViewDto> queryList(MarkerPropBatchQueryDto queryDto) {
        if (StrUtil.isBlank(queryDto.getStyleId())) {
            throw new ServiceException("款式主键不能为空");
        }
        List<MarkerPropBatch> batches = biz.queryList(queryDto);
        if (CollUtil.isEmpty(batches)) {
            return new ArrayList<>();
        }
        List<MarkerPropBatchViewDto> viewDtoList = MarkerPropBatchMapper.INSTANCE.entityList2ViewDtoList(batches);
        initListResult(viewDtoList, queryDto.getStyleId());
        return viewDtoList;
    }

    @Override
    public List<MarkerPropBatchGetVoNew> queryListV1(MarkerPropBatchQueryDto queryDto) {
        // query nation info
        Model model = modelBiz.queryById(queryDto.getStyleId());
        if (model == null) {
            throw new ServiceException("款式不存在");
        }
        if (CommonStringUtils.isEmpty(model.getBrandId())) {
            throw new ServiceException("款式表里品牌id为空, 请先补全款式表里的品牌id");
        }
        List<DataMergingRuleCountryViewDto> countryViewDtoList = dataMergingRuleCountryClient.queryGroupByRuleBrandId(model.getBrandId());
        if (CollUtil.isEmpty(countryViewDtoList)) {
            throw new ServiceException("品牌国家暂未配置");
        }

        List<MarkerPropBatchViewDto> batchViewDtoList = this.queryList(queryDto);
        Map<String, List<MarkerPropBatchViewDto>> batchViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(batchViewDtoList)) {
            batchViewDtoMap = batchViewDtoList.stream().collect(Collectors.groupingBy(MarkerPropBatchViewDto::getMergingRuleBrandId));
        }

        Map<String, List<MarkerPropBatchViewDto>> finalBatchViewDtoMap = batchViewDtoMap;
        return countryViewDtoList.stream().map(i -> {
            MarkerPropBatchGetVoNew vo = new MarkerPropBatchGetVoNew();
            vo.setId(i.getMergingRuleBrandId());
            vo.setMergingRuleBrandId(i.getMergingRuleBrandId());
            vo.setMergingRuleBrandName(i.getCountryName());
            if (CollUtil.isNotEmpty(finalBatchViewDtoMap.get(i.getMergingRuleBrandId()))) {
                vo.setMarkerPropBatchList(MarkerPropBatchMapper.INSTANCE.viewDtoList2Vo(finalBatchViewDtoMap.get(i.getMergingRuleBrandId())));
            }
            return vo;
        }).toList();
    }

    @Override
    public PageInfo<MarkerPropBatchViewDto> queryMarkerPropBatchPage(MarkerPropBatchQueryDto queryMarkerPropBatchDto) {

        if (StrUtil.isNotBlank(queryMarkerPropBatchDto.getPartCode())){
            List<MarkerProp> markerProps = propBiz.queryList(MarkerPropQueryDto.builder().partCode(queryMarkerPropBatchDto.getPartCode()).build());
            if (CollUtil.isNotEmpty(markerProps)){
                List<String> batchIdList = markerProps.stream().map(MarkerProp::getBatchId).distinct().toList();
                queryMarkerPropBatchDto.setIdList(batchIdList);
            }
        }

        PageInfo<MarkerPropBatchViewDto> pageInfo = biz.queryMarkerPropBatchPage(queryMarkerPropBatchDto);
        if (pageInfo  == null){
            return null;
        }

        //处理数据
        List<MarkerPropBatchViewDto> infoList = pageInfo.getList();
        List<String> batchIdList = infoList.stream().map(MarkerPropBatchViewDto::getId).collect(Collectors.toList());

        //查唛架数据
        Map<String, List<MarkerProp>> markerPropMap = new HashMap<>();
        List<MarkerProp> markerProps = propBiz.queryList(MarkerPropQueryDto.builder().batchIdList(batchIdList).build());
        if (CollUtil.isNotEmpty(markerProps)){
            markerPropMap = markerProps.stream().collect(Collectors.groupingBy(MarkerProp::getBatchId));
        }
        for (MarkerPropBatchViewDto markerPropBatchViewDto : infoList) {
            List<MarkerProp> markerPropList = markerPropMap.get(markerPropBatchViewDto.getId());
            if (CollUtil.isNotEmpty(markerPropList)){
                String partCode = markerPropList.stream().map(MarkerProp::getPartCode).collect(Collectors.joining("、"));
                markerPropBatchViewDto.setPartCode(partCode);
            }
        }


        return  pageInfo;
    }

    /**
     * 查询主身布种为A的唛架批次
     * @param queryMarkerPropBatchDto
     * @return 返回列表
     */
    @Override
    public List<MarkerPropBatchViewDto> queryBatchAndMainPartCodeList(MarkerPropBatchQueryDto queryMarkerPropBatchDto) {
        //款式id
        String styleId = queryMarkerPropBatchDto.getStyleId();
        if (StrUtil.isBlank(styleId)){
            throw new ServiceException("款式未选择");
        }

        //查询当前款式 主身面料为A的唛架配比
        List<MarkerProp> markerProps = propBiz.queryList(MarkerPropQueryDto.builder().eqStyleId(styleId).build());
        if (CollUtil.isEmpty(markerProps)){
            return null;
        }

        //查询主身布种
        Map<String, String> articleNoIndexPartCode = getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto.builder().modelId(styleId).colourArticleNoList(markerProps.stream().map(MarkerProp::getArticleNo).distinct().toList()).build());

        markerProps = markerProps.stream().filter(f -> articleNoIndexPartCode.getOrDefault(f.getArticleNo(), PartCodeStatus.INDEX.getValue()).equals(f.getPartCode())).toList();
        if (CollUtil.isEmpty(markerProps)){
            return null;
        }

        //查询相匹配的唛架批次
        List<String> batchIdList = markerProps.stream().map(MarkerProp::getBatchId).distinct().toList();
        List<MarkerPropBatch> markerPropBatches = biz.queryList(MarkerPropBatchQueryDto.builder().idList(batchIdList).build());
        if (CollUtil.isEmpty(markerPropBatches)){
            return null;
        }

        //主身面料默认设置为

        return MarkerPropBatchMapper.INSTANCE.entityList2ViewDtoList(markerPropBatches);
    }


    /**
     * 校验代码
     *
     * @param code    密码
     * @param modelId 型号id
     * @param neId    ne id
     */
    private void checkCode(String code, String modelId,String neId,String mergingRuleBrandId){
        List<MarkerPropBatch> batches = biz.queryList(MarkerPropBatchQueryDto.builder().mergingRuleBrandId(mergingRuleBrandId).eqBatchNo(code).eqStyleId(modelId).neId(neId).build());
        if (CollUtil.isNotEmpty(batches)) {
            throw new ServiceException("批次编码重复");
        }
    }


    /**
     * 初始化列表裁剪结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<MarkerPropBatchViewDto> viewDtoList, String styleId) {
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<ModelColourGroup> modelColourGroups = colorBiz.queryList(ModelColourGroupQueryDto.builder().eqModelId(styleId).build());
            List<String> articleNoList = null;
            List<CommonSelectDto> commonSelectDtoList = new ArrayList<>();
            if (CollUtil.isNotEmpty(modelColourGroups)) {

                //套装标识拆分货号，唛架使用原始货号为准
//                articleNoList = modelColourGroups.stream().map(ModelColourGroup::getOldArticleNo).filter(StrUtil::isNotBlank).distinct().toList();
//                articleNoList = modelColourGroups.stream().map(ModelColourGroup::getColourArticleNo).filter(StrUtil::isNotBlank).distinct().toList();

                Map<String, List<ModelColourGroup>> articleNoGroup = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getOldArticleNo)).collect(Collectors.groupingBy(ModelColourGroup::getOldArticleNo,LinkedHashMap::new, Collectors.toList()));
                articleNoList = articleNoGroup.keySet().stream().sorted().toList();

                for (Map.Entry<String, List<ModelColourGroup>> articleNoEntry : articleNoGroup.entrySet()) {
                    ModelColourGroup modelColourGroup = articleNoEntry.getValue().get(0);

                    CommonSelectDto tmpDto = new CommonSelectDto();
                    tmpDto.setCode(modelColourGroup.getOldArticleNo());
                    tmpDto.setName(modelColourGroup.getColourDetails()+"("+modelColourGroup.getOldArticleNo()+")");
                    commonSelectDtoList.add(tmpDto);
                }

//                for (ModelColourGroup modelColourGroup : modelColourGroups) {
//                    CommonSelectDto tmpDto = new CommonSelectDto();
//                    tmpDto.setCode(modelColourGroup.getColourArticleNo());
//                    tmpDto.setName(modelColourGroup.getColourDetails()+"("+modelColourGroup.getColourArticleNo()+")");
//                    commonSelectDtoList.add(tmpDto);
//                }
            }

            for (MarkerPropBatchViewDto viewDto : viewDtoList) {
                viewDto.setArticleNoList(articleNoList);
                viewDto.setSelectList(commonSelectDtoList);
            }
        }
    }


    /**
     * 获取主身布种代码
     * @param queryDto
     * @return
     */
    private Map<String, String> getArticleAndIndexPartCodeMap(ModelColourGroupQueryDto queryDto) {
        return modelColourGroupService.queryArticleNoIndexPartCode(queryDto);
    }
}
