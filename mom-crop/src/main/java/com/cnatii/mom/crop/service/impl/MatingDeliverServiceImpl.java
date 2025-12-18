package com.cnatii.mom.crop.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverAddDto;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresAddDto;
import com.cnatii.mom.common.crop.dto.add.MatingDeliverMeasuresDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketModifyDto;
import com.cnatii.mom.common.crop.dto.modify.MatingDeliverModifyDto;
import com.cnatii.mom.common.crop.dto.query.*;
import com.cnatii.mom.common.crop.dto.view.MatingDeliverViewDto;
import com.cnatii.mom.common.data.client.AuditProcessConfigClient;
import com.cnatii.mom.common.data.client.AuditProcessConfigConfirmClient;
import com.cnatii.mom.common.data.client.DataCountryClient;
import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.common.data.dto.view.DataCountryViewDto;
import com.cnatii.mom.common.enums.data.AuditProcessConfigEnum;
import com.cnatii.mom.common.enums.product.AuditStatusEnum;
import com.cnatii.mom.common.product.client.ProductModelBomClient;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.client.ProductModelSizeClient;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelSizeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.*;
import com.cnatii.mom.crop.biz.impl.MatingDeliverBizImpl;
import com.cnatii.mom.crop.entity.*;
import com.cnatii.mom.crop.mapper.MatingDeliverMapper;
import com.cnatii.mom.crop.service.MatingDeliverService;
import com.cnatii.mom.crop.service.SupermarketService;
import com.cnatii.mom.crop.vo.input.MatingDeliverPutVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.MatingDeliverMeasuresDetailGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.output.SupermarketMeasuresMatingDeliverGetVo;
import com.cnatii.mom.crop.vo.query.MatingDeliverQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Array;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 配套交接表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-18
 */
@Slf4j
@Service
public class MatingDeliverServiceImpl implements MatingDeliverService {

    @Resource
    private MatingDeliverBiz matingDeliverBiz;
    @Resource
    private MatingDeliverMeasuresBiz matingDeliverMeasuresBiz;
    @Resource
    private MatingDeliverMeasuresDetailBiz matingDeliverMeasuresDetailBiz;
    @Resource
    private AccountDeptClient accountDeptClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private ProductModelClient productModelClient;
    @Resource
    private ProductModelColourGroupClient productModelColourGroupClient;
    @Resource
    private ProductModelSizeClient productModelSizeClient;

    @Resource
    private ProductModelBomClient productModelBomClient;

    @Resource
    private AuditProcessConfigClient auditProcessConfigClient;

    @Resource
    private AuditProcessConfigConfirmClient auditProcessConfigConfirmClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private DataCountryClient dataCountryClient;
    @Resource
    private MatingKittingProgressBiz matingKittingProgressBiz;
    @Resource
    private SupermarketBiz supermarketBiz;
    @Resource
    private SupermarketService supermarketService;

    /**
     * 删除配套报工
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id) {
        //删除校验
        MatingDeliver matingDeliver = matingDeliverBiz.queryById(id);
        if (matingDeliver.getAuditStatus().equals(AuditStatusEnum.APPROVED.getCode())){
            throw new ServiceException("已审核的数据不可删除");
        }
        return matingDeliverBiz.delete(id);
    }

    /**
     * 根据条件分页查询配套交接表列表
     * @param queryMatingDeliverDto
     * @return
     */
    @Override
    public PageInfo<MatingDeliverViewDto> queryMatingDeliverPage(MatingDeliverQueryDto queryMatingDeliverDto) {

        PageInfo<MatingDeliverViewDto> viewDtoPageInfo = matingDeliverBiz.queryMatingDeliverPage(queryMatingDeliverDto);
        if (viewDtoPageInfo == null){
            return null;
        }
        List<MatingDeliverViewDto> dtoPageInfoList = viewDtoPageInfo.getList();
        //查询关联配套尺码数据
        List<MatingDeliverMeasures> matingDeliverMeasures = matingDeliverMeasuresBiz.queryList(MatingDeliverMeasuresQueryDto
                .builder()
                .matingDeliverIdList(dtoPageInfoList.stream().map(MatingDeliverViewDto::getId).toList())
                .build());
        Map<String, List<MatingDeliverMeasures>> deliverIdGroup;
        if (CollUtil.isNotEmpty(matingDeliverMeasures)){
            deliverIdGroup = matingDeliverMeasures.stream().collect(Collectors.groupingBy(MatingDeliverMeasures::getMatingDeliverId));
        }else {
            deliverIdGroup = new HashMap<>();
        }

        //查询审核配置
        Map<String, AuditProcessConfigViewDto> processConfigViewDtoMap;
        List<AuditProcessConfigViewDto> processConfigViewDtos = auditProcessConfigClient.queryAuditProcessConfigList(AuditProcessConfigQueryDto.builder().auditFlag(Boolean.TRUE).processType(AuditProcessConfigEnum.MATING_DELIVER.getCode()).build());
        if (CollUtil.isNotEmpty(processConfigViewDtos)){
            processConfigViewDtoMap = processConfigViewDtos.stream().collect(Collectors.toMap(AuditProcessConfigViewDto::getId, Function.identity()));
        }else {
            processConfigViewDtoMap = new HashMap<>();
        }

        //查询当前用户角色
        List<String> roleIdList;
        List<AccountUserRoleViewDto> userRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().userId(LoginHelper.getUserId()).build());
        if (CollUtil.isNotEmpty(userRoleViewDtos)){
            roleIdList = userRoleViewDtos.stream().map(AccountUserRoleViewDto::getRoleId).distinct().toList();
        }else {
            roleIdList = new ArrayList<>();
        }

