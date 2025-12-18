package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessPersonAddDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessPersonQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessPersonViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchBiz;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessBiz;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessPersonBiz;
import com.cnatii.mom.product.entity.ModelAnalysisDispatch;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcessPerson;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessMapper;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessPersonMapper;
import com.cnatii.mom.product.service.ModelAnalysisDispatchProcessService;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelAnalysisDispatchProcessImportVo;
import com.cnatii.mom.product.vo.output.EasyPoiModelAnalysisDispatchProcessExportVo;
import com.cnatii.mom.product.vo.query.ModelAnalysisDispatchProcessQueryVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 工序派工工序表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchProcessServiceImpl implements ModelAnalysisDispatchProcessService {

    @Resource
    private ModelAnalysisDispatchBiz dispatchBiz;
    @Resource
    private ModelAnalysisDispatchProcessBiz dispatchProcessBiz;
    @Resource
    private ModelAnalysisDispatchProcessPersonBiz dispatchProcessPersonBiz;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Override
    public List<ModelAnalysisDispatchProcessViewDto> queryDetailList(ModelAnalysisDispatchProcessQueryDto queryDto) {

        //校验派工主键
        if (StrUtil.isBlank(queryDto.getDispatchId())){
            throw new ServiceException("派工主键异常");
        }
        //校验数据
        ModelAnalysisDispatch analysisDispatch = dispatchBiz.queryById(queryDto.getDispatchId());
        if (analysisDispatch == null){
            throw new ServiceException("派工数据异常");
        }

        //查询工序
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto
                .builder()
                .dispatchId(queryDto.getDispatchId())
                .sortNum(queryDto.getSortNum())
                .likeProcessCode(queryDto.getProcessCode())
                .likeProcessName(queryDto.getProcessName())
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);
        if (CollUtil.isEmpty(dispatchProcesses)){
            return null;
        }

        //查询对应工序详情
        Map<String, List<ModelAnalysisDispatchProcessPersonViewDto>> processIdAndPersonGroup;
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchId(queryDto.getDispatchId()).build());
        if (CollUtil.isNotEmpty(processPersonList)){
            List<ModelAnalysisDispatchProcessPersonViewDto> dispatchProcessPersonViewDtos = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.entityList2ViewDtoList(processPersonList);
            dispatchProcessPersonViewDtos.forEach(f -> f.setUserNameAndWorkNo(f.getUserName() + "(" + f.getUserWorkNo() + ")"));
            processIdAndPersonGroup = dispatchProcessPersonViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPersonViewDto::getDispatchProcessId));
        }else {
            processIdAndPersonGroup = new HashMap<>();
        }

        //转换工序
        List<ModelAnalysisDispatchProcessViewDto> processViewDtos = ModelAnalysisDispatchProcessMapper.INSTANCE.entityList2ViewDtoList(dispatchProcesses);
        processViewDtos.forEach(processViewDto -> {
            List<ModelAnalysisDispatchProcessPersonViewDto> processPersonViewList = processIdAndPersonGroup.get(processViewDto.getId());
            processViewDto.setProcessPersonList(processPersonViewList);
            processViewDto.setDisableFlagName(processViewDto.getDisableFlag() ? "禁用" : "正常");
            //如果禁用则高亮展示
            if (processViewDto.getDisableFlag()){
                processViewDto.setRowColorType(1);
            }
        });


        return processViewDtos;
    }


    /**
     * 批量派工查询工序
     * @param queryDto
     * @return
     */
    @Override
    public List<ModelAnalysisDispatchProcessViewDto> batchQueryDetailList(ModelAnalysisDispatchProcessQueryDto queryDto){
        //校验
        if (CollUtil.isEmpty(queryDto.getDispatchIdList())){
            throw new ServiceException("派工主键必填:dispatchIdList");
        }
        //查询派工数据
        List<ModelAnalysisDispatch> dispatchList = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(queryDto.getDispatchIdList()).build());
        //校验是否同同款、同工段
        List<String> distinctCheck = dispatchList.stream().map(m -> m.getModelId() + "," + m.getWorkshopId()).distinct().toList();
        if (dispatchList.size() > 1 && distinctCheck.size() == dispatchList.size()){
            throw new ServiceException("请检查是否为同一个款号同一个工段");
        }
        //查询工序组合处理
        //查询工序
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto
                .builder()
                .dispatchIdList(queryDto.getDispatchIdList())
                .sortNum(queryDto.getSortNum())
                .likeProcessCode(queryDto.getProcessCode())
                .likeProcessName(queryDto.getProcessName())
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);
        if (CollUtil.isEmpty(dispatchProcesses)){
            throw new ServiceException("查询不到派工工序");
        }

        //查询人员分配情况
        Map<String, Map<String, List<ModelAnalysisDispatchProcessPersonViewDto>>> processIdAndPersonGroup;
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto
                .builder()
                .dispatchIdList(queryDto.getDispatchIdList())
                .build());
        if (CollUtil.isNotEmpty(processPersonList)){
            List<ModelAnalysisDispatchProcessPersonViewDto> dispatchProcessPersonViewDtos = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.entityList2ViewDtoList(processPersonList);
            dispatchProcessPersonViewDtos.forEach(f -> f.setUserNameAndWorkNo(f.getUserName() + "(" + f.getUserWorkNo() + ")"));
            processIdAndPersonGroup = dispatchProcessPersonViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPersonViewDto::getProcessId, Collectors.groupingBy(ModelAnalysisDispatchProcessPersonViewDto::getUserId)));
        }else {
            processIdAndPersonGroup = new HashMap<>();
        }


        //按照工序ID进行分组
        Map<String, List<ModelAnalysisDispatchProcess>> processIdGroup = dispatchProcesses
                .stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcess::getProcessId,LinkedHashMap::new, Collectors.toList()));

        List<ModelAnalysisDispatchProcessViewDto> processViewDtos = new ArrayList<>();
        processIdGroup.forEach((processId, processList) -> {
            ModelAnalysisDispatchProcess modelAnalysisDispatchProcess = processList.get(0);

            ModelAnalysisDispatchProcessViewDto processViewDto = ModelAnalysisDispatchProcessMapper.INSTANCE.entity2ViewDto(modelAnalysisDispatchProcess);
            //因为多个选中的批量，所以这里不能有其他赋值
            processViewDto.setDispatchId(null);
            processViewDto.setId(modelAnalysisDispatchProcess.getProcessId());
            //设置这个工序关联有多少数据
            processViewDto.setDispatchIdList(processList.stream().map(ModelAnalysisDispatchProcess::getDispatchId).distinct().toList());


            //批量派工禁用设置
            boolean anyMatch = processList.stream().anyMatch(ModelAnalysisDispatchProcess::getDisableFlag);
            processViewDto.setDisableFlagName( "正常");
            //如果禁用则高亮展示
            if (anyMatch){
                processViewDto.setRowColorType(1);
                processViewDto.setDisableFlagName("禁用");
            }
            processViewDtos.add(processViewDto);


            //工序分配人员设置
            Map<String, List<ModelAnalysisDispatchProcessPersonViewDto>> personGroup = processIdAndPersonGroup.get(processId);
            if (personGroup != null){
                List<ModelAnalysisDispatchProcessPersonViewDto> dispatchProcessViewDtos = new ArrayList<>();
                personGroup.forEach((userId, personList) -> {
                    ModelAnalysisDispatchProcessPersonViewDto processPersonViewDto = personList.get(0);
                    ModelAnalysisDispatchProcessPersonViewDto personViewDto = BeanUtil.copyProperties(processPersonViewDto, ModelAnalysisDispatchProcessPersonViewDto.class);
                    personViewDto.setIdList(personList.stream().map(ModelAnalysisDispatchProcessPersonViewDto::getId).toList());
                    personViewDto.setDispatchId(null);
                    personViewDto.setDispatchProcessId(null);
                    personViewDto.setId(personViewDto.getUserId());
                    dispatchProcessViewDtos.add(personViewDto);
                });
                processViewDto.setProcessPersonList(dispatchProcessViewDtos);
            }
        });

        return processViewDtos;
    }

    /**
     * 批量派工查询货号组装详情
     * @param queryDto
     * @return
     */
    @Override
    public JSONObject batchQueryArticleNoDetail(ModelAnalysisDispatchProcessQueryDto queryDto) {
        //校验
        if (CollUtil.isEmpty(queryDto.getDispatchIdList())){
            throw new ServiceException("派工主键必填:dispatchIdList");
        }
        //查询派工数据
        List<ModelAnalysisDispatch> dispatchList = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(queryDto.getDispatchIdList()).build());
        //校验是否同同款、同工段
        List<String> distinctCheck = dispatchList.stream().map(m -> m.getModelId() + "," + m.getWorkshopId()).distinct().toList();
        if (dispatchList.size() > 1 && distinctCheck.size() == dispatchList.size()){
            throw new ServiceException("请检查是否为同一个款号同一个工段");
        }

        String articleNoJoin = dispatchList.stream().map(ModelAnalysisDispatch::getArticleNo).distinct().collect(Collectors.joining(","));
        JSONObject articleNoJson = new JSONObject();
        articleNoJson.put("articleNoJoin",articleNoJoin);
        articleNoJson.put("dispatchIdList",queryDto.getDispatchIdList());


        return articleNoJson;
    }

    /**
     * 工序排序下拉数据
     * @param queryVo
     * @return
     */
    @Override
    public List<JSONObject> optionsSort(ModelAnalysisDispatchProcessQueryVo queryVo) {

        if (StrUtil.isNotBlank(queryVo.getDispatchId())){
            queryVo.setDispatchIdList(List.of(queryVo.getDispatchId()));
        }
        //校验派工主键
        if (CollUtil.isEmpty(queryVo.getDispatchIdList())){
            throw new ServiceException("派工主键异常");
        }
        //校验数据
        List<ModelAnalysisDispatch> analysisDispatchList = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(queryVo.getDispatchIdList()).build());
        if (CollUtil.isEmpty(analysisDispatchList)){
            throw new ServiceException("派工数据异常");
        }

        //查询工序
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto
                .builder()
                .dispatchIdList(queryVo.getDispatchIdList())
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);
        if (CollUtil.isEmpty(dispatchProcesses)){
            return null;
        }
        //返回下拉数据
        return dispatchProcesses.stream().map(ModelAnalysisDispatchProcess::getSortNum)
                .filter(Objects::nonNull)
                .distinct()
                .distinct().map(sortNum -> {
            JSONObject json = new JSONObject();
            json.put("code", sortNum);
            json.put("name", sortNum);
            return json;
        }).toList();
    }

    @Override
    public void importExcel(MultipartFile file, String dispatchId) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<EasyPoiModelAnalysisDispatchProcessImportVo> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelAnalysisDispatchProcessImportVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入excel出错");
        }
        if (CollUtil.isEmpty(importList)){
            throw new ServiceException("excel为空，无法导入");
        }

        //过滤工号为空的数据
        List<EasyPoiModelAnalysisDispatchProcessImportVo> analysisDispatchProcessImportVos = importList.stream().filter(i -> StrUtil.isNotBlank(i.getWorkNo())).toList();
        if (CollUtil.isEmpty(analysisDispatchProcessImportVos)){
            throw new ServiceException("工号为空的数据，无法导入");
        }

        //查询用户数据
        List<String> workNoList = analysisDispatchProcessImportVos.stream().map(EasyPoiModelAnalysisDispatchProcessImportVo::getWorkNo).distinct().toList();
        List<AccountUserViewDto> userViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().workNoList(workNoList).build());
        if (CollUtil.isEmpty(userViewDtos)){
            throw new ServiceException("用户数据异常");
        }
        Map<String, AccountUserViewDto> workNoAndUserGroup = userViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getWorkNo, i -> i));

        //查询部门
        Map<String, String> deptIdAndDeptGroup = getDeptIdAndDeptGroup(userViewDtos);

        //查询工序人员数据(分组)
        Map<String, List<ModelAnalysisDispatchProcessPerson>> processIdAndPersonGroup = getProcessIdAndPersonGroup(dispatchId);

        //查询工序数据
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto
                .builder()
                .dispatchId(dispatchId)
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);

        //安装工序进行分组
        Map<String, List<EasyPoiModelAnalysisDispatchProcessImportVo>> processCodeAndImportGroupMap = analysisDispatchProcessImportVos.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisDispatchProcessImportVo::getProcessCode));



        //待删除id
        List<String> deleteProcessPersonIdList = new ArrayList<>();

        //工序关联人员新增
        List<ModelAnalysisDispatchProcessPersonAddDto> addDtoList = new ArrayList<>();

        //遍历工序
        dispatchProcesses.forEach(dispatchProcess -> {
            //查询导入的工序
            List<EasyPoiModelAnalysisDispatchProcessImportVo> dispatchProcessImportVos = processCodeAndImportGroupMap.get(dispatchProcess.getProcessCode());

            //查询历史工序人员数据
            List<String> deletePersonList;
            Map<String, String> userWorkNoAndIdMap;
            List<ModelAnalysisDispatchProcessPerson> personList = processIdAndPersonGroup.get(dispatchProcess.getId());
            if (CollUtil.isNotEmpty(personList)){
                userWorkNoAndIdMap = personList.stream().collect(Collectors.toMap(ModelAnalysisDispatchProcessPerson::getUserWorkNo, ModelAnalysisDispatchProcessPerson::getId));
                deletePersonList = personList.stream().map(ModelAnalysisDispatchProcessPerson::getId).collect(Collectors.toList());
            }else {
                deletePersonList = new ArrayList<>();
                userWorkNoAndIdMap = new HashMap<>();
            }


            handleAddAllocateDispatchProcess(dispatchId, dispatchProcess, dispatchProcessImportVos, personList, deleteProcessPersonIdList, deletePersonList, workNoAndUserGroup, addDtoList, deptIdAndDeptGroup, userWorkNoAndIdMap);
        });

        //删除工序人员数据
        if (CollUtil.isNotEmpty(deleteProcessPersonIdList)){
            dispatchProcessPersonBiz.removeBatchByIds(deleteProcessPersonIdList);
        }

        //新增工序人员
        if (CollUtil.isNotEmpty(addDtoList)){
            dispatchProcessPersonBiz.batchAdd(addDtoList);
        }

    }

    private Map<String, String> getDeptIdAndDeptGroup(List<AccountUserViewDto> userViewDtos) {
        Map<String, String> deptIdAndDeptGroup;
        List<String> deptIdList = userViewDtos.stream().map(AccountUserViewDto::getDeptId).distinct().toList();
        List<AccountDeptViewDto> deptViewDtos = accountDeptClient.getAll(AccountDeptQueryDto.builder().idList(deptIdList).build());
        if (CollUtil.isNotEmpty(deptViewDtos)){
            deptIdAndDeptGroup = deptViewDtos.stream().collect(Collectors.toMap(AccountDeptViewDto::getId, AccountDeptViewDto::getName));
        }else {
            deptIdAndDeptGroup = new HashMap<>();
        }
        return deptIdAndDeptGroup;
    }

    private Map<String, List<ModelAnalysisDispatchProcessPerson>> getProcessIdAndPersonGroup(String dispatchId) {
        Map<String, List<ModelAnalysisDispatchProcessPerson>> processIdAndPersonGroup;
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchId(dispatchId).build());
        if (CollUtil.isNotEmpty(processPersonList)){
            processIdAndPersonGroup = processPersonList.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPerson::getDispatchProcessId));
        }else {
            processIdAndPersonGroup = new HashMap<>();
        }
        return processIdAndPersonGroup;
    }

    private static void handleAddAllocateDispatchProcess(String dispatchId, ModelAnalysisDispatchProcess dispatchProcess, List<EasyPoiModelAnalysisDispatchProcessImportVo> dispatchProcessImportVos, List<ModelAnalysisDispatchProcessPerson> personList, List<String> deleteProcessPersonIdList, List<String> deletePersonList, Map<String, AccountUserViewDto> workNoAndUserGroup, List<ModelAnalysisDispatchProcessPersonAddDto> addDtoList, Map<String, String> deptIdAndDeptGroup, Map<String, String> userWorkNoAndIdMap) {
        //遍历工序人员数据
        if (CollUtil.isEmpty(dispatchProcessImportVos) && CollUtil.isNotEmpty(personList)){
            deleteProcessPersonIdList.addAll(deletePersonList);
        }else if (CollUtil.isNotEmpty(dispatchProcessImportVos) && CollUtil.isEmpty(personList)){

            Map<String, List<EasyPoiModelAnalysisDispatchProcessImportVo>> workNoGroupGroup = dispatchProcessImportVos.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisDispatchProcessImportVo::getWorkNo));
            //新增用户绑定
            workNoGroupGroup.forEach((workNo, importVos) -> {
                EasyPoiModelAnalysisDispatchProcessImportVo dispatchProcessImportVo = importVos.get(0);
                //查询用户数据
                AccountUserViewDto accountUserViewDto = workNoAndUserGroup.get(dispatchProcessImportVo.getWorkNo());
                addDtoList.add(ModelAnalysisDispatchProcessPersonAddDto.builder()
                        .dispatchId(dispatchId)
                        .dispatchProcessId(dispatchProcess.getId())
                        .processId(dispatchProcess.getProcessId())
                        .processCode(dispatchProcess.getProcessCode())
                        .processName(dispatchProcess.getProcessName())
                        .userId(accountUserViewDto.getId())
                        .userName(accountUserViewDto.getName())
                        .userWorkNo(accountUserViewDto.getWorkNo())
                        .openFlag(Boolean.TRUE)
                        .deptId(accountUserViewDto.getDeptId())
                        .deptName(deptIdAndDeptGroup.get(accountUserViewDto.getDeptId()))
                        .delFlag(false)
                        .build());
            });

        }else if (CollUtil.isNotEmpty(dispatchProcessImportVos) && CollUtil.isNotEmpty(personList)){
            //新增处理
            handleDispatchProcessPersonAdd(dispatchId, dispatchProcess, dispatchProcessImportVos, userWorkNoAndIdMap, deletePersonList, workNoAndUserGroup, addDtoList, deptIdAndDeptGroup);
        }
    }

    private static void handleDispatchProcessPersonAdd(String dispatchId, ModelAnalysisDispatchProcess dispatchProcess, List<EasyPoiModelAnalysisDispatchProcessImportVo> dispatchProcessImportVos, Map<String, String> userWorkNoAndIdMap, List<String> deletePersonList, Map<String, AccountUserViewDto> workNoAndUserGroup, List<ModelAnalysisDispatchProcessPersonAddDto> addDtoList, Map<String, String> deptIdAndDeptGroup) {
        Map<String, List<EasyPoiModelAnalysisDispatchProcessImportVo>> workNoGroupGroup = dispatchProcessImportVos.stream().collect(Collectors.groupingBy(EasyPoiModelAnalysisDispatchProcessImportVo::getWorkNo));
        //新增用户绑定
        workNoGroupGroup.forEach((workNo, importVos) -> {
            EasyPoiModelAnalysisDispatchProcessImportVo dispatchProcessImportVo = importVos.get(0);
            //删除工号
            if (userWorkNoAndIdMap.containsKey(dispatchProcessImportVo.getWorkNo())){
                deletePersonList.remove(userWorkNoAndIdMap.get(dispatchProcessImportVo.getWorkNo()));
                return;
            }
            //新增用户绑定
            //查询用户数据
            AccountUserViewDto accountUserViewDto = workNoAndUserGroup.get(dispatchProcessImportVo.getWorkNo());
            addDtoList.add(ModelAnalysisDispatchProcessPersonAddDto.builder()
                    .dispatchId(dispatchId)
                    .dispatchProcessId(dispatchProcess.getId())
                    .processId(dispatchProcess.getProcessId())
                    .processCode(dispatchProcess.getProcessCode())
                    .processName(dispatchProcess.getProcessName())
                    .userId(accountUserViewDto.getId())
                    .userName(accountUserViewDto.getName())
                    .userWorkNo(accountUserViewDto.getWorkNo())
                    .openFlag(Boolean.TRUE)
                    .deptId(accountUserViewDto.getDeptId())
                    .deptName(deptIdAndDeptGroup.get(accountUserViewDto.getDeptId()))
                    .delFlag(false)
                    .build());

        });
    }


    @Override
    public void exportExcel(ModelAnalysisDispatchProcessQueryDto queryDto, HttpServletResponse response) {

        //校验派工主键
        if (StrUtil.isBlank(queryDto.getDispatchId())){
            throw new ServiceException("派工主键异常");
        }
        //校验数据
        ModelAnalysisDispatch analysisDispatch = dispatchBiz.queryById(queryDto.getDispatchId());
        if (analysisDispatch == null){
            throw new ServiceException("派工数据异常");
        }

        //查询工序数据
        ModelAnalysisDispatchProcessQueryDto processQueryDto = ModelAnalysisDispatchProcessQueryDto
                .builder()
                .dispatchId(queryDto.getDispatchId())
                .build();
        processQueryDto.setSortColumn("+sortNum");
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(processQueryDto);


        //查询工序人员数据
        Map<String, List<ModelAnalysisDispatchProcessPersonViewDto>> processIdAndPersonGroup;
        List<ModelAnalysisDispatchProcessPerson> processPersonList = dispatchProcessPersonBiz.queryList(ModelAnalysisDispatchProcessPersonQueryDto.builder().dispatchId(queryDto.getDispatchId()).build());
        if (CollUtil.isNotEmpty(processPersonList)){
            List<ModelAnalysisDispatchProcessPersonViewDto> dispatchProcessPersonViewDtos = ModelAnalysisDispatchProcessPersonMapper.INSTANCE.entityList2ViewDtoList(processPersonList);
            processIdAndPersonGroup = dispatchProcessPersonViewDtos.stream().collect(Collectors.groupingBy(ModelAnalysisDispatchProcessPersonViewDto::getDispatchProcessId));
        }else {
            processIdAndPersonGroup = new HashMap<>();
        }

        //遍历导出数据
        ArrayList<EasyPoiModelAnalysisDispatchProcessExportVo> processExportVos = new ArrayList<>();
        for (ModelAnalysisDispatchProcess dispatchProcess : dispatchProcesses) {

            EasyPoiModelAnalysisDispatchProcessExportVo processExportVo = new EasyPoiModelAnalysisDispatchProcessExportVo();
            processExportVo.setSort(dispatchProcess.getSortNum());
            processExportVo.setProcessCode(dispatchProcess.getProcessCode());
            processExportVo.setProcessName(dispatchProcess.getProcessName());

            //查询员工
            List<ModelAnalysisDispatchProcessPersonViewDto> processPersonViewList = processIdAndPersonGroup.get(dispatchProcess.getId());
            if (CollUtil.isNotEmpty(processPersonViewList)){
                processPersonViewList.forEach(processPersonView -> {
                    processExportVo.setWorkNo(processPersonView.getUserWorkNo());
                    processExportVo.setUserName(processPersonView.getUserName());
                });
            }else {
                processExportVos.add(processExportVo);
            }
        }


        //导出工序关联
        ExcelUtil.exportExcel(processExportVos, "导出工序关联数据", EasyPoiModelAnalysisDispatchProcessExportVo.class, response);
    }

    /**
     * 查询工序派工工序表列表
     */
    @Override
    public List<ModelAnalysisDispatchProcessViewDto> queryList(ModelAnalysisDispatchProcessQueryDto queryDto) {
        List<ModelAnalysisDispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(queryDto);
        if (CollUtil.isEmpty(dispatchProcesses)){
            return Collections.emptyList();
        }

        //查询派工工序
        List<ModelAnalysisDispatchProcessViewDto> processViewDtos = ModelAnalysisDispatchProcessMapper.INSTANCE.entityList2ViewDtoList(dispatchProcesses);

        //查询派工数据
        List<ModelAnalysisDispatch> analysisDispatches = dispatchBiz.queryList(ModelAnalysisDispatchQueryDto.builder().idList(processViewDtos.stream().map(ModelAnalysisDispatchProcessViewDto::getDispatchId).distinct().toList()).build());
        Map<String, ModelAnalysisDispatch> analysisDispatchMap = analysisDispatches.stream().collect(Collectors.toMap(ModelAnalysisDispatch::getId, Function.identity()));

        for (ModelAnalysisDispatchProcessViewDto processViewDto : processViewDtos) {
            ModelAnalysisDispatch analysisDispatch = analysisDispatchMap.get(processViewDto.getDispatchId());
            if (analysisDispatch != null){
                //解析数据
                processViewDto.setStyleClassifyName(analysisDispatch.getStyleClassifyName());
                processViewDto.setColor(analysisDispatch.getColor());
                processViewDto.setDeptName(analysisDispatch.getDeptName());
            }
        }

        return processViewDtos;
    }
}
