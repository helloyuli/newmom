package com.cnatii.mom.product.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClassifyClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialClassifyQueryDto;
import com.cnatii.mom.common.data.dto.query.DataMaterialQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialClassifyViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.entity.vo.ChildrenDTO;
import com.cnatii.mom.common.entity.vo.ColumnsDTO;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.entity.vo.TableConfigDTO;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.data.MaterialType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.product.AnalysisStage;
import com.cnatii.mom.common.enums.product.WorkSchemeStatusEnum;
import com.cnatii.mom.common.enums.product.WorkshopAllocationStatusEnum;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.enums.system.MsgType;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopAllocationAddDto;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopCourseAddDto;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopTimeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopCourseModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopCourseViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.system.client.MessageClient;
import com.cnatii.mom.common.system.dto.add.MessageAddDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.*;
import com.cnatii.mom.product.service.MessagePushServce;
import com.cnatii.mom.product.service.ModelWorkSchemeService;
import com.cnatii.mom.product.vo.input.ModelAnalysisProcessModifyVo;
import com.cnatii.mom.product.vo.input.ModelWorkSchemePostVo;
import com.cnatii.mom.product.vo.input.ModelWorkshopAllocationModifyVo;
import com.cnatii.mom.product.vo.output.ModelAnalysisProcessGetVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.ModelPartGetVo;
import com.cnatii.mom.product.vo.output.ModelWorkSchemeGetVo;
import com.cnatii.mom.product.vo.query.ModelWorkSchemeAppQueryVo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式-加工方案 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class ModelWorkSchemeServiceImpl implements ModelWorkSchemeService {

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private ModelBomBiz modelBomBiz;
    @Resource
    private ModelPartBiz modelPartBiz;
    @Resource
    private ModelWorkshopCourseBiz modelWorkshopCourseBiz;
    @Resource
    private ModelWorkshopTimeBiz modelWorkshopTimeBiz;

    @Resource
    private ModelWorkshopAllocationBiz modelWorkshopAllocationBiz;

    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private DataMaterialClient dataMaterialClient;
    @Resource
    private DataMaterialClassifyClient dataMaterialClassifyClient;
    @Resource
    private ModelAnalysisBiz analysisBiz;
    @Resource
    private ModelAnalysisProcessBiz analysisProcessBiz;

    @Resource
    private MessagePushServce messagePushServce;


    @Resource
    private AccountRoleClient accountRoleClient;

    @Resource
    private AccountUserRoleClient accountUserRoleClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private MessageClient messageClient;

    @Resource
    private CommonLogic commonLogic;

    private final String OVERSEAS = "海外";
    private static final List<Character> REPLACEMENT_LETTERS = Arrays.asList('A', 'B', 'C', 'D');

    @Override
    public ModelWorkSchemeViewDto queryNewWorkSchemeById(String id) {
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(id);

        //加工方案主数据-组装时间和表头
        ModelWorkSchemeViewDto modelWorkSchemeViewDto = ModelWorkSchemeMapper.INSTANCE.entity2ViewDto(modelWorkScheme);
        Model model = modelBiz.queryById(modelWorkScheme.getModelId());
        modelWorkSchemeViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        modelWorkSchemeViewDto.setMainFabricName(model.getMainFabricName());


        //裁片标题字段长度(默认1个)
        List<ObjectNode> dataList = new ArrayList<>();
        AtomicInteger partTitleSize = new AtomicInteger(0);
        getPartTitleSize(id, modelWorkScheme, partTitleSize, dataList, null);

        //标题
        List<ObjectNode> columnNodeList = getCourseColumnList(partTitleSize, true, true);


        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("columnList", columnNodeList);
        returnNode.putPOJO("dataList", dataList);

//
//        //处理表头和时间
//        //表头  ---> 受限前端组件问题
//        List<ObjectNode> columnsA = new ArrayList<>();
//        List<ObjectNode> columnsB = new ArrayList<>();
//        //时间
//        ObjectNode dateTimeNode = JsonUtils.createJson();
//        handleColumnAndTimeNew(modelWorkScheme, columnsA, columnsB, dateTimeNode);
//
//        //处理裁片->工段 流向
//        List<ObjectNode> partCourseList = new ArrayList<>();
//        handleCourse(modelWorkScheme, partCourseList, false);
//
//        //返回数据
//        ObjectNode courseNode = JsonUtils.createJson();
//        courseNode.putPOJO("columnA", columnsA);
//        courseNode.putPOJO("columnB", columnsB);
//        courseNode.putPOJO("dateTime", Collections.singletonList(dateTimeNode));
//        courseNode.putPOJO("partCourseList", partCourseList);

        modelWorkSchemeViewDto.setWorkshopCourseAndTimeObject(returnNode);

        return modelWorkSchemeViewDto;
    }


    @Override
    public DynamicTableTitleVo queryWorkSchemeTitleById(String id) {
        DataWorkshopQueryDto build = DataWorkshopQueryDto.builder()
                .workshopPhase(0)
                .build();
        build.setSortColumn("+sort");
        List<DataWorkshopViewDto> allWorkshopList = dataWorkshopClient.queryList(build);
        List<ModelWorkshopCourse> modelWorkshops = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder()
                .modelId(id)
                .status(true)
                .build());
        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.list(new LambdaQueryWrapper<ModelWorkshopTime>()
                .eq(ModelWorkshopTime::getModelId, id)
                .isNotNull(ModelWorkshopTime::getSelectTime));
        List<ColumnsDTO> columnsList = new ArrayList<>();
        TableConfigDTO vo = TableConfigDTO.builder()
                .isHideOperation(true)
                .isHidePagination(true)
                .rowKey(id)
                .columns(columnsList)
                .build();
        columnsList.add(ColumnsDTO.builder().title("裁片名称").dataIndex("part_name").build());
        columnsList.add(ColumnsDTO.builder().title("布种名称").dataIndex("part_code").build());
        for (DataWorkshopViewDto dataWorkshopViewDto : allWorkshopList) {
            List<ChildrenDTO> childrenList = new ArrayList<>();
            ChildrenDTO childrenDTO = ChildrenDTO.builder()
                    .dataIndex(dataWorkshopViewDto.getCode())
                    .key(dataWorkshopViewDto.getId())
                    .title("")
                    .build();
            if (dataWorkshopViewDto.getCurrencyStatus()) {
                ModelWorkshopCourse workshopCourse = modelWorkshops.stream().filter(s -> s.getDataWorkshopId().equals(dataWorkshopViewDto.getId()))
                        .findFirst().orElse(null);
                //没设置就代表不需要这个工段
                if (workshopCourse == null || !workshopCourse.getStatus()) {
                    continue;
                }
                ModelWorkshopTime workshopTime = modelWorkshopTimes.stream()
                        .filter(s -> s.getDataWorkshopId().equals(dataWorkshopViewDto.getId()))
                        .findFirst().orElse(null);
                if (workshopTime != null && workshopTime.getSelectTime() != null) {
                    childrenDTO.setTitle(workshopTime.getSelectTime().format(DateTimeFormatter.ofPattern("MM月dd日")));
                }
            }

            childrenList.add(childrenDTO);
            ColumnsDTO column = ColumnsDTO.builder()
                    .title(dataWorkshopViewDto.getName())
                    .children(childrenList)
                    .build();
            columnsList.add(column);
        }
        return DynamicTableTitleVo.builder().tableConfig(vo).build();
    }

    /**
     * 保存加工方案
     *
     * @param addDto
     * @return
     */
    @Override
    public Boolean saveWorkScheme(ModelWorkSchemeAddDto addDto) {
        //1、加工方案获取数据
        String modelId = addDto.getStyleId();
        //校验加工方案是否重复
        Model model = modelBiz.queryById(modelId);
        if (!model.getSuitFlag()) {
            //校验款号是否重复
            //校验是不是已被选过
            List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().eqModelId(modelId).build());
            if (CollUtil.isNotEmpty(modelWorkSchemes)) {
                throw new ServiceException("当前款式已被选择过不可重复选择");
            }

        } else {
            List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().suit(addDto.getSuit()).eqModelId(modelId).build());
            if (CollUtil.isNotEmpty(modelWorkSchemes)) {
                throw new ServiceException("当前套装标识已生成过加工方案");
            }
        }

        Integer orderNum = addDto.getOrderNum();
        LocalDate releaseTimeDate = addDto.getReleaseTime();
        String corpNote = addDto.getCorpNote();

        //新增加工方案
        ModelWorkSchemeAddDto modelWorkSchemeAddDto = ModelWorkSchemeAddDto.builder().build();
        modelWorkSchemeAddDto.setModelId(modelId);
        modelWorkSchemeAddDto.setOrderNum(orderNum);
        modelWorkSchemeAddDto.setReleaseTime(releaseTimeDate);
        modelWorkSchemeAddDto.setCorpNote(corpNote);
        modelWorkSchemeAddDto.setModelCode(model.getModelCode());
        modelWorkSchemeAddDto.setStyleClassifyId(model.getStyleClassifyId());
        modelWorkSchemeAddDto.setStyleClassifyName(model.getStyleClassifyName());
        String workSchemeId = modelWorkSchemeBiz.add(modelWorkSchemeAddDto);


        //2、拆分流向时间+流向
        Object workshopCourseAndTimeObject = addDto.getWorkshopCourseAndTimeObject();

        handleSaveOrUpdate(workSchemeId, modelId, workshopCourseAndTimeObject);

        return StrUtil.isNotBlank(workSchemeId);
    }

    /**
     * 修改加工方案
     *
     * @param modifyDto
     * @return
     */
    @Override
    public Boolean modifyWorkScheme(ModelWorkSchemeModifyDto modifyDto) {
        //主数据
        Boolean updateFlag = modelWorkSchemeBiz.update(modifyDto);
        String workSchemeId = modifyDto.getId();
        String modelId = modifyDto.getModelId();

        //校验是不是已被选过
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelId).build());
        if (ObjectUtil.isNotEmpty(modelWorkScheme) && !modelWorkScheme.getId().equals(modifyDto.getId())) {
            throw new ServiceException("当前款式已被选择过不可重复选择");
        }

        List<String> courseIdList = new ArrayList<>();
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().eqModelId(modelId).eqWorkSchemeId(workSchemeId).build());
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            courseIdList = modelWorkshopCourses.stream().map(ModelWorkshopCourse::getId).toList();
        }

        List<String> timeIdList = new ArrayList<>();

        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().eqModelId(modelId).eqWorkSchemeId(workSchemeId).build());
        if (CollUtil.isNotEmpty(modelWorkshopTimes)) {
            timeIdList = modelWorkshopTimes.stream().map(ModelWorkshopTime::getId).toList();
        }

        //2、拆分流向时间+流向
        Object workshopCourseAndTimeObject = modifyDto.getWorkshopCourseAndTimeObject();

        //处理保存或新增加工方案时间和流向
        handleSaveOrUpdate(workSchemeId, modelId, workshopCourseAndTimeObject);

        //删除历史数据
        if (CollUtil.isNotEmpty(courseIdList)) {
            modelWorkshopCourseBiz.removeBatchByIds(courseIdList);
        }
        if (CollUtil.isNotEmpty(timeIdList)) {
            modelWorkshopTimeBiz.removeBatchByIds(timeIdList);
        }

        return updateFlag;
    }


    /**
     * 删除对应款式加工方案
     *
     * @param workSchemeId
     * @return
     */
    @Override
    public Boolean deleteWorkScheme(String workSchemeId) {

        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().eqWorkSchemeId(workSchemeId).build());
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            List<String> coursesId = modelWorkshopCourses.stream().map(ModelWorkshopCourse::getId).toList();
//            modelWorkshopCourseBiz.removeBatchByIds(coursesId);
            UpdateWrapper<ModelWorkshopCourse> updateWrapper = new UpdateWrapper<>();
            updateWrapper.set("updater",LoginHelper.getUserId());
            updateWrapper.set("update_time",LocalDateTime.now());
            updateWrapper.set("del_flag",Boolean.TRUE);
            updateWrapper.set("update_name",LoginHelper.getNickname());
            updateWrapper.in("id",coursesId);

            modelWorkshopCourseBiz.update(updateWrapper);
        }

        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().eqWorkSchemeId(workSchemeId).build());
        if (CollUtil.isNotEmpty(modelWorkshopTimes)) {
            List<String> timeId = modelWorkshopTimes.stream().map(ModelWorkshopTime::getId).toList();
            modelWorkshopTimeBiz.removeBatchByIds(timeId);
        }

        List<ModelWorkshopAllocation> modelWorkshopAllocations = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(workSchemeId).build());
        if (CollUtil.isNotEmpty(modelWorkshopAllocations)) {
            List<String> allocationIdList = modelWorkshopAllocations.stream().map(ModelWorkshopAllocation::getId).toList();
            modelWorkshopAllocationBiz.removeBatchByIds(allocationIdList);
        }


        return modelWorkSchemeBiz.delete(workSchemeId);
    }


    /**
     * 0.3.4-生成-加工方案
     *
     * @param addDto 新增参数
     * @return
     */
    @Override
    public Boolean saveWorkSchemeAllocation(ModelWorkSchemeAddDto addDto) {

        if (StrUtil.isBlank(addDto.getSuit())) {
            addDto.setSuit("");
        }

        //1、加工方案获取数据
        String modelId = addDto.getStyleId();
        //校验是不是已被选过
        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder()
                .suit(addDto.getSuit()).eqModelId(modelId).build());
        if (CollUtil.isNotEmpty(modelWorkSchemes)) {
            throw new ServiceException("当前款式" + addDto.getSuit() + "已被选择过不可重复选择");
        }


        //
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().suit(addDto.getSuit()).modelId(modelId).build());
        if (CollUtil.isEmpty(modelPartList)) {
            throw new ServiceException("款式没有维护" + addDto.getSuit() + "裁片信息");
        }


        Integer orderNum = addDto.getOrderNum();
        LocalDate releaseTimeDate = addDto.getReleaseTime();
        String corpNote = addDto.getCorpNote();

        //新增加工方案
        ModelWorkSchemeAddDto modelWorkSchemeAddDto = ModelWorkSchemeAddDto.builder().build();
        modelWorkSchemeAddDto.setModelId(modelId);
        modelWorkSchemeAddDto.setOrderNum(orderNum);
        modelWorkSchemeAddDto.setReleaseTime(releaseTimeDate);
        modelWorkSchemeAddDto.setCorpNote(corpNote);
        Model model = modelBiz.queryById(modelId);


        modelWorkSchemeAddDto.setModelCode(model.getModelCode());
        modelWorkSchemeAddDto.setStyleClassifyId(model.getStyleClassifyId());
        modelWorkSchemeAddDto.setStyleClassifyName(model.getStyleClassifyName());
        modelWorkSchemeAddDto.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
        if (model.getSuitFlag() && StrUtil.isBlank(addDto.getSuit())) {
            throw new ServiceException("当前款式是套装,套装标识不能为空");
        }
        modelWorkSchemeAddDto.setSuit(addDto.getSuit());
        String workSchemeId = modelWorkSchemeBiz.add(modelWorkSchemeAddDto);


        //2、裁片流向任务责任人分配
        //可能需要多循环一次，不确定前端能否拿到所有的数据,所以后端自己拿了

        List<String> dataWorkshopIdList = new ArrayList<>();
        List<String> accountUserIdList = new ArrayList<>();

        //taskAllocationJson
        JSONObject workshopCourseAllocationObject = JSONUtil.parseObj(addDto.getWorkshopCourseAllocationObject());
        JSONArray allocationList = workshopCourseAllocationObject.getJSONArray("taskAllocation");
        if (CollUtil.isEmpty(allocationList)) {
            throw new ServiceException("没有任务分配数据");
        }

        List<ModelWorkshopAllocationAddDto> allocationAddDtoList = getAddDtos(allocationList, accountUserIdList, modelId, workSchemeId, dataWorkshopIdList);


        Map<String, AccountUserViewDto> userViewDtoMap = new HashMap<>();
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.getAllInfo(accountUserIdList);
        if (CollUtil.isNotEmpty(accountUserViewDtos)) {
//            throw new ServiceException("选择的用户数据查不到数据");
            userViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }


        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());
        if (CollUtil.isEmpty(dataWorkshopViewDtos)) {
            throw new ServiceException("工段流向异常");
        }
        Map<String, DataWorkshopViewDto> workshopViewDtoMap = dataWorkshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));

        List<ModelWorkshopCourseAddDto> courseAddDtos = new ArrayList<>();
        List<ModelWorkshopTimeAddDto> timeAddDtos = new ArrayList<>();


        int sort = 1;
        for (ModelWorkshopAllocationAddDto allocationAddDto : allocationAddDtoList) {

            //1、加工方案分配
            if (StrUtil.isNotBlank(allocationAddDto.getAccountUserId())) {
                AccountUserViewDto accountUserViewDto = userViewDtoMap.get(allocationAddDto.getAccountUserId());
                if (accountUserViewDto != null) {
                    allocationAddDto.setAccountUserName(accountUserViewDto.getName());
                }
            }


            //工段id为空的 或者是包装备注返回 ----> 其实就是包装备注不做为流向处理
            if (StrUtil.isBlank(allocationAddDto.getDataWorkshopId()) || allocationAddDto.getType() == 2) {

                continue;
            }


            DataWorkshopViewDto dataWorkshopViewDto = workshopViewDtoMap.get(allocationAddDto.getDataWorkshopId());
            allocationAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
            allocationAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());

            //2、加工方案流向
            List<ModelWorkshopCourseAddDto> workshopCourseAddDtos = modelPartList.stream().map(m -> {
                ModelWorkshopCourseAddDto courseAddDto = ModelWorkshopCourseAddDto.builder().build();
                courseAddDto.setPartCode(m.getPartCode());
                courseAddDto.setPartName(m.getPartName());
                courseAddDto.setModelPartId(m.getId());
//                courseAddDto.setPackageMemo(packageMemo);
                courseAddDto.setWorkSchemeId(workSchemeId);
                courseAddDto.setModelId(modelId);
                //裁片流向开关先默认关闭
                courseAddDto.setStatus(Boolean.FALSE);
                courseAddDto.setDataWorkshopId(dataWorkshopViewDto.getId());
                courseAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
                courseAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());
                courseAddDto.setDataWorkshopAbbreviation(dataWorkshopViewDto.getNameAbbreviation());
                //展示打菲状态
                courseAddDto.setShowStatus(dataWorkshopViewDto.getPhilippineTicketShowStatus());
                //分配责任人
                courseAddDto.setAccountUserId(allocationAddDto.getAccountUserId());

                return courseAddDto;
            }).toList();
            courseAddDtos.addAll(workshopCourseAddDtos);

            //3、加工方案时间  ---> 注，虽然时间可以放在分配表里面、或者流向表里面，但是拿出来做个区分吧，指不定后面改成什么样子
            ModelWorkshopTimeAddDto timeAddDto = ModelWorkshopTimeAddDto.builder().build();
            timeAddDto.setWorkSchemeId(workSchemeId);
            timeAddDto.setModelId(modelId);
            //时间
            timeAddDto.setDataWorkshopId(dataWorkshopViewDto.getId());
            timeAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
            timeAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());
            timeAddDtos.add(timeAddDto);

            allocationAddDto.setSort(sort);
            sort++;
        }


        modelWorkshopAllocationBiz.batchAdd(allocationAddDtoList);

        modelWorkshopCourseBiz.batchAdd(courseAddDtos);
        modelWorkshopTimeBiz.batchAdd(timeAddDtos);


        //任务分配推送
        List<String> userIdList = allocationAddDtoList.stream().map(ModelWorkshopAllocationAddDto::getAccountUserId).distinct().toList();
        String dataWorkshopNameStr = JSON.toJSONString(allocationAddDtoList.stream().map(ModelWorkshopAllocationAddDto::getDataWorkshopName).toList());
        messagePushServce.pushMessage(model.getModelCode() + "款加工方案已分配，请及时维护,工段" + dataWorkshopNameStr, null, "加工方案任务分配", userIdList, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));

        return StrUtil.isNotBlank(workSchemeId);
    }

    private static List<ModelWorkshopAllocationAddDto> getAddDtos(JSONArray allocationList, List<String> accountUserIdList, String modelId, String workSchemeId, List<String> dataWorkshopIdList) {
        List<ModelWorkshopAllocationAddDto> allocationAddDtoList = new ArrayList<>();
        allocationList.forEach(f -> {
            JSONObject allocationJSON = JSONUtil.parseObj(f);
            //责任人
            String accountUserId = allocationJSON.getStr("accountUserId");
//            if (StrUtil.isBlank(accountUserId)) {
//                return;
//            }
            accountUserIdList.add(accountUserId);

            //类型
            Integer allocationType = allocationJSON.getInt("allocationType");
            //工段id
            String dataWorkshopId = allocationJSON.getStr("dataWorkshopId");


            ModelWorkshopAllocationAddDto allocationAddDto = ModelWorkshopAllocationAddDto.builder().build();
            allocationAddDto.setModelId(modelId);
            allocationAddDto.setWorkSchemeId(workSchemeId);
            allocationAddDto.setAccountUserId(accountUserId);

            //类型为工段的才有工段id  分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)
            if (allocationType == 1) {
                if (StrUtil.isBlank(dataWorkshopId)) {
                    throw new ServiceException("裁片流向选择工段id为空");
                }
                allocationAddDto.setDataWorkshopId(dataWorkshopId);
                dataWorkshopIdList.add(dataWorkshopId);
            } else {
                //注: 这个字段只是一个展示，全无用处
                allocationAddDto.setDataWorkshopName("包装备注");
            }
            allocationAddDto.setType(allocationType);
            //暂时先写魔法值，后面维护枚举  状态(1-待填写,2-待确认, 3-已确认,4-已拒绝)
            if (StrUtil.isBlank(accountUserId)) {
                allocationAddDto.setStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
            } else {
                allocationAddDto.setStatus(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode());
            }


//            //计划完成时间
//            if (allocationJSON.containsKey("planCompleteTime")){
//                //计划完成时间
//                LocalDateTime planCompleteTime = allocationJSON.getLocalDateTime("planCompleteTime", LocalDateTime.now());
//                allocationAddDto.setPlanCompleteTime(planCompleteTime);
//            }

            allocationAddDtoList.add(allocationAddDto);
        });
        if (CollUtil.isEmpty(allocationAddDtoList) || allocationAddDtoList.size() == 0) {
            throw new ServiceException("所有流向人员未分配");
        }
        return allocationAddDtoList;
    }


    /**
     * 0.3.4-->裁片流转完善 --> 对应用户数据
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<ModelWorkSchemeViewDto> queryUserAllocationPage(ModelWorkSchemeQueryDto queryDto) {

        //只查询自己当前的数据
        String userId = LoginHelper.getLoginUser().getUserId();

        //查询任务分配
        ModelWorkshopAllocationQueryDto allocationQueryDto = ModelWorkshopAllocationQueryDto.builder().build();
        allocationQueryDto.setEqAccountUserId(userId);

        //查询状态状态(1-完善中(待完善),2-已完善待审核(待审核) 3-已审核(已审核)
        if (queryDto.getStatus().equals(WorkSchemeStatusEnum.IMPROVING.getCode())) {
            //完善中
            allocationQueryDto.setStatus(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode());

        } else if (queryDto.getStatus().equals(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode())) {
            //待审核
            allocationQueryDto.setStatus(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode());
        } else if (queryDto.getStatus().equals(WorkSchemeStatusEnum.AUDITED.getCode())) {
            //已审核
            allocationQueryDto.setStatusList(Arrays.asList(WorkshopAllocationStatusEnum.REVIEW_FAILED.getCode(), WorkshopAllocationStatusEnum.AUDITED.getCode()));
        }

        List<ModelWorkshopAllocation> workshopAllocations = modelWorkshopAllocationBiz.queryList(allocationQueryDto);
        if (CollUtil.isEmpty(workshopAllocations)) {
            return null;
        }

        Map<String, List<ModelWorkshopAllocation>> groupMap = workshopAllocations.stream().collect(Collectors.groupingBy(ModelWorkshopAllocation::getWorkSchemeId));

        //查询加工方案主表
        List<String> workSchemeIdList = workshopAllocations.stream().map(ModelWorkshopAllocation::getWorkSchemeId).distinct().toList();
        queryDto.setIdList(workSchemeIdList);
        queryDto.setStatus(null);
        PageInfo<ModelWorkSchemeViewDto> pageInfo = modelWorkSchemeBiz.queryModelWorkSchemePage(queryDto);

        if (pageInfo == null) {
            return null;
        }

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(pageInfo.getList().stream().map(ModelWorkSchemeViewDto::getModelId).collect(Collectors.toList())).build());
        Map<String, String> modelIdAndUdClothingMap = models.stream().collect(Collectors.toMap(Model::getId, Model::getUdClothingDictionaryDetailName));


        pageInfo.getList().forEach(f -> {
            f.setUdClothingName(modelIdAndUdClothingMap.get(f.getModelId()));

            List<ModelWorkshopAllocation> modelWorkshopAllocations = groupMap.get(f.getId());
            if (CollUtil.isNotEmpty(modelWorkshopAllocations)) {
                List<ModelWorkshopAllocation> modelWorkshopAllocations1 = modelWorkshopAllocations.stream().filter(f1 -> f1.getStatus().equals(WorkshopAllocationStatusEnum.REVIEW_FAILED.getCode())).toList();
                if (CollUtil.isNotEmpty(modelWorkshopAllocations1)) {
                    String rejectReason = modelWorkshopAllocations1.stream().map(ModelWorkshopAllocation::getRejectReason).collect(Collectors.joining(","));
                    f.setRejectReason(rejectReason);
                    f.setStatusName(WorkshopAllocationStatusEnum.REVIEW_FAILED.getName());
                } else {
                    List<ModelWorkshopAllocation> modelWorkshopAllocations2 = modelWorkshopAllocations.stream().filter(f1 -> f1.getStatus().equals(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode())).toList();

                    if (CollUtil.isNotEmpty(modelWorkshopAllocations2)) {
                        f.setStatusName(WorkshopAllocationStatusEnum.WAIT_AUDIT.getName());
                    } else {
                        List<ModelWorkshopAllocation> modelWorkshopAllocations3 = modelWorkshopAllocations.stream().filter(f1 -> f1.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())).toList();
                        if (CollUtil.isNotEmpty(modelWorkshopAllocations3)) {
                            f.setStatusName(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getName());
                        } else {
                            f.setStatusName(WorkSchemeStatusEnum.getNameByCode(f.getStatus()));
                        }
                    }
                }
            } else {
                f.setStatusName(WorkSchemeStatusEnum.getNameByCode(f.getStatus()));
            }

        });

        return pageInfo;
    }


    /**
     * 0.3.4 ---> 完善裁片流转，只查询自己被分配的标题:
     *
     * @param workSchemeId 加工方案主表id
     * @return
     */
    @Override
    public Object queryWorkSchemeAllocationByWorkSchemeId(String workSchemeId) {


        //查询角色为生管专员、裁剪组长的员工(将订单创建人员带进去过滤一下)
        List<String> userIdList = new ArrayList<>();
        List<AccountRoleViewDto> list = accountRoleClient.queryList(AccountRoleQueryDto.builder().nameList(List.of(RoleEnum.CIZY.getName(), RoleEnum.CIJLRY.getName())).build());
        if (CollUtil.isNotEmpty(list)) {
            List<AccountUserRoleViewDto> userRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().roleIdList(list.stream().map(AccountRoleViewDto::getId).toList()).build());
            if (CollUtil.isNotEmpty(userRoleViewDtos)) {
                userIdList.addAll(userRoleViewDtos.stream().map(AccountUserRoleViewDto::getUserId).toList());
            }
        }

        //只查询自己当前的数据
        String userId = LoginHelper.getUserId();
        //查询加工方案主表信息
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemeId);


        //如果当前登录用户是CI不需要根据分配查询
        ModelWorkshopAllocationQueryDto workshopAllocationQueryDto = ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(workSchemeId).build();
        if (CollUtil.isEmpty(userIdList) || !userIdList.contains(userId)) {
            workshopAllocationQueryDto.setEqAccountUserId(userId);
        }


        //按照条件  加工方案主表+分配id  查询被分配任务
        workshopAllocationQueryDto.setNeStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
        List<ModelWorkshopAllocation> workshopAllocations = modelWorkshopAllocationBiz.queryList(workshopAllocationQueryDto);

        if (CollUtil.isEmpty(workshopAllocations)) {
            throw new ServiceException("当前用户未分配任务");
        }

        //处理加工方案模板
        return handleWorkSchemeTemplate(modelWorkScheme, workshopAllocations);
    }


    /**
     * 处理加工方案模板
     *
     * @param modelWorkScheme
     * @param workshopAllocations
     * @return
     */
    public ObjectNode handleWorkSchemeTemplate(ModelWorkScheme modelWorkScheme, List<ModelWorkshopAllocation> workshopAllocations) {
        //返回数据
        ObjectNode courseNode = JsonUtils.createJson();
        //工段列表
        List<String> dataWorkshopIdList = new ArrayList<>();

        //过滤数据  ---> 任务分配有两种类型  分配类型(1-工段, 2-包装备注 --> type=2,工段相关的数据为空)
        workshopAllocations.forEach(f -> {
            Integer type = f.getType();
            if (type == 1) {
                dataWorkshopIdList.add(f.getDataWorkshopId());
            }
        });


        //处理查询 标题和时间信息
        handleColumnAndDateTime(modelWorkScheme, courseNode, dataWorkshopIdList);


        List<ObjectNode> partCourseList = new ArrayList<>();
        //处理分配的流向信息
        handleAllocationCourse(courseNode, modelWorkScheme, dataWorkshopIdList, partCourseList);


        List<ObjectNode> objectNodeList = workshopAllocations.stream().map(m -> JsonUtils.createJson().put("id", m.getId()).put("name", modelWorkScheme.getModelCode() + "款【" + m.getDataWorkshopName() + "】是否存在裁片流向设定")).toList();

        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("workshopAllocationList", objectNodeList);
        returnNode.putPOJO("workshopCourseAndTimeObject", courseNode);
        returnNode.put("id", modelWorkScheme.getId());
        return returnNode;
    }


    /**
     * 0.3.4 ---> 修改加工方-> 完善裁片流转
     *
     * @param modifyObj
     * @return
     */
    @Override
    public Boolean modifySaveWorkSchemeAllocation(Object modifyObj) {
        JSONObject objJson = JSONUtil.parseObj(modifyObj);
        String workSchemeId = objJson.getStr("id");

        //解析
        JSONObject courseAndTimeJson = objJson.getJSONObject("workshopCourseAndTimeObject");

        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemeId);

        //只处理自己的数据
        String userId = LoginHelper.getUserId();
        //1、处理当前分配状态   ----> 注 ：有一问题就是，完善之后还能编辑吗 ，如果填错了拒绝之后还能再填吗 ---> 目前就是只要 审核通过就不能编辑
        //做兼容:只查询工段数据(包装备注历史的数据不查)
        List<ModelWorkshopAllocation> modelWorkshopAllocations = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(workSchemeId).eqAccountUserId(userId).build());

        List<ModelWorkshopAllocation> workshopAllocations = modelWorkshopAllocations.stream().filter(f -> f.getAccountUserId().equals(userId)).toList();

        if (CollUtil.isEmpty(workshopAllocations)) {
            throw new ServiceException("当前用户未分配任务,处理失败");
        }

        AtomicBoolean allStatsWaitAudit = new AtomicBoolean(false);

        List<ModelWorkshopAllocation> workshopAllocationList = workshopAllocations.stream().filter(f -> f.getStatus().equals(WorkshopAllocationStatusEnum.AUDITED.getCode())).toList();
        if (CollUtil.isNotEmpty(workshopAllocationList) && workshopAllocationList.size() == modelWorkshopAllocations.size()) {
            throw new ServiceException("全部都是已审核通过的数据不能更新");
        }

        modelWorkshopAllocations.forEach(f -> {
            if (f.getAccountUserId().equals(userId)) {
                if (!f.getStatus().equals(WorkshopAllocationStatusEnum.AUDITED.getCode())) {
                    //只要点击保存就是待审核
                    f.setStatus(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode());
                    //完善时间
                    f.setPerfectTime(LocalDateTime.now());
                }
            }
            //所有状态都不是待完善的
//            if (!f.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())) {
//                allStatsWaitAudit.set(true);
//            } else {
//                allStatsWaitAudit.set(false);
//            }
        });

        modelWorkshopAllocationBiz.updateBatchById(workshopAllocations);

        // 反查分配表的信息更新加工方案主表的状态
        reverseCheckUpdateStatus(modelWorkScheme);

        //2、过滤解析表头数据
        //表头 ----> 从标题表头提取有用的信息
        JSONArray columnArray = getJsonArray(courseAndTimeJson);
        List<String> dataIndexList = new ArrayList<>(columnArray.size() - 2);
        //包装备注
        boolean isPackageMemo = false;

        //将表头需要保存的标准工段拆分出来 --> 方便给加工方案时间、加工方案流向转换
        for (Object columnObj : columnArray) {
            isPackageMemo = isPackageMemo(columnObj, isPackageMemo, dataIndexList);
        }

        //表头数据是否完善
        if (CollUtil.isEmpty(dataIndexList) && !isPackageMemo) {
            throw new ServiceException("表头包装备注和工段都是空的");
        }


        //3、流向时间 处理  ---> dataIndexList 不是空的说明有分配对应的工段
        if (CollUtil.isNotEmpty(dataIndexList) && dataIndexList.size() > 0) {
            handleData(modelWorkScheme, dataIndexList, courseAndTimeJson);
        }


        //4、查询需要更新的流向数据---加工方案流向处理
        ModelWorkshopCourseQueryDto courseQueryDto = getWorkshopCourseQueryDto(modelWorkScheme, isPackageMemo, userId, workshopAllocations);
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);

        if (CollUtil.isEmpty(modelWorkshopCourses)) {
            throw new ServiceException("找不到当前用户负责的裁片流向");
        }


        Map<String, List<ModelWorkshopCourse>> modelPartIdGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(ModelWorkshopCourse::getModelPartId));
        JSONArray partCourseList = courseAndTimeJson.getJSONArray("partCourseList");

        for (Object partCourseObj : partCourseList) {
            handleData(partCourseObj, modelPartIdGroup, isPackageMemo);
        }
        modelWorkshopCourseBiz.updateBatchById(modelWorkshopCourses);


        //任务分配推送
