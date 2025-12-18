package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.dto.query.ModelNodeExplainQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskProocessQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelNodeExplainBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskProocessBiz;
import com.cnatii.mom.pdm.entity.ModelNodeExplain;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskProocess;
import com.cnatii.mom.pdm.mapper.ModelNodeExplainMapper;
import com.cnatii.mom.pdm.service.ModelNodeExplainService;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainPostVo;
import com.cnatii.mom.pdm.vo.input.ModelNodeExplainSaveVo;
import com.cnatii.mom.pdm.vo.output.ModelNodeExplainGetVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式节点说明 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class ModelNodeExplainServiceImpl implements ModelNodeExplainService {

    private final ModelNodeExplainBiz biz;
    private final ModelSamplingTaskProocessBiz modelSamplingTaskProocessBiz;
    private final ProductModelClient productModelClient;

    @Override
    public Boolean saveNode(ModelNodeExplainSaveVo saveVo) {


        ModelModifyDto modifyDto = ModelModifyDto.builder().build();
        modifyDto.setId(saveVo.getModelId());
        modifyDto.setCommodityMemo(CommonStringUtils.defaultString(saveVo.getCommodityMemo()));
        modifyDto.setQualityManagementMemo(CommonStringUtils.defaultString(saveVo.getQualityManagementMemo()));
        modifyDto.setTechnologyTransferMemo(CommonStringUtils.defaultString(saveVo.getTechnologyTransferMemo()));
        productModelClient.update(modifyDto);

        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(saveVo.getModelId());

        Map<String, String> nodeNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(saveVo.getPostVoList())){
            List<String> nodeIdList = saveVo.getPostVoList().stream().map(ModelNodeExplainPostVo::getNodeId).toList();
            //按照节点id查询节点
            List<ModelSamplingTaskProocess> taskProocesses = modelSamplingTaskProocessBiz.queryList(ModelSamplingTaskProocessQueryDto.builder().modelId(saveVo.getModelId()).idList(nodeIdList).build());
            //判空
            if (CollUtil.isEmpty(taskProocesses)) {
                //抛错误
                throw new ServiceException("查询不到节点数据");
            }
            //获取节点id的映射关系
            nodeNameMap = taskProocesses.stream().collect(Collectors.toMap(ModelSamplingTaskProocess::getId, ModelSamplingTaskProocess::getProcessName));
        }


        //查询已存在的数据,然后校验是否有新增或者删除
        List<String> delModelNodeExplainIdList = new ArrayList<>();
        List<ModelNodeExplain> modelNodeExplains = biz.queryList(ModelNodeExplainQueryDto.builder().modelId(saveVo.getModelId()).build());
        if (CollUtil.isNotEmpty(modelNodeExplains)) {
            delModelNodeExplainIdList = modelNodeExplains.stream().map(ModelNodeExplain::getId).collect(Collectors.toList());
        }

        //编辑设计说明处理数据
        List<ModelNodeExplain> addList = new ArrayList<>();
        List<ModelNodeExplain> updateList = new ArrayList<>();
        List<String> finalDelModelNodeExplainIdList = new ArrayList<>(delModelNodeExplainIdList);
        if (CollUtil.isNotEmpty(saveVo.getPostVoList())){
            Map<String, String> finalNodeNameMap = nodeNameMap;
            saveVo.getPostVoList().forEach(postVo -> {
                ModelNodeExplain modelNodeExplain = ModelNodeExplainMapper.INSTANCE.postVo2Entity(postVo);

                if (StrUtil.isNotBlank(postVo.getId())){
                    finalDelModelNodeExplainIdList.remove(postVo.getId());
                    updateList.add(modelNodeExplain);
                }else {
                    modelNodeExplain.setModelId(saveVo.getModelId());
                    modelNodeExplain.setModelCode(modelViewDto.getModelCode());
                    modelNodeExplain.setNodeName(finalNodeNameMap.get(postVo.getNodeId()));
                    addList.add(modelNodeExplain);
                }
            });
        }


        //新增编辑删除
        boolean deleteFlag = true;
        boolean addFlag = true;
        boolean updateFlag = true;
        if (CollUtil.isNotEmpty(finalDelModelNodeExplainIdList) && finalDelModelNodeExplainIdList.size() > 0) {
            //删除
            deleteFlag = biz.removeBatchByIds(finalDelModelNodeExplainIdList);
        }
        //新增或者修改
        if (CollUtil.isNotEmpty(addList) && addList.size() > 0) {
            addFlag = biz.saveBatch(addList);
        }
        if (CollUtil.isNotEmpty(updateList) && updateList.size() > 0) {
            updateFlag = biz.updateBatchById(updateList);
        }

        return deleteFlag && addFlag && updateFlag;
    }

    @Override
    public RestResult<List<ObjectNode>> queryNodeExplainListByModelId(ModelNodeExplainQueryDto queryModelNodeExplainDto) {


        //查询款式列表

        ModelViewDto modelViewDto = productModelClient.queryById(queryModelNodeExplainDto.getModelId());

        ObjectNode node = JsonUtils.createJson();
        node.put("modelId",modelViewDto.getModelId());
        node.put("commodityMemo",CommonStringUtils.defaultString(modelViewDto.getCommodityMemo()));
        node.put("qualityManagementMemo",CommonStringUtils.defaultString(modelViewDto.getQualityManagementMemo()));
        node.put("technologyTransferMemo",CommonStringUtils.defaultString(modelViewDto.getTechnologyTransferMemo()));

        List<ModelNodeExplain> modelNodeExplains = biz.queryList(queryModelNodeExplainDto);
        if (CollUtil.isNotEmpty(modelNodeExplains)){
            List<ModelNodeExplainGetVo> getVoList = ModelNodeExplainMapper.INSTANCE.entityList2VoList(modelNodeExplains);
            getVoList.forEach(f -> f.setDownloadUrl(f.getFileUrl()));
            node.putPOJO("postVoList",getVoList);
        }

        return RestResult.success(Collections.singletonList(node));

    }
}
