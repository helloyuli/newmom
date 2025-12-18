package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.data.FileType;
import com.cnatii.mom.common.enums.product.WorkFileNode;
import com.cnatii.mom.common.enums.system.MsgStatus;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageConsumptionAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.add.WorkFileAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkFileQueryDto;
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
import com.cnatii.mom.pdm.service.ModelMessageRecordService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 款式消息记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelMessageRecordServiceImpl implements ModelMessageRecordService {

    @Resource
    private ModelMessageRecordBiz modelMessageRecordBiz;

    @Resource
    private ProductModelClient productModelClient;

    @Resource
    private WorkFileBiz workFileBiz;

    @Resource
    private AccountUserClient userClient;

    @Resource
    private ModelMessageConsumptionBiz modelMessageConsumptionBiz;
    /**
     * 查询消息列表（存在消息层级）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelMessageRecordViewDto }>
     */
    @Override
    public List<ModelMessageRecordViewDto> queryMessageList(ModelMessageRecordQueryDto queryDto) {

        List<ModelMessageRecord> modelMessageRecords = modelMessageRecordBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelMessageRecords)) {
            return null;
        }
        List<ModelMessageRecordViewDto> viewDtoList = ModelMessageRecordMapper.INSTANCE.entityList2ViewDtoList(modelMessageRecords);
        return initListResult(viewDtoList);
    }

    /**
     * 添加一级消息
     *
     * @param addDto@return {@link Boolean }
     */
    @Override
    public void addParentMessage(ModelMessageRecordAddDto addDto) {
        //存消息
        //写入发件人以及一级消息标志
        addDto.setPid("0");
        addDto.setSenderId(LoginHelper.getUserId());
        addDto.setSender(LoginHelper.getUsername());
        List<AccountUserViewDto> userList = null;
        if (CollUtil.isNotEmpty(addDto.getRecipientIdList())) {
            addDto.setRecipientId(CollUtil.join(addDto.getRecipientIdList(), ","));
            userList = userClient.queryList(AccountUserQueryDto.builder().idList(addDto.getRecipientIdList()).build());
            if (CollUtil.isNotEmpty(userList)) {
                addDto.setRecipient(userList.stream().map(AccountUserViewDto::getName).collect(Collectors.joining(",")));
            }
        }
        if (StrUtil.isNotBlank(addDto.getModelId())) {
            ModelViewDto modelViewDto = productModelClient.queryById(addDto.getModelId());
            if (modelViewDto != null) {
                addDto.setModelCode(modelViewDto.getModelCode());
            }
        }
        ModelMessageRecord add = modelMessageRecordBiz.add(addDto);
        if (add == null) {
            throw new CheckedException("添加消息失败");
        }
        //存消息图片
        if (CollUtil.isNotEmpty(addDto.getImageList())) {
            List<WorkFileAddDto> workFileAddDtoList = new ArrayList<>();
            for (String url : addDto.getImageList()) {
                WorkFileAddDto tmpAdd = new WorkFileAddDto();
                tmpAdd.setLinkId(add.getId());
                tmpAdd.setFileNode(WorkFileNode.MODEL_MESSAGE.getCode());
                tmpAdd.setFileType(FileType.IMAGE.getCode());
                tmpAdd.setUrl(url);
                workFileAddDtoList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(workFileAddDtoList)) {
                workFileBiz.batchAdd(workFileAddDtoList);
            }
        }
        //添加款式消费记录
        List<ModelMessageConsumptionAddDto> consumptionAddDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(userList)) {
            //发送人也是特殊的消费人
            ModelMessageConsumptionAddDto sender = new ModelMessageConsumptionAddDto();
            sender.setMessagePidId(add.getId());
            sender.setConsumerId(LoginHelper.getUserId());
            sender.setConsumerName(LoginHelper.getUsername());
            sender.setStatus(MsgStatus.READ.getCode());
            consumptionAddDtoList.add(sender);
            //添加消息消费人
            for (AccountUserViewDto accountUserViewDto : userList) {
                ModelMessageConsumptionAddDto tmpAdd = new ModelMessageConsumptionAddDto();
                tmpAdd.setMessagePidId(add.getId());
                tmpAdd.setConsumerId(accountUserViewDto.getId());
                tmpAdd.setConsumerName(accountUserViewDto.getName());
                tmpAdd.setStatus(MsgStatus.NO_READ.getCode());
                consumptionAddDtoList.add(tmpAdd);
            }
        }
        if (CollUtil.isNotEmpty(consumptionAddDtoList)) {
            modelMessageConsumptionBiz.batchAdd(consumptionAddDtoList);
        }
    }

    /**
     * 添加二级消息
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     */
    @Override
    public void addSonMessage(ModelMessageRecordAddDto addDto) {
        //查询一级消息的信息
        ModelMessageRecord modelMessageRecord = modelMessageRecordBiz.queryById(addDto.getPid());
        if (modelMessageRecord == null) {
            throw new CheckedException("当前消息状态发生异常，请查验");
        }
        addDto.setModelId(modelMessageRecord.getModelId());
        addDto.setModelCode(modelMessageRecord.getModelCode());
        addDto.setSamplingTaskNo(modelMessageRecord.getSamplingTaskNo());
        addDto.setSender(LoginHelper.getUsername());
        addDto.setSenderId(LoginHelper.getUserId());
        if (CollUtil.isNotEmpty(addDto.getRecipientIdList())) {
            addDto.setRecipientId(CollUtil.join(addDto.getRecipientIdList(), ","));
            String userStr = userClient.queryList(AccountUserQueryDto.builder().idList(addDto.getRecipientIdList()).build()).stream().map(AccountUserViewDto::getName).collect(Collectors.joining(","));
            addDto.setRecipient(userStr);
        }
        //添加二级消息
        modelMessageRecordBiz.add(addDto);
        //重置消息消费表
        List<ModelMessageConsumption> modelMessageConsumptions = modelMessageConsumptionBiz.queryList(ModelMessageConsumptionQueryDto.builder().messagePidId(modelMessageRecord.getId()).build());
        if (CollUtil.isNotEmpty(modelMessageConsumptions)) {
            for (ModelMessageConsumption modelMessageConsumption : modelMessageConsumptions) {
                modelMessageConsumption.setStatus(MsgStatus.NO_READ.getCode());
            }
            modelMessageConsumptionBiz.updateBatchById(modelMessageConsumptions);
        }
    }

    /**
     * 删除父消息
     *
     * @param pid pid
     */
    @Override
    public void removeParentMessage(String pid) {
        //获取所有子消息并移除
        modelMessageRecordBiz.remove(new LambdaQueryWrapper<ModelMessageRecord>().eq(ModelMessageRecord::getPid, pid));
        //移除所有消费表记录
        modelMessageConsumptionBiz.remove(new LambdaQueryWrapper<ModelMessageConsumption>().eq(ModelMessageConsumption::getMessagePidId, pid));
        //移除父消息
        modelMessageRecordBiz.removeById(pid);
    }

    /**
     * 已读取
     *
     * @param id 身份证件
     */
    @Override
    public void alreadyRead(String id) {
        modelMessageConsumptionBiz.update(new LambdaUpdateWrapper<ModelMessageConsumption>()
                .set(ModelMessageConsumption::getStatus, MsgStatus.READ.getCode())
                .eq(ModelMessageConsumption::getId, id));
    }

    /**
     * 删除消息
     *
     * @param id 身份证件
     */
    @Override
    public void deleteMessage(String id) {
        modelMessageConsumptionBiz.delete(id);
    }


    /**
     * 初始化列表查询结果
     *
     * @param viewDtoList 查看dto列表
     */
    private List<ModelMessageRecordViewDto> initListResult(List<ModelMessageRecordViewDto> viewDtoList){
        List<ModelMessageRecordViewDto> returnList = new ArrayList<>();
        if (CollUtil.isNotEmpty(viewDtoList)) {
            //筛选出一级消息
            List<ModelMessageRecordViewDto> pidList = viewDtoList.stream().filter(i -> "0".equals(i.getPid())).toList();
            if (CollUtil.isEmpty(pidList)) {
                return null;
            }
            //筛选出二级消息，然后写入一级消息的列表，最后返回一级列表
            List<ModelMessageRecordViewDto> sonList = viewDtoList.stream().filter(i -> !"0".equals(i.getPid())).toList();
            Map<String, List<ModelMessageRecordViewDto>> sonMap = null;
            if (CollUtil.isNotEmpty(sonList)) {
                sonMap = sonList.stream().collect(Collectors.groupingBy(ModelMessageRecordViewDto::getPid));
            }
            //款式键值对
            List<String> modelIdList = viewDtoList.stream().map(ModelMessageRecordViewDto::getModelId).distinct().toList();
            Map<String, ModelViewDto> modelMap = null;
            if (CollUtil.isNotEmpty(modelIdList)) {
                List<ModelViewDto> modelList = productModelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
                if (CollUtil.isNotEmpty(modelList)) {
                    modelMap = modelList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
                }
            }
            List<String> pidIdList = pidList.stream().map(ModelMessageRecordViewDto::getId).toList();
            Map<String, List<WorkFile>> workFileMap = null;
            if (CollUtil.isNotEmpty(pidIdList)) {
                List<WorkFile> workFiles = workFileBiz.queryList(WorkFileQueryDto.builder()
                        .linkIdList(pidIdList).fileType(FileType.IMAGE.getCode())
                        .fileNode(WorkFileNode.MODEL_MESSAGE.getCode()).build());
                if (CollUtil.isNotEmpty(workFiles)) {
                    workFileMap = workFiles.stream().collect(Collectors.groupingBy(WorkFile::getLinkId));
                }
            }
            for (ModelMessageRecordViewDto dto : pidList) {
                //写入二级信息
                if (CollUtil.isNotEmpty(sonMap) && sonMap.containsKey(dto.getId())) {
                    List<ModelMessageRecordViewDto> tmpSonList = sonMap.get(dto.getId());
                    dto.setSonList(tmpSonList.stream().sorted(Comparator.comparing(ModelMessageRecordViewDto::getCreateTime)).toList());
                }
                //写入款式相关信息
                if (CollUtil.isNotEmpty(modelMap) && modelMap.containsKey(dto.getModelId())) {
                    ModelViewDto modelViewDto = modelMap.get(dto.getModelId());
                    dto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
                    dto.setBrandName(modelViewDto.getBrandName());
                    dto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
                    dto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
                    dto.setModelImageUrlList(modelViewDto.getImgUrlList());
                }
                //写入消息图片
                if (CollUtil.isNotEmpty(workFileMap) && workFileMap.containsKey(dto.getId())) {
                    List<WorkFile> workFileList = workFileMap.get(dto.getId());
                    dto.setMessageImageUrlList(workFileList.stream().map(WorkFile::getUrl).toList());
                }
                returnList.add(dto);
            }

        }
        return returnList;
    }
}