//        List<String> userIdList = allocationAddDtoList.stream().map(ModelWorkshopAllocationAddDto::getAccountUserId).distinct().toList();
//        String dataWorkshopNameStr = JSON.toJSONString(modelWorkshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopName).toList());
//
//        messagePushServce.pushMessage(modelWorkScheme.getModelCode() + "款,工段" + dataWorkshopNameStr + "已全部维护完毕，请进入系统进行审核确认", List.of(RoleEnum.CIZY.getName(), RoleEnum.CIJLRY.getName()), "裁片流向完善审核", List.of(userId), List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));


        return true;
    }

    private void reverseCheckUpdateStatus(ModelWorkScheme modelWorkScheme) {
        //完善中： 各工段只要有一个状态为待完善
        //已完善待审核： 各工段不存在待完善状态，且其中一个为待审核
        //已审核： 各工段不存在待完善和待审核
        List<ModelWorkshopAllocation> modelWorkshopAllocationList =
                modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(modelWorkScheme.getId()).build());
        if (CollUtil.isNotEmpty(modelWorkshopAllocationList)) {
            // 过滤出状态为待完善的
            int tobBeImproveSize = modelWorkshopAllocationList.stream().filter(f -> f.getStatus().equals(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode()) &&
                    !f.getStatus().equals(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode())).toList().size();
            // 过滤出状态为待审核的
            int waitAuditSize = modelWorkshopAllocationList.stream().filter(f -> f.getStatus().equals(WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode()) &&
                    !f.getStatus().equals(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode())).toList().size();
            //更新数据 ---> 更新加工方案主表的状态
            if (tobBeImproveSize == 0 && waitAuditSize > 0) {
                modelWorkScheme.setStatus(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode());

                // 已完善待审核 推送消息
                String dataWorkshopNameStr = JSON.toJSONString(modelWorkshopAllocationList.stream().map(ModelWorkshopAllocation::getDataWorkshopName).toList());
                messagePushServce.pushMessage(modelWorkScheme.getModelCode() + "款,工段" + dataWorkshopNameStr + "已全部维护完毕，请进入系统进行审核确认", null, "裁片流向完善审核", List.of(modelWorkScheme.getCreator()), List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
            } else if (tobBeImproveSize == 0 && waitAuditSize == 0) {
                modelWorkScheme.setStatus(WorkSchemeStatusEnum.AUDITED.getCode());
            }
            modelWorkSchemeBiz.updateById(modelWorkScheme);
        }
    }

    private static ModelWorkshopCourseQueryDto getWorkshopCourseQueryDto(ModelWorkScheme modelWorkScheme, boolean isPackageMemo, String userId, List<ModelWorkshopAllocation> workshopAllocations) {
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().build();
        courseQueryDto.setEqModelId(modelWorkScheme.getModelId());
        courseQueryDto.setEqWorkSchemeId(modelWorkScheme.getId());


        //当前查询条件说明 ---> 如果有包装备注的，查询全部数据，如果没有包装备注查询部分工段即可
        //包装备注就查询全部的数据
        if (!isPackageMemo) {
            courseQueryDto.setAccountUserId(userId);
//            courseQueryDto.setDataWorkshopCodeList(dataIndexList);

            //工段列表
            List<String> dataWorkshopIdList = workshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).filter(StrUtil::isNotBlank).distinct().toList();
            if (CollUtil.isNotEmpty(dataWorkshopIdList) && dataWorkshopIdList.size() > 0) {
                courseQueryDto.setDataWorkshopIdList(dataWorkshopIdList);
            }
        }
        return courseQueryDto;
    }

    private static JSONArray getJsonArray(JSONObject courseAndTimeJson) {
        JSONArray columnA = courseAndTimeJson.getJSONArray("columnA");
        JSONArray columnB = courseAndTimeJson.getJSONArray("columnB");
        JSONArray columnArray = new JSONArray();

        if (columnA == null && columnB == null) {
            throw new ServiceException("标题全部为空");
        }
        if (columnA != null) {
            columnArray.addAll(columnA);
        }
        if (columnB != null) {
            columnArray.addAll(columnB);
        }
        return columnArray;
    }

    private static void handleData(Object partCourseObj, Map<String, List<ModelWorkshopCourse>> modelPartIdGroup, boolean isPackageMemo) {
        JSONObject partCourseJson = JSONUtil.parseObj(partCourseObj);

        //冗余款式裁片主键
        String modelPartId = partCourseJson.getStr("modelPartId");

        List<ModelWorkshopCourse> workshopCourseList = modelPartIdGroup.get(modelPartId);

        //直接编辑全部流向就行
        for (ModelWorkshopCourse modelWorkshopCourse : workshopCourseList) {
            //只有包装备注才会全部更新
            if (isPackageMemo) {
                String packageMemo = partCourseJson.getStr("packageMemo");
                modelWorkshopCourse.setPackageMemo(packageMemo);
            }
            Boolean courseJsonBool = partCourseJson.getBool(modelWorkshopCourse.getDataWorkshopCode());
            modelWorkshopCourse.setStatus(courseJsonBool);
        }
    }

    private void handleData(ModelWorkScheme modelWorkScheme, List<String> dataIndexList, JSONObject courseAndTimeJson) {
        ModelWorkshopTimeQueryDto timeQueryDto = ModelWorkshopTimeQueryDto.builder().build();
        timeQueryDto.setEqModelId(modelWorkScheme.getModelId());
        timeQueryDto.setEqWorkSchemeId(modelWorkScheme.getId());
        timeQueryDto.setDataWorkshopCodeList(dataIndexList);

        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(timeQueryDto);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);
        if (CollUtil.isNotEmpty(modelWorkshopTimes)) {

            Map<String, ModelWorkshopTime> workshopTimeMap = modelWorkshopTimes.stream().collect(Collectors.toMap(ModelWorkshopTime::getDataWorkshopCode, Function.identity()));

            //  dateTimeArray -->   [{"标题的:dataIndex":"时间"}]
            JSONArray dateTimeArray = courseAndTimeJson.getJSONArray("dateTime");
            //匹配对应的修改信息
            for (Object dateTimeObj : dateTimeArray) {
                JSONObject dateTimeJson = JSONUtil.parseObj(dateTimeObj);
                for (Map.Entry<String, Object> entry : dateTimeJson.entrySet()) {

                    ModelWorkshopTime modelWorkshopTime = workshopTimeMap.get(entry.getKey());

                    String dateTimeStr = entry.getValue().toString();
                    if (StrUtil.isNotBlank(dateTimeStr)) {
                        LocalDate localDate = LocalDate.parse(dateTimeStr, dateTimeFormatter);
                        modelWorkshopTime.setSelectTime(localDate);
                    }
                }
            }
            //批量修改时间数据--->
            modelWorkshopTimeBiz.updateBatchById(modelWorkshopTimes);
        }
    }

    private static boolean isPackageMemo(Object columnObj, boolean isPackageMemo, List<String> dataIndexList) {
        JSONObject columnJson = JSONUtil.parseObj(columnObj);
        //标题 dataIndex
        String dataIndex = columnJson.getStr("dataIndex");
        if ("partName".equals(dataIndex)
                || "partCode".equals(dataIndex)) {
            return isPackageMemo;
        }
        if ("packageMemo".equals(dataIndex)) {
            isPackageMemo = true;
        } else {
            //工段
//                String dataWorkshopId = columnJson.getStr("dataWorkshopId");
            dataIndexList.add(dataIndex);
        }
        return isPackageMemo;
    }

    /**
     * {
     * "id":"",
     * "materialType":"ZF01" 面料 或者 “ZF02” 辅料
     * }
     *
     * @param objectNode
     * @return
     */
    @Override
    public Object queryModelBomMaterialCodeByWorkSchemeId(ObjectNode objectNode) {

        if (!objectNode.has("id") || !objectNode.has("materialType")) {
            throw new ServiceException("参数错误");
        }

        String workSchemeId = objectNode.get("id").asText();
        String materialType = objectNode.get("materialType").asText();

        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemeId);


        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelWorkScheme.getModelId()).build());

        if (CollUtil.isEmpty(modelBomList)) {
            return null;
        }
        List<String> materialIdList = modelBomList.stream().map(ModelBom::getMaterialId).toList();
        Map<String, List<ModelBom>> materialIdGroup = modelBomList.stream().collect(Collectors.groupingBy(ModelBom::getMaterialId));

        List<DataMaterialViewDto> dataMaterialViewDtos = dataMaterialClient.queryList(DataMaterialQueryDto.builder().idList(materialIdList).build());

        List<DataMaterialViewDto> materialViewDtos = new ArrayList<>();


        if (materialType.equals(MaterialType.ZF01.getCode()) && CollUtil.isNotEmpty(dataMaterialViewDtos)) {
            //面料
            DataMaterialClassifyViewDto zf001 = dataMaterialClassifyClient.queryByModel(DataMaterialClassifyQueryDto.builder().eqCode(MaterialType.ZF01.getCode()).build());
            materialViewDtos = dataMaterialViewDtos.stream().filter(f -> zf001.getId().equals(f.getBigCategory())).toList();

        } else if (materialType.equals(MaterialType.ZF02.getCode()) && CollUtil.isNotEmpty(dataMaterialViewDtos)) {
            //辅料
            DataMaterialClassifyViewDto zf002 = dataMaterialClassifyClient.queryByModel(DataMaterialClassifyQueryDto.builder().eqCode(MaterialType.ZF02.getCode()).build());
            materialViewDtos = dataMaterialViewDtos.stream().filter(f -> zf002.getId().equals(f.getBigCategory())).toList();
        }

        if (CollUtil.isEmpty(materialViewDtos)) {
            return null;
        }
        List<String> materialIds = materialViewDtos.stream().map(DataMaterialViewDto::getId).toList();
        List<ObjectNode> objectNodes = new ArrayList<>();
        modelBomList.forEach(f -> {
            if (materialIds.contains(f.getMaterialId())) {
                ObjectNode jsonNodes = JsonUtils.createJson();
                //材料编码
                jsonNodes.put("materialCode", f.getMaterialCode());
                //材料名称
                jsonNodes.put("materialName", f.getMaterialName());
                jsonNodes.put("partCode", f.getPartCode());
                objectNodes.add(jsonNodes);
            }
        });

        return objectNodes;
    }

    /**
     * 加工方案流向导出
     *
     * @param schemeQueryDto
     * @param response
     */
    @Override
    public void exportWorkScheme(ModelWorkSchemeQueryDto schemeQueryDto, HttpServletResponse response) {
        //校验
        if (StrUtil.isBlank(schemeQueryDto.getId())) {
            throw new ServiceException("加工方案主表信息未传");
        }
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(schemeQueryDto.getId());
        schemeQueryDto.setModelId(modelWorkScheme.getModelId());


        //裁片标题字段长度(默认1个)
        List<ObjectNode> dataList = new ArrayList<>();
        AtomicInteger partTitleSize = new AtomicInteger(0);
        getPartTitleSize(schemeQueryDto.getId(), modelWorkScheme, partTitleSize, dataList, null);

        List<Map<String, Object>> datas = new LinkedList<>();
        dataList.forEach(f -> {
            HashMap<String, Object> hashMap = new HashMap<>();
            datas.add(hashMap);
            Iterator<Map.Entry<String, JsonNode>> fields = f.fields();
            while (fields.hasNext()) {
                Map.Entry<String, JsonNode> next = fields.next();
                String key = next.getKey();
                String value = next.getValue().asText();
                hashMap.put(key, value);
            }
        });


        //可变动态导出
        List<ExcelExportEntity> headList = new ArrayList<ExcelExportEntity>();
        ExcelExportEntity colEntity1 = new ExcelExportEntity("裁片流向", "dataWorkshopName");
        colEntity1.setNeedMerge(false);
        headList.add(colEntity1);

        ExcelExportEntity colEntity2 = new ExcelExportEntity("维护时间", "dateTime");
        colEntity2.setNeedMerge(false);

        headList.add(colEntity2);


        for (int i = 0; i < partTitleSize.get(); i++) {
            ExcelExportEntity colEntityN = new ExcelExportEntity("裁片", "part" + i);
            colEntityN.setNeedMerge(true);
            headList.add(colEntityN);
        }
        ExcelExportEntity colEntity3 = new ExcelExportEntity("审核时间", "confirmTime");
        colEntity3.setNeedMerge(false);
        headList.add(colEntity3);


        try {
            ExportParams exportParams = new ExportParams(modelWorkScheme.getModelCode() + "-裁片流向", "裁片流向");
            Workbook workbook = ExcelExportUtil.exportExcel(exportParams, headList, datas);
            // 设置响应头
            String fileName = "裁片流向导出" + System.currentTimeMillis() + ".xls";
            response.setHeader("content-Type", "application/vnd.ms-excel;charset=UTF-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, "utf-8"));
            // 写入到流中
            ServletOutputStream outputStream = response.getOutputStream();

//            FileOutputStream fileOutputStream = new FileOutputStream("E:\\fileZip\\test.xls");
            workbook.write(outputStream);
            workbook.close();
            outputStream.close();
        } catch (Exception e) {
            try {
                response.setHeader("Content-type", "text/html;charset=UTF-8");
                response.setCharacterEncoding("UTF-8");
                PrintWriter pw = response.getWriter();
                pw.write("导出文件异常！");
            } catch (IOException ex) {
            }

        }


    }


    /**
     * 处理查询 标题和时间信息
     *
     * @param modelWorkScheme
     * @param dataWorkshopIdList
     */
    private void handleColumnAndDateTime(ModelWorkScheme modelWorkScheme, ObjectNode courseNode, List<String> dataWorkshopIdList/*, AtomicBoolean isPackageMemo*/) {
        //表头
        List<ObjectNode> columnsA = new ArrayList<>();
        List<ObjectNode> columnsB = new ArrayList<>();


        //如果工段为空则说明 只分配了  包装备注
        if (CollUtil.isEmpty(dataWorkshopIdList)) {
            ObjectNode columnNode = JsonUtils.createJson();
            columnNode.put("title", "裁片名称");
            columnNode.put("dataIndex", "partName");
            columnsA.add(columnNode);
            columnNode = JsonUtils.createJson();
            columnNode.put("title", "布种名称");
            columnNode.put("dataIndex", "partCode");
            columnsA.add(columnNode);
            courseNode.putPOJO("columnA", columnsA);

        } else {
            //查询时间和 是否存在包装备注
            //时间
            ObjectNode dateTimeNode = JsonUtils.createJson();
            ModelWorkshopTimeQueryDto timeQueryDto = ModelWorkshopTimeQueryDto.builder().build();
            timeQueryDto.setEqWorkSchemeId(modelWorkScheme.getId());
            timeQueryDto.setEqModelId(modelWorkScheme.getModelId());
            timeQueryDto.setDataWorkshopIdList(dataWorkshopIdList);


            //加工方案时间
            List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(timeQueryDto);
            if (CollUtil.isEmpty(modelWorkshopTimes)) {
                throw new ServiceException("获取不到工段时间设置：workSchemeId:" + modelWorkScheme.getId());
            }
            Map<String, ModelWorkshopTime> workshopTimeMap = modelWorkshopTimes.stream().collect(Collectors.toMap(ModelWorkshopTime::getDataWorkshopId, Function.identity(), (v1, v2) -> v2));

            ObjectNode columnNode = JsonUtils.createJson();
            columnNode.put("title", "裁片名称");
            columnNode.put("dataIndex", "partName");
            columnsA.add(columnNode);
            columnNode = JsonUtils.createJson();
            columnNode.put("title", "布种名称");
            columnNode.put("dataIndex", "partCode");
            columnsA.add(columnNode);

            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);

            DataWorkshopQueryDto workshopQueryDto = DataWorkshopQueryDto.builder().build();
            workshopQueryDto.setSortColumn("+sort");
            workshopQueryDto.setIdList(dataWorkshopIdList);
            //按照基础数据的工段排序，否则会乱序
            List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(workshopQueryDto);
            if (CollUtil.isNotEmpty(workshopViewDtos)) {
                workshopViewDtos.forEach(f -> {
                    if (!workshopTimeMap.containsKey(f.getId())) {
                        return;
                    }
                    ModelWorkshopTime modelWorkshopTime = workshopTimeMap.get(f.getId());

                    ObjectNode objectNode = JsonUtils.createJson();
                    objectNode.put("title", modelWorkshopTime.getDataWorkshopName());
                    objectNode.put("dataIndex", modelWorkshopTime.getDataWorkshopCode());
                    objectNode.put("dataWorkshopId", modelWorkshopTime.getDataWorkshopId());
                    columnsB.add(objectNode);

                    String selectTime = "";
                    if (modelWorkshopTime.getSelectTime() != null) {
                        selectTime = modelWorkshopTime.getSelectTime().format(dateTimeFormatter);
                    }
                    dateTimeNode.put(modelWorkshopTime.getDataWorkshopCode(), selectTime);
                });
            }

          /*  //组装表头数据 + 时间数据
            for (ModelWorkshopTime modelWorkshopTime : modelWorkshopTimes) {
                columnNode = JsonUtils.createJson();
                columnNode.put("title", modelWorkshopTime.getDataWorkshopName());
                columnNode.put("dataIndex", modelWorkshopTime.getDataWorkshopCode());
                columnNode.put("dataWorkshopId", modelWorkshopTime.getDataWorkshopId());
                columnsB.add(columnNode);

                String selectTime = "";
                if (modelWorkshopTime.getSelectTime() != null) {
                    selectTime = modelWorkshopTime.getSelectTime().format(dateTimeFormatter);
                }
                dateTimeNode.put(modelWorkshopTime.getDataWorkshopCode(), selectTime);
            }*/

            courseNode.putPOJO("columnA", columnsA);
            courseNode.putPOJO("columnB", columnsB);
            courseNode.putPOJO("dateTime", Collections.singletonList(dateTimeNode));
        }
    }

    /**
     * 处理分配的流向信息
     *
     * @param modelWorkScheme
     * @param dataWorkshopIdList
     * @param partCourseList
     */
    private void handleAllocationCourse(ObjectNode courseNode, ModelWorkScheme modelWorkScheme, List<String> dataWorkshopIdList, /*AtomicBoolean isPackageMemo,*/ List<ObjectNode> partCourseList) {

        //查询款式裁片---> 只是为了一个排序作用
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelWorkScheme.getModelId()).build());
        List<String> partIds = modelPartList.stream().map(ModelPart::getId).toList();

        //加工方案流向-组装数据流向
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto.builder().eqModelId(modelWorkScheme.getModelId()).modelPartIdList(partIds).eqWorkSchemeId(modelWorkScheme.getId())
                .build();
        if (CollUtil.isNotEmpty(dataWorkshopIdList)) {
            courseQueryDto.setDataWorkshopIdList(dataWorkshopIdList);
        }

        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);

        //对流向状态进行分组
        Map<String, List<ModelWorkshopCourse>> partCodeAndNameGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(m -> m.getModelPartId() + m.getPartCode()/* + m.getPartName()*/));


        for (ModelPart modelPart : modelPartList) {
            ObjectNode partAndCodeNode = JsonUtils.createJson();

            //分组key  （布种和裁片名称不能重复，这样写就行）裁片名称可能会不一致，使用id比较好
            String groupKey = modelPart.getId() + modelPart.getPartCode() /*+ modelPart.getPartName()*/;
            List<ModelWorkshopCourse> workshopCourseList = partCodeAndNameGroup.get(groupKey);
            if (CollUtil.isEmpty(workshopCourseList)) {
                continue;
            }

            //组装固定列表
            ModelWorkshopCourse workshopCourse = workshopCourseList.get(0);
            partAndCodeNode.put("partName", workshopCourse.getPartName());
            partAndCodeNode.put("partCode", workshopCourse.getPartCode());
            partAndCodeNode.put("modelPartId", workshopCourse.getModelPartId());

//            if (isPackageMemo.get()) {
//                partAndCodeNode.put("packageMemo", workshopCourse.getPackageMemo());
//            }

            //可以理解为 ---> 没有分配工段  就没有这个流向信息
            if (CollUtil.isNotEmpty(dataWorkshopIdList)) {
                for (ModelWorkshopCourse modelWorkshopCourse : workshopCourseList) {
                    //组装工段对应的流向数据
                    partAndCodeNode.put(modelWorkshopCourse.getDataWorkshopCode(), modelWorkshopCourse.getStatus());
                }
            }
            partCourseList.add(partAndCodeNode);
        }
        courseNode.putPOJO("partCourseList", partCourseList);
    }

    /**
     * 处理裁片->工段 流向
     *
     * @param modelWorkScheme 加工方案主表
     * @param partCourseList  裁片流向
     */
    private void handleCourse(ModelWorkScheme modelWorkScheme, List<ObjectNode> partCourseList, Boolean str) {

        //查询款式裁片---> 只是为了一个排序作用
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelWorkScheme.getModelId()).build());
        List<String> partids = modelPartList.stream().map(ModelPart::getId).toList();

        //加工方案流向-组装数据流向
        ModelWorkshopCourseQueryDto courseQueryDto = ModelWorkshopCourseQueryDto
                .builder()
                .eqModelId(modelWorkScheme.getModelId())
                .eqWorkSchemeId(modelWorkScheme.getId())
                .modelPartIdList(partids)
                .build();
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(courseQueryDto);

        //对流向状态进行分组
        Map<String, List<ModelWorkshopCourse>> partCodeAndNameGroup = modelWorkshopCourses.stream().collect(Collectors.groupingBy(m -> m.getModelPartId() + m.getPartCode()/* + m.getPartName()*/));


        for (ModelPart modelPart : modelPartList) {
            ObjectNode partAndCodeNode = JsonUtils.createJson();

            //分组key  （布种和裁片名称不能重复，这样写就行） 要加id 因为裁片会新增再删除
            String groupKey = modelPart.getId() + modelPart.getPartCode()/* + modelPart.getPartName()*/;
            List<ModelWorkshopCourse> workshopCourseList = partCodeAndNameGroup.get(groupKey);
            if (CollUtil.isEmpty(workshopCourseList)) {
                continue;
            }

            //组装固定列表
            ModelWorkshopCourse workshopCourse = workshopCourseList.get(0);
            partAndCodeNode.put("partName", modelPart.getPartName());
            partAndCodeNode.put("partCode", modelPart.getPartCode());
            partAndCodeNode.put("modelPartId", workshopCourse.getModelPartId());
            partAndCodeNode.put("packageMemo", workshopCourse.getPackageMemo());

            partAndCodeNode.put("modelPartId", workshopCourse.getModelPartId());

            for (ModelWorkshopCourse modelWorkshopCourse : workshopCourseList) {
                //组装工段对应的流向数据
                if (str) {
                    partAndCodeNode.put(modelWorkshopCourse.getDataWorkshopCode(), modelWorkshopCourse.getStatus() ? "是" : null);
                } else {
                    partAndCodeNode.put(modelWorkshopCourse.getDataWorkshopCode(), modelWorkshopCourse.getStatus());
                }
            }

            partCourseList.add(partAndCodeNode);
        }
    }

    /*
     *//**
     * 处理表头和时间
     *
     * @param modelWorkScheme 加工方案主表
     * @param columns         表头
     * @param dateTimeNode    返回时间
     *//*
    private void handleColumnAndTime(ModelWorkScheme modelWorkScheme, List<ObjectNode> columns, ObjectNode dateTimeNode) {
        //加工方案时间
        ModelWorkshopTimeQueryDto timeQueryDto = ModelWorkshopTimeQueryDto
                .builder()
                .eqModelId(modelWorkScheme.getModelId())
                .eqWorkSchemeId(modelWorkScheme.getId())
                .build();
        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(timeQueryDto);

        ObjectNode columnNode = JsonUtils.createJson();
        columnNode.put("title", "裁片名称");
        columnNode.put("dataIndex", "partName");
        columns.add(columnNode);
        columnNode = JsonUtils.createJson();
        columnNode.put("title", "布种名称");
        columnNode.put("dataIndex", "partCode");
        columns.add(columnNode);


        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);
        //组装表头数据 + 时间数据
        for (ModelWorkshopTime modelWorkshopTime : modelWorkshopTimes) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title", modelWorkshopTime.getDataWorkshopName());
            columnNode.put("dataIndex", modelWorkshopTime.getDataWorkshopCode());
            columnNode.put("dataWorkshopId", modelWorkshopTime.getDataWorkshopId());
            columns.add(columnNode);

            String selectTime = "";
            if (modelWorkshopTime.getSelectTime() != null) {
                selectTime = modelWorkshopTime.getSelectTime().format(dateTimeFormatter);
            }

            dateTimeNode.put(modelWorkshopTime.getDataWorkshopCode(), selectTime);
        }
    }*/


    /**
     * 处理表头和时间 ----> 兼容新的，老的到时候删除
     *
     * @param modelWorkScheme 加工方案主表
     * @param columnsA        表头
     * @param columnsB        表头
     * @param dateTimeNode    返回时间
     */
    private void handleColumnAndTimeNew(ModelWorkScheme modelWorkScheme, List<ObjectNode> columnsA, List<ObjectNode> columnsB, ObjectNode dateTimeNode) {
        //加工方案时间
        ModelWorkshopTimeQueryDto timeQueryDto = ModelWorkshopTimeQueryDto
                .builder()
                .eqModelId(modelWorkScheme.getModelId())
                .eqWorkSchemeId(modelWorkScheme.getId())
                .build();
        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(timeQueryDto);
        Map<String, ModelWorkshopTime> workshopTimeMap = modelWorkshopTimes.stream().collect(Collectors.toMap(ModelWorkshopTime::getDataWorkshopId, Function.identity(), (k1, k2) -> k1));

        ObjectNode columnNode = JsonUtils.createJson();
        columnNode.put("title", "裁片名称");
        columnNode.put("dataIndex", "partName");
        columnsA.add(columnNode);
        columnNode = JsonUtils.createJson();
        columnNode.put("title", "布种名称");
        columnNode.put("dataIndex", "partCode");
        columnsA.add(columnNode);


        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);

        DataWorkshopQueryDto workshopQueryDto = DataWorkshopQueryDto.builder().build();
        workshopQueryDto.setSortColumn("+sort");
        workshopQueryDto.setIdList(modelWorkshopTimes.stream().map(ModelWorkshopTime::getDataWorkshopId).toList());
        //按照基础数据的工段排序，否则会乱序
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(workshopQueryDto);
        if (CollUtil.isNotEmpty(workshopViewDtos)) {

            //组装表头数据 + 时间数据
            workshopViewDtos.forEach(f -> {

                ModelWorkshopTime modelWorkshopTime = workshopTimeMap.get(f.getId());

                ObjectNode objectNode = JsonUtils.createJson();
                objectNode.put("title", modelWorkshopTime.getDataWorkshopName());
                objectNode.put("dataIndex", modelWorkshopTime.getDataWorkshopCode());
                objectNode.put("dataWorkshopId", modelWorkshopTime.getDataWorkshopId());
                columnsB.add(objectNode);

                String selectTime = "";
                if (modelWorkshopTime.getSelectTime() != null) {
                    selectTime = modelWorkshopTime.getSelectTime().format(dateTimeFormatter);
                }
                dateTimeNode.put(modelWorkshopTime.getDataWorkshopCode(), selectTime);
            });
        }



      /*  //组装表头数据 + 时间数据
        for (ModelWorkshopTime modelWorkshopTime : modelWorkshopTimes) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title", modelWorkshopTime.getDataWorkshopName());
            columnNode.put("dataIndex", modelWorkshopTime.getDataWorkshopCode());
            columnNode.put("dataWorkshopId", modelWorkshopTime.getDataWorkshopId());
            columnsB.add(columnNode);

            String selectTime = "";
            if (modelWorkshopTime.getSelectTime() != null) {
                selectTime = modelWorkshopTime.getSelectTime().format(dateTimeFormatter);
            }

            dateTimeNode.put(modelWorkshopTime.getDataWorkshopCode(), selectTime);
        }*/
    }


    /**
     * 保存加工方案流向
     *
     * @param workSchemeId       加工方案主键
     * @param modelId            款式主键
     * @param dataIndexList      表头工段code
     * @param workshopMap        工段code -> id
     * @param workshopViewDtoMap 工段id -> 详情
     * @param partCourseList     流向列表
     */
    private void handleSaveCourse(String workSchemeId, String modelId, List<String> dataIndexList, HashMap<String, String> workshopMap, Map<String, DataWorkshopViewDto> workshopViewDtoMap, JSONArray partCourseList) {
        List<ModelWorkshopCourseAddDto> courseAddDtos = new ArrayList<>();

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());

        if (CollUtil.isEmpty(modelPartList)) {
            throw new ServiceException("款式裁片未维护");
        }
        Map<String, ModelPart> modelPartMap = modelPartList.stream().collect(Collectors.toMap(m -> m.getPartCode() + "-" + m.getPartName(), Function.identity()));


        for (Object partCourseObj : partCourseList) {
            JSONObject partCourseJson = JSONUtil.parseObj(partCourseObj);

            //通用字段
            String partCode = partCourseJson.getStr("partCode");
            String partName = partCourseJson.getStr("partName");
//            String packageMemo = partCourseJson.getStr("packageMemo");
            //冗余款式裁片主键
            String modelPartId = partCourseJson.getStr("modelPartId");
            //修复历史数据
            if (StrUtil.isBlank(modelPartId)) {
                ModelPart modelPart = modelPartMap.get(partCode + "-" + partName);
                if (ObjectUtil.isNotEmpty(modelPart)) {
                    modelPartId = modelPart.getId();
                }
            }

            //循环标准的表头字段即可
            for (String dataIndex : dataIndexList) {
                String workshopId = workshopMap.get(dataIndex);
                DataWorkshopViewDto dataWorkshopViewDto = workshopViewDtoMap.get(workshopId);

                Boolean statusBoolean = partCourseJson.getBool(dataIndex);

                ModelWorkshopCourseAddDto courseAddDto = ModelWorkshopCourseAddDto.builder().build();
                courseAddDto.setPartCode(partCode);
                courseAddDto.setPartName(partName);
                courseAddDto.setModelPartId(modelPartId);
//                courseAddDto.setPackageMemo(packageMemo);
                courseAddDto.setWorkSchemeId(workSchemeId);
                courseAddDto.setModelId(modelId);
                courseAddDto.setStatus(statusBoolean);
                courseAddDto.setDataWorkshopId(dataWorkshopViewDto.getId());
                courseAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
                courseAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());
                courseAddDto.setDataWorkshopAbbreviation(dataWorkshopViewDto.getNameAbbreviation());
                //展示打菲状态
                courseAddDto.setShowStatus(dataWorkshopViewDto.getPhilippineTicketShowStatus());

                courseAddDtos.add(courseAddDto);
            }
        }

        //批量新增加工方案流向状态
        modelWorkshopCourseBiz.batchAdd(courseAddDtos);
    }


    /**
     * 保存处理加工方案时间
     *
     * @param workSchemeId       加工方案主键
     * @param modelId            款式主键
     * @param dataIndexList      表头工段code
     * @param workshopMap        工段code -> id
     * @param workshopViewDtoMap 工段id -> 详情
     * @param dateTimeArray      时间列表
     */
    private void handleSaveTime(String workSchemeId, String modelId, List<String> dataIndexList, HashMap<String, String> workshopMap, Map<String, DataWorkshopViewDto> workshopViewDtoMap, JSONArray dateTimeArray) {
        //将里面的key-->value 弄出来，防止循环过多
        HashMap<String, String> dateTimeMap = new HashMap<>();
        for (Object dateTimeObj : dateTimeArray) {
            JSONObject dateTimeJson = JSONUtil.parseObj(dateTimeObj);
            for (Map.Entry<String, Object> entry : dateTimeJson.entrySet()) {
                dateTimeMap.put(entry.getKey(), entry.getValue().toString());
            }
        }

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(CommonDateUtils.YYYY_MM_DD);
        List<ModelWorkshopTimeAddDto> workshopTimeAddList = new ArrayList<>();
        //处理表头工段数据
        dataIndexList.forEach(f -> {
            ModelWorkshopTimeAddDto timeAddDto = ModelWorkshopTimeAddDto.builder().build();
            timeAddDto.setWorkSchemeId(workSchemeId);
            timeAddDto.setModelId(modelId);
            //时间
            String dateTimeStr = dateTimeMap.get(f);
            if (StrUtil.isNotBlank(dateTimeStr)) {
                LocalDate localDate = LocalDate.parse(dateTimeStr, dateTimeFormatter);
                timeAddDto.setSelectTime(localDate);
            }
            //根据dataIndex查询工段id,获取对应的工段数据
            String workshopId = workshopMap.get(f);
            DataWorkshopViewDto dataWorkshopViewDto = workshopViewDtoMap.get(workshopId);

            timeAddDto.setDataWorkshopId(dataWorkshopViewDto.getId());
            timeAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
            timeAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());

            workshopTimeAddList.add(timeAddDto);
        });
        //批量新增加工方案时间
        modelWorkshopTimeBiz.batchAdd(workshopTimeAddList);
    }

    /**
     * 处理保存或新增裁片时间和流向
     *
     * @param workSchemeId                加工方案
     * @param modelId                     款式
     * @param workshopCourseAndTimeObject 保存参数
     */
    private void handleSaveOrUpdate(String workSchemeId, String modelId, Object workshopCourseAndTimeObject) {
        JSONObject courseAndTimeJson = JSONUtil.parseObj(workshopCourseAndTimeObject);

        //表头
        JSONArray columnArray = courseAndTimeJson.getJSONArray("column");
        List<String> dataIndexList = new ArrayList<>(columnArray.size() - 3);
        //工段代码->工段id
        HashMap<String, String> workshopMap = new HashMap<>();
        //工段id
        List<String> dataWorkshopIdList = new ArrayList<>();
        //将表头需要保存的标准工段拆分出来 --> 方便给加工方案时间、加工方案流向转换
        for (Object columnObj : columnArray) {

            JSONObject columnJson = JSONUtil.parseObj(columnObj);
            String dataWorkshopId = columnJson.getStr("dataWorkshopId");
            String dataIndex = columnJson.getStr("dataIndex");

            if ("partName".equals(dataIndex)
                    || "partCode".equals(dataIndex)/*|| "packageMemo".equals(dataIndex)*/) {
                continue;
            }
            workshopMap.put(dataIndex, dataWorkshopId);
            dataWorkshopIdList.add(dataWorkshopId);
            dataIndexList.add(dataIndex);
        }

        //查工段数据 -->需要转换一道,下面还需要赋值缩写数据
        List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());
        Map<String, DataWorkshopViewDto> workshopViewDtoMap = workshopViewDtoList.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));

        //3、流向时间 处理
        JSONArray dateTimeArray = courseAndTimeJson.getJSONArray("dateTime");