        //构建返回数据
        dtoPageInfoList.forEach(dto -> {
            //状态名称
            dto.setAuditStatusName(AuditStatusEnum.getNameByCode(dto.getAuditStatus()));

            //获取配套尺码数据
            if (deliverIdGroup.containsKey(dto.getId())){
                List<MatingDeliverMeasures> deliverMeasures = deliverIdGroup.get(dto.getId());
                String measuresMatingNum = deliverMeasures.stream().map(m -> m.getMeasures() + "-" + m.getMatingNum()).collect(Collectors.joining(";"));
                dto.setMeasuresMatingNum(measuresMatingNum);
            }

            //按钮状态
            //1- app(编辑、删除、提交)|pc-(空白)
            //2-审核、审核详情
            //3-审核详情
            if (dto.getAuditStatus().equals(AuditStatusEnum.PENDING.getCode())){
                dto.setBtnsStatus(1);
            }else if (dto.getAuditStatus().equals(AuditStatusEnum.REJECTED.getCode())){
                //审核中需要判断 审核流程角色
                //根据当前节点判断审核配置数据
                AuditProcessConfigViewDto configViewDto = processConfigViewDtoMap.get(dto.getAuditProcessNode());
                if (configViewDto == null){
                    //没有配置-允许方便能继续流转(审核、审核详情)
                    dto.setBtnsStatus(2);
                }else if (!configViewDto.getAppointStatus() && roleIdList.contains(configViewDto.getAccountRoleId())) {
                    //不指定人、包含角色
                    dto.setBtnsStatus(2);
                }else if (configViewDto.getAppointStatus() && roleIdList.contains(configViewDto.getAccountRoleId())
                        && configViewDto.getAppointUserId().contains(Objects.requireNonNull(LoginHelper.getUserId()))){
                    //包含角色、指定用户、包含用户
                    dto.setBtnsStatus(2);
                }else {
                    //审核都没有仅支持查看进度
                    dto.setBtnsStatus(3);
                }
            }else if (dto.getAuditStatus().equals(AuditStatusEnum.APPROVED.getCode())){
                dto.setBtnsStatus(3);
            }
        });


