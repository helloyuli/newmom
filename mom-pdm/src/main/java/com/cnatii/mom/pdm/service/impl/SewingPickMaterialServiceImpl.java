package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.add.SewingPickMaterialAddDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.*;
import com.cnatii.mom.pdm.entity.*;
import com.cnatii.mom.pdm.service.ModelBarcodeService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskAllocationService;
import com.cnatii.mom.pdm.service.SewingPickMaterialService;
import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.output.ModelBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationGetVo;
import com.cnatii.mom.pdm.vo.output.SewingPickTaskGetVo;
import com.cnatii.mom.pdm.vo.query.ModelBarcodeQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import com.cnatii.mom.pdm.vo.query.SewingPickMaterialQueryVo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 领料缝制表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class SewingPickMaterialServiceImpl implements SewingPickMaterialService {

    private final SewingPickMaterialBiz biz;
    private final ModelBarcodeBiz modelBarcodeBiz;
    private final ModelBarcodeService modelBarcodeService;
    private final ModelSamplingTaskBiz modelSamplingTaskBiz;
    private final ModelSamplingTaskAllocationService allocationService;
    private final SewingPickMaterialBiz sewingPickMaterialBiz;
    private final SeamingReportBiz seamingReportBiz;
    private final ProductModelColourGroupClient productModelColourGroupClient;

    @Resource
    private AccountUserClient accountUserClient;

    private final ModelSamplingTaskAllocationService modelSamplingTaskAllocationService;

    @Resource
    private SchedulingPlanItemBiz schedulingPlanItemBiz;

    @Resource
    private WorkTeamBiz workTeamBiz;


    /**
     * 领料缝制领取额-领料缝制表
     *
     * @param postSewingPickMaterialVoList
     * @return
     */
    @Override
    public Boolean receive(List<SewingPickMaterialPostVo> postSewingPickMaterialVoList) {

        if (CollUtil.isEmpty(postSewingPickMaterialVoList)) {
            return false;
        }

        //查询任务
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(postSewingPickMaterialVoList.get(0).getSampleingTaskId());

        // 校验参数
        verifyParameters(postSewingPickMaterialVoList, modelSamplingTask);

        //添加或更新参数
        addOrUpdateParameters(postSewingPickMaterialVoList, modelSamplingTask);

        return Boolean.TRUE;
    }

    /**
     * 添加或更新参数
     *
     * @param postSewingPickMaterialVoList 缝制后拾取材料vo列表
     * @param modelSamplingTask            模型采样任务
     * @author lifuhao
     * @date 2024/11/29 14:21:09
     */
    private void addOrUpdateParameters(List<SewingPickMaterialPostVo> postSewingPickMaterialVoList, ModelSamplingTask modelSamplingTask) {
        if (modelSamplingTask.getSamplingStatus().equals(SamplingTaskStatus.WAIT.getCode())) {
            //打样任务状态为待生产，如果领料过则更新为生产中
            modelSamplingTask.setSamplingStatus(SamplingTaskStatus.HAVE.getCode());
            modelSamplingTaskBiz.updateById(modelSamplingTask);
        }

        List<ModelSamplingTaskAllocationAddDto> allocationAddDtoList = new ArrayList<>();
        List<SewingPickMaterialAddDto> sewingPickMaterialAddDtoList = new ArrayList<>();
        for (SewingPickMaterialPostVo sewingPickMaterialPostVo : postSewingPickMaterialVoList) {
            //新增领料缝制数据
            SewingPickMaterialAddDto addDto = SewingPickMaterialAddDto.builder().build();
            addDto.setModelId(modelSamplingTask.getModelId());
            addDto.setModelCode(modelSamplingTask.getModelCode());
            addDto.setSampleingTaskId(modelSamplingTask.getId());
            addDto.setModelBarcodeId(sewingPickMaterialPostVo.getModelBarcodeId());
            addDto.setMaterialIssurerId(LoginHelper.getUserId());
            addDto.setMaterialIssurerName(LoginHelper.getUsername());
            addDto.setPickNum(sewingPickMaterialPostVo.getPickNum());
            sewingPickMaterialAddDtoList.add(addDto);


            //校验人员是否维护班组,和是否已分配班组(未分配则新增缝制分配)
            ModelSamplingTaskAllocationAddDto allocationAddDto = ModelSamplingTaskAllocationAddDto.builder().build();
            allocationAddDto.setModelId(addDto.getModelId());
            allocationAddDto.setModelCode(addDto.getModelCode());
            allocationAddDto.setSampleingTaskId(addDto.getSampleingTaskId());
            allocationAddDto.setPersonId(addDto.getMaterialIssurerId());
            allocationAddDto.setPersonName(addDto.getMaterialIssurerName());
            allocationAddDtoList.add(allocationAddDto);

        }

        for (ModelSamplingTaskAllocationAddDto allocationAddDto : allocationAddDtoList) {
            modelSamplingTaskAllocationService.checkPersonCreateAllocation(allocationAddDto);
        }
        if (CollUtil.isNotEmpty(sewingPickMaterialAddDtoList)) {
            biz.batchAdd(sewingPickMaterialAddDtoList);
        }
    }

    /**
     * 验证参数
     *
     * @param postSewingPickMaterialVoList 缝制后拾取材料vo列表
     * @param modelSamplingTask            模型采样任务
     * @author lifuhao
     * @date 2024/11/29 14:20:19
     */
    private void verifyParameters(List<SewingPickMaterialPostVo> postSewingPickMaterialVoList, ModelSamplingTask modelSamplingTask) {
        // 查询款条码数据
        Map<String, List<ModelBarcode>> modelBarcodeMap = new HashMap<>();
        List<String> modelBarcodeIdList = postSewingPickMaterialVoList.stream().map(SewingPickMaterialPostVo::getModelBarcodeId).distinct().toList();
        List<ModelBarcode> modelBarcodes = modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().idList(modelBarcodeIdList).build());
        if (CollUtil.isNotEmpty(modelBarcodes)) {
            modelBarcodeMap = modelBarcodes.stream().collect(Collectors.groupingBy(ModelBarcode::getId));
        }

        //查询历史已领料数量
        Map<String, Integer> sewingPickMaterialMap = new HashMap<>();
        List<SewingPickMaterial> pickMaterials = biz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeIdList(modelBarcodeIdList).build());
        if (CollUtil.isNotEmpty(pickMaterials)) {
            sewingPickMaterialMap = pickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getModelBarcodeId, Collectors.summingInt(SewingPickMaterial::getPickNum)));
        }

        if (ObjectUtil.isEmpty(modelSamplingTask)) {
            throw new ServiceException("打样任务不存在");
        }

        for (SewingPickMaterialPostVo sewingPickMaterialPostVo : postSewingPickMaterialVoList) {
            //校验领取数量是否符合款条码
            if (!modelBarcodeMap.containsKey(sewingPickMaterialPostVo.getModelBarcodeId())) {
                throw new ServiceException("存在款条码已被删除情况 请核查");
            }
            ModelBarcode modelBarcode = modelBarcodeMap.get(sewingPickMaterialPostVo.getModelBarcodeId()).get(0);
            if (modelBarcode.getQuantity().compareTo(sewingPickMaterialPostVo.getPickNum()) < 0) {
                throw new ServiceException("领料数量不能大于款条码数量");
            }
            if (sewingPickMaterialMap.containsKey(sewingPickMaterialPostVo.getModelBarcodeId())) {
                Integer i = sewingPickMaterialMap.get(sewingPickMaterialPostVo.getModelBarcodeId());
                if (i + sewingPickMaterialPostVo.getPickNum() > modelBarcode.getQuantity()) {
                    throw new ServiceException("历史领料数量+领料数量不能大于款条码数量");
                }
            }
        }
    }

    /**
     * 扫码款条码-查询当前条码状态数据
     *
     * @param queryVo@return
     */
    @Override
    public List<SewingPickTaskGetVo> queryTaskPickDetailByBarcodeId(SewingPickMaterialQueryVo queryVo) {

        List<ModelBarcodeGetVo> modelBarcodeGetVos = getModelBarcodeGetVoList(queryVo);
        if (CollUtil.isEmpty(modelBarcodeGetVos)) {
            return new ArrayList<>();
        }
        List<String> modelIdList = modelBarcodeGetVos.stream().map(ModelBarcodeGetVo::getModelId).distinct().toList();
        List<String> sampleingTaskIdList = modelBarcodeGetVos.stream().map(ModelBarcodeGetVo::getSampleingTaskId).distinct().toList();

        //校验当前款是否已生成任务
        List<ModelSamplingTask> modelSamplingTaskList = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().modelIdList(modelIdList).idList(sampleingTaskIdList).build());
        if (CollUtil.isEmpty(modelSamplingTaskList)) {
            throw new ServiceException("当前款未生成任务,请查看任务是否生成");
        }
        Map<String, List<ModelSamplingTask>> modelSamplingTaskMap = modelSamplingTaskList.stream().collect(Collectors.groupingBy(ModelSamplingTask::getId));

        List<String> userIds = new ArrayList<>();
        Map<String, Integer> sewingPickMaterialMap = new HashMap<String, Integer>();
        if (CollUtil.isNotEmpty(modelBarcodeGetVos)) {
            List<String> modelBarcodeIdList = modelBarcodeGetVos.stream().map(ModelBarcodeGetVo::getId).distinct().toList();
            //查询历史已领料数量
            sewingPickMaterialMap = getSewingPickMaterialMap(modelBarcodeIdList, sewingPickMaterialMap);
            // 封装 缝制领料员工的id
            pullUserId(modelBarcodeGetVos, userIds);
        }

        //查任务分配数据
        Map<String, List<ModelSamplingTaskAllocationGetVo>> ModelSamplingTaskAllocationMap = getModelSamplingTaskAllocationMap(sampleingTaskIdList);

        // 获取用户领料分配用户信息
        Map<String, AccountUserViewDto> accountUserViewDtoMap = getStringAccountUserViewDtoMap(userIds);

        // 组装结果
        List<SewingPickTaskGetVo> taskGetVoList = new ArrayList<>();
        for (ModelBarcodeGetVo barcodeGetVo : modelBarcodeGetVos) {
            SewingPickTaskGetVo taskGetVo = new SewingPickTaskGetVo();

            // 组装领料分配员工
            initAssignEmployeeNameList(barcodeGetVo, accountUserViewDtoMap);

            taskGetVo.setModelBarcode(barcodeGetVo);
            if (modelSamplingTaskMap.containsKey(barcodeGetVo.getSampleingTaskId())) {
                taskGetVo.setSamplingTaskNo(modelSamplingTaskMap.get(barcodeGetVo.getSampleingTaskId()).get(0).getSamplingTaskNo());
            }
            taskGetVo.setSamplingTaskId(barcodeGetVo.getSampleingTaskId());
            if (sewingPickMaterialMap.containsKey(barcodeGetVo.getId())) {
                taskGetVo.setHistoryPickNum(sewingPickMaterialMap.get(barcodeGetVo.getId()));
            } else {
                taskGetVo.setHistoryPickNum(0);
            }

            if (ModelSamplingTaskAllocationMap.containsKey(barcodeGetVo.getSampleingTaskId())) {
                List<ModelSamplingTaskAllocationGetVo> modelSamplingTaskAllocationGetVos = ModelSamplingTaskAllocationMap.get(barcodeGetVo.getSampleingTaskId());
                if (CollUtil.isNotEmpty(modelSamplingTaskAllocationGetVos)) {
                    taskGetVo.setTaskAllocationList(modelSamplingTaskAllocationGetVos);
                }
            }

            taskGetVoList.add(taskGetVo);

        }
        // 返回结果
        return taskGetVoList;
    }

    /**
     * init分配员工姓名列表
     *
     * @param barcodeGetVo          条形码获取vo
     * @param accountUserViewDtoMap 帐户用户查看数据映射
     */
    private void initAssignEmployeeNameList(ModelBarcodeGetVo barcodeGetVo, Map<String, AccountUserViewDto> accountUserViewDtoMap) {
        List<String> nameList = new ArrayList<>();
        if (StrUtil.isNotBlank(barcodeGetVo.getAssignEmployees())) {
            for (String userId : StrUtil.split(barcodeGetVo.getAssignEmployees(), ",")) {
                if (accountUserViewDtoMap.containsKey(userId)) {
                    nameList.add(accountUserViewDtoMap.get(userId).getName());
                }
            }
            barcodeGetVo.setAssignEmployeeNameList(nameList);
        }
    }

    /**
     * 获取字符串帐户用户视图数据映射
     *
     * @param userIds 用户ID
     * @return {@link Map }<{@link String }, {@link AccountUserViewDto }>
     */
    private Map<String, AccountUserViewDto> getStringAccountUserViewDtoMap(List<String> userIds) {
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIds).build());
        Map<String, AccountUserViewDto> accountUserViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
            accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }
        return accountUserViewDtoMap;
    }

    /**
     * 获取模型采样任务分配图
     *
     * @param sampleingTaskIdList 采样任务id列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelSamplingTaskAllocationGetVo }>>
     */
    private Map<String, List<ModelSamplingTaskAllocationGetVo>> getModelSamplingTaskAllocationMap(List<String> sampleingTaskIdList) {
        Map<String, List<ModelSamplingTaskAllocationGetVo>> ModelSamplingTaskAllocationMap = new HashMap<>();
        List<ModelSamplingTaskAllocationGetVo> taskAllocations = allocationService.queryTaskAllocation(ModelSamplingTaskAllocationQueryVo.builder().sampleingTaskIdList(sampleingTaskIdList).build());
        if (CollUtil.isNotEmpty(taskAllocations)) {
            ModelSamplingTaskAllocationMap = taskAllocations.stream().collect(Collectors.groupingBy(ModelSamplingTaskAllocationGetVo::getSampleingTaskId));
        }
        return ModelSamplingTaskAllocationMap;
    }

    /**
     * 获取缝纫挑料图
     *
     * @param modelBarcodeIdList    型号条形码id列表
     * @param sewingPickMaterialMap 缝制挑料图
     * @return {@link Map }<{@link String }, {@link Integer }>
     */
    private Map<String, Integer> getSewingPickMaterialMap(List<String> modelBarcodeIdList, Map<String, Integer> sewingPickMaterialMap) {
        List<SewingPickMaterial> pickMaterials = biz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeIdList(modelBarcodeIdList).build());
        if (CollUtil.isNotEmpty(pickMaterials)) {
            sewingPickMaterialMap = pickMaterials.stream().filter(p -> p.getPickNum() != null).collect(Collectors.groupingBy(s -> s.getModelBarcodeId(), Collectors.summingInt(SewingPickMaterial::getPickNum)));
        }
        return sewingPickMaterialMap;
    }

    /**
     * 提取用户id
     *
     * @param modelBarcodeGetVos 型号条形码获取vos
     * @param userIds            用户ID
     */
    private void pullUserId(List<ModelBarcodeGetVo> modelBarcodeGetVos, List<String> userIds) {
        for (ModelBarcodeGetVo barcodeGetVo : modelBarcodeGetVos) {
            if (StrUtil.isNotBlank(barcodeGetVo.getAssignEmployees())) {
                userIds.addAll(Arrays.stream(barcodeGetVo.getAssignEmployees().split(",")).toList());
            }
        }
    }

    /**
     * 获取型号条形码获取vo列表
     *
     * @param queryVo 查询vo
     * @return {@link List }<{@link ModelBarcodeGetVo }>
     */
    private List<ModelBarcodeGetVo> getModelBarcodeGetVoList(SewingPickMaterialQueryVo queryVo) {
        List<ModelBarcodeGetVo> modelBarcodeGetVos = new ArrayList<>();
        // 扫描条码
        if (StrUtil.isNotBlank(queryVo.getModelBarcodeId())) {
            //查询款条码数据
            ModelBarcodeGetVo modelBarcodeGetVo = modelBarcodeService.queryModelBarcode(ModelBarcodeQueryDto.builder().id(queryVo.getModelBarcodeId()).build());
            // 获取相同打样任务批次下的所有款条码
            modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().sampleingTaskId(modelBarcodeGetVo.getSampleingTaskId()).modelCode(modelBarcodeGetVo.getModelCode()).build());
        } else {
            if (StrUtil.isNotBlank(queryVo.getLikeModelCode())) {
                // 查询当前打样任务下的所有款条码
                modelBarcodeGetVos = modelBarcodeService.queryList(ModelBarcodeQueryVo.builder().likeModelCode(queryVo.getLikeModelCode()).build());
            }
        }
        return modelBarcodeGetVos;
    }

    /**
     * 分配员工
     *
     * @param queryVo 查询vo
     * @return boolean
     * @author lifuhao
     * @date 2024/12/02 20:39:31
     */
    @Override
    public boolean assignEmployees(SewingPickMaterialQueryVo queryVo) {
        // 走批量分配逻辑
        List<ModelBarcode> modelBarcodes = getModelBarcodes(queryVo);
        if (CollUtil.isEmpty(modelBarcodes)) {
            return false;
        }

        // 更新款条码数据
        updateModelBarcode(queryVo, modelBarcodes);
        List<String> sampleingTaskIdList = modelBarcodes.stream().map(ModelBarcode::getSampleingTaskId).distinct().toList();

        // 更新打样任务的状态为生产中
        handleModelSamplingTask(sampleingTaskIdList);
        // 更新款式货号的上线时间
        handleProductModelColourGroup(modelBarcodes);
        Map<String, List<SewingPickMaterial>> swingPickMaterialMap = getSwingPickMaterialMap(queryVo);

        List<SewingPickMaterial> updateSewingPickMaterials = new ArrayList<>();
        List<SewingPickMaterialAddDto> sewingPickMaterialAddDtos = new ArrayList<>();
        List<ModelSamplingTaskAllocationAddDto> allocationAddDtoList = new ArrayList<>();
        List<String> assignEmployees = queryVo.getAssignEmployees();
        Map<String, String> userMap = getUserMap(assignEmployees);
        for (ModelBarcode modelBarcode : modelBarcodes) {
            if (swingPickMaterialMap.containsKey(modelBarcode.getId())) {
                //更新领料缝制数据
                SewingPickMaterial sewingPickMaterial = swingPickMaterialMap.get(modelBarcode.getId()).get(0);
                sewingPickMaterial.setPickNum(modelBarcode.getQuantity());
                updateSewingPickMaterials.add(sewingPickMaterial);
            } else {
                //新增领料缝制数据
                SewingPickMaterialAddDto addDto = SewingPickMaterialAddDto.builder().build();
                addDto.setModelId(modelBarcode.getModelId());
                addDto.setModelCode(modelBarcode.getModelCode());
                addDto.setSampleingTaskId(modelBarcode.getSampleingTaskId());
                addDto.setModelBarcodeId(modelBarcode.getId());
                addDto.setMaterialIssurerId(LoginHelper.getUserId());
                addDto.setMaterialIssurerName(LoginHelper.getUsername());
                addDto.setPickNum(modelBarcode.getQuantity());
                sewingPickMaterialAddDtos.add(addDto);
            }

            // 校验人员是否维护班组,和是否已分配班组(未分配则新增缝制分配)
            ModelSamplingTaskAllocationAddDto baseAllocationDto = ModelSamplingTaskAllocationAddDto.builder().build();
            baseAllocationDto.setModelId(modelBarcode.getModelId());
            baseAllocationDto.setModelCode(modelBarcode.getModelCode());
            baseAllocationDto.setSampleingTaskId(modelBarcode.getSampleingTaskId());

            for (String employeeId : assignEmployees) {
                ModelSamplingTaskAllocationAddDto allocationAddDto = BeanUtil.copyProperties(baseAllocationDto, ModelSamplingTaskAllocationAddDto.class);
                allocationAddDto.setPersonId(employeeId);
                allocationAddDto.setPersonName(userMap.get(employeeId));
                allocationAddDtoList.add(allocationAddDto);
            }
        }

        for (ModelSamplingTaskAllocationAddDto allocationAddDto : allocationAddDtoList) {
            modelSamplingTaskAllocationService.checkPersonCreateAllocation(allocationAddDto);
        }

        // 反更新开发排产对应的开发明细对应的上线班组
        updatePlanItem(sampleingTaskIdList, queryVo.getAssignTeamList());
        if (CollUtil.isNotEmpty(sewingPickMaterialAddDtos)) {
            sewingPickMaterialBiz.batchAdd(sewingPickMaterialAddDtos);
        }

        if (CollUtil.isNotEmpty(updateSewingPickMaterials)) {
            sewingPickMaterialBiz.updateBatchById(updateSewingPickMaterials);
        }


//        ModelBarcode modelBarcode = modelBarcodeBiz.queryById(queryVo.getModelBarcodeId());
//        if (Objects.isNull(modelBarcode)){
//            return Boolean.FALSE;
//        }
//        if (StrUtil.isBlank(modelBarcode.getAssignEmployees())){
//            modelBarcode.setAssignEmployees(String.join(",", queryVo.getAssignEmployees()));
//        }else {
//            modelBarcode.setAssignEmployees(modelBarcode.getAssignEmployees() + "," + String.join(",", queryVo.getAssignEmployees()));
//        }
//        modelBarcodeBiz.updateById(modelBarcode);
//
//        // 更新打样任务的状态为生产中
//        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(modelBarcode.getSampleingTaskId());
//        if (!Objects.isNull(modelSamplingTask) && modelSamplingTask.getSamplingStatus().equals(SamplingTaskStatus.WAIT.getCode())){
//            modelSamplingTask.setSamplingStatus(SamplingTaskStatus.HAVE.getCode());
//            modelSamplingTaskBiz.updateById(modelSamplingTask);
//        }
//
//        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeId(queryVo.getModelBarcodeId()).build());
//        if (CollUtil.isEmpty(sewingPickMaterials)) {
//            //新增领料缝制数据
//            SewingPickMaterialAddDto addDto = SewingPickMaterialAddDto.builder().build();
//            addDto.setModelId(modelBarcode.getModelId());
//            addDto.setModelCode(modelBarcode.getModelCode());
//            addDto.setSampleingTaskId(modelBarcode.getSampleingTaskId());
//            addDto.setModelBarcodeId(modelBarcode.getId());
//            addDto.setMaterialIssurerId(LoginHelper.getUserId());
//            addDto.setMaterialIssurerName(LoginHelper.getUsername());
//            addDto.setPickNum(modelBarcode.getQuantity());
//            sewingPickMaterialBiz.add(addDto);
//        }else {
//            //更新领料缝制数据
//            SewingPickMaterial sewingPickMaterial = sewingPickMaterials.get(0);
//            sewingPickMaterial.setPickNum(modelBarcode.getQuantity());
//            sewingPickMaterialBiz.updateById(sewingPickMaterial);
//        }
        return Boolean.TRUE;
    }

    /**
     *  获取员工姓名
     *
     * @param assignEmployees 员工分配
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, String> getUserMap(List<String> assignEmployees) {
        List<AccountUserViewDto> userViewDtoList = accountUserClient.queryList(AccountUserQueryDto
                .builder().idList(assignEmployees).build());
        if (CollUtil.isEmpty(userViewDtoList)) {
            return new HashMap<>();
        }
        return  userViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, AccountUserViewDto::getName));
    }

    /**
     *  更新模型货号
     *
     * @param queryVo 查询vo
     * @param modelBarcodes 模型货号
     */
    private void updateModelBarcode(SewingPickMaterialQueryVo queryVo, List<ModelBarcode> modelBarcodes) {
        List<String> assignEmployeesList = queryVo.getAssignEmployees();
        LocalDateTime now = LocalDateTime.now();
        for (ModelBarcode modelBarcode : modelBarcodes) {
            Set<String> employeeSet = new HashSet<>();

            // 添加原有员工
            String existingEmployees = modelBarcode.getAssignEmployees();
            if (StrUtil.isNotBlank(existingEmployees)) {
                employeeSet.addAll(Arrays.asList(existingEmployees.split(",")));
            }
            // 添加新分配的员工
            employeeSet.addAll(assignEmployeesList);

            // 设置分配员工和时间
            modelBarcode.setAssignEmployees(String.join(",", employeeSet));
            if (modelBarcode.getAllocateTime() == null) {
                modelBarcode.setAllocateTime(now);
            }
        }

        modelBarcodeBiz.updateBatchById(modelBarcodes);
    }

    /**
     *  反更新开发排产对应的开发明细对应的上线班组
     *
     * @param sampleingTaskIdList 打样任务id
     */
    private void updatePlanItem(List<String> sampleingTaskIdList, List<String> assignTeamList) {
        List<SchedulingPlanItem> schedulingPlanItemList = schedulingPlanItemBiz.queryList(SchedulingPlanItemQueryDto.builder()
                .samplingTaskIdList(sampleingTaskIdList).build());

        if (CollUtil.isEmpty(assignTeamList) || CollUtil.isEmpty(schedulingPlanItemList)) {
            return;
        }
        // 查询班组明细数据
        List<WorkTeam> workTeamList = workTeamBiz.queryList(WorkTeamQueryDto.builder().idList(assignTeamList).build());
        if (CollUtil.isEmpty(workTeamList)) {
            return;
        }
        List<String> teamNameList = workTeamList.stream().map(WorkTeam::getTeamName).distinct().toList();
        LocalDate now = LocalDate.now();
        for (SchedulingPlanItem schedulingPlanItem : schedulingPlanItemList) {
            String launchWorkTeamName = schedulingPlanItem.getLaunchWorkTeamName();
            Set<String> workTeamNameSet = new HashSet<>(teamNameList);

            // 如果已有班组名称，添加到集合中去重
            if (StrUtil.isNotBlank(launchWorkTeamName)) {
                workTeamNameSet.addAll(Arrays.stream(launchWorkTeamName.split(",")).map(String::trim)
                        .filter(StrUtil::isNotBlank).toList());
            }
            List<String> finalTeamNames = new ArrayList<>(workTeamNameSet);
            Collections.sort(finalTeamNames);
            schedulingPlanItem.setLaunchWorkTeamName(String.join(",", finalTeamNames));
            if (schedulingPlanItem.getRealityLaunchDate() == null) {
                schedulingPlanItem.setRealityLaunchDate(now);
                schedulingPlanItem.setRealityOfflineDate(now.plusDays(schedulingPlanItem.getPlanDays()));
            }
        }
        schedulingPlanItemBiz.updateBatchById(schedulingPlanItemList);
    }

    private Map<String, List<SewingPickMaterial>> getSwingPickMaterialMap(SewingPickMaterialQueryVo queryVo) {
        Map<String, List<SewingPickMaterial>> swingPickMaterialMap = new HashMap<>();
        List<SewingPickMaterial> sewingPickMaterials = sewingPickMaterialBiz.queryList(SewingPickMaterialQueryDto.builder().modelBarcodeIdList(queryVo.getModelBarcodeIdList()).build());
        if (CollUtil.isNotEmpty(sewingPickMaterials)) {
            swingPickMaterialMap = sewingPickMaterials.stream().collect(Collectors.groupingBy(SewingPickMaterial::getModelBarcodeId));
        }
        return swingPickMaterialMap;
    }

    private void handleProductModelColourGroup(List<ModelBarcode> modelBarcodes) {
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = productModelColourGroupClient.queryList(ModelColourGroupQueryDto.builder()
                .colourArticleNoList(modelBarcodes.stream().map(ModelBarcode::getArticleNo).distinct().toList())
                .modelIdList(modelBarcodes.stream().map(ModelBarcode::getModelId).distinct().toList()).build());
        List<ModelColourGroupModifyDto> updateDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtos) {
                if (modelColourGroupViewDto.getReleaseTime() == null) {
                    updateDtoList.add(ModelColourGroupModifyDto.builder().id(modelColourGroupViewDto.getId()).releaseTime(LocalDate.now()).build());
                }
            }
        }
        if (CollUtil.isNotEmpty(updateDtoList)) {
            productModelColourGroupClient.updateBatchById(updateDtoList);
        }
    }

    private void handleModelSamplingTask(List<String> sampleingTaskIdList) {
        List<ModelSamplingTask> updateSamplingTasks = new ArrayList<>();
        List<ModelSamplingTask> modelSamplingTasks = modelSamplingTaskBiz.queryList(ModelSamplingTaskQueryDto.builder().idList(sampleingTaskIdList).build());
        for (ModelSamplingTask modelSamplingTask : modelSamplingTasks) {
            if (!Objects.isNull(modelSamplingTask)) {
                modelSamplingTask.setSamplingStatus(SamplingTaskStatus.HAVE.getCode());
                updateSamplingTasks.add(modelSamplingTask);
            }
        }
        if (CollUtil.isNotEmpty(updateSamplingTasks)) {
            modelSamplingTaskBiz.updateBatchById(updateSamplingTasks);
        }
    }

    private List<ModelBarcode> getModelBarcodes(SewingPickMaterialQueryVo queryVo) {
        if (CollUtil.isEmpty(queryVo.getModelBarcodeIdList())){
            queryVo.setModelBarcodeIdList(Arrays.asList(queryVo.getModelBarcodeId()));
        }

        if (CollUtil.isEmpty(queryVo.getAssignEmployees()) || CollUtil.isEmpty(queryVo.getModelBarcodeIdList())) {
            return null;
        }
        if (StrUtil.isNotBlank(queryVo.getModelBarcodeId()) && CollUtil.isEmpty(queryVo.getModelBarcodeIdList())) {
            queryVo.setModelBarcodeIdList(Collections.singletonList(queryVo.getModelBarcodeId()));
        }
        return modelBarcodeBiz.queryList(ModelBarcodeQueryDto.builder().idList(queryVo.getModelBarcodeIdList()).build());
    }

    /**
     * 批量清空分配员工
     *
     * @param queryVo 查询vo
     * @return boolean
     * @author lifuhao
     * @date 2024/12/25 15:11:55
     */
    @Override
    public boolean batchClearing(SewingPickMaterialQueryVo queryVo) {
        if (StrUtil.isNotBlank(queryVo.getModelBarcodeId()) && CollUtil.isEmpty(queryVo.getModelBarcodeIdList())) {
            queryVo.setModelBarcodeIdList(Arrays.asList(queryVo.getModelBarcodeId()));
        }
        if (CollUtil.isNotEmpty(queryVo.getModelBarcodeIdList())) {
            UpdateWrapper<ModelBarcode> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("assign_employees", null);
            updateWrapper.in("id", queryVo.getModelBarcodeIdList());
            modelBarcodeBiz.update(updateWrapper);

            UpdateWrapper<SewingPickMaterial> sewingPickMaterialUpdateWrapper = new UpdateWrapper<>();
            sewingPickMaterialUpdateWrapper.in("model_barcode_id", queryVo.getModelBarcodeIdList());
            sewingPickMaterialUpdateWrapper.set("del_flag", 1);
            sewingPickMaterialBiz.update(sewingPickMaterialUpdateWrapper);
        }
        return Boolean.TRUE;
    }
}