//        JSONObject dateTime = courseAndTimeJson.getJSONObject("dateTime");
        //保存处理加工方案时间
        handleSaveTime(workSchemeId, modelId, dataIndexList, workshopMap, workshopViewDtoMap, dateTimeArray);


        //4、加工方案流向处理
        JSONArray partCourseList = courseAndTimeJson.getJSONArray("partCourseList");
        //保存加工方案流向
        handleSaveCourse(workSchemeId, modelId, dataIndexList, workshopMap, workshopViewDtoMap, partCourseList);
    }


    /**
     * @Description: 移动端加工方案设置款号模糊查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @Override
    public List<ModelGetVo> queryWorkSchemeSetModelCode(ModelWorkSchemeAppQueryVo queryVo) {
//        Arrays.asList("01", "02", "03", "04", "05","24")
        //只查询大货阶段的数据
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }


        // 1.查询当前款式待完善的属于当前登录人的加工方案
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().notStageDictionaryDetailCodeList(dictCodeList).modelCode(queryVo.getModelCode()).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("未通过款号查询到款式");
        }
        List<ModelGetVo> modelGetVos = ModelMapper.INSTANCE.entityList2VoList(modelList);
        for (ModelGetVo modelViewDto : modelGetVos) {
            // 阶段如果包含换行符 则去掉
            String stage = "";
            if (StrUtil.isNotBlank(modelViewDto.getStageDictionaryDetailName())){
                stage = modelViewDto.getStageDictionaryDetailName().replaceAll("\n", "");
            }
            modelViewDto.setModelCodeStage(modelViewDto.getModelCode() + "(" + stage + ")");
        }
        return modelGetVos;
    }

    @Override
    public JSONArray queryWorkSchemeSetPartCode(ModelWorkSchemeAppQueryVo queryVo) {

        Model model = modelBiz.queryById(queryVo.getModelId());
        if (model.getSuitFlag() && StrUtil.isBlank(queryVo.getSuit())) {
            throw new ServiceException("款式是套装需要选择套装标识");
        }

        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(queryVo.getModelId()).suit(queryVo.getSuit()).partCode(queryVo.getModelPartCode()).build());
        if (CollUtil.isEmpty(modelParts)) {
            return null;
        }
        List<String> partCodeList = modelParts.stream().map(ModelPart::getPartCode).distinct().collect(Collectors.toList());
        JSONArray jsonArray = new JSONArray();
        partCodeList.forEach(partCode -> {
            JSONObject jb = new JSONObject();
            jb.put("code", partCode);
            jb.put("name", partCode);
            jsonArray.add(jb);
        });
        return jsonArray;
    }

    @Override
    public List<ModelPartGetVo> queryWorkSchemeSetPartName(ModelWorkSchemeAppQueryVo queryVo) {

        Model model = modelBiz.queryById(queryVo.getModelId());
        if (model.getSuitFlag() && StrUtil.isBlank(queryVo.getSuit())) {
            throw new ServiceException("款式是套装需要选择套装标识");
        }

        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(queryVo.getModelId()).suit(queryVo.getSuit()).partName(queryVo.getModelPartName()).build());
        return ModelPartMapper.INSTANCE.entityList2VoList(modelParts);
    }

    @Override
    public List<ModelAnalysisProcessGetVo> queryWorkSchemeAnalysisProcessList(ModelWorkSchemeAppQueryVo queryVo) {
        ModelAnalysis modelAnalysis = analysisBiz.queryByModel(ModelAnalysisQueryDto.builder().eqModelId(queryVo.getModelId()).stage(AnalysisStage.PROCESS_ANALYSIS.getCode()).build());
        if (modelAnalysis == null) {
            throw new ServiceException("当前款式没有工序分析阶段数据");
        }
        List<ModelAnalysisProcess> analysisProcessList = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().eqAnalysisId(modelAnalysis.getId()).processCode(queryVo.getProcessCode()).processName(queryVo.getProcessName()).build());
        // 根据工序主键去重
        if (CollUtil.isNotEmpty(analysisProcessList)) {
            analysisProcessList = analysisProcessList.stream().distinct().collect(Collectors.collectingAndThen(
                    Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(ModelAnalysisProcess::getProcessId))), ArrayList::new));
        }
        return ModelAnalysisProcessMapper.INSTANCE.entityList2VoList(analysisProcessList);
    }


    @Override
    public Boolean updateWorkSchemeAnalysisProcess(ModelAnalysisProcessModifyVo modifyVo) {
        DataWorkshopViewDto dataWorkshop = dataWorkshopClient.queryById(modifyVo.getDataWorkshopId());

        // 根据工序主键查出工序信息
        List<ModelAnalysisProcess> modelAnalysisProcessList = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().idList(modifyVo.getAnalysisProcessIdList()).build());
        List<String> dataProcessIdList = modelAnalysisProcessList.stream().map(ModelAnalysisProcess::getProcessId).distinct().collect(Collectors.toList());
        //
        String analysisId = modelAnalysisProcessList.iterator().next().getAnalysisId();
        // 查出这个分析阶段的这些工序进行更新工段
        List<ModelAnalysisProcess> modelAnalysisProcesses = analysisProcessBiz.queryList(ModelAnalysisProcessQueryDto.builder().analysisId(analysisId).processIdList(dataProcessIdList).build());

        List<ModelAnalysisProcess> analysisProcessList = new ArrayList<>();
        for (ModelAnalysisProcess analysisProcess : modelAnalysisProcesses) {
            ModelAnalysisProcess build = ModelAnalysisProcess.builder().id(analysisProcess.getId()).workshop(modifyVo.getDataWorkshopId()).workshopName(dataWorkshop.getName()).build();
            analysisProcessList.add(build);
        }
        return analysisProcessBiz.updateBatchById(analysisProcessList);
    }

    /**
     * 查询款式关联的工段信息
     *
     * @param schemeQueryDto
     * @return
     */
    @Override
    public Object querywWorkshopCodeList(ModelWorkSchemeQueryDto schemeQueryDto) {
        if (StrUtil.isBlank(schemeQueryDto.getModelCode())) {
            return null;
        }
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        Model model = modelBiz.queryByModel(ModelQueryDto.builder().notStageDictionaryDetailCodeList(dictCodeList).eqModelCode(schemeQueryDto.getModelCode()).build());
        if (ObjectUtil.isEmpty(model)) {
            return null;
        }

        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelWorkshopTimes)) {
            return null;
        }

        return modelWorkshopTimes.stream().map(m -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("id", m.getDataWorkshopId());
            node.put("code", m.getDataWorkshopCode());
            node.put("name", m.getDataWorkshopName());
            return node;
        }).toList();
    }

    /**
     * 查询款式关联的工段信息
     *
     * @param schemeQueryDto 查询dto
     * @return {@link Object }
     */
    @Override
    public Object queryByWorkshopCodeList(ModelWorkSchemeQueryDto schemeQueryDto) {
        String modelId = schemeQueryDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            return null;
        }

        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.
                builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelWorkshopTimes)) {
            return null;
        }

        return modelWorkshopTimes.stream().map(m -> {
            ObjectNode node = JsonUtils.createJson();
            node.put("id", m.getDataWorkshopId());
            node.put("code", m.getDataWorkshopCode());
            node.put("name", m.getDataWorkshopName());
            return node;
        }).toList();

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copyInformation(ModelWorkSchemePostVo workSchemePostVo) {
        checkInfo(workSchemePostVo);
        //校验两个款式的裁片信息是否一致
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(workSchemePostVo.getModelId()).build());
        List<ModelPart> copyModelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(workSchemePostVo.getCopyModelId()).build());