        return viewDtoPageInfo;
    }

    /**
     * 新增或者编辑配套交接表
     * @param putVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean saveOrUpdate(MatingDeliverPutVo putVo) {

        //转换数据
        MatingDeliverModifyDto modifyDto = MatingDeliverMapper.INSTANCE.putVo2Dto(putVo);

        //查询车间
        if (StrUtil.isNotBlank(modifyDto.getWorkshopId())){
            modifyDto.setWorkshopName(accountDeptClient.queryById(AccountDeptQueryDto.builder().id(modifyDto.getWorkshopId()).build()).getName());
        }
        //查询组别
        if (StrUtil.isNotBlank(modifyDto.getDeptId())){
            modifyDto.setDeptName(accountDeptClient.queryById(AccountDeptQueryDto.builder().id(modifyDto.getDeptId()).build()).getName());
        }
        //查询接收人
        if (StrUtil.isNotBlank(modifyDto.getReceiveUserId())){
            modifyDto.setReceiveUserName(accountUserClient.getUserById(modifyDto.getReceiveUserId()).getName());
        }

        if (CollUtil.isEmpty(putVo.getMeasuresDeliverNumList())){
            throw new ServiceException("尺码交接数量为空");
        }

        boolean anyMatch = putVo.getMeasuresDeliverNumList().stream().allMatch(m -> m.get("matingNum") == null || m.getInteger("matingNum") == 0);
        if (anyMatch){
            throw new ServiceException("所以尺码配套数不能为空或者为0");
        }


        //查询颜色
        if (StrUtil.isBlank(modifyDto.getId())){
            //配套交接新增数据
            addMatingDeliverHandle(putVo, modifyDto);
        }else {
            //编辑不处理货号、款号
            modifyDto.setModelId(null);
            modifyDto.setModelCode(null);
            modifyDto.setArticleNo(null);
            //编辑配套交接数据
            updateMatingDeliverHandle(putVo, modifyDto);
        }

        return true;
    }


    /**
     * 审核
     *
     * @param modifyDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean audit(MatingDeliverModifyDto modifyDto) {

        //校验对应的审核节点
        //查询主数据
        MatingDeliver matingDeliver = matingDeliverBiz.queryById(modifyDto.getId());
        if (Objects.isNull(matingDeliver)) {
            throw new ServiceException("主当前数据不存在");
        }

        //保存审核并获取下一节点id
        AuditProcessConfigConfirmAddDto confirmAddDto = AuditProcessConfigConfirmAddDto.builder()
                .correlationId(matingDeliver.getId())
                .auditProcessConfigId(matingDeliver.getAuditProcessNode())
                .processType(AuditProcessConfigEnum.MATING_DELIVER.getCode())
                .model("CROP")
                .auditUserId(LoginHelper.getUserId())
                .auditUserName(LoginHelper.getNickname())
                //备注
                .memo(modifyDto.getMemo())
                //审核状态
                .auditStatus(modifyDto.getProcessAuditStatus() == null ? Boolean.TRUE : modifyDto.getProcessAuditStatus())
                .build();
        String nextStepFlgNodeId = auditProcessConfigConfirmClient.saveGetNextStep(confirmAddDto);
//        String nextStepFlgNodeId = "";

        Boolean auditFlg = true;
        if (StrUtil.isNotBlank(nextStepFlgNodeId)) {
            //更新下一个流程节点
            auditFlg = matingDeliverBiz.update(MatingDeliverModifyDto.builder().id(matingDeliver.getId()).auditProcessNode(nextStepFlgNodeId).build());
        } else if (confirmAddDto.getAuditStatus()){
            //更改配套交接为已审核，扣减对应的裁片数量
            auditFlg = matingDeliverBiz.update(MatingDeliverModifyDto.builder().id(matingDeliver.getId()).auditProcessNode("").auditStatus(AuditStatusEnum.APPROVED.getCode()).build());
            //审核成功之后
            MatingDeliverMeasuresDetailQueryDto detailQueryDto = MatingDeliverMeasuresDetailQueryDto.builder().matingDeliverId(matingDeliver.getId()).build();
            List<MatingDeliverMeasuresDetail> matingDeliverMeasuresDetails = matingDeliverMeasuresDetailBiz.queryList(detailQueryDto);

            //查询配套尺码
            //查询配套尺码明细
            List<MatingDeliverMeasures> deliverMeasures = matingDeliverMeasuresBiz.queryList(MatingDeliverMeasuresQueryDto.builder().matingDeliverId(matingDeliver.getId()).build());

            List<MatingDeliverMeasures> filterMatingDeliverMeasuresHas = deliverMeasures.stream()
                    .filter(f -> f.getMatingNum() != null && f.getMatingNum() > 0)
                    .toList();

            List<String> measuresList = deliverMeasures.stream()
                    .filter(f -> f.getMatingNum() != null && f.getMatingNum() > 0)
                    .map(MatingDeliverMeasures::getMeasures)
                    .toList();

            if (CollUtil.isNotEmpty(matingDeliverMeasuresDetails)){
                //处理扫码保存裁片车数据
                handleScanCodeSupermarket(matingDeliver, measuresList, matingDeliverMeasuresDetails, filterMatingDeliverMeasuresHas);
            }else {
                //处理扣减虚拟裁片数据
                handleVirtualSupermarket(matingDeliver, measuresList, filterMatingDeliverMeasuresHas);
            }
            //更新配套进度表
            handleUpdateMatingKittingProgress(matingDeliver, measuresList, filterMatingDeliverMeasuresHas);
        }
        return auditFlg;
    }

    private void handleUpdateMatingKittingProgress(MatingDeliver matingDeliver, List<String> measuresList, List<MatingDeliverMeasures> filterMatingDeliverMeasuresHas) {
        //更新对应的配套进度表，扣减配套数，新增配套交接数
        List<MatingKittingProgress> matingKittingProgresses = matingKittingProgressBiz.queryList(MatingKittingProgressQueryDto.builder()
                .modelId(matingDeliver.getModelId())
                .articleNo(matingDeliver.getArticleNo())
                .countryId(matingDeliver.getCountryId())
                .measuresList(measuresList)
                .build());
        if (CollUtil.isEmpty(matingKittingProgresses)){
            throw new ServiceException("配套进度数据为空,请检查");
        }

        Map<String, MatingKittingProgress> progressMap = matingKittingProgresses.stream().collect(Collectors.toMap(m -> m.getArticleNo() + "_" + m.getMeasures(), Function.identity(), (m1, m2) -> m2));

        //更新配套进度数据
        List<MatingKittingProgress> progresses = new ArrayList<>();
        filterMatingDeliverMeasuresHas.forEach(f -> {
            MatingKittingProgress matingKittingProgress = progressMap.get(f.getArticleNo() + "_" + f.getMeasures());
            if (matingKittingProgress != null){
                //齐套数扣减
                if (matingKittingProgress.getKittingDeliverNum() == null){
                    matingKittingProgress.setKittingDeliverNum(f.getMatingNum());
                }else {
                    matingKittingProgress.setKittingDeliverNum(matingKittingProgress.getKittingDeliverNum() + f.getMatingNum());
                }
                matingKittingProgress.setKittingNum(matingKittingProgress.getKittingNum() - f.getMatingNum());
                progresses.add(matingKittingProgress);
            }
        });
        if (CollUtil.isNotEmpty(progresses)){
            matingKittingProgressBiz.updateBatchById(progresses);
        }
    }

    private void handleScanCodeSupermarket(MatingDeliver matingDeliver, List<String> measuresList, List<MatingDeliverMeasuresDetail> matingDeliverMeasuresDetails, List<MatingDeliverMeasures> filterMatingDeliverMeasuresHas) {
        //如果有配套尺码明细，则选中对应的裁片车，对应顺序的裁片，进行库存扣减(查询裁片车对应的裁片超市数据)
        CropSupermarketQueryDto supermarketQueryDto = CropSupermarketQueryDto.builder()
                .modelId(matingDeliver.getModelId())
                .articleNo(matingDeliver.getArticleNo())
                .countryId(matingDeliver.getCountryId())
                .measuresList(measuresList)
                .carIdList(matingDeliverMeasuresDetails.stream().map(MatingDeliverMeasuresDetail::getCarId).distinct().toList())
                .build();
        supermarketQueryDto.setSortColumn("+createTime");
        List<Supermarket> supermarkets = supermarketBiz.queryList(supermarketQueryDto);

        //将裁片车的裁片进行分组
        Map<String, List<Supermarket>> supermarketGroup = supermarkets
                .stream()
                .collect(Collectors.groupingBy(g -> g.getCarId() + "," + g.getNextId() + "," + g.getMeasures() + "," + g.getMeasuresSort() + "," + g.getModelPartId()));

        //更新裁片库存数据
        List<CropSupermarketModifyDto> modifyDtos = new ArrayList<>();

        Map<String, List<MatingDeliverMeasuresDetail>> measuresDetailGroup = matingDeliverMeasuresDetails.stream().collect(Collectors.groupingBy(MatingDeliverMeasuresDetail::getMatingDeliverMeasuresId));
        //遍历对应的配套交接尺码
        for (MatingDeliverMeasures deliverMeasuresHa : filterMatingDeliverMeasuresHas) {
            List<MatingDeliverMeasuresDetail> measuresDetails = measuresDetailGroup.get(deliverMeasuresHa.getId());

            for (MatingDeliverMeasuresDetail measuresDetail : measuresDetails) {
                String key = measuresDetail.getCarId() + "," + measuresDetail.getNextId() + "," + measuresDetail.getMeasures() + "," + measuresDetail.getMeasuresSort() + "," + measuresDetail.getModelPartId();
                List<Supermarket> supermarketList = supermarketGroup.get(key);

                supermarketList = supermarketList.stream().filter(f -> f.getNumber() > 0).toList();
                if (CollUtil.isEmpty(supermarketList)){
                    throw new ServiceException("当前裁片车上没有裁片数据扣减");
                }

                handleDeductSupermarket(deliverMeasuresHa, supermarketList, modifyDtos);
            }
        }
        //更新扣减库存
        supermarketService.batchUpdate(modifyDtos);
    }

    private void handleVirtualSupermarket(MatingDeliver matingDeliver, List<String> measuresList, List<MatingDeliverMeasures> filterMatingDeliverMeasuresHas) {
        //如果不存在配套尺码，则查询已有的数据，然后裁片超市进行扣减库存
        CropSupermarketQueryDto supermarketQueryDto = CropSupermarketQueryDto.builder()
                .modelId(matingDeliver.getModelId())
                .articleNo(matingDeliver.getArticleNo())
                .countryId(matingDeliver.getCountryId())
                .measuresList(measuresList)
                .build();
        supermarketQueryDto.setSortColumn("+createTime");
        List<Supermarket> supermarkets = supermarketBiz.queryList(supermarketQueryDto);
        if (CollUtil.isNotEmpty(supermarkets)){
            List<CropSupermarketModifyDto> modifyDtos = new ArrayList<>();

            List<Supermarket> supermarketList = supermarkets.stream().filter(f -> f.getNumber() > 0).toList();
            if (CollUtil.isEmpty(supermarketList)){
                throw new ServiceException("当前裁片车上没有裁片数据扣减");
            }
            Map<String, List<Supermarket>> supermarketMeasuresGroup = supermarketList.stream().collect(Collectors.groupingBy(Supermarket::getMeasures));

            //遍历需要扣减的配套交接数据
            filterMatingDeliverMeasuresHas.forEach(f -> {
                List<Supermarket> measuresSupermarkets = supermarketMeasuresGroup.get(f.getMeasures());
                if (CollUtil.isEmpty(measuresSupermarkets)){
                    return;
                }
                //按照裁片扣减库存
                Map<String, List<Supermarket>> partIdGroup = measuresSupermarkets.stream().collect(Collectors.groupingBy(Supermarket::getModelPartId));

                partIdGroup.forEach((k, partSupermarketList) -> {
                    handleDeductSupermarket(f, partSupermarketList, modifyDtos);
                });
            });
            //更新扣减库存
            supermarketService.batchUpdate(modifyDtos);
        }
    }

    private static void handleDeductSupermarket(MatingDeliverMeasures deliverMeasuresHa, List<Supermarket> supermarketList, List<CropSupermarketModifyDto> modifyDtos) {
        //扣减数量
//                        int matingNum = ;
        AtomicInteger atomicInteger = new AtomicInteger(deliverMeasuresHa.getMatingNum());
        //一次遍历扣减库存
        for (Supermarket partSupermarket : supermarketList) {
            if (partSupermarket.getNumber() >= atomicInteger.get()){
                modifyDtos.add(CropSupermarketModifyDto
                        .builder()
                        .id(partSupermarket.getId())
                        .instructFormPrintId(partSupermarket.getInstructFormPrintId())
                        .number(atomicInteger.get())
                        .outCreateName(deliverMeasuresHa.getCreateName())
                        .outCreateTime(deliverMeasuresHa.getCreateTime())
                        .build());
                break;
            }
            modifyDtos.add(CropSupermarketModifyDto
                    .builder()
                    .id(partSupermarket.getId())
                    .number(partSupermarket.getNumber())
                    .instructFormPrintId(partSupermarket.getInstructFormPrintId())
                    .outCreateName(deliverMeasuresHa.getCreateName())
                    .outCreateTime(deliverMeasuresHa.getCreateTime())
                    .build());
            atomicInteger.set(atomicInteger.get() - partSupermarket.getNumber());
        }
    }


    /**
     * 提交
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean submit(MatingDeliverModifyDto modifyDto) {
        //审核查询审核配置
        AuditProcessConfigQueryDto configQueryDto = AuditProcessConfigQueryDto.builder().build();
        configQueryDto.setProcessType(AuditProcessConfigEnum.MATING_DELIVER.getCode());
        List<AuditProcessConfigViewDto> processConfigViewDtos = auditProcessConfigClient.queryAuditProcessConfigList(configQueryDto);
        if (CollUtil.isEmpty(processConfigViewDtos)){
            //未配置配套交接配置(直接点击审核成功)
            matingDeliverBiz.update(MatingDeliverModifyDto.builder().id(modifyDto.getId()).auditStatus(AuditStatusEnum.APPROVED.getCode()).build());
            //审核成功之后(todo 将对应的配套数进行扣减处理到数据库中)
            //todo 裁片库存扣减:需求待定 配套交接单审核通过后，将对应款号、颜色、尺码，记录出库人和出库时间

            return true;
        }

        //校验是否审核设置
        AuditProcessConfigViewDto configViewDto = processConfigViewDtos.get(0);
        if (!configViewDto.getAuditFlag()){
            //未配置配套交接配置(直接点击审核成功)
            matingDeliverBiz.update(MatingDeliverModifyDto.builder().id(modifyDto.getId()).auditStatus(AuditStatusEnum.APPROVED.getCode()).build());
            //审核成功之后(todo 将对应的配套数进行扣减处理到数据库中)
            //todo 裁片库存扣减:需求待定 配套交接单审核通过后，将对应款号、颜色、尺码，记录出库人和出库时间

            return true;
        }

        //更改状态为待审核状态
        return  matingDeliverBiz.update(MatingDeliverModifyDto.builder()
                .id(modifyDto.getId())
                .auditStatus(AuditStatusEnum.REJECTED.getCode())
                .auditProcessNode(configViewDto.getId())
                .build());
    }



    /**
     * 查询配套审核进度数据
     * @param queryMatingDeliverDto
     * @return
     */
    @Override
    public List<JSONObject> queryAuditProcessList(MatingDeliverQueryDto queryMatingDeliverDto) {
        //校验主数据
        if (StrUtil.isBlank(queryMatingDeliverDto.getId())){
            throw new ServiceException("主键必填:id");
        }

        //查询配套主数据
        MatingDeliver matingDeliver = matingDeliverBiz.queryById(queryMatingDeliverDto.getId());

        //查询审核配置(审核流程进度)
        String queryAuditProcessStr = auditProcessConfigConfirmClient.queryAuditProcessList(AuditProcessConfigConfirmQueryDto.builder()
                .correlationId(matingDeliver.getId())
                .processType(AuditProcessConfigEnum.MATING_DELIVER.getCode())
                //任务创建人+创建时间借用一下字段
                .createName(matingDeliver.getCreateName())
                .startCreateTime(matingDeliver.getCreateTime())
                .build());
        if (StrUtil.isBlank(queryAuditProcessStr)){
            return new ArrayList<>();
        }
        return  JSONObject.parseArray(queryAuditProcessStr, JSONObject.class);
    }

    /**
     * 查询配套详情数据
     * @param id
     * @return
     */
    @Override
    public MatingDeliverGetVo queryDetailById(String id) {

        //查询配套主数据
        MatingDeliver matingDeliver = matingDeliverBiz.queryById(id);
        MatingDeliverGetVo deliverGetVo = MatingDeliverMapper.INSTANCE.entity2Vo(matingDeliver);
        //查询配套交接尺码数据
        List<MatingDeliverMeasures> matingDeliverMeasuresList = matingDeliverMeasuresBiz.queryList(MatingDeliverMeasuresQueryDto.builder().matingDeliverId(id).build());
        //转换映射
        Map<String, Integer> deliverMeasuresMap = matingDeliverMeasuresList.stream().collect(Collectors.toMap(MatingDeliverMeasures::getMeasures, MatingDeliverMeasures::getMatingNum, (k1, k2) -> k2));

        //查询款式尺码数据
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(matingDeliver.getModelId()).build());

        //查询配套数
        MatingKittingProgressQueryDto progressQueryDto = MatingKittingProgressQueryDto
                .builder()
                .modelId(matingDeliver.getModelId())
                .articleNo(matingDeliver.getArticleNo())
                .countryId(matingDeliver.getCountryId())
                .measuresList(sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeName).toList())
                .build();
        Map<String, Integer> measuresKittingNumMap = getMeasuresKittingNumMap(progressQueryDto);

        //遍历尺码 todo 尺码需要排序（待定）
        List<JSONObject> returnList = new ArrayList<>();
        sizeViewDtos.forEach(size -> {
            JSONObject jsonObject = new JSONObject();
            returnList.add(jsonObject);
            jsonObject.put("measures",size.getDataSizeName());
            //在库配套数
            jsonObject.put("stockKittingNum",measuresKittingNumMap.getOrDefault(size.getDataSizeName(),0));
            //输入数量
            jsonObject.put("matingNum",deliverMeasuresMap.get(size.getDataSizeName()));
        });
        deliverGetVo.setMeasuresDeliverNumList(returnList);

        return deliverGetVo;
    }

    private Map<String, Integer> getMeasuresKittingNumMap(MatingKittingProgressQueryDto progressQueryDto) {
        Map<String, Integer> measuresKittingNumMap = new HashMap<>();
        List<MatingKittingProgress> matingKittingProgresses = matingKittingProgressBiz.queryList(progressQueryDto);
        if (CollUtil.isNotEmpty(matingKittingProgresses)){
            //过滤配套数大于0的数据
            List<MatingKittingProgress> filterMatingKittingProgresses = matingKittingProgresses.stream().filter(progress -> progress.getKittingNum() != null && progress.getKittingNum() > 0).toList();
            if (CollUtil.isNotEmpty(filterMatingKittingProgresses)){
                Map<String, Integer> map = filterMatingKittingProgresses.stream().collect(Collectors.groupingBy(MatingKittingProgress::getMeasures, Collectors.summingInt(MatingKittingProgress::getKittingNum)));
                measuresKittingNumMap.putAll(map);
            }
        }
        return measuresKittingNumMap;
    }

    /**
     * 查询尺码齐套列表
     * @param queryMatingDeliverVo
     * @return
     */
    @Override
    public List<JSONObject> querySizeKitting(MatingDeliverQueryVo queryMatingDeliverVo) {

        //校验款式
        if (queryMatingDeliverVo.getModelId() == null || StrUtil.isBlank(queryMatingDeliverVo.getArticleNo())){
            throw new ServiceException("请选择款式:modelId或者颜色:articleNo");
        }
        //查询款式尺码
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(queryMatingDeliverVo.getModelId()).build());
        if (CollUtil.isEmpty(sizeViewDtos)){
            throw new ServiceException("款没有维护尺码数据");
        }
        //国家
        if (StrUtil.isBlank(queryMatingDeliverVo.getCountryId())){
            throw new ServiceException("国家必选");
        }

        //查询配套数
        MatingKittingProgressQueryDto progressQueryDto = MatingKittingProgressQueryDto
                .builder()
                .modelId(queryMatingDeliverVo.getModelId())
                .articleNo(queryMatingDeliverVo.getArticleNo())
                .countryId(queryMatingDeliverVo.getCountryId())
                .measuresList(sizeViewDtos.stream().map(ModelSizeViewDto::getDataSizeName).toList())
                .build();

        Map<String, Integer> measuresKittingNumMap = getMeasuresKittingNumMap(progressQueryDto);


        //遍历尺码
        List<JSONObject> returnList = new ArrayList<>();
        sizeViewDtos.forEach(size -> {
            JSONObject jsonObject = new JSONObject();
            returnList.add(jsonObject);
            jsonObject.put("measures",size.getDataSizeName());
            //在库配套数
            jsonObject.put("stockKittingNum",measuresKittingNumMap.getOrDefault(size.getDataSizeName(),0));
            //输入数量
            jsonObject.put("matingNum",0);
        });

        return returnList;
    }



    /**
     * 查询超市配套齐套列表
     * @param supermarketSummaryList
     * @return
     */
    @Override
    public List<JSONObject> querySizeKittingBySupermarket(List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryList) {

        SupermarketMatingDeliverGetVo.SupermarketSummaryInfo supermarketSummaryInfo = supermarketSummaryList.get(0);

        //查询款式尺码
        List<ModelSizeViewDto> sizeViewDtos = productModelSizeClient.queryList(ModelSizeQueryDto.builder().modelId(supermarketSummaryInfo.getModelId()).build());
        if (CollUtil.isEmpty(sizeViewDtos)){
            throw new ServiceException("款没有维护尺码数据");
        }

        List<ModelBomViewDto> bomViewDtoList = productModelBomClient.queryList(ModelBomQueryDto.builder().modelId(supermarketSummaryInfo.getModelId()).articleNo(supermarketSummaryInfo.getArticleNo()).build());
        List<String> filterPartList = bomViewDtoList.stream().map(ModelBomViewDto::getPartCode).filter(StrUtil::isNotBlank).distinct().toList();

        //汇总尺码
        Map<String, List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo>> matingKittingKeyGroup = supermarketSummaryList.stream().collect(Collectors.groupingBy(SupermarketMatingDeliverGetVo.SupermarketSummaryInfo::getMeasures));

        //选中尺码配套数
        HashMap<String, Integer> measuresAndMatingNumMap = new HashMap<>();
        //校验尺码选中的布种数量汇总是否对等匹配
        matingKittingKeyGroup.forEach((measures, summaryInfoList) -> {
            //汇总布种数量排序
            Map<String, Integer> partCodeSumGroup = summaryInfoList.stream().collect(Collectors.groupingBy(SupermarketMatingDeliverGetVo.SupermarketSummaryInfo::getPartCode, Collectors.summingInt(SupermarketMatingDeliverGetVo.SupermarketSummaryInfo::getSupermarketNumber)));
            List<Integer> sortSumList = partCodeSumGroup.values().stream().sorted().toList();
            if (!Objects.equals(sortSumList.get(0), sortSumList.get(sortSumList.size() - 1))){
                throw new ServiceException("请选择布种数量一致的尺码数量");
            }
            //校验布种是否全部匹配(是否存在未选中布种)
            List<String> notSelectPartCode = filterPartList.stream().filter(partCode -> !partCodeSumGroup.containsKey(partCode)).toList();
            if (CollUtil.isNotEmpty(notSelectPartCode)){
                throw new ServiceException("尺码:"+measures + ",未选中布种" + notSelectPartCode);
            }
            //取任意数量
            measuresAndMatingNumMap.put(measures, partCodeSumGroup.get(filterPartList.get(0)));
        });




        Set<String> measuresSet = matingKittingKeyGroup.keySet();
        //查询配套数
        MatingKittingProgressQueryDto progressQueryDto = MatingKittingProgressQueryDto
                .builder()
                .modelId(supermarketSummaryInfo.getModelId())
                .articleNo(supermarketSummaryInfo.getArticleNo())
                .countryId(supermarketSummaryInfo.getCountryId())
                .measuresList(measuresSet.stream().toList())
                .build();
        List<MatingKittingProgress> matingKittingProgresses = matingKittingProgressBiz.queryList(progressQueryDto);
        if (CollUtil.isEmpty(matingKittingProgresses)){
            throw new ServiceException("选中数据未在配套进度中齐套");
        }
        //过滤配套数大于0的数据
        List<MatingKittingProgress> filterMatingKittingProgresses = matingKittingProgresses.stream().filter(progress -> progress.getKittingNum() != null && progress.getKittingNum() > 0).toList();
        if (CollUtil.isEmpty(filterMatingKittingProgresses)){
            throw new ServiceException("选中数据未在配套进度中齐套");
        }

        Map<String, Integer> measuresKittingNumMap = filterMatingKittingProgresses.stream().collect(Collectors.groupingBy(MatingKittingProgress::getMeasures, Collectors.summingInt(MatingKittingProgress::getKittingNum)));

        measuresKittingNumMap.forEach((measures,kittingNum) ->{
            Integer orDefault = measuresAndMatingNumMap.getOrDefault(measures, 0);
            if (orDefault  > kittingNum){
                throw new ServiceException("尺码选中数量:"+orDefault+",大于配套进度齐套数量:"+kittingNum);
            }
        });

        //遍历尺码
        List<JSONObject> returnList = new ArrayList<>();
        sizeViewDtos.forEach(size -> {
            JSONObject jsonObject = new JSONObject();
            returnList.add(jsonObject);
            jsonObject.put("measures",size.getDataSizeName());
            //在库配套数
            jsonObject.put("stockKittingNum",measuresAndMatingNumMap.getOrDefault(size.getDataSizeName(),0));
            //输入数量
            jsonObject.put("matingNum",measuresAndMatingNumMap.getOrDefault(size.getDataSizeName(),0));
            List<MatingDeliverMeasuresDetailGetVo> deliverMeasuresDetailGetVos = getMatingDeliverMeasuresDetailGetVos(size, matingKittingKeyGroup, measuresAndMatingNumMap);
            jsonObject.put("supermarketSummaryInfoList",deliverMeasuresDetailGetVos);
        });

        return returnList;
    }

    /**
     * 获取配套数
     * @param measuresQueryDto
     * @return
     */
    @Override
    public List<SupermarketMeasuresMatingDeliverGetVo> queryMatingDetailListByMeasures(MatingDeliverMeasuresQueryDto measuresQueryDto) {

        //配套交接主键、尺码必填
        if (StrUtil.isBlank(measuresQueryDto.getMatingDeliverId())
                || StrUtil.isBlank(measuresQueryDto.getMeasures())){
            throw new ServiceException("配套交接主键、尺码必填");
        }

        MatingDeliverMeasuresQueryDto deliverMeasuresQueryDto = MatingDeliverMeasuresQueryDto.builder()
                .matingDeliverId(measuresQueryDto.getMatingDeliverId())
                .measures(measuresQueryDto.getMeasures())
                .build();
        MatingDeliverMeasures matingDeliverMeasures = matingDeliverMeasuresBiz.queryByModel(deliverMeasuresQueryDto);
        if (Objects.isNull(matingDeliverMeasures)){
            throw new ServiceException("查询不到该配套交接尺码数据");
        }

        //查询数据
        List<MatingDeliverMeasuresDetail> matingDeliverMeasuresDetails = matingDeliverMeasuresDetailBiz.queryList(MatingDeliverMeasuresDetailQueryDto.builder().matingDeliverMeasuresId(matingDeliverMeasures.getId()).build());
        if (CollUtil.isEmpty(matingDeliverMeasuresDetails)){
            return null;
        }
        //裁片超市分组(按照 顺序号 、尺码、尺码排序)
        Map<String, List<MatingDeliverMeasuresDetail>> supermarketAndNextIdGroup = matingDeliverMeasuresDetails.stream()
                .collect(Collectors.groupingBy(g -> g.getNextId() + "," + g.getMeasures() + "," + g.getMeasuresSort()));


        ArrayList<SupermarketMeasuresMatingDeliverGetVo> deliverGetVos = new ArrayList<>();
        supermarketAndNextIdGroup.forEach((measuresKey,v) ->{
            SupermarketMeasuresMatingDeliverGetVo deliverGetVo = new SupermarketMeasuresMatingDeliverGetVo();

            deliverGetVo.setMeasures(v.get(0).getMeasures());
            deliverGetVo.setMeasuresSort(v.get(0).getMeasuresSort());
            deliverGetVo.setNumber(matingDeliverMeasures.getMatingNum());
            deliverGetVo.setNextId(v.get(0).getNextId());

            //处理分组明细的裁片以及裁片位置信息
            ArrayList<SupermarketMeasuresMatingDeliverGetVo.SupermarketPartSummaryInfo> summaryInfos = new ArrayList<>();
            Map<String, List<MatingDeliverMeasuresDetail>> listMap = v.stream().collect(Collectors.groupingBy(g -> g.getModelPartId() + "," + g.getModelPartName() + "," + g.getCarCode()));
            listMap.forEach((key,list) ->{
                SupermarketMeasuresMatingDeliverGetVo.SupermarketPartSummaryInfo summaryInfo = new SupermarketMeasuresMatingDeliverGetVo.SupermarketPartSummaryInfo();
                summaryInfos.add(summaryInfo);

                summaryInfo.setModelPartId(list.get(0).getModelPartId());
                summaryInfo.setModelPartName(list.get(0).getModelPartName());
                summaryInfo.setCarCode(list.get(0).getCarCode());
            });
            deliverGetVo.setSupermarketPartSummaryList(summaryInfos);
            deliverGetVos.add(deliverGetVo);
        });

        return deliverGetVos;

    }

    private static List<MatingDeliverMeasuresDetailGetVo> getMatingDeliverMeasuresDetailGetVos(ModelSizeViewDto size, Map<String, List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo>> matingKittingKeyGroup, HashMap<String, Integer> measuresAndMatingNumMap) {
        //选中数量
        List<SupermarketMatingDeliverGetVo.SupermarketSummaryInfo> supermarketSummaryInfos = matingKittingKeyGroup.get(size.getDataSizeName());
        if (CollUtil.isEmpty(supermarketSummaryInfos)){
            return null;
        }

        List<MatingDeliverMeasuresDetailGetVo> measuresDetailGetVos = new ArrayList<>();
        supermarketSummaryInfos.forEach(summaryInfo -> {
            summaryInfo.getModelPartList().forEach(partInfo -> {
                measuresDetailGetVos.add(MatingDeliverMeasuresDetailGetVo
                        .builder()
                        .nextId(summaryInfo.getNextId())
                        .measures(summaryInfo.getMeasures())
                        .measuresSort(summaryInfo.getMeasuresSort())
                        .modelPartId(partInfo.getModelPartId())
                        .modelPartName(partInfo.getModelPartName())
                        .carId(summaryInfo.getCarId())
                        .carCode(summaryInfo.getCarCode())
                        .modelPartCode(summaryInfo.getPartCode())
                        .build());
            });
        });
        Map<String, List<MatingDeliverMeasuresDetailGetVo>> listMap = measuresDetailGetVos.stream().collect(Collectors.groupingBy(g -> g.getNextId() + "," + g.getMeasures() + "," + g.getMeasuresSort()));

        //页面显示组装
        return listMap.entrySet().stream().map(m -> {
            MatingDeliverMeasuresDetailGetVo measuresDetailGetVo = new MatingDeliverMeasuresDetailGetVo();
            List<MatingDeliverMeasuresDetailGetVo> detailGetVos = m.getValue();
            measuresDetailGetVo.setNextId(detailGetVos.get(0).getNextId());
            measuresDetailGetVo.setMeasures(detailGetVos.get(0).getMeasures());
            measuresDetailGetVo.setMeasuresSort(detailGetVos.get(0).getMeasuresSort());
            measuresDetailGetVo.setSupermarketNumber(measuresAndMatingNumMap.getOrDefault(size.getDataSizeName(), 0));
            measuresDetailGetVo.setModelPartList(detailGetVos);
            return measuresDetailGetVo;
        }).toList();
    }


    private void addMatingDeliverHandle(MatingDeliverPutVo putVo, MatingDeliverModifyDto modifyDto) {
        //新增
        //查询款式
        ModelViewDto modelViewDto = productModelClient.queryById(modifyDto.getModelId());
        modifyDto.setModelCode(modelViewDto.getModelCode());
        modifyDto.setBrandId(modelViewDto.getBrandId());
        modifyDto.setBrandName(modelViewDto.getBrandName());
        modifyDto.setStyleClassifyId(modelViewDto.getStyleClassifyId());
        modifyDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
        modifyDto.setQuarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode());
        modifyDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
        modifyDto.setStageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode());
        modifyDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
        //货号
        ModelColourGroupViewDto colourGroupViewDto = productModelColourGroupClient.queryModel(ModelColourGroupQueryDto.builder().modelId(modifyDto.getModelId()).colourArticleNo(modifyDto.getArticleNo()).build());
        modifyDto.setColourDetails(colourGroupViewDto.getColourDetails());
        modifyDto.setArticleNo(colourGroupViewDto.getColourArticleNo());

        if (StrUtil.isBlank(modifyDto.getCountryId())){
            throw new ServiceException("新增配套交接，国家必填");
        }
        DataCountryViewDto dataCountryViewDto = dataCountryClient.queryById(modifyDto.getCountryId());
        modifyDto.setCountryId(dataCountryViewDto.getId());
        modifyDto.setCountryCode(dataCountryViewDto.getCode());
        modifyDto.setCountryName(dataCountryViewDto.getName());
