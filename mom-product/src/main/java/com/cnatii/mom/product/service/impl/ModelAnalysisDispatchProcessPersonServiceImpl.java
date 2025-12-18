package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.DispatchStatus;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessPersonModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchBiz;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessBiz;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessPersonBiz;
import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.cnatii.mom.product.service.ModelAnalysisDispatchProcessPersonService;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessPersonQueryVo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 工序派工员工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchProcessPersonServiceImpl implements ModelAnalysisDispatchProcessPersonService {


    @Resource
    private ModelAnalysisDispatchProcessPersonBiz biz;
    @Resource
    private ModelAnalysisDispatchProcessBiz processBiz;
    @Resource
    private ModelAnalysisDispatchBiz dispatchBiz;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;


    /**
     * 保存工序派工员工表
     *
     * @param personModifyDto 工序派工员工表新增参数
     * @return
     */
    @Override
    public Boolean saveOrUpdate(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto) {
        //更新派工状态
        ModelAnalysisDispatch modelAnalysisDispatch = dispatchBiz.queryById(personModifyDto.getDispatchId());
        if (modelAnalysisDispatch == null) {
            throw new ServiceException("获取不到派工信息");
        }

        if (modelAnalysisDispatch.getStatus().equals(DispatchStatus.FINISH.getCode())) {
            throw new ServiceException("已完成不可更改派工信息");
        }
        if (modelAnalysisDispatch.getStatus().equals(DispatchStatus.UNASSIGNED.getCode())) {
            dispatchBiz.updateById(ModelAnalysisDispatch.builder().id(modelAnalysisDispatch.getId()).status(DispatchStatus.ASSIGNED.getCode()).build());
        }

        Boolean saveFlag = true;
        if (StrUtil.isBlank(personModifyDto.getId())) {


            //校验是否已有该员工
            ModelAnalysisDispatchProcessPersonQueryDto personQueryDto = ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchProcessId(personModifyDto.getDispatchProcessId()).userId(personModifyDto.getUserId()).build();
            ModelAnalysisDispatchProcessPerson processPerson = biz.queryByModel(personQueryDto);
            if (Objects.nonNull(processPerson)) {
                throw new ServiceException("该员工已存在,不可新增");
            }

            //新增
            //查询工序信息
            ModelAnalysisDispatchProcess modelAnalysisDispatchProcess = processBiz.queryById(personModifyDto.getDispatchProcessId());
            //查询员工
            AccountUserViewDto userViewDto = accountUserClient.getUserById(personModifyDto.getUserId());
            //查询 部门
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());
            //新增
            ModelAnalysisDispatchProcessPersonAddDto personAddDto = ModelAnalysisDispatchProcessPersonAddDto.builder()
                    .dispatchId(modelAnalysisDispatchProcess.getDispatchId())
                    .dispatchProcessId(modelAnalysisDispatchProcess.getId())
                    .userId(userViewDto.getId())
                    .userName(userViewDto.getName())
                    .userWorkNo(userViewDto.getWorkNo())
                    .openFlag(Boolean.TRUE)
                    .deptId(accountDept.getId())
                    .deptName(accountDept.getName())
                    .delFlag(false)
                    .processId(modelAnalysisDispatchProcess.getProcessId())
                    .processCode(modelAnalysisDispatchProcess.getProcessCode())
                    .processName(modelAnalysisDispatchProcess.getProcessName())
                    .build();
            saveFlag = biz.add(personAddDto);
        } else {

            //校验是否已有该员工
            ModelAnalysisDispatchProcessPersonQueryDto personQueryDto = ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchProcessId(personModifyDto.getDispatchProcessId()).userId(personModifyDto.getUserId()).build();
            ModelAnalysisDispatchProcessPerson processPerson = biz.queryByModel(personQueryDto);
            if (Objects.nonNull(processPerson) && !personModifyDto.getId().equals(processPerson.getId())) {
                throw new ServiceException("该员工已存在,不可编辑");
            }

            //修改
            //查询员工
            AccountUserViewDto userViewDto = accountUserClient.getUserById(personModifyDto.getUserId());
            //查询 部门
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());
            personModifyDto.setUserId(userViewDto.getId());
            personModifyDto.setUserName(userViewDto.getName());
            personModifyDto.setUserWorkNo(userViewDto.getWorkNo());
            personModifyDto.setDeptId(accountDept.getId());
            personModifyDto.setDeptName(accountDept.getName());
            saveFlag = biz.update(personModifyDto);
        }


        return true;
    }

    /**
     * 批量保存工序派工员工表
     *
     * @param personModifyDto
     * @return
     */
    @Override
    public Boolean batchSaveOrUpdate(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto) {
        //校验派工主键
        if (CollUtil.isEmpty(personModifyDto.getDispatchIdList()) || StrUtil.isBlank(personModifyDto.getProcessId())) {
            throw new ServiceException("派工主键id必填:dispatchIdList,工序主键必填:processId");
        }

        //更新派工状态
        List<ModelAnalysisDispatch> analysisDispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(personModifyDto.getDispatchIdList()).build());
        if (CollUtil.isEmpty(analysisDispatches)) {
            throw new ServiceException("获取不到派工信息");
        }
        if (analysisDispatches.stream().anyMatch(f -> f.getStatus().equals(DispatchStatus.FINISH.getCode()))) {
            throw new ServiceException("已完成不可更改派工信息");
        }

        //工序校验
        List<ModelAnalysisDispatchProcess> modelAnalysisDispatchProcesses = processBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().dispatchIdList(personModifyDto.getDispatchIdList()).processId(personModifyDto.getProcessId()).build());
        if (CollUtil.isEmpty(modelAnalysisDispatchProcesses)){
            throw new ServiceException("获取不到工序信息");
        }

        //更新状态
        List<ModelAnalysisDispatch> modelAnalysisDispatches = analysisDispatches.stream()
                .filter(f -> f.getStatus().equals(DispatchStatus.UNASSIGNED.getCode())).toList();
        if (CollUtil.isNotEmpty(modelAnalysisDispatches)) {
            modelAnalysisDispatches.forEach(f -> f.setStatus(DispatchStatus.ASSIGNED.getCode()));
            dispatchBiz.updateBatchById(modelAnalysisDispatches);
        }

        //查询历史已关联过的工序分配信息
        List<ModelAnalysisDispatchProcessPerson> personList = biz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder()
                .dispatchIdList(personModifyDto.getDispatchIdList())
                .userId(personModifyDto.getUserId())
                .processId(personModifyDto.getProcessId()).build());

        ArrayList<ModelAnalysisDispatchProcessPersonAddDto> personAddDtos = new ArrayList<>();

        if (CollUtil.isEmpty(personList)) {
            //查询工序信息
            List<ModelAnalysisDispatchProcess> dispatchProcesses = processBiz.queryList(ModelAnalysisDispatchProcessQueryDto.builder().processId(personModifyDto.getProcessId())
                    .dispatchIdList(personModifyDto.getDispatchIdList()).build());
            //查询员工
            AccountUserViewDto userViewDto = accountUserClient.getUserById(personModifyDto.getUserId());
            //查询 部门
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());

            dispatchProcesses.forEach(modelAnalysisDispatchProcess -> {
                //新增
                ModelAnalysisDispatchProcessPersonAddDto personAddDto = ModelAnalysisDispatchProcessPersonAddDto.builder()
                        .dispatchId(modelAnalysisDispatchProcess.getDispatchId())
                        .dispatchProcessId(modelAnalysisDispatchProcess.getId())
                        .userId(userViewDto.getId())
                        .userName(userViewDto.getName())
                        .userWorkNo(userViewDto.getWorkNo())
                        .openFlag(Boolean.TRUE)
                        .deptId(accountDept.getId())
                        .deptName(accountDept.getName())
                        .delFlag(false)
                        .processId(modelAnalysisDispatchProcess.getProcessId())
                        .processCode(modelAnalysisDispatchProcess.getProcessCode())
                        .processName(modelAnalysisDispatchProcess.getProcessName())
                        .build();
                personAddDtos.add(personAddDto);
            });
        } else {
            //查询员工
            AccountUserViewDto userViewDto = accountUserClient.getUserById(personModifyDto.getUserId());
            //查询 部门
            AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(userViewDto.getDeptId()).build());

            personList.forEach(modelAnalysisDispatchProcessPerson -> {
                modelAnalysisDispatchProcessPerson.setUserId(userViewDto.getId());
                modelAnalysisDispatchProcessPerson.setUserName(userViewDto.getName());
                modelAnalysisDispatchProcessPerson.setUserWorkNo(userViewDto.getWorkNo());
                modelAnalysisDispatchProcessPerson.setDeptId(accountDept.getId());
                modelAnalysisDispatchProcessPerson.setDeptName(accountDept.getName());
            });
            //更新员工
            biz.updateBatchById(personList);
        }

        Boolean saveFlag = true;
        if (CollUtil.isNotEmpty(personAddDtos)) {
            saveFlag = biz.batchAdd(personAddDtos);
        }
        return saveFlag;
    }


    /**
     * 查询工序派工员工表列表
     *
     * @param queryVo 查询参数
     * @return
     */
    @Override
    public List<JSONObject> queryUserList(ModelAnalysisDispatchProcessPersonQueryVo queryVo) {
        if (StrUtil.isNotBlank(queryVo.getDispatchId())){
            queryVo.setDispatchIdList(Collections.singletonList(queryVo.getDispatchId()));
        }
        //校验班组
        if (StrUtil.isBlank(queryVo.getDeptId()) || CollUtil.isEmpty(queryVo.getDispatchIdList())) {
            throw new ServiceException("班组主键必填:deptId,派工主键必填:dispatchId");
        }
        //查询部门下所有部门
        AccountDeptViewDto accountDept = accountDeptClient.getAccountDept(AccountDeptQueryDto.builder().id(queryVo.getDeptId()).build());
        if (Objects.isNull(accountDept)) {
            throw new ServiceException("获取不到部门信息");
        }
        //获取派工主键信息
        List<ModelAnalysisDispatch> modelAnalysisDispatchList = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(queryVo.getDispatchIdList()).build());
        if (CollUtil.isEmpty(modelAnalysisDispatchList)) {
            throw new ServiceException("获取不到派工信息");
        }

        //查询原因员工
        AccountUserQueryDto userQueryDto = AccountUserQueryDto.builder()
                .deptId(accountDept.getId())
                .status(0)
                .build();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(userQueryDto);
        //校验用户
        if (CollUtil.isEmpty(userViewDtos)) {
            return null;
        }

        //校验用户已使用工序
        Map<String, Long> userUseProcessCountMap;
        List<ModelAnalysisDispatchProcessPerson> processPersons = biz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchIdList(queryVo.getDispatchIdList()).build());
        if (CollUtil.isNotEmpty(processPersons)) {
            userUseProcessCountMap = processPersons.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPerson::getUserId, Collectors.mapping(ModelAnalysisDispatchProcessPerson::getDispatchProcessId, Collectors.counting())));
        } else {
            userUseProcessCountMap = new HashMap<>();
        }

        //返回处理
        List<JSONObject> returnList = new ArrayList<>();
        userViewDtos.forEach(userViewDto -> {
            JSONObject json = new JSONObject();
            returnList.add(json);
            json.put("id", userViewDto.getId());
            json.put("userId", userViewDto.getId());
            json.put("userName", userViewDto.getName());
            json.put("workNo", userViewDto.getWorkNo());
            json.put("processCount", userUseProcessCountMap.getOrDefault(userViewDto.getId(), 0L));
        });

        return returnList;
    }


    /**
     * 删除工序派工员工表
     * @param personModifyDto
     * @return
     */
    @Override
    public Boolean deleteByProcess(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto){
        //校验派工主键
        if (CollUtil.isEmpty(personModifyDto.getDispatchIdList())
                && StrUtil.isBlank(personModifyDto.getProcessId())
                && StrUtil.isBlank(personModifyDto.getUserId())) {
            throw new ServiceException("派工主键id必填:dispatchIdList,工序主键必填:processId,用户主键必填");
        }

        //查询历史已关联过的工序分配信息
        List<ModelAnalysisDispatchProcessPerson> personList = biz.queryList(ModelAnalysisDispatchProcessPersonQueryDto
                .builder()
                .dispatchIdList(personModifyDto.getDispatchIdList())
                .processId(personModifyDto.getProcessId())
                .userId(personModifyDto.getUserId())
                .build());

        return biz.removeBatchByIds(personList);
    }

    /**
     * 更新工序员工是否启用
     * @param personModifyDto
     * @return
     */
    @Override
    public Boolean updateOpenFlagByProcess(ModelAnalysisDispatchProcessPersonModifyDto personModifyDto) {

        //校验派工主键
        if (CollUtil.isEmpty(personModifyDto.getDispatchIdList())
                && StrUtil.isBlank(personModifyDto.getProcessId())
                && StrUtil.isBlank(personModifyDto.getUserId())) {
            throw new ServiceException("派工主键id必填:dispatchIdList,工序主键必填:processId,用户主键必填");
        }

        //查询历史已关联过的工序分配信息
        List<ModelAnalysisDispatchProcessPerson> personList = biz.queryList(ModelAnalysisDispatchProcessPersonQueryDto
                .builder()
                .dispatchIdList(personModifyDto.getDispatchIdList())
                .processId(personModifyDto.getProcessId())
                .userId(personModifyDto.getUserId())
                .build());

        //修改状态
        personList.forEach(f ->{
            f.setOpenFlag(personModifyDto.getOpenFlag());
        });
        return biz.updateBatchById(personList);
    }

    /**
     * 查询部门树
     * @param queryVo 查询参数
     * @return
     */
//    @Override
//    public List<JSONObject> queryDeptTree(ModelAnalysisDispatchProcessPersonQueryVo queryVo) {
//
//        //查询员工树结构
//        List<AccountDeptViewDto> accountDeptViewDtos = accountDeptClient.queryDeptTree(AccountDeptQueryDto.builder().parentIdNullFlag(true).build());
//
//
//
//        return List.of();
//    }
}