//        boolean partNameEquals = modelPartList.stream().map(part -> part.getPartName() + "-" + part.getPartCode()).toList()
//                .equals(copyModelPartList.stream().map(copyPart -> copyPart.getPartName() + "-" + copyPart.getPartCode()).toList());
//        if (!partNameEquals) {
//            throw new ServiceException("裁片明细不一致，不允许复制");
//        }

        ModelWorkSchemeAddDto modelWorkSchemeAddDto = ModelWorkSchemeAddDto.builder().build();
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemePostVo.getStyleId());
        //新增加工方案
        modelWorkSchemeAddDto.setModelId(workSchemePostVo.getModelId());
        modelWorkSchemeAddDto.setOrderNum(null);
        modelWorkSchemeAddDto.setCorpNote(workSchemePostVo.getCorpNote());
        modelWorkSchemeAddDto.setReleaseTime(modelWorkScheme.getReleaseTime());
        Model model = modelBiz.queryById(workSchemePostVo.getModelId());
        modelWorkSchemeAddDto.setModelCode(model.getModelCode());
        modelWorkSchemeAddDto.setStyleClassifyId(model.getStyleClassifyId());
        modelWorkSchemeAddDto.setStyleClassifyName(model.getStyleClassifyName());
        modelWorkSchemeAddDto.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
        String workSchemeId = modelWorkSchemeBiz.add(modelWorkSchemeAddDto);

        Model copyModel = modelBiz.queryById(workSchemePostVo.getCopyModelId());

        //复制工段分配负责人
        List<ModelWorkshopAllocation> copyModelWorkshopAllocations = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto
                .builder().eqModelId(workSchemePostVo.getCopyModelId()).build());
        List<String> dataWorkshopIdList = copyModelWorkshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).toList();
        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());
        if (CollUtil.isEmpty(dataWorkshopViewDtos)) {
            throw new ServiceException("工段流向异常");
        }

        for (ModelWorkshopAllocation workshopAllocation : copyModelWorkshopAllocations) {
            workshopAllocation.setId(null);
            workshopAllocation.setModelId(workSchemePostVo.getModelId());
            workshopAllocation.setStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
            if (StrUtil.isNotBlank(workshopAllocation.getAccountUserId())) {
                workshopAllocation.setStatus(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode());
            }
            workshopAllocation.setWorkSchemeId(workSchemeId);
            workshopAllocation.setCreator(LoginHelper.getUserId());
            workshopAllocation.setCreateName(LoginHelper.getNickname());
            workshopAllocation.setRejectReason(workshopAllocation.getRejectReason());
            workshopAllocation.setPerfectTime(LocalDateTime.now());
            workshopAllocation.setConfirmTime(null);
            workshopAllocation.setCreateTime(LocalDateTime.now());
            workshopAllocation.setUpdateTime(LocalDateTime.now());
        }
        modelWorkshopAllocationBiz.saveBatch(copyModelWorkshopAllocations);

        //复制裁片流向
        List<ModelWorkshopCourse> copyModelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto
                .builder().eqModelId(workSchemePostVo.getCopyModelId()).build());
        Map<String, List<ModelWorkshopCourse>> copyCouresNameGrup = copyModelWorkshopCourses.stream()
                .collect(Collectors.groupingBy(ModelWorkshopCourse::getModelPartId));
        //找出现有的裁片,将两个相符的裁片的id一一对应
        Map<String, List<ModelPart>> modelpartMap = modelPartList.stream().collect(Collectors.groupingBy(parts -> parts.getPartName() + "-" + parts.getPartCode()));
        Map<String, List<ModelPart>> copyModelpartMap = copyModelPartList.stream().collect(Collectors.groupingBy(parts -> parts.getPartName() + "-" + parts.getPartCode()));

        Map<String, String> modelPartMap = new HashMap<>();
        for (Map.Entry<String, List<ModelPart>> modelPartEntry : modelpartMap.entrySet()) {
            String modelPartkey = modelPartEntry.getKey();
            List<ModelPart> modelParts = modelPartEntry.getValue();
            List<ModelPart> copyModelParts = copyModelpartMap.get(modelPartkey);
            if (CollUtil.isEmpty(copyModelParts)) {
                continue;
            }
            ModelPart modelPartNext = modelParts.iterator().next();
            ModelPart copyModelPartNext = copyModelParts.iterator().next();
            modelPartMap.put(copyModelPartNext.getId(), modelPartNext.getId());

        }

        for (Map.Entry<String, List<ModelWorkshopCourse>> copyCouresNameEntry : copyCouresNameGrup.entrySet()) {
            String copyCouresNameEntryKey = copyCouresNameEntry.getKey();
            String modelParts = modelPartMap.get(copyCouresNameEntryKey);
            if (StrUtil.isBlank(modelParts)) {
                continue;
            }

            //获取第一个数据
            List<ModelWorkshopCourse> shopCourseList = copyCouresNameEntry.getValue();

            shopCourseList.forEach(f -> {
                f.setId(null);
                f.setModelId(workSchemePostVo.getModelId());
                f.setWorkSchemeId(workSchemeId);
                f.setModelPartId(modelParts);
                f.setCreator(LoginHelper.getUserId());
                f.setCreateName(LoginHelper.getUsername());
                f.setCreateTime(LocalDateTime.now());
                f.setUpdater(LoginHelper.getUserId());
                f.setUpdateName(LoginHelper.getUsername());
                f.setUpdateTime(LocalDateTime.now());
            });
            modelWorkshopCourseBiz.saveBatch(shopCourseList);
        }

        //复制工段时间
        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().eqModelId(workSchemePostVo.getCopyModelId()).build());
        modelWorkshopTimes.forEach(shoptime -> {
            shoptime.setId(null);
            shoptime.setModelId(workSchemePostVo.getModelId());
            shoptime.setWorkSchemeId(workSchemeId);
            shoptime.setCreator(LoginHelper.getUserId());
            shoptime.setCreateName(LoginHelper.getUsername());
            shoptime.setCreateTime(LocalDateTime.now());
            shoptime.setUpdater(LoginHelper.getUserId());
            shoptime.setUpdateName(LoginHelper.getUsername());
            shoptime.setUpdateTime(LocalDateTime.now());
        });
        modelWorkshopTimeBiz.saveBatch(modelWorkshopTimes);
        List<String> copyModelPart = copyModelPartList.stream().map(i -> i.getPartCode() + i.getPartName()).toList();
        List<ModelPart> checkPartList = modelPartList.stream().filter(i -> !copyModelPart.contains(i.getPartCode() + i.getPartName())).toList();
        if (CollUtil.isNotEmpty(checkPartList)) {
            List<String> noticeUserIdList = copyModelWorkshopAllocations.stream().filter(i -> StrUtil.isNotBlank(i.getAccountUserId())).map(ModelWorkshopAllocation::getAccountUserId).toList();
            if (CollUtil.isNotEmpty(noticeUserIdList)) {
                String partCodeStr = checkPartList.stream().map(i -> i.getPartName() + "(" + i.getPartCode() + ")").collect(Collectors.joining(","));
                MessageAddDto tmpAdd = getMessageAddDto(model, copyModel, partCodeStr, noticeUserIdList);
                messageClient.addMessage(tmpAdd);
            }
        }
    }

    /**
     * 消息通知
     *
     * @param model            款式
     * @param copyModel        复制款式
     * @param partCodeStr      校验裁片
     * @param noticeUserIdList 通知人
     * @return {@link MessageAddDto }
     */
    private MessageAddDto getMessageAddDto(Model model, Model copyModel, String partCodeStr, List<String> noticeUserIdList) {
        MessageAddDto tmpAdd = new MessageAddDto();
        tmpAdd.setTenantId(model.getTenantId());
        tmpAdd.setMsgType(MsgType.NOTICE.getCode());
        tmpAdd.setTopic("加工方案复制裁片差异");
        String modelCode = Optional.ofNullable(model).map(a -> a.getModelCode()).orElse("");
        String copyModelCode = !Objects.isNull(copyModel) ? copyModel.getModelCode() : "";
        String content = "款号：" + modelCode + "裁片与款号：" + copyModelCode + "存在差异，请确认是否需要勾选加工方案差异裁片：" + partCodeStr;
        tmpAdd.setContent(content);
        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(),Channel.MAIL.getCode()));
        //暂时先注释