//        modifyDto.setMemo(dataCountryViewDto.getName());

        //新增数据
        MatingDeliverAddDto deliverAddDto = BeanUtil.copyProperties(modifyDto, MatingDeliverAddDto.class);
        deliverAddDto.setId(IdUtil.getSnowflakeNextIdStr());
        deliverAddDto.setAuditStatus(AuditStatusEnum.PENDING.getCode());


        //查询流程(逻辑删除的也算上
        LocalDateTime min = LocalDateTime.of(LocalDate.from(LocalDateTime.now()),LocalDateTime.MIN.toLocalTime());
        int totalCount = matingDeliverBiz.totalCount(MatingDeliverQueryDto.builder().startCreateTime(min).build()) + 1;

        //配套交接编码
        String datePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        deliverAddDto.setMatingDeliverCode("PTJJ"+datePart + String.format("%04d", totalCount));
        matingDeliverBiz.add(deliverAddDto);

        //解析尺码
        List<MatingDeliverMeasuresAddDto> measuresAddDtos = new ArrayList<>();
        List<MatingDeliverMeasuresDetailAddDto> measuresDetailAddDtos = new ArrayList<>();
        List<JSONObject> measuresDeliverNumList = putVo.getMeasuresDeliverNumList();
        measuresDeliverNumList.forEach(jsonObject -> {

            //校验配套交接数据的
           if (checkMatingNum(jsonObject)){
               return;
           }

            MatingDeliverMeasuresAddDto measuresAddDto = MatingDeliverMeasuresAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .modelId(deliverAddDto.getModelId())
                    .modelCode(deliverAddDto.getModelCode())
                    .articleNo(deliverAddDto.getArticleNo())
                    .matingDeliverId(deliverAddDto.getId())
                    .matingDeliverCode(deliverAddDto.getMatingDeliverCode())
                    .measures(jsonObject.getString("measures"))
                    .matingNum(jsonObject.getInteger("matingNum"))
                    .build();
            measuresAddDtos.add(measuresAddDto);

            //插入选中的裁片车数据
            if (jsonObject.containsKey("supermarketSummaryInfoList") && jsonObject.get("supermarketSummaryInfoList")  != null){
                List<MatingDeliverMeasuresDetailGetVo> supermarketSummaryInfoList = jsonObject.getJSONArray("supermarketSummaryInfoList").toJavaList(MatingDeliverMeasuresDetailGetVo.class);
                List<MatingDeliverMeasuresDetailGetVo> deliverMeasuresDetailGetVos = supermarketSummaryInfoList.stream().flatMap(f -> f.getModelPartList().stream()).toList();
                List<MatingDeliverMeasuresDetailAddDto> deliverMeasuresDetailAddDtos = BeanUtil.copyToList(deliverMeasuresDetailGetVos, MatingDeliverMeasuresDetailAddDto.class);

                deliverMeasuresDetailAddDtos.forEach(f -> {
                    f.setMatingDeliverId(deliverAddDto.getId());
                    f.setMatingDeliverCode(deliverAddDto.getMatingDeliverCode());
                    f.setMatingDeliverMeasuresId(measuresAddDto.getId());
                });
                measuresDetailAddDtos.addAll(deliverMeasuresDetailAddDtos);
            }
        });
        if (CollUtil.isEmpty(measuresAddDtos)){
            throw new ServiceException("尺码没有填入配套交接数");
        }

        //插入尺码配套明细数据
        if (CollUtil.isNotEmpty(measuresDetailAddDtos)){
            matingDeliverMeasuresDetailBiz.batchAdd(measuresDetailAddDtos);
        }

        matingDeliverMeasuresBiz.batchAdd(measuresAddDtos);
    }

    private void updateMatingDeliverHandle(MatingDeliverPutVo putVo, MatingDeliverModifyDto modifyDto) {

        //校验当前状态(仅待审核可编辑)
        MatingDeliver matingDeliver = matingDeliverBiz.queryById(modifyDto.getId());
        if (!matingDeliver.getAuditStatus().equals(AuditStatusEnum.PENDING.getCode())){
            throw new ServiceException("当前状态非待审核不可编辑");
        }
        //编辑
        //更新主数据
        matingDeliverBiz.update(modifyDto);

        //查询历史保存的尺码数据
        List<MatingDeliverMeasures> matingDeliverMeasures = matingDeliverMeasuresBiz.queryList(MatingDeliverMeasuresQueryDto.builder().matingDeliverId(modifyDto.getId()).build());
        Map<String, MatingDeliverMeasures> deliverMeasuresMap = matingDeliverMeasures.stream().collect(Collectors.toMap(MatingDeliverMeasures::getMeasures, Function.identity(), (k1, k2) -> k1));

        //更新配套尺码数据
        //解析尺码
        List<MatingDeliverMeasuresAddDto> measuresAddDtos = new ArrayList<>();
        List<MatingDeliverMeasures> measuresUpdateList = new ArrayList<>();
        List<String> measuresDeleteList = new ArrayList<>(matingDeliverMeasures.stream().map(MatingDeliverMeasures::getId).toList());
        //获取需要更新的数据
        List<JSONObject> measuresDeliverNumList = putVo.getMeasuresDeliverNumList();
        measuresDeliverNumList.forEach(jsonObject -> {
            if (checkMatingNum(jsonObject)) {
                return;
            }

            int matingNum = (int) jsonObject.getOrDefault("matingNum",0);
            String measures = jsonObject.getString("measures");

            if (matingNum > 0 && !deliverMeasuresMap.containsKey(measures)){
                //新增
                MatingDeliverMeasuresAddDto measuresAddDto = MatingDeliverMeasuresAddDto.builder()
                        .modelId(modifyDto.getModelId())
                        .modelCode(modifyDto.getModelCode())
                        .articleNo(modifyDto.getArticleNo())
                        .matingDeliverId(modifyDto.getId())
                        .matingDeliverCode(modifyDto.getMatingDeliverCode())
                        .measures(measures)
                        .matingNum(matingNum)
                        .build();
                measuresAddDtos.add(measuresAddDto);
            }else if (matingNum > 0 && deliverMeasuresMap.containsKey(measures)){
                MatingDeliverMeasures updateMatingDeliverMeasures = deliverMeasuresMap.get(measures);
                //编辑
                measuresDeleteList.remove(updateMatingDeliverMeasures.getId());
                measuresUpdateList.add(MatingDeliverMeasures.builder().id(updateMatingDeliverMeasures.getId()).matingNum(matingNum).build());
            }


        });

        //处理新增和更新数据
        handBatchMeasuresAndDetailUpdateAndAdd(modifyDto, measuresAddDtos, measuresUpdateList, measuresDeleteList);
    }

    private static boolean checkMatingNum(JSONObject jsonObject) {
        //数量为空不处理
        if (jsonObject.get("matingNum") == null){
            return true;
        }

        if (jsonObject.get("stockKittingNum") == null){
            return true;
        }
        //校验在库数量是否匹配
        if (jsonObject.getInteger("matingNum") > jsonObject.getInteger("stockKittingNum")){
            throw new ServiceException("在库数量小于新增配套交接数量");
        }
        return false;
    }

    private void handBatchMeasuresAndDetailUpdateAndAdd(MatingDeliverModifyDto modifyDto, List<MatingDeliverMeasuresAddDto> measuresAddDtos, List<MatingDeliverMeasures> measuresUpdateList, List<String> measuresDeleteList) {
        //新增、编辑、删除
        if (!measuresAddDtos.isEmpty()){
            matingDeliverMeasuresBiz.batchAdd(measuresAddDtos);
        }
        if (!measuresUpdateList.isEmpty()){
            matingDeliverMeasuresBiz.updateBatchById(measuresUpdateList);
        }
        if (!measuresDeleteList.isEmpty()){
            matingDeliverMeasuresBiz.removeBatchByIds(measuresDeleteList);
        }
        //查询校验是否为空
        List<MatingDeliverMeasures> deliverMeasuresList = matingDeliverMeasuresBiz.queryList(MatingDeliverMeasuresQueryDto.builder().matingDeliverId(modifyDto.getId()).build());
        if (deliverMeasuresList.isEmpty()){
            throw new ServiceException("尺码不能全部为空");
        }
    }
}
