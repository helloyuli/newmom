package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.enums.data.FileNode;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.WorkFileNode;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.ModelMessageConsumptionBiz;
import com.cnatii.mom.pdm.biz.ModelMessageRecordBiz;
import com.cnatii.mom.pdm.biz.WorkFileBiz;
import com.cnatii.mom.pdm.entity.ModelMessageConsumption;
import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.cnatii.mom.pdm.entity.WorkFile;
import com.cnatii.mom.pdm.mapper.ModelMessageRecordMapper;
import com.cnatii.mom.pdm.service.ModelMessageConsumptionService;
import com.cnatii.mom.pdm.vo.output.ModelMessageConsumptionGetVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageRecordGetVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式消息消费表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@Service
public class ModelMessageConsumptionServiceImpl implements ModelMessageConsumptionService {

    @Resource
    private ModelMessageConsumptionBiz modelMessageConsumptionBiz;

    @Resource
    private ModelMessageRecordBiz modelMessageRecordBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private WorkFileBiz workFileBiz;

    /**
     * 查询我的交互信息列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageConsumptionViewDto }>
     */
    @Override
    public List<ModelMessageConsumptionViewDto> queryMyMessageList(ModelMessageConsumptionQueryDto queryDto) {
        queryDto.setConsumerId(LoginHelper.getUserId());
        List<ModelMessageConsumptionViewDto> viewDtoList = modelMessageConsumptionBiz.queryMyMessageList(queryDto);
        initListResult(viewDtoList);
        return viewDtoList;
    }

    /**
     * 查询我的消息详情
     *
     * @param pid pid
     * @return {@link ModelMessageConsumptionGetVo }
     */
    @Override
    public ModelMessageRecordViewDto queryMyMessageDetail(String pid) {
        ModelMessageRecord modelMessageRecord = modelMessageRecordBiz.queryById(pid);
        if (modelMessageRecord == null) {
            return null;
        }
        ModelMessageRecordViewDto viewDto = ModelMessageRecordMapper.INSTANCE.entity2ViewDto(modelMessageRecord);
        initVoResult(viewDto);
        return viewDto;
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private void initListResult(List<ModelMessageConsumptionViewDto> viewDtoList){
        if (CollUtil.isNotEmpty(viewDtoList)) {
            List<String> modelIdList = viewDtoList.stream().map(ModelMessageConsumptionViewDto::getModelId).distinct().toList();
            Map<String, ModelViewDto> modelMap = null;
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<ModelViewDto> modelViewDtoList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(modelViewDtoList)) {
                    modelMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
                }
            }
            //获取收件人字符串
            List<String> pidList = viewDtoList.stream().map(ModelMessageConsumptionViewDto::getMessagePidId).distinct().toList();
            Map<String, List<ModelMessageConsumption>> pidMap = null;
            Map<String, List<String>> urlMap = null;
            if (CollUtil.isNotEmpty(pidList)) {
                List<ModelMessageConsumption> modelMessageConsumptions = modelMessageConsumptionBiz.queryList(ModelMessageConsumptionQueryDto.builder().messagePidIdList(pidList).build());
                if (CollUtil.isNotEmpty(modelMessageConsumptions)) {
                    pidMap = modelMessageConsumptions.stream().collect(Collectors.groupingBy(ModelMessageConsumption::getMessagePidId));
                }

                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkIdList(pidList).fileNode(WorkFileNode.MODEL_MESSAGE.getCode()).fileType(FileType.IMAGE.getCode()).build());
                if (CollUtil.isNotEmpty(workFiles)) {
                    urlMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId, Collectors.mapping(WorkFile::getUrl, Collectors.toList())));
                }
            }


            for (ModelMessageConsumptionViewDto viewDto : viewDtoList) {
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(viewDto.getModelId())) {
                    ModelViewDto modelViewDto = modelMap.get(viewDto.getModelId());
                    viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                    viewDto.setBrandName(modelViewDto.getBrandName());
                    viewDto.setQuarterName(modelViewDto.getQuarterDictionaryDetailName());
                    viewDto.setStageName(modelViewDto.getStageDictionaryDetailName());
                    viewDto.setModelImageUrl(modelViewDto.getImgUrlList());
                }
                if (CollUtil.isNotEmpty(pidMap) && pidMap.containsKey(viewDto.getMessagePidId())) {
                    List<ModelMessageConsumption> tmpConsumptionList = pidMap.get(viewDto.getMessagePidId());
                    viewDto.setRecipientStr(tmpConsumptionList.stream().filter(i->!viewDto.getSenderId().equals(i.getConsumerId())).map(ModelMessageConsumption::getConsumerName).collect(Collectors.joining(",")));
                }
                if (CollUtil.isNotEmpty(urlMap) && urlMap.containsKey(viewDto.getMessagePidId())) {
                    viewDto.setImageUrl(urlMap.get(viewDto.getMessagePidId()));
                }
                viewDto.setSecondTitle(viewDto.getStyleClassifyName() + "("+viewDto.getModelCode()+")");
            }

        }
    }

    /**
     * 初始化对象查询结果
     *
     * @param viewDto 查看dto
     */
    private void initVoResult(ModelMessageRecordViewDto viewDto){
        if (viewDto != null) {
            //获取款式相关信息
            ModelViewDto modelViewDto = productModelClient.queryById(viewDto.getModelId());
            if (modelViewDto != null) {
                viewDto.setModelCode(modelViewDto.getModelCode());
                viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                viewDto.setBrandName(modelViewDto.getBrandName());
                viewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                viewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                viewDto.setModelImageUrlList(modelViewDto.getImgUrlList());
            }
            List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder().linkId(viewDto.getId()).fileNode(WorkFileNode.MODEL_MESSAGE.getCode()).fileType(FileType.IMAGE.getCode()).build());
            if (CollUtil.isNotEmpty(workFiles)) {
                viewDto.setMessageImageUrlList(workFiles.stream().map(WorkFile::getUrl).collect(Collectors.toList()));
            }
            //获取子消息
            List<ModelMessageRecord> sonList = modelMessageRecordBiz.queryList(ModelMessageRecordQueryDto.builder().pid(viewDto.getId()).build());
            if (CollUtil.isNotEmpty(sonList)) {
                viewDto.setSonList(ModelMessageRecordMapper.INSTANCE.entityList2ViewDtoList(sonList));
            }
        }
    }
}