//        if (Boolean.FALSE.equals(localSwitchFlag)) {
//        tmpAdd.setChannelList(CollUtil.toList(Channel.DING_TALK.getCode(),Channel.MAIL.getCode()));
//        } else {
//            tmpAdd.setChannelList(CollUtil.toList(Channel.STATION_MAIL.getCode()));
//        }
        tmpAdd.setRecipientList(noticeUserIdList);
        tmpAdd.setJobNotice(Boolean.FALSE);
        return tmpAdd;
    }

    private void checkInfo(ModelWorkSchemePostVo workSchemePostVo) {
        if (StrUtil.isBlank(workSchemePostVo.getStyleId())) {
            throw new ServiceException("请选择款式");
        }
        if (StrUtil.isBlank(workSchemePostVo.getCopyModelId())) {
            throw new ServiceException("请选择复制款式");
        }
        //校验该款式和复制款式是否有裁片信息
        checkModelParts(workSchemePostVo.getModelId(), "当前款式未维护裁片信息");
        checkModelParts(workSchemePostVo.getCopyModelId(), "选择的复制款式裁片信息未维护");

        //校验传过来的两个款式id是否一样
        if (workSchemePostVo.getStyleId().equals(workSchemePostVo.getCopyModelId())) {
            throw new ServiceException("选择的款式一样，请重新选择。");
        }
        //校验是不是已被选过
        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().eqModelId(workSchemePostVo.getModelId()).build());
        if (CollUtil.isNotEmpty(modelWorkSchemes)) {
            throw new ServiceException("当前款已生成加工方案不可复制");
        }

        List<ModelWorkshopAllocation> modelWorkshopAllocations = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.
                builder().eqModelId(workSchemePostVo.getCopyModelId()).build());
        List<String> accountUserIdList = modelWorkshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).toList();

        if (CollUtil.isEmpty(accountUserIdList)) {
            throw new ServiceException("选择款式的工段为空");
        }
    }

    /**
     * 检查复制信息
     *
     * @param workSchemePostVo 工作计划岗位
     * @return {@link String }
     */
    @Override
    public String checkCopyInformation(ModelWorkSchemePostVo workSchemePostVo) {
        checkInfo(workSchemePostVo);
        //校验两个款式的裁片信息是否一致
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(workSchemePostVo.getModelId()).build());
        List<ModelPart> copyModelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(workSchemePostVo.getCopyModelId()).build());
        List<String> copyModelPart = copyModelPartList.stream().map(i -> i.getPartCode() + i.getPartName()).toList();
        List<ModelPart> checkPartList = modelPartList.stream().filter(i -> !copyModelPart.contains(i.getPartCode() + i.getPartName())).toList();
        if (CollUtil.isNotEmpty(checkPartList)) {
            return "裁片存在差异，是否继续复制，如需复制，系统将差异裁片通知到各工段负责人！差异裁片：" + checkPartList.stream().map(i -> i.getPartName() + "(" + i.getPartCode() + ")").collect(Collectors.joining(","));
        }
        return "";
    }

    /**
     * 完善裁片流向-查询分配审核
     *
     * @param workSchemeId
     * @return
     */
    @Override
    public ObjectNode queryAllocationAuditByWorkSchemeId(String workSchemeId) {


//        //查询加工方案主表信息
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(workSchemeId);


        //裁片标题字段长度(默认1个)
        List<ObjectNode> dataList = new ArrayList<>();
        AtomicInteger partTitleSize = new AtomicInteger(0);
        getPartTitleSize(workSchemeId, modelWorkScheme, partTitleSize, dataList, true);

        //标题
        List<ObjectNode> columnNodeList = getCourseColumnList(partTitleSize, true, null);


        //返回
        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("columnList", columnNodeList);
        returnNode.putPOJO("dataList", dataList);
        return returnNode;

    }

    /**
     * 分页查询加工方案
     *
     * @param queryModelWorkSchemeDto
     * @return
     */
    @Override
    public PageInfo<ModelWorkSchemeViewDto> queryModelWorkSchemePage(ModelWorkSchemeQueryDto queryModelWorkSchemeDto) {

        PageInfo<ModelWorkSchemeViewDto> pageInfo = modelWorkSchemeBiz.queryModelWorkSchemePage(queryModelWorkSchemeDto);
        if (pageInfo == null) {
            return null;
        }

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(pageInfo.getList().stream()
                .map(ModelWorkSchemeViewDto::getModelId).collect(Collectors.toList())).build());
        Map<String, Model> modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
        pageInfo.getList().forEach(f -> {
            Model model = modelMap.get(f.getModelId());
            f.setUdClothingName(model.getUdClothingDictionaryDetailName());
            f.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            f.setModelCodeStage(model.getModelCode() + "(" + model.getStageDictionaryDetailName() + ")");
        });


        return pageInfo;
    }

    /**
     * 查询款式裁片信息
     *
     * @param modelId
     * @param errorMessage
     */
    private void checkModelParts(String modelId, String errorMessage) {
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder()
                .modelId(modelId).build());
        if (CollUtil.isEmpty(modelPartList)) {
            throw new ServiceException(errorMessage);
        }
    }


    /**
     * @Description: 移动端加工方案设置工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @Override
    public List<DataWorkshopViewDto> queryWorkSchemeWorkShopByParams(ModelWorkSchemeAppQueryVo queryVo) {
        String userId = LoginHelper.getUserId();
        ModelWorkshopAllocationQueryDto queryModel = ModelWorkshopAllocationQueryDto.builder().workSchemeId(chectGetWorkSchemeId(queryVo)).eqModelId(queryVo.getModelId()).neStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode()).eqAccountUserId(userId).build();
        List<ModelWorkshopAllocation> workshopAllocationList = modelWorkshopAllocationBiz.queryList(queryModel);
        if (CollUtil.isEmpty(workshopAllocationList)) {
            throw new ServiceException("当前登陆人未分配任务工段");
        }
        // 筛选出待完善、待审核的工段数据
        workshopAllocationList = workshopAllocationList.stream().filter(item -> WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(item.getStatus()) || WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode().equals(item.getStatus()) || WorkshopAllocationStatusEnum.REVIEW_FAILED.getCode().equals(item.getStatus())).collect(Collectors.toList());
        if (CollUtil.isEmpty(workshopAllocationList)) {
            throw new ServiceException("当前登陆人无完善中或未审核的任务工段");
        }

        List<String> workshopIdList = workshopAllocationList.stream().map(ModelWorkshopAllocation::getDataWorkshopId).distinct().collect(Collectors.toList());
        List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
        return workshopViewDtoList;
    }


    /**
     * @Description: 移动端加工方案设置裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @Override
    public List<ModelPartGetVo> queryWorkSchemeAllocationByParams(ModelWorkSchemeAppQueryVo queryVo) {

        /*// 1.查询当前款式待完善的属于当前登录人的加工方案
        String userId = LoginHelper.getUserId();
        ModelWorkshopAllocationQueryDto queryModel = ModelWorkshopAllocationQueryDto.builder().eqModelId(queryVo.getModelId())*//*.status(WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode())*//*.eqAccountUserId(userId).build();
        List<ModelWorkshopAllocation> modelWorkshopAllocationList = modelWorkshopAllocationBiz.queryList(queryModel);
        if (CollUtil.isEmpty(modelWorkshopAllocationList)) {
            return null;
        }
        // 筛选出待完善、待审核的工段数据
        modelWorkshopAllocationList = modelWorkshopAllocationList.stream().filter(item -> WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(item.getStatus()) || WorkshopAllocationStatusEnum.WAIT_AUDIT.getCode().equals(item.getStatus())).collect(Collectors.toList());
        if (CollUtil.isEmpty(modelWorkshopAllocationList)) {
            return null;
        }
        List<String> workshopIdList = modelWorkshopAllocationList.stream().map(ModelWorkshopAllocation::getDataWorkshopId).collect(Collectors.toList());
        // old:查询分配给当前登录人但未分配工段的裁片信息; new:查询分配给当前登录人的裁片信息(无论有没有分配工段，要求移动端可以编辑)*/
        ModelWorkshopCourseQueryDto build = ModelWorkshopCourseQueryDto.builder().eqModelId(queryVo.getModelId())/*.dataWorkshopIdList(workshopIdList)*/.eqPartCode(queryVo.getModelPartCode()).workSchemeId(chectGetWorkSchemeId(queryVo)).modelPartId(queryVo.getModelPartId())/*.accountUserId(userId)*/.build();
        List<ModelWorkshopCourse> modelWorkshopCourseList = modelWorkshopCourseBiz.queryList(build);
        if (CollUtil.isEmpty(modelWorkshopCourseList)) {
            return null;
        }
        // 根据裁片分组，value中任意数据status = 1 则为已分配
        Map<String, List<ModelWorkshopCourse>> partCodeAndNameGroup = modelWorkshopCourseList.stream().collect(Collectors.groupingBy(m -> m.getPartCode() + m.getPartName()));
        List<ModelPartGetVo> modelPartGetVoList = new ArrayList<>();
        partCodeAndNameGroup.forEach((partCodeAndName, list) -> {
            /*// 该裁片所有工段都未分配
            boolean bool = list.stream().allMatch(item -> Boolean.FALSE.equals(item.getStatus()));
            if (bool) {*/
            ModelWorkshopCourse data = list.iterator().next();
            modelPartGetVoList.add(ModelPartGetVo.builder().id(data.getModelPartId()).modelId(data.getModelId()).partCode(data.getPartCode()).partName(data.getPartName()).build());
//            }
        });
        List<ModelPartGetVo> resultList = modelPartGetVoList.stream().sorted(Comparator.comparing(ModelPartGetVo::getPartCode)).collect(Collectors.toList());
        return resultList;
    }


    @Override
//    @Transactional(rollbackFor = Exception.class)
    public String updateWorkSchemeAllocation(ModelWorkshopAllocationModifyVo modifyVo) {
        String userId = LoginHelper.getUserId();
        ModelWorkshopCourseQueryDto build = ModelWorkshopCourseQueryDto.builder().accountUserId(userId)/*.modelPartIdList(modifyVo.getModelPartIdList())*/.eqModelId(modifyVo.getModelId()).dataWorkshopIdList(modifyVo.getDataWorkshopIdList()).build();
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourseBiz.queryList(build);
        if (CollUtil.isEmpty(workshopCourseList)) {
            throw new ServiceException("当前用户未分配任务,处理失败");
        }
        // 将开启的工段对应的裁片打开
        List<ModelWorkshopCourse> openList = workshopCourseList.stream().filter(item -> modifyVo.getModelPartIdList().contains(item.getModelPartId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(openList)) {
            openList.forEach(item -> item.setStatus(Boolean.TRUE));
            modelWorkshopCourseBiz.updateBatchById(openList);
        }
        // 没有选中的裁片关闭
        List<ModelWorkshopCourse> closeList = workshopCourseList.stream().filter(item -> !modifyVo.getModelPartIdList().contains(item.getModelPartId())).collect(Collectors.toList());
        if (CollUtil.isNotEmpty(closeList)) {
            closeList.forEach(item -> item.setStatus(Boolean.FALSE));
            modelWorkshopCourseBiz.updateBatchById(closeList);
        }

        /* 查询分配给当前登录人裁片信息
        ModelWorkshopCourseQueryDto queryDto = ModelWorkshopCourseQueryDto.builder().eqModelId(modifyVo.getModelId()).accountUserId(userId).build();
        List<ModelWorkshopCourse> modelWorkshopCourseList = modelWorkshopCourseBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelWorkshopCourseList)) {
            throw new ServiceException("当前用户未分配任务,处理失败2");
        }
        // 根据裁片分组，value中任意数据status = 1 则为已分配
        Map<String, List<ModelWorkshopCourse>> partCodeAndNameGroup = modelWorkshopCourseList.stream().collect(Collectors.groupingBy(m -> m.getPartCode() + m.getPartName()));
        AtomicInteger count = new AtomicInteger();
        partCodeAndNameGroup.forEach((partCodeAndName, list) -> {
            // 该裁片分配了任意工段
            boolean bool = list.stream().anyMatch(item -> Boolean.TRUE.equals(item.getStatus()));
            if (bool) {
                count.getAndIncrement();
            }
        });
        // 所有裁片都分配过工段 则该任务修改为审核中
        if (count.get() == partCodeAndNameGroup.keySet().size()) {*/


//        List<ModelWorkshopAllocation> modelWorkshopAllocationList = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqModelId(modifyVo.getModelId()).eqAccountUserId(userId).build());
//        modelWorkshopAllocationList.forEach(item -> item.setStatus(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode()));
//        modelWorkshopAllocationBiz.updateBatchById(modelWorkshopAllocationList);
//
//        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modifyVo.getModelId()).status(WorkSchemeStatusEnum.IMPROVING.getCode()).build());
//        if (!Objects.isNull(modelWorkScheme)) {
//            modelWorkSchemeBiz.updateById(ModelWorkScheme.builder().id(modelWorkScheme.getId()).status(WorkSchemeStatusEnum.COMPLETED_FOR_REVIEW.getCode()).build());
//        }

        // 复制加工方案
        copyScheme(modifyVo.getModelId(), modifyVo.getSuit());

//        }
        return "成功";
    }

    /**
     * 复制海外款式对应的加工方案
     *
     * @param modelId 款式主键
     */
    private void copyScheme(String modelId, String suit) {
        // 查询当前款式
        Model model = modelBiz.queryById(modelId);
        if (model.getBusinessPieceName().contains(OVERSEAS)) {
            return;
        }

        // 查询当前加工方案
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelId).suit(suit).build());
        if (modelWorkScheme == null){
            throw new ServiceException("该款式未创建加工方案或需选择套装标识，请检查");
        }

        List<ModelWorkshopAllocation> modelWorkshopAllocationList = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(modelWorkScheme.getId()).build());

        // 校验是否有待完善工段
        if (CollUtil.isEmpty(modelWorkshopAllocationList) ||
                modelWorkshopAllocationList.stream().anyMatch(a ->
                        WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode().equals(a.getStatus())
                )) {
            return;
        }

        // 按照提供的海外款式规则去匹配款式
        List<String> modelCodeList = commonLogic.matchingModelCode(model.getModelCode(), REPLACEMENT_LETTERS, "8");
        // 过滤出非开发阶段的款式
        List<Model> modelList = getModelList(modelCodeList);
        if (CollUtil.isEmpty(modelList)) {
            return;
        }

        List<String> modelIdList = new ArrayList<>(modelList.stream().map(Model::getId).distinct().toList());
        // 查询目标款式的加工方案
        Map<String, ModelWorkScheme> modelWorkSchemeMap = getWorkSchemeMap(suit, modelIdList);

        // 查询裁片信息
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isEmpty(modelPartList)) {
            return;
        }
        Map<String, Map<String, ModelPart>> modelPartMap = modelPartList
                .stream()
                .collect(Collectors.groupingBy(ModelPart::getModelId, Collectors.toMap(part -> part.getPartCode() + part.getPartName(), Function.identity())));

        // 查询裁片流向
        List<ModelWorkshopCourse> modelWorkshopCourseList = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().workSchemeId(modelWorkScheme.getId()).build());

        // 查询工段时间
        List<ModelWorkshopTime> modelWorkshopTimeList = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().workSchemeId(modelWorkScheme.getId()).build());
        List<ModelWorkshopAllocationAddDto> allocationAddDtoList = new ArrayList<>();
        List<ModelWorkshopCourseAddDto> courseAddDtoList = new ArrayList<>();
        List<ModelWorkshopTimeAddDto> timeAddDtoList = new ArrayList<>();
        List<MessageAddDto> messageAddDtoList = new ArrayList<>();
        for (Model style : modelList) {
            if (CollUtil.isNotEmpty(modelWorkSchemeMap) && modelWorkSchemeMap.containsKey(style.getId())) {
                continue;
            }
            Map<String, ModelPart> partMap = modelPartMap.get(style.getId());
            if (CollUtil.isEmpty(partMap)) {
                continue;
            }
            ModelWorkSchemeAddDto workSchemeAddDto = getModelWorkSchemeAddDto(style, modelWorkScheme);
            String workSchemeId = modelWorkSchemeBiz.add(workSchemeAddDto);

            // 加工方案工段表信息初始化
            Set<String> accountUserIdList = new HashSet<>();
            modelWorkshopAllocationList.forEach(item -> {
                ModelWorkshopAllocationAddDto allocationAddDto = new ModelWorkshopAllocationAddDto();
                allocationAddDto.setModelId(style.getId());
                allocationAddDto.setStatus(StrUtil.isNotBlank(item.getAccountUserId()) ? WorkshopAllocationStatusEnum.TO_BE_IMPROVED.getCode() : WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
                allocationAddDto.setAccountUserId(item.getAccountUserId());
                allocationAddDto.setAccountUserName(item.getAccountUserName());
                allocationAddDto.setType(item.getType());
                allocationAddDto.setDataWorkshopId(item.getDataWorkshopId());
                allocationAddDto.setDataWorkshopCode(item.getDataWorkshopCode());
                allocationAddDto.setDataWorkshopName(item.getDataWorkshopName());
                allocationAddDto.setDataWorkshopAbbreviation(item.getDataWorkshopAbbreviation());
                allocationAddDto.setWorkSchemeId(workSchemeId);
                allocationAddDto.setPerfectTime(LocalDateTime.now());
                allocationAddDto.setPlanCompleteTime(item.getPlanCompleteTime());
                allocationAddDto.setSort(item.getSort());
                allocationAddDtoList.add(allocationAddDto);
                if (StrUtil.isNotBlank(item.getAccountUserId())) {
                    accountUserIdList.add(item.getAccountUserId());
                }
            });

            // 裁片流向
            Set<String> checkPartList = new HashSet<>();
            buildAndAddCourses(style, modelWorkshopCourseList, partMap, checkPartList, workSchemeId, courseAddDtoList);

            // 工段时间
            modelWorkshopTimeList.forEach(time -> {
                ModelWorkshopTimeAddDto timeAddDto = new ModelWorkshopTimeAddDto();
                timeAddDto.setModelId(style.getId());
                timeAddDto.setWorkSchemeId(workSchemeId);
                timeAddDto.setDataWorkshopId(time.getDataWorkshopId());
                timeAddDto.setDataWorkshopCode(time.getDataWorkshopCode());
                timeAddDto.setDataWorkshopName(time.getDataWorkshopName());
                timeAddDtoList.add(timeAddDto);
            });

            if (CollUtil.isNotEmpty(checkPartList) && CollUtil.isNotEmpty(accountUserIdList)) {
                MessageAddDto messageAddDto = getMessageAddDto(style, model, String.join(",", checkPartList), new ArrayList<>(accountUserIdList));
                messageAddDtoList.add(messageAddDto);
            }
        }

        addModelWorkshop(allocationAddDtoList, courseAddDtoList, timeAddDtoList, messageAddDtoList);
    }

    /**
     * 款式信息查询
     *
     * @param modelCodeList 款式编码列表
     * @return {@link List }<{@link Model }>
     */
    private List<Model> getModelList(List<String> modelCodeList) {
        DataDictionaryDetailQueryDto queryDto = DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).noMemo("1").build();
        List<DataDictionaryDetailViewDto> dataDictionaryViewDtos = dataDictionaryDetailClient.queryList(queryDto);
        List<String> dataDictionaryCodeList = dataDictionaryViewDtos
                .stream()
                .map(DataDictionaryDetailViewDto::getDictCode)
                .distinct()
                .toList();
        if (CollUtil.isEmpty(dataDictionaryCodeList)) {
            return null;
        }
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).likeBusinessPieceName(OVERSEAS).build());
        if (CollUtil.isEmpty(modelList)) {
            return null;
        }
        modelList = modelList
                .stream()
                .filter(m -> dataDictionaryCodeList.contains(m.getStageDictionaryDetailCode()))
                .toList();

        return modelList;
    }

    /**
     * 加工方案新增处理
     *
     * @param allocationAddDtoList 工段列表
     * @param courseAddDtoList     裁片流向列表
     * @param timeAddDtoList       工段时间列表
     * @param messageAddDtoList    消息列表
     */
    private void addModelWorkshop(List<ModelWorkshopAllocationAddDto> allocationAddDtoList, List<ModelWorkshopCourseAddDto> courseAddDtoList, List<ModelWorkshopTimeAddDto> timeAddDtoList, List<MessageAddDto> messageAddDtoList) {
        modelWorkshopAllocationBiz.batchAdd(allocationAddDtoList);
        if (CollUtil.isNotEmpty(courseAddDtoList)) {
            modelWorkshopCourseBiz.batchAdd(courseAddDtoList);
        }
        if (CollUtil.isNotEmpty(timeAddDtoList)) {
            modelWorkshopTimeBiz.batchAdd(timeAddDtoList);
        }

        if (CollUtil.isNotEmpty(messageAddDtoList)) {
            messageClient.batchAddMessage(messageAddDtoList);
        }
    }

    /**
     * 获取加工方案map集合
     *
     * @param suit        套装标识
     * @param modelIdList 款式主键列表
     * @return {@link Map }<{@link String }, {@link ModelWorkScheme }>
     */
    private Map<String, ModelWorkScheme> getWorkSchemeMap(String suit, List<String> modelIdList) {
        List<ModelWorkScheme> modelWorkSchemes = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().modelIdList(modelIdList).suit(suit).build());
        Map<String, ModelWorkScheme> modelWorkSchemeMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelWorkSchemes)) {
            modelWorkSchemeMap.putAll(modelWorkSchemes.stream().collect(Collectors.toMap(ModelWorkScheme::getModelId, Function.identity())));
        }
        return modelWorkSchemeMap;
    }

    /**
     * 裁片流向构建逻辑封装
     *
     * @param style                   复制款式
     * @param modelWorkshopCourseList 裁片流向列表
     * @param partMap                 裁片信息集合
     * @param checkPartList           检测的裁片名称集合
     * @param workSchemeId            加工方案主键
     * @param courseAddDtoList        新增裁片流向列表
     */
    private void buildAndAddCourses(Model style, List<ModelWorkshopCourse> modelWorkshopCourseList, Map<String, ModelPart> partMap, Set<String> checkPartList, String workSchemeId, List<ModelWorkshopCourseAddDto> courseAddDtoList) {
        modelWorkshopCourseList.forEach(cause -> {
            // 获取裁片信息
            String partCodeAndName = cause.getPartCode() + cause.getPartName();
            ModelPart part = partMap.get(partCodeAndName);
            if (Optional.ofNullable(part).isEmpty()) {
                checkPartList.add(cause.getPartName() + "(" + cause.getPartCode() + ")");
                return;
            }
            ModelWorkshopCourseAddDto courseAddDto = new ModelWorkshopCourseAddDto();
            courseAddDto.setModelId(style.getId());
            courseAddDto.setWorkSchemeId(workSchemeId);
            courseAddDto.setModelPartId(part.getId());
            courseAddDto.setPartCode(part.getPartCode());
            courseAddDto.setPartName(part.getPartName());
            courseAddDto.setPackageMemo(cause.getPackageMemo());
            courseAddDto.setStatus(cause.getStatus());
            courseAddDto.setDataWorkshopId(cause.getDataWorkshopId());
            courseAddDto.setDataWorkshopCode(cause.getDataWorkshopCode());
            courseAddDto.setDataWorkshopName(cause.getDataWorkshopName());
            courseAddDto.setDataWorkshopAbbreviation(cause.getDataWorkshopAbbreviation());
            courseAddDto.setShowStatus(cause.getShowStatus());
            courseAddDto.setAccountUserId(cause.getAccountUserId());
            courseAddDtoList.add(courseAddDto);
        });
    }

    /**
     * 新增加工方案主表信息初始化
     *
     * @param style           款式信息
     * @param modelWorkScheme 目标加工方案主信息
     * @return {@link ModelWorkSchemeAddDto }
     */
    private static ModelWorkSchemeAddDto getModelWorkSchemeAddDto(Model style, ModelWorkScheme modelWorkScheme) {
        ModelWorkSchemeAddDto workSchemeAddDto = new ModelWorkSchemeAddDto();
        workSchemeAddDto.setModelId(style.getId());
        workSchemeAddDto.setCorpNote(modelWorkScheme.getCorpNote());
        workSchemeAddDto.setReleaseTime(modelWorkScheme.getReleaseTime());
        workSchemeAddDto.setModelCode(style.getModelCode());
        workSchemeAddDto.setReleaseTime(modelWorkScheme.getReleaseTime());
        workSchemeAddDto.setStyleClassifyId(style.getStyleClassifyId());
        workSchemeAddDto.setStyleClassifyName(style.getStyleClassifyName());
        workSchemeAddDto.setStatus(WorkSchemeStatusEnum.IMPROVING.getCode());
        workSchemeAddDto.setSuit(modelWorkScheme.getSuit());
        return workSchemeAddDto;
    }


    /**
     * 检查款号是否可以通过修改第5位或第1位匹配数据库中的款号
     *
     * @param modelCode 原始款号
     * @return 匹配到的款号列表
     */
    public List<String> matchingModelCode(String modelCode) {
        // 用于存储匹配到的款号
        List<String> matches = new ArrayList<>();

        if (StrUtil.isNotBlank(modelCode) && modelCode.length() >= 5) {
            // 规则1：更换第5位为A/B/C/D字母
            for (char c : REPLACEMENT_LETTERS) {
                String modifiedStyleNumber = modelCode.substring(0, 4) + c + modelCode.substring(5);
                matches.add(modifiedStyleNumber);
            }
            // 规则2：第一位改成8
            String modifiedStyleNumber = "8" + modelCode.substring(1);
            matches.add(modifiedStyleNumber);
        }

        return matches;
    }

    /**
     * @Description: 移动端加工方案查询-工段查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @Override
    public List<DataWorkshopViewDto> querySchemeWorkshop(ModelWorkSchemeAppQueryVo queryVo) {

        ModelWorkshopCourseQueryDto build = ModelWorkshopCourseQueryDto.builder().eqModelId(queryVo.getModelId()).workSchemeId(chectGetWorkSchemeId(queryVo)).dataWorkshopName(queryVo.getWorkshopName()).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourseBiz.queryList(build);
        if (CollUtil.isEmpty(workshopCourseList)) {
            return null;
        }
        List<String> workshopIdList = workshopCourseList.stream().map(ModelWorkshopCourse::getDataWorkshopId).distinct().collect(Collectors.toList());
        List<DataWorkshopViewDto> workshopViewDtoList = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(workshopIdList).build());
        return workshopViewDtoList;
    }


    @Override
    public List<ModelWorkSchemeGetVo> querySchemeModelCode(ModelWorkSchemeAppQueryVo queryVo) {


        List<ModelWorkScheme> modelWorkSchemeViewDtos = modelWorkSchemeBiz.queryList(ModelWorkSchemeQueryDto.builder().modelCode(queryVo.getModelCode()).suit(queryVo.getSuit()).build());
        return ModelWorkSchemeMapper.INSTANCE.entityList2VoList(modelWorkSchemeViewDtos);
    }

    @Override
    public List<ModelPartGetVo> querySchemePartName(ModelWorkSchemeAppQueryVo queryVo) {

        ModelWorkshopCourseQueryDto build = ModelWorkshopCourseQueryDto.builder().workSchemeId(chectGetWorkSchemeId(queryVo)).eqModelId(queryVo.getModelId()).partName(queryVo.getModelPartName()).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourseBiz.queryList(build);
        if (CollUtil.isEmpty(workshopCourseList)) {
            return null;
        }
        List<String> partIdList = workshopCourseList.stream().map(ModelWorkshopCourse::getModelPartId).distinct().collect(Collectors.toList());
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(partIdList).build());
        return ModelPartMapper.INSTANCE.entityList2VoList(modelParts);
    }

    private String chectGetWorkSchemeId(ModelWorkSchemeAppQueryVo queryVo) {
        //套装标识校验获取
        String modelWorkSchemeId = null;
        if (StrUtil.isNotBlank(queryVo.getModelId())) {
            Model model = modelBiz.queryById(queryVo.getModelId());
            if (model.getSuitFlag() && StrUtil.isBlank(queryVo.getSuit())) {
                throw new ServiceException("款式是套装需要选择套装标识");
            }
            ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(queryVo.getModelId()).suit(queryVo.getSuit()).build());
            if (ObjectUtil.isNotEmpty(modelWorkScheme)) {
                modelWorkSchemeId = modelWorkScheme.getId();
            }
        }
        return modelWorkSchemeId;
    }


    /**
     * @Description: 移动端加工方案查询-裁片查询
     * @Author: sxm
     * @Date: 2024/3/26 11:19
     */
    @Override
    public List<ModelWorkshopCourseViewDto> querySchemePart(ModelWorkSchemeAppQueryVo queryVo) {
        ModelWorkshopCourseQueryDto build = ModelWorkshopCourseQueryDto.builder().eqModelId(queryVo.getModelId()).workSchemeId(chectGetWorkSchemeId(queryVo)).modelPartId(queryVo.getModelPartId()).eqDataWorkshopId(queryVo.getWorkshopId()).status(Boolean.TRUE).build();
        List<ModelWorkshopCourse> workshopCourseList = modelWorkshopCourseBiz.queryList(build);
        return ModelWorkshopCourseMapper.INSTANCE.entityList2ViewDtoList(workshopCourseList);
    }

    @Override
    public ModelWorkSchemeViewDto previewWorkScheme(String id) {
        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryById(id);
        Model model = modelBiz.queryById(modelWorkScheme.getModelId());
        //加工方案主数据-组装时间和表头
        ModelWorkSchemeViewDto modelWorkSchemeViewDto = ModelWorkSchemeMapper.INSTANCE.entity2ViewDto(modelWorkScheme);
        modelWorkSchemeViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
        modelWorkSchemeViewDto.setMainFabricName(model.getMainFabricName());

//        //处理表头和时间
//        //表头  ---> 受限前端组件问题
//        List<ObjectNode> columnsA = new ArrayList<>();
//        List<ObjectNode> columnsB = new ArrayList<>();
//        //时间
//        ObjectNode dateTimeNode = JsonUtils.createJson();
//        handleColumnAndTimeNew(modelWorkScheme, columnsA, columnsB, dateTimeNode);
//
//        //处理裁片->工段 流向
//        List<ObjectNode> partCourseList = new ArrayList<>();
//        handleCourse(modelWorkScheme, partCourseList, true);
//        //返回数据
//        ObjectNode courseNode = JsonUtils.createJson();
//        courseNode.putPOJO("columnA", columnsA);
//        courseNode.putPOJO("columnB", columnsB);
//        courseNode.putPOJO("dateTime", Collections.singletonList(dateTimeNode));
//        courseNode.putPOJO("partCourseList", partCourseList);


        //裁片标题字段长度(默认1个)
        List<ObjectNode> dataList = new ArrayList<>();
        AtomicInteger partTitleSize = new AtomicInteger(0);
        getPartTitleSize(id, modelWorkScheme, partTitleSize, dataList, null);

        //标题
        List<ObjectNode> columnNodeList = getCourseColumnList(partTitleSize, true, true);


        ObjectNode returnNode = JsonUtils.createJson();
        returnNode.putPOJO("columnList", columnNodeList);
        returnNode.putPOJO("dataList", dataList);

        modelWorkSchemeViewDto.setWorkshopCourseAndTimeObject(returnNode);


        // 节点信息维护人员信息
        List<ModelWorkshopAllocation> modelWorkshopAllocationList = modelWorkshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(id).build());
        if (CollUtil.isNotEmpty(modelWorkshopAllocationList)) {
            List<ObjectNode> userNodes = new ArrayList<>();
            modelWorkshopAllocationList.forEach(item -> {
                ObjectNode userNode = JsonUtils.createJson();
                userNode.put("workshopName", item.getDataWorkshopName());
                userNode.put("userName", item.getAccountUserName());
                userNodes.add(userNode);
            });
            modelWorkSchemeViewDto.setWorkshopPrincipalObject(userNodes);
        }

        return modelWorkSchemeViewDto;
    }


    private void getPartTitleSize(String id, ModelWorkScheme modelWorkScheme, AtomicInteger partTitleSize, List<ObjectNode> dataList, Boolean allocationQueryStatus) {
        //按照条件  加工方案主表+分配id  查询被分配任务

        //如果当前登录用户是CI不需要根据分配查询
        ModelWorkshopAllocationQueryDto workshopAllocationQueryDto = ModelWorkshopAllocationQueryDto.builder().eqWorkSchemeId(id).build();

        if (allocationQueryStatus != null && allocationQueryStatus) {
            //查询角色为生管专员、裁剪组长的员工(将订单创建人员带进去过滤一下)
            List<String> userIdList = new ArrayList<>();
            List<AccountRoleViewDto> list = accountRoleClient.queryList(AccountRoleQueryDto.builder().nameList(List.of(RoleEnum.CIZY.getName(), RoleEnum.CIJLRY.getName())).build());
            if (CollUtil.isNotEmpty(list)) {
                List<AccountUserRoleViewDto> userRoleViewDtos = accountUserRoleClient.queryList(AccountUserRoleQueryDto.builder().roleIdList(list.stream().map(AccountRoleViewDto::getId).toList()).build());
                if (CollUtil.isNotEmpty(userRoleViewDtos)) {
                    userIdList.addAll(userRoleViewDtos.stream().map(AccountUserRoleViewDto::getUserId).toList());
                }
            }

            //只查询自己当前的数据
            String userId = LoginHelper.getUserId();

            if (CollUtil.isEmpty(userIdList) || !userIdList.contains(userId)) {
                workshopAllocationQueryDto.setEqAccountUserId(userId);
            }
        }


        // 过滤无需设定
        workshopAllocationQueryDto.setNeStatus(WorkshopAllocationStatusEnum.NO_NEED_TO_SET.getCode());
        List<ModelWorkshopAllocation> workshopAllocations = modelWorkshopAllocationBiz.queryList(workshopAllocationQueryDto);
        if (CollUtil.isEmpty(workshopAllocations)) {
            throw new ServiceException("当前加工方案无分配数据,请检查");
        }
        Map<String, ModelWorkshopAllocation> workshopAllocationMap = workshopAllocations.stream().collect(Collectors.toMap(ModelWorkshopAllocation::getDataWorkshopId, Function.identity(), (v1, v2) -> v1));

        //查询维护时间
        List<ModelWorkshopTime> modelWorkshopTimes = modelWorkshopTimeBiz.queryList(ModelWorkshopTimeQueryDto.builder().eqWorkSchemeId(id).dataWorkshopIdList(workshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).toList()).build());
        Map<String, ModelWorkshopTime> workshopTimeMap = modelWorkshopTimes.stream().collect(Collectors.toMap(ModelWorkshopTime::getDataWorkshopId, Function.identity(), (v1, v2) -> v1));


        //查询维护流向
        Map<String, List<ModelWorkshopCourse>> workshopCourseGroup = new HashMap<>();
        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().eqWorkSchemeId(id).status(Boolean.TRUE).dataWorkshopIdList(workshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).toList()).build());
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            workshopCourseGroup.putAll(modelWorkshopCourses.stream().collect(Collectors.groupingBy(ModelWorkshopCourse::getDataWorkshopId)));

            Optional<Map.Entry<String, List<ModelWorkshopCourse>>> listEntry = workshopCourseGroup.entrySet().stream().max(Comparator.comparingInt(o -> o.getValue().size()));
            listEntry.ifPresent(stringListEntry -> partTitleSize.set(stringListEntry.getValue().size()));
        }


        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelWorkScheme.getModelId()).build());
        Map<String, String> partIdAndPartName = modelPartList.stream().collect(Collectors.toMap(ModelPart::getId, m -> m.getPartCode() + "-" + m.getPartName()));


        DataWorkshopQueryDto workshopQueryDto = DataWorkshopQueryDto.builder().build();
        workshopQueryDto.setSortColumn("+sort");
        workshopQueryDto.setIdList(workshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).toList());
        //按照基础数据的工段排序，否则会乱序
        List<DataWorkshopViewDto> workshopViewDtos = dataWorkshopClient.queryList(workshopQueryDto);


        //遍历分配工段
        workshopViewDtos.forEach(workshopViewDto -> {
            ObjectNode objectNode = JsonUtils.createJson();
            if (!workshopAllocationMap.containsKey(workshopViewDto.getId())) {
                return;
            }

            ModelWorkshopAllocation modelWorkshopAllocation = workshopAllocationMap.get(workshopViewDto.getId());

            objectNode.put("dataWorkshopId", modelWorkshopAllocation.getDataWorkshopId());
            objectNode.put("dataWorkshopName", modelWorkshopAllocation.getDataWorkshopName());
            objectNode.put("id", modelWorkshopAllocation.getId());
            objectNode.put("key", modelWorkshopAllocation.getId());

//            ModelWorkshopTime modelWorkshopTime = workshopTimeMap.get(workshopViewDto.getId());

            //格式化时间
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            //维护时间
            objectNode.put("dateTime", modelWorkshopAllocation.getUpdateTime() == null ? "" : modelWorkshopAllocation.getUpdateTime().format(formatter));
            //维护人
            objectNode.put("handleUser", modelWorkshopAllocation.getUpdateName());

            List<ModelWorkshopCourse> workshopCourses = workshopCourseGroup.get(workshopViewDto.getId());
            if (CollUtil.isNotEmpty(workshopCourses)) {
                //可变的裁片名称
                for (int i = 0; i < workshopCourses.size(); i++) {
                    objectNode.put("part" + i, partIdAndPartName.getOrDefault(workshopCourses.get(i).getModelPartId(), ""));
                }
            } else {
                //默认空的字符
                objectNode.put("part0", "");
            }
            objectNode.put("status", modelWorkshopAllocation.getStatus());


            //审核人
            objectNode.put("confirmTime", modelWorkshopAllocation.getConfirmTime() == null ? "" : modelWorkshopAllocation.getConfirmTime().format(formatter));
            //审核用户
            objectNode.put("confirmUser", modelWorkshopAllocation.getConfirmUser());


            dataList.add(objectNode);
        });
    }

    private List<ObjectNode> getCourseColumnList(AtomicInteger partTitleSize, Boolean handleUserStatus, Boolean confirmTimeStatus) {
        List<ObjectNode> columnNodeList = new ArrayList<>();
        ObjectNode columnNode = JsonUtils.createJson();
        columnNode.put("title", "裁片流向");
        columnNode.put("dataIndex", "dataWorkshopName");
        columnNodeList.add(columnNode);
        columnNode = JsonUtils.createJson();
        columnNode.put("title", "维护时间");
        columnNode.put("dataIndex", "dateTime");
        columnNodeList.add(columnNode);

        if (handleUserStatus != null && handleUserStatus) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title", "维护人");
            columnNode.put("dataIndex", "handleUser");
            columnNodeList.add(columnNode);

        }
        if (confirmTimeStatus != null && confirmTimeStatus) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title", "审核时间");
            columnNode.put("dataIndex", "confirmTime");
            columnNodeList.add(columnNode);


            columnNode = JsonUtils.createJson();
            columnNode.put("title", "审核人");
            columnNode.put("dataIndex", "confirmUser");
            columnNodeList.add(columnNode);

        }

        for (int i = 0; i < partTitleSize.get(); i++) {
            columnNode = JsonUtils.createJson();
            columnNode.put("title", "裁片信息");
            columnNode.put("dataIndex", "part" + i);
            if (i == 0) {
                columnNode.put("colSpan", partTitleSize.get());
            } else {
                columnNode.put("colSpan", 0);
            }

            columnNodeList.add(columnNode);
        }
        return columnNodeList;
    }

}
