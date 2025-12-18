package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.csv.CsvImportUtil;
import cn.afterturn.easypoi.csv.entity.CsvImportParams;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataCustomerClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.client.DataMaterialClient;
import com.cnatii.mom.common.data.client.DataWorkshopClient;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.common.enums.account.RoleEnum;
import com.cnatii.mom.common.enums.data.ExcelType;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.system.Channel;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopCourseAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelPartCraftAndCustomerDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmModelDetailSizeDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmQueryDetailSizeDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelPartMapper;
import com.cnatii.mom.product.service.MessagePushServce;
import com.cnatii.mom.product.service.ModelPartService;
import com.cnatii.mom.product.vo.input.CropModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPartPutVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelPart;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelPartConver;
import com.cnatii.mom.product.vo.input.poi.EasyPoiModelPartTaNew;
import com.cnatii.mom.product.vo.input.poi.EasyPoiPartItemExportVo;
import com.cnatii.mom.product.vo.output.EasyPoiExportModelPart;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式基础信息-部位表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
@Slf4j
public class ModelPartServiceImpl implements ModelPartService {

    private final ModelPartBiz modelPartBiz;
    private final ModelBiz modelBiz;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;
    @Resource
    private ModelWorkshopAllocationBiz workshopAllocationBiz;
    @Resource
    private DataWorkshopClient dataWorkshopClient;
    @Resource
    private ModelWorkSchemeBiz schemeBiz;
    @Resource
    private ModelWorkshopCourseBiz modelWorkshopCourseBiz;

    @Resource
    private ModelWorkSchemeBiz modelWorkSchemeBiz;

    @Resource
    private ModelBomBiz modelBomBiz;


    @Resource
    private MessagePushServce messagePushServce;

    @Resource
    private MarkerPropBiz markerPropBiz;

    //编译正则表达式
    public final static Pattern PATTERN = Pattern.compile(".*[a-zA-Z].*");

    @Autowired
    public ModelPartServiceImpl(ModelPartBiz modelPartBiz, ModelBiz modelBiz, ModelBomBiz modelBomBiz) {
        this.modelPartBiz = modelPartBiz;
        this.modelBiz = modelBiz;
        this.modelBomBiz = modelBomBiz;
    }

    /**
     * 根据条件查询款式部位集合
     *
     * @param modelPartQueryDto 查询条件dto
     * @return 款式部位集合
     */
    @Override
    public List<ModelPartViewDto> queryList(ModelPartQueryDto modelPartQueryDto) {

        List<ModelPart> modelParts = modelPartBiz.queryList(modelPartQueryDto);

        if (modelParts == null) {
            return null;
        }
        List<ModelPartViewDto> modelPartViewDtos = ModelPartMapper.INSTANCE.entityList2ViewDtoList(modelParts);
        modelPartViewDtos.forEach(f -> {
            f.setKey(f.getId());


            //一般工艺code有，则供应商就会有
            if (StrUtil.isNotBlank(f.getCraftDictionaryDetailCode())){


                String[] craftCodeList = f.getCraftDictionaryDetailCode().split(",");
                String[] craftNameList = f.getCraftDictionaryDetailName().split(",");
                String[] customerNameList = f.getCustomerName().split(",");


                List<ModelPartCraftAndCustomerDto> craftAndCustomerDtos = new ArrayList<>();
                for (int i = 0; i < craftCodeList.length; i++) {
                    try {
                        ModelPartCraftAndCustomerDto modelPartCraftAndCustomerDto = new ModelPartCraftAndCustomerDto();
                        modelPartCraftAndCustomerDto.setCraftDictionaryDetailCode(craftCodeList[i]);
                        modelPartCraftAndCustomerDto.setCraftDictionaryDetailName(craftNameList[i]);
                        modelPartCraftAndCustomerDto.setCustomerName(customerNameList[i]);
                        craftAndCustomerDtos.add(modelPartCraftAndCustomerDto);
                    } catch (Exception e) {
                        //防止索引越界(一般都会有数据，这里是为了防止索引越界)
                    }
                }

                //工艺、供应商数据
                f.setCraftAndCustomerList(craftAndCustomerDtos);
            }

        });

        return modelPartViewDtos;
    }

    /**
     * 根据条件分页查询款式部位
     *
     * @param queryModelPartDto 查询dto
     * @return
     */
    @Override
    public PageInfo<ModelPartViewDto> queryModelPartPage(ModelPartQueryDto queryModelPartDto) {
        PageInfo<ModelPartViewDto> pageInfo = modelPartBiz.queryModelPartPage(queryModelPartDto);
        if (pageInfo == null) {
            return null;
        }
        pageInfo.getList().forEach(f -> {
            f.setKey(f.getId());
        });

        return pageInfo;
    }

    /**
     * 插入款式部位信息
     *
     * @param addDto 新增dto
     * @return
     */
    @Override
//    @Transactional(rollbackFor = Exception.class)
    public Boolean insertPartModel(ModelPartAddDto addDto,Boolean syncPartToWorkScheme) {

        //处理新增反查数据
        handleAdd(addDto);
        String id = modelPartBiz.add(addDto);

        if (syncPartToWorkScheme != null && syncPartToWorkScheme){
            // 同步此裁片至加工方案（出现加工方案生成后，新增裁片信息，加工方案无此裁片的问题）
            syncModelPartToWorkScheme(Collections.singletonList(id));
        }
        return true;
    }


    /**
     * @Description: 同步此裁片至加工方案
     * @Author: sxm
     * @Date: 2024/5/23 10:08
     */
    private void syncModelPartToWorkScheme(List<String> partIdList) {
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(partIdList).build());
        String modelId = modelPartList.iterator().next().getModelId();

        ModelWorkScheme modelWorkScheme = schemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelId).build());
        // 还未生成过加工方案
        if (modelWorkScheme == null) {
            return;
        }
        List<ModelWorkshopAllocation> modelWorkshopAllocations = workshopAllocationBiz.queryList(ModelWorkshopAllocationQueryDto.builder().eqModelId(modelId).build());
        // 加工方案无任务
        if (CollUtil.isEmpty(modelWorkshopAllocations)) {
            return;
        }
        List<String> dataWorkshopIdList = modelWorkshopAllocations.stream().map(ModelWorkshopAllocation::getDataWorkshopId).distinct().collect(Collectors.toList());
        List<DataWorkshopViewDto> dataWorkshopViewDtos = dataWorkshopClient.queryList(DataWorkshopQueryDto.builder().idList(dataWorkshopIdList).build());
        if (CollUtil.isEmpty(dataWorkshopViewDtos)) {
            return;
        }

        List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().eqModelId(modelId).eqWorkSchemeId(modelWorkScheme.getId()).build());
        Map<String, ModelWorkshopCourse> modelWorkshopCourseMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
            Map<String, ModelWorkshopCourse> map = modelWorkshopCourses.stream().collect(Collectors.toMap(m -> m.getPartName() + m.getPartCode() + m.getDataWorkshopId(), Function.identity(), (k1, k2) -> k2));
            modelWorkshopCourseMap.putAll(map);
        }

        Map<String, DataWorkshopViewDto> workshopViewDtoMap = dataWorkshopViewDtos.stream().collect(Collectors.toMap(DataWorkshopViewDto::getId, Function.identity()));
        List<ModelWorkshopCourseAddDto> courseList = new ArrayList<>();
        List<ModelWorkshopCourse> updateCourseList = new ArrayList<>();
        modelPartList.forEach(part -> {
            modelWorkshopAllocations.forEach(item -> {
                String courseKey = part.getPartName() + part.getPartCode() + item.getDataWorkshopId();
                if (modelWorkshopCourseMap.containsKey(courseKey)) {
                    ModelWorkshopCourse modelWorkshopCourse = modelWorkshopCourseMap.get(courseKey);
                    modelWorkshopCourse.setModelPartId(part.getId());
                    updateCourseList.add(modelWorkshopCourse);

                } else if (StrUtil.isNotBlank(item.getDataWorkshopId()) && item.getType() != 2 && workshopViewDtoMap.containsKey(item.getDataWorkshopId())) {
                    //工段id为空的 或者是包装备注返回 ----> 其实就是包装备注不做为流向处理

                    DataWorkshopViewDto dataWorkshopViewDto = workshopViewDtoMap.get(item.getDataWorkshopId());
                    ModelWorkshopCourseAddDto courseAddDto = ModelWorkshopCourseAddDto.builder().build();
                    courseAddDto.setPartCode(part.getPartCode());
                    courseAddDto.setPartName(part.getPartName());
                    courseAddDto.setModelPartId(part.getId());
                    courseAddDto.setWorkSchemeId(modelWorkScheme.getId());
                    courseAddDto.setModelId(modelId);
                    //裁片流向开关先默认关闭
                    courseAddDto.setStatus(Boolean.FALSE);
                    courseAddDto.setDataWorkshopId(dataWorkshopViewDto.getId());
                    courseAddDto.setDataWorkshopCode(dataWorkshopViewDto.getCode());
                    courseAddDto.setDataWorkshopName(dataWorkshopViewDto.getName());
                    courseAddDto.setDataWorkshopAbbreviation(dataWorkshopViewDto.getNameAbbreviation());
                    courseAddDto.setAccountUserId(item.getAccountUserId());
                    //展示打菲状态
                    courseAddDto.setShowStatus(dataWorkshopViewDto.getPhilippineTicketShowStatus());
                    courseList.add(courseAddDto);
                }
            });
        });

        if (CollUtil.isNotEmpty(courseList)) {
            modelWorkshopCourseBiz.batchAdd(courseList);
        }
        if (CollUtil.isNotEmpty(updateCourseList)) {
            modelWorkshopCourseBiz.updateBatchById(updateCourseList);
        }


        Model model = modelBiz.queryById(modelWorkScheme.getModelId());
        String partNameJoin = modelPartList.stream().map(ModelPart::getPartName).collect(Collectors.joining(","));
        //任务分配推送
        messagePushServce.pushMessage(model.getModelCode() + "款新增裁片名称为" + partNameJoin + "，请检查加工方案是否关联。", List.of(RoleEnum.JGFA.getName()), "新增裁片", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));
    }


    /**
     * 修改款式部位信息
     *
     * @param modifyDto 更新dto
     * @return
     */
    @Override
    public Boolean updatePartModel(ModelPartModifyDto modifyDto) {
        //处理新增反查数据
        check(modifyDto);
        DataMaterialViewDto dataMaterialViewDto = null;
        if (StrUtil.isNotBlank(modifyDto.getMaterialId())) {
            dataMaterialViewDto = dataMaterialClient.queryById(modifyDto.getMaterialId());
        }
        if (dataMaterialViewDto != null) {
            modifyDto.setMaterialName(dataMaterialViewDto.getName());
            modifyDto.setMidCategory(dataMaterialViewDto.getMidCategory());
            modifyDto.setMidCategoryName(dataMaterialViewDto.getMidCategoryName());
        }

        return modelPartBiz.update(modifyDto);
    }

    /**
     * 更新款式部位基础信息
     * @param putModelPartVo
     * @return
     */
    @Override
    public Boolean taBatchUpdateList(ModelPartPutVo putModelPartVo) {

        if (CollUtil.isEmpty(putModelPartVo.getPartList()) || StrUtil.isBlank(putModelPartVo.getModelId())){
            throw new ServiceException("请选择保存的裁片数据和款式");
        }

        Boolean updateFlag = true;
        for (ModelPartPutVo modelPartPutVo : putModelPartVo.getPartList()) {

            if (StrUtil.isNotBlank(modelPartPutVo.getId())){
                ModelPartModifyDto modelPartModifyDto = BeanUtil.copyProperties(modelPartPutVo, ModelPartModifyDto.class);
                modelPartModifyDto.setArticleNo(putModelPartVo.getArticleNo());
                updateFlag = this.updatePartModel(modelPartModifyDto);
            }else {
                ModelPartAddDto modelPartAddDto = BeanUtil.copyProperties(modelPartPutVo, ModelPartAddDto.class);
                modelPartAddDto.setModelId(putModelPartVo.getModelId());
                modelPartAddDto.setArticleNo(putModelPartVo.getArticleNo());
                updateFlag = this.insertPartModel(modelPartAddDto, false);
            }
        }

        return updateFlag;
    }

    /**
     *  查询裁片打印状态
     *
     * @param partQueryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    @Override
    public List<String> queryPrintStatusPart(ModelPartQueryDto partQueryDto) {
        String modelId = partQueryDto.getModelId();
        if (StrUtil.isBlank(modelId)) {
            return null;
        }

        // 查询唛架配比主表信息
        List<MarkerProp> markerPropList = markerPropBiz.queryList(
                MarkerPropQueryDto.builder().styleId(modelId).build());
        if (CollUtil.isEmpty(markerPropList)) {
            return null;
        }

        List<String> propPartCodeList = markerPropList.stream()
                .map(MarkerProp::getPartCode).distinct().collect(Collectors.toList());

        partQueryDto.setPartCodeList(propPartCodeList);
        List<ModelPart> modelPartList = modelPartBiz.queryList(partQueryDto);
        if (CollUtil.isEmpty(modelPartList)) {
            return null;
        }

        // 根据布种进行分组
        Map<String, List<ModelPart>> modelPartGroup = modelPartList.stream()
                .collect(Collectors.groupingBy(ModelPart::getPartCode));

        List<String> partCodeList = new ArrayList<>();
        modelPartGroup.forEach((key, value) -> {
            if (value.stream().allMatch(ModelPart::getGeneratePrintStatus)) {
                partCodeList.add(key);
            }
        });

        return partCodeList;
    }

    /**
     * 批量修改裁片
     * @param putModelPartVo
     * @return
     */
    @Override
    public Boolean taUpdateListByModel(ModelPartPutVo putModelPartVo) {


        if (CollUtil.isEmpty(putModelPartVo.getIdList())){
            throw new ServiceException("裁片id列表为空:idList");
        }


        //交易工艺和供应商
        checkCraftAndCustomer(putModelPartVo);


        //查询裁片
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().idList(putModelPartVo.getIdList()).build());

        modelParts.forEach(modelPart -> {
            //布种
            if (StrUtil.isNotBlank(putModelPartVo.getPartCode())){
                modelPart.setPartCode(putModelPartVo.getPartCode());
            }
            if(StrUtil.isNotBlank(putModelPartVo.getSuit())){
                modelPart.setSuit(putModelPartVo.getSuit());
            }
            if (StrUtil.isNotBlank(putModelPartVo.getPartName())){
                modelPart.setPartName(putModelPartVo.getPartName());
            }
            if (putModelPartVo.getPartNum() != null){
                modelPart.setPartNum(putModelPartVo.getPartNum());
            }
            if (putModelPartVo.getMaxGeneratePrintStatus() != null){
                modelPart.setMaxGeneratePrintStatus(putModelPartVo.getMaxGeneratePrintStatus());
            }
            if (putModelPartVo.getMinGeneratePrintStatus() != null){
                modelPart.setMinGeneratePrintStatus(putModelPartVo.getMinGeneratePrintStatus());
            }

            //外发工艺、供应商设置修改
            if (CollUtil.isNotEmpty(putModelPartVo.getCraftAndCustomerList())){
                modelPart.setCraftDictionaryDetailCode(putModelPartVo.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailCode).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                modelPart.setCraftDictionaryDetailName(putModelPartVo.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                modelPart.setCustomerId(putModelPartVo.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerId).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
                modelPart.setCustomerName(putModelPartVo.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            }

        });

        //批量修改裁片
        return modelPartBiz.updateBatchById(modelParts);
    }

    private void checkCraftAndCustomer(ModelPartPutVo putModelPartVo) {
        if (CollUtil.isNotEmpty(putModelPartVo.getCraftAndCustomerList())){

            putModelPartVo.getCraftAndCustomerList().forEach(addDto -> {

                //工艺
                if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())) {
                    //目前供应商是手填的
                    if (StrUtil.isBlank(addDto.getCustomerId()) && StrUtil.isBlank(addDto.getCustomerName())) {
                        throw new ServiceException("选择完工艺必须选供应商");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())){
                        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).dictCode(addDto.getCraftDictionaryDetailCode()).build());
                        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                            addDto.setCraftDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                        }
                    }
                }

                //客商
                if (StrUtil.isNotBlank(addDto.getCustomerId()) || StrUtil.isNotBlank(addDto.getCustomerName())) {
                    if (StrUtil.isBlank(addDto.getCraftDictionaryDetailCode())) {
                        throw new ServiceException("选择供应商必须选工艺");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDto.getCustomerId())){
                        DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(addDto.getCustomerId());
                        if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                            addDto.setCustomerName(dataCustomerViewDto.getName());
                        }
                    }
                }
            });

        }
    }

    /**
     * 删除裁片
     *
     * @param id
     * @return
     */
    @Override
    public Boolean delete(String id,Boolean syncPartToWorkScheme) {

        ModelPart modelPart = modelPartBiz.queryById(id);
        //删除裁片
        Boolean deleteFlag = modelPartBiz.delete(id);

        if (syncPartToWorkScheme != null && syncPartToWorkScheme){
            ModelWorkScheme modelWorkScheme = schemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelPart.getModelId()).build());
            if (modelWorkScheme != null) {
                Model model = modelBiz.queryById(modelWorkScheme.getModelId());
                //任务分配推送
                messagePushServce.pushMessage(model.getModelCode() + "款删除裁片名称为" + modelPart.getPartName() + "，请检查加工方案是否关联。", List.of(RoleEnum.JGFA.getName()), "删除裁片裁片", null, List.of(Channel.DING_TALK.getCode(), Channel.MAIL.getCode()));

                // 加工方案关联的裁片信息也要删除
                List<ModelWorkshopCourse> modelWorkshopCourses = modelWorkshopCourseBiz.queryList(ModelWorkshopCourseQueryDto.builder().modelPartId(id).modelId(modelPart.getModelId()).build());
                if (CollUtil.isNotEmpty(modelWorkshopCourses)) {
                    List<String> modelWorkShopCoursesIdList = modelWorkshopCourses.stream().map(ModelWorkshopCourse::getId).distinct().toList();
                    modelWorkshopCourseBiz.deleteBatch(modelWorkShopCoursesIdList);
                }
            }
        }


        return deleteFlag;
    }


    /**
     * 根据款式id查询裁片模型
     *
     * @param modelId 款式id
     * @return
     */
    @Override
    public ArrayNode querySeparatePackByModelId(String modelId) {

        //1-查询已保存裁片数据
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isEmpty(modelParts)) {
            return null;
        }
        return getJsonNodeList(modelParts);
    }

    @Override
    public Boolean saveSeparatePack(ObjectNode dataJson) {


        String modelId = dataJson.get("modelId").asText();
        ArrayNode sourceList = dataJson.withArray("dataList");

        if (StrUtil.isBlank(modelId) || CollUtil.isEmpty(sourceList)) {
            throw new ServiceException("保存数据为空");
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (modelPartList == null) {
            throw new ServiceException("当前款式无裁片数据");
        }
        Map<String, List<ModelPart>> partCodeGroup = modelPartList.stream().collect(Collectors.groupingBy(ModelPart::getPartCode));

        Map<String, ModelPart> modelPartMap = modelPartList.stream().collect(Collectors.toMap(ModelPart::getId, Function.identity()));

        List<ModelPart> batchEntity = new ArrayList<>();
//        List<ModelPart> batchEntity1 = new ArrayList<>();
        //排序
        //状态设置规则 款式下所有设置数量必须大于0
//        boolean passZero = true;
        for (JsonNode jsonNode : sourceList) {
            //布种
//            String partCode = jsonNode.get("partCode").asText();
//            String partName = jsonNode.get("partName").asText();
            int itemNumber = jsonNode.get("itemNumber").asInt();
            int maxItemNumber = jsonNode.get("maxItemNumber").asInt();
            Boolean generatePrintStatus = jsonNode.get("generatePrintStatus").asBoolean();
            Boolean clothPrintRulesStatus = jsonNode.get("clothPrintRulesStatus").asBoolean();
            String partId = "";
            if (jsonNode.has("partId")) {
                partId = jsonNode.get("partId").asText();
            }

            if (maxItemNumber <= 0 || itemNumber <= 0) {
                throw new ServiceException("小包码数量设置不能小于等于0");
            }

            //修改生成菲票设置,分包设置
            ModelPart modelPart = modelPartMap.get(partId);
            if (modelPart != null) {
                modelPart.setItemNumber(itemNumber);
                //修改生成菲票状态 0-否  1-是  默认是
                modelPart.setGeneratePrintStatus(generatePrintStatus);
                modelPart.setClothPrintRulesStatus(clothPrintRulesStatus);
                modelPart.setUpdateTime(LocalDateTime.now());
                modelPart.setUpdater(LoginHelper.getUserId());
                modelPart.setUpdateName(LoginHelper.getUsername());
                batchEntity.add(modelPart);
            }

        }

        Model model = Model.builder().id(modelId).build();
        model.setUpdater(LoginHelper.getUserId());
        model.setUpdateName(LoginHelper.getUsername());
        model.setUpdateTime(LocalDateTime.now());
        modelBiz.updateById(model);

        Boolean updateFlg = true;
        if (CollUtil.isNotEmpty(batchEntity)) {
            updateFlg = modelPartBiz.updateBatchById(batchEntity);
        }

        return updateFlg;
    }

    /**
     * 批量保存裁片分包数量
     *
     * @param dataJson 请求参数
     * @return 返回状态
     */
    @Override
    public Boolean batchSaveSeparatePackNumber(ObjectNode dataJson) {
        String modelId = dataJson.get("id").asText();

        int number = dataJson.get("number").asInt();
        if (number <= 0) {
            throw new ServiceException("设置数量必须大于0");
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (modelPartList == null) {
            throw new ServiceException("当前款式无裁片数据");
        }

        modelPartList.stream().peek(p -> {
            p.setItemNumber(number);
            p.setUpdateTime(LocalDateTime.now());
            p.setUpdater(LoginHelper.getUserId());
            p.setUpdateName(LoginHelper.getUsername());
        }).collect(Collectors.toList());

        return modelPartBiz.updateBatchById(modelPartList);
    }

    @Override
    public void exportPart(ModelPartQueryDto partQueryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(partQueryDto.getModelId())) {
            throw new ServiceException("选择对应的款式");
        }


        List<ModelPart> partList = modelPartBiz.queryList(partQueryDto);
        if (CollUtil.isEmpty(partList)) {
            throw new ServiceException("当前条件未查询到需要导出的数据");
        }

        Model model = modelBiz.queryById(partQueryDto.getModelId());


        List<EasyPoiExportModelPart> easyPoiPartList = BeanUtil.copyToList(partList, EasyPoiExportModelPart.class);

        easyPoiPartList.forEach(f -> f.setModelCOde(model.getModelCode()));


        ExcelUtil.exportExcel(easyPoiPartList, "裁片明细导出", EasyPoiExportModelPart.class, response);
    }

    /**
     * 批量删除裁片信息
     *
     * @param idList
     * @return
     */
    @Override
    public Boolean batchDelete(List<String> idList) {

        //批量删除校验当前款是否维护过加工方案，如果维护过，禁止删除

        ModelPart modelPart = modelPartBiz.queryById(idList.get(0));

        ModelWorkScheme modelWorkScheme = modelWorkSchemeBiz.queryByModel(ModelWorkSchemeQueryDto.builder().eqModelId(modelPart.getModelId()).build());
        if (ObjectUtil.isNotEmpty(modelWorkScheme)) {
            throw new ServiceException("已维护加工方案,禁止全部删除!");
        }

        return modelPartBiz.removeBatchByIds(idList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void copyInformation(CropModelPartPutVo partPostVo) {
        if (StrUtil.isBlank(partPostVo.getCopyModelId())) {
            throw new ServiceException("请选择复制款式");
        }

        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(partPostVo.getModelId()).build());
        if (CollUtil.isNotEmpty(modelParts)) {
            throw new ServiceException("当前款式已有裁片信息，不允许复制，请先清空");
        }
        if (partPostVo.getModelId().equals(partPostVo.getCopyModelId())) {
            throw new ServiceException("选择款式与当前款式一致，请选择其他款式");
        }
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(partPostVo.getModelId()).build());
        List<String> partCodeList = modelBomList.stream().map(ModelBom::getPartCode)
                .filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isEmpty(modelBomList)) {
            throw new ServiceException("请先维护BOM信息");
        }
        //处理当前复制款式的部件代码是否包含该款式
        List<ModelBom> copyModelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(partPostVo.getCopyModelId()).build());
        List<String> copyPartCode = copyModelBomList.stream().map(ModelBom::getPartCode)
                .filter(StrUtil::isNotBlank).distinct().toList();
        boolean allContained = copyPartCode.stream().allMatch(partCodeList::contains);
        if (Boolean.FALSE.equals(allContained)) {
            throw new ServiceException("复制的款式布种代码与当前款式不符，请重新选择");
        }

        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(partPostVo.getCopyModelId()).build());
        for (ModelPart modelPart : modelPartList) {
            modelPart.setCreator(LoginHelper.getUserId());
            modelPart.setCreateName(LoginHelper.getUsername());
            modelPart.setUpdater(LoginHelper.getUserId());
            modelPart.setUpdateName(LoginHelper.getUserId());
            modelPart.setModelId(partPostVo.getModelId());
            modelPart.setCreateTime(LocalDateTime.now());
            modelPart.setUpdateTime(LocalDateTime.now());
            modelPart.setId(null);
        }
        modelPartBiz.saveBatch(modelPartList);

        //之后裁片信息到同步加工方案
        List<ModelPart> partList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(partPostVo.getModelId()).build());
        List<String> strings = partList.stream().map(ModelPart::getId).toList();
        syncModelPartToWorkScheme(strings);

    }

    /**
     * ET-通过excel导入款式裁片数据
     *
     * @param file
     * @param modelId
     * @return
     */
    @Override
    public RestResult<String> etImport(MultipartFile file, String modelId) {


        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        List<EasyPoiPartItemExportVo> importPartItemList = new ArrayList<>();

        //导入解析数据
        try {
            ImportParams params = new ImportParams();
//            params.setStartSheetIndex(1);
            params.setTitleRows(1);
            params.setHeadRows(1);
            importPartItemList = ExcelImportUtil.importExcel(fileStream, EasyPoiPartItemExportVo.class, params);

        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        List<EasyPoiPartItemExportVo> vos = importPartItemList.stream()
                .filter(part -> StrUtil.isNotBlank(part.getPartName())
                        || StrUtil.isNotBlank(part.getPartCode()) || StrUtil.isNotBlank(part.getNumber())).toList();
        if (CollUtil.isEmpty(vos)) {
            throw new ServiceException("导入表格解析数据为空，请检查！");
        }
        // 判断裁片是否存在款号
        List<EasyPoiPartItemExportVo> itemExportVos = importPartItemList.stream().filter(part -> isValidFirstCharT(part)).toList();
        if (CollUtil.isNotEmpty(itemExportVos)) {
            throw new ServiceException("裁片名称存在款号内容，请先删除: " + itemExportVos.stream().map(EasyPoiPartItemExportVo::getPartName).distinct().collect(Collectors.joining(",")));
        }

        //裁片去重校验，防止出现重复数据
        LinkedHashMap<String, List<EasyPoiPartItemExportVo>> listGroupMap = importPartItemList.stream().collect(Collectors.groupingBy(g -> g.getPartName() + "-" + g.getPartCode() + "-" + g.getNumber(), LinkedHashMap::new, Collectors.toList()));

        List<ModelPartAddDto> modelPartAddDtos = new ArrayList<>();


        Model model = modelBiz.queryById(modelId);
        //同步导入套装标识优化
        List<DataDictionaryDetailViewDto> detailViewDtos = new ArrayList<>();
        if (model.getSuitFlag()) {
            detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SUIT_USED.getCode()).build());
        }


        for (Map.Entry<String, List<EasyPoiPartItemExportVo>> listEntry : listGroupMap.entrySet()) {

            //有布料统计截止不做处理
            if (listEntry.getKey().contains("布料统计")) {
                break;
            }
            EasyPoiPartItemExportVo partItemExportVo = listEntry.getValue().get(0);
            //布种不是包含字母的不做处理
            Matcher matcher = PATTERN.matcher(partItemExportVo.getPartCode());
            if (!matcher.find()) {
                continue;
            }

            ModelPartAddDto partAddDto = ModelPartAddDto.builder().build();
            partAddDto.setPartCode(partItemExportVo.getPartCode());
            partAddDto.setPartName(partItemExportVo.getPartName() + "*(" + partItemExportVo.getNumber() + ")");
            partAddDto.setModelId(modelId);
            partAddDto.setItemNumber(400);


            //bom套装标识根据字典数据匹配,匹配数据字典的备注找到编码为T2，匹配不上默认T1
            String suit = getSuit(model, detailViewDtos, partItemExportVo.getPartName(), partItemExportVo.getPartName());
            partAddDto.setSuit(suit);

            modelPartAddDtos.add(partAddDto);
        }


//        Boolean aBoolean = modelPartBiz.batchAdd(modelPartAddDtos);

        List<String> partIdList = modelPartAddDtos.stream().map(modelPartBiz::add).toList();
        // 同步裁片至加工方案
        syncModelPartToWorkScheme(partIdList);

        //获取裁片导入校验bom的数据
        String checlPartMemo = getcheckPartMemo(modelId);
        return CollUtil.isNotEmpty(partIdList) ? RestResult.success("导入成功" + checlPartMemo) : RestResult.fail("导入失败");

    }

    /**
     * 裁片分包配置 已有款式复制
     * @param partPostVo
     * @return
     */
    @Override
    public Boolean batchModelPartCopy(CropModelPartPutVo partPostVo) {

        if (StrUtil.isBlank(partPostVo.getModelId())){
            throw new ServiceException("款式id为空 请联系管理员");
        }
        if (StrUtil.isBlank(partPostVo.getCopyModelId())){
            throw new ServiceException("请选择复制款式");
        }

        // 获取复制款的裁片数据
        List<ModelPart> sourceModelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(partPostVo.getCopyModelId()).build());
        if (CollUtil.isEmpty(sourceModelPartList)){
            throw new ServiceException("当前复制款还未生成裁片数据 无法复制");
        }

        // 获取目标款式裁片数据
        List<ModelPart> targetModelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(partPostVo.getModelId()).build());
        if (CollUtil.isEmpty(targetModelPartList)){
            throw new ServiceException("当前款还未生成裁片数据 请先维护裁片数据");
        }

        Map<String, List<ModelPart>> modelPartMap = sourceModelPartList.stream().collect(Collectors.groupingBy(ModelPart::getPartName));
        List<ModelPart> updateModelPartList = new ArrayList<>();
        for (ModelPart modelPart : targetModelPartList) {
            if (!modelPartMap.containsKey(modelPart.getPartName())){
                continue;
            }
            ModelPart sourceModelPart = modelPartMap.get(modelPart.getPartName()).get(0);
            modelPart.setItemNumber(sourceModelPart.getItemNumber());
            modelPart.setGeneratePrintStatus(sourceModelPart.getGeneratePrintStatus());
            modelPart.setMaxItemNumber(sourceModelPart.getMaxItemNumber());
            updateModelPartList.add(modelPart);
        }
        if (CollUtil.isNotEmpty(updateModelPartList)){
            modelPartBiz.updateBatchById(updateModelPartList);
        }
        return Boolean.TRUE;
    }


    /**
     * 批量导入款式部位
     *
     * @param file 文件
     * @return
     */
    @Override
    public RestResult<String> importCsvOrExcel(MultipartFile file, String modelId) {
        List<EasyPoiModelPart> importList;
        importList = getEasyPoiModelParts(file, modelId);
        saveImportData(importList, modelId);
        //获取裁片导入校验bom的数据
        String checlPartMemo = getcheckPartMemo(modelId);
        return RestResult.success("导入成功" + checlPartMemo);
    }

    /**
     * 裁片导入新
     * @param file
     * @param modelId
     * @return
     */
    @Override
    public RestResult<String> importExcelTaNew(MultipartFile file, String modelId){
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<EasyPoiModelPartTaNew> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiModelPartTaNew.class, params);
        } catch (Exception e) {
            return RestResult.fail("裁片导入数据为空!");
        }
        //校验过滤布种名称、裁片名称未空的数据
        boolean anyMatch = importList.stream()
                .anyMatch(part -> StrUtil.isBlank(part.getPartName())
                        || StrUtil.isBlank(part.getPartCode())
                        || StrUtil.isBlank(part.getArticleNo()));
        if (anyMatch){
            throw new ServiceException("裁片名称和布种名称不能为空");
        }

        //查询加工工艺
        Map<String, String> dictionaryDetailNameMap = getDictionaryDetailNameMap();

        //查询工艺供应商
        Map<String, String> customerNameToIdMap = getCustomerNameToIdMap(importList);

        //查询bom布种
        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelId).build());
        Map<String, ModelBom> partCodeMap = modelBoms.stream().filter(f -> StrUtil.isNotBlank(f.getPartCode())).collect(Collectors.toMap(ModelBom::getPartCode, Function.identity(),(k1,k2)->k2));

        //查询历史已保存的裁片
        List<String> historyPartNameAndCode = new ArrayList<>();
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelParts)){
            historyPartNameAndCode.addAll(modelParts.stream().map(m -> m.getPartName() + "," + m.getPartCode()).distinct().toList());
        }

        //暂时去除货号校验
        List<ModelPartAddDto> dtoArrayList = new ArrayList<>();
//        LinkedHashMap<String, ModelPartAddDto> linkedHashMap = new LinkedHashMap<>();
        //处理新增数据
        importList.forEach(part -> {
            if (StrUtil.isBlank(part.getPartCode())){
                return;
            }
            if (!partCodeMap.containsKey(part.getPartCode())){
                throw new ServiceException("布种:"+part.getPartCode()+"在bom中不存在");
            }
            if (historyPartNameAndCode.contains(part.getPartName() + "," + part.getPartCode())){
                return;
            }
            ModelPartAddDto modelPartAddDto = new ModelPartAddDto();
            modelPartAddDto.setArticleNo(part.getArticleNo());
            modelPartAddDto.setModelId(modelId);
            modelPartAddDto.setPartCode(part.getPartCode());
            modelPartAddDto.setPartName(part.getPartName());
            modelPartAddDto.setPartNum(part.getSplitQuantity());
            ModelBom modelBom = partCodeMap.get(part.getPartCode());
            modelPartAddDto.setSuit(modelBom.getSuitType());

            if (StrUtil.isNotBlank(part.getDictionaryDetailName()) && StrUtil.isNotBlank(part.getCustomerName())){
                if (!dictionaryDetailNameMap.containsKey(part.getDictionaryDetailName())){
                    throw new ServiceException("字典未配置加工工艺");
                }
                modelPartAddDto.setCustomerName(part.getCustomerName());
                modelPartAddDto.setCustomerId(customerNameToIdMap.get(part.getCustomerName()));
                modelPartAddDto.setCraftDictionaryDetailName(part.getDictionaryDetailName());
                modelPartAddDto.setCraftDictionaryDetailCode(dictionaryDetailNameMap.get(part.getDictionaryDetailName()));
            }
//            linkedHashMap.put(part.getPartName() +","+ part.getPartCode(), modelPartAddDto);

            dtoArrayList.add(modelPartAddDto);
        });


        //获取裁片名称和布种名称和货号分组
        Map<String, List<ModelPartAddDto>> partNameAndCodeAndNoGroup = dtoArrayList.stream().collect(Collectors.groupingBy(m -> m.getPartName() + "," + m.getPartCode() + "," + m.getArticleNo()));

        //导入新增处理加工工艺、供应商
        List<ModelPartAddDto> addList = new ArrayList<>();
        partNameAndCodeAndNoGroup.forEach((k,v)->{
            ModelPartAddDto modelPartAddDto = v.get(0);
            addList.add(modelPartAddDto);

            modelPartAddDto.setCraftDictionaryDetailCode(v.stream().map(ModelPartAddDto::getCraftDictionaryDetailCode).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modelPartAddDto.setCraftDictionaryDetailName(v.stream().map(ModelPartAddDto::getCraftDictionaryDetailName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modelPartAddDto.setCustomerId(v.stream().map(ModelPartAddDto::getCustomerId).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modelPartAddDto.setCustomerName(v.stream().map(ModelPartAddDto::getCustomerName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
        });

        //新增数据
        if (CollUtil.isNotEmpty(addList)){
            modelPartBiz.batchAdd(addList);
        }

//        //新增数据
//        if (CollUtil.isNotEmpty(linkedHashMap)){
//            List<ModelPartAddDto> modelPartAddDtos = linkedHashMap.values().stream().toList();
//            modelPartBiz.batchAdd(modelPartAddDtos);
//        }

        //获取裁片导入校验bom的数据
        return RestResult.success("导入成功");
    }



    private Map<String, String> getDictionaryDetailNameMap() {
        Map<String, String> dictionaryDetailNameMap;
        List<DataDictionaryDetailViewDto> detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).build());
        if (CollUtil.isNotEmpty(detailViewDtos)){
            dictionaryDetailNameMap = detailViewDtos.stream().collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictName, DataDictionaryDetailViewDto::getDictCode));
        }else {
            dictionaryDetailNameMap = new HashMap<>();
        }
        return dictionaryDetailNameMap;
    }

    private Map<String, String> getCustomerNameToIdMap(List<EasyPoiModelPartTaNew> importList) {
        Map<String, String> customerNameToIdMap = new HashMap<>();
        List<String> customerNameList = importList.stream().map(EasyPoiModelPartTaNew::getCustomerName).filter(StrUtil::isNotBlank).distinct().toList();
        if (CollUtil.isNotEmpty(customerNameList)){
            List<DataCustomerViewDto> customerViewDtos = dataCustomerClient.queryList(DataCustomerQueryDto.builder().nameList(customerNameList).build());
            if (CollUtil.isNotEmpty(customerViewDtos)){
                customerNameToIdMap = customerViewDtos.stream().collect(Collectors.toMap(DataCustomerViewDto::getName, DataCustomerViewDto::getId));
            }
        }else {
            customerNameToIdMap = new HashMap<>();
        }
        return customerNameToIdMap;
    }

    /**
     * 检查字符串首字符是否为英文或数字
     *
     * @param part 服务传
     * @return boolean
     */
    private boolean isValidFirstCharT(EasyPoiPartItemExportVo part) {
        if (StrUtil.isBlank(part.getPartName())) {
            return false;
        }
        String partName = part.getPartName();
        // 过滤掉类别名称包含 “款号-”或“款号_”的前缀 再去校验首字符是否为英文或数字
        if (partName.contains("-")){
            String[] split = partName.split("-");
            partName = split[1];
        }else if (partName.contains("_")) {
            String[] split = partName.split("_");
            partName = split[1];
        }
        // 赋值新的类别名称
        part.setPartName(partName);

        char firstChar = partName.charAt(0);
        return (firstChar >= 'A' && firstChar <= 'Z') ||
                (firstChar >= 'a' && firstChar <= 'z') ||
                (firstChar >= '0' && firstChar <= '9');
    }

    /**
     * 检查字符串首字符是否为英文或数字
     *
     * @param part 服务传
     * @return boolean
     */
    private boolean isValidFirstChar(EasyPoiModelPart part) {
        if (StrUtil.isBlank(part.getCategory())) {
            return false;
        }
        String category = part.getCategory();
        // 过滤掉类别名称包含 “款号-”或“款号_”的前缀 再去校验首字符是否为英文或数字
        if (category.contains("-")){
            String[] split = category.split("-");
            category = split[1];
        }else if (category.contains("_")) {
            String[] split = category.split("_");
            category = split[1];
        }
        // 赋值新的类别名称
        part.setCategory(category);

        char firstChar = category.charAt(0);
        return (firstChar >= 'A' && firstChar <= 'Z') ||
                (firstChar >= 'a' && firstChar <= 'z') ||
                (firstChar >= '0' && firstChar <= '9');
    }



    /**
     * 裁片信息导入公共处理方法
     *
     * @param file
     * @param modelId
     * @return
     * @throws Exception
     */
    private static List<EasyPoiModelPart> getEasyPoiModelParts(MultipartFile file, String modelId) {

        byte[] fileStream;

        try {
            fileStream = file.getBytes();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }
        //输入流转换
        List<EasyPoiModelPart> importList = new ArrayList<>();
        //修改为可以重复读的比特流
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(fileStream);

        try {

            //校验文件名,转换不同类型
            String originalFilename = file.getOriginalFilename();
            assert originalFilename != null;
            String fileSuffix = originalFilename.substring(originalFilename.lastIndexOf(".") + 1);

            if (ExcelType.CSV.getCode().equals(fileSuffix)) {
                CsvImportParams params = new CsvImportParams();
                params.setEncoding("GBK");
                params.setTitleRows(0);
                params.setHeadRows(1);
                importList = CsvImportUtil.importCsv(byteArrayInputStream, EasyPoiModelPart.class, params);
                //通过关键字段删除空行
                importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getDescribe())).toList();
                if (CollUtil.isEmpty(importList)) {
                    byteArrayInputStream.reset();
                    List<EasyPoiModelPartConver> importCsv = CsvImportUtil.importCsv(byteArrayInputStream, EasyPoiModelPartConver.class, params);
                    importList = ModelPartMapper.INSTANCE.converVo2EasyVo(importCsv);
                }
            } else if (ExcelType.XLS.getCode().equals(fileSuffix) || ExcelType.XLSX.getCode().equals(fileSuffix)) {
                ImportParams params = new ImportParams();
                importList = ExcelImportUtil.importExcel(byteArrayInputStream, EasyPoiModelPart.class, params);
            }
        } catch (Exception e) {
            log.error("款式裁片导入失败：" + e.getMessage());
            throw new ServiceException("导入出错");
        }
        return importList;
    }


    @Override
    public RestResult<ObjectNode> importCsvOrExcelVerify(MultipartFile file, String modelId) {
        List<EasyPoiModelPart> importList;
        importList = getEasyPoiModelParts(file, modelId);
        AtomicBoolean promptStatus = new AtomicBoolean(false);
        //校验错误列表
        String prompt = "";
        boolean containsTarget = importList.stream()
                .anyMatch(f -> f.getCategory().contains("-"));
        if (containsTarget) {
            prompt = "裁片名称中存在款号，是否删除";
            promptStatus.set(Boolean.TRUE);
        }
        ObjectNode jsonNodes = JsonUtils.createJson();
        ArrayNode arrayJson = JsonUtils.createArrayJson();
        arrayJson.add(prompt);
        jsonNodes.put("promptStatus", promptStatus.get());
        jsonNodes.set("prompt", arrayJson);
        jsonNodes.put("status", "2");
        return RestResult.success(jsonNodes);
    }

    /**
     * 裁片分包已被设置入库查询
     *
     * @param modelPartList 裁片列表
     * @return
     */
    private ArrayNode getJsonNodeList(List<ModelPart> modelPartList) {
        Map<String, List<ModelPart>> partCodeGroup = modelPartList.stream().collect(Collectors.groupingBy(ModelPart::getPartCode));
        Set<String> partCodeSet = partCodeGroup.keySet();

        //查询字段排序
        DataDictionaryDetailQueryDto detailQueryDto = DataDictionaryDetailQueryDto
                .builder()
                .dictionaryCode(SelectDataSource.BOM_PART_CODE.getCode())
                .dictCodeList(new ArrayList<>(partCodeSet))
                .build();
        List<DataDictionaryDetailViewDto> detailViewDtoList = dataDictionaryDetailClient.queryList(detailQueryDto);

        ArrayNode arrayJson = JsonUtils.createArrayJson();
        for (DataDictionaryDetailViewDto dataDictionaryDetailViewDto : detailViewDtoList) {

            List<ModelPart> modelPartGroupList = partCodeGroup.get(dataDictionaryDetailViewDto.getDictCode());
            //第一次长度尽量分组长度,其他使用0
            int rowSpan = modelPartGroupList.size();
            for (int i = 0; i < modelPartGroupList.size(); i++) {

                ModelPart modelPart = modelPartGroupList.get(i);

                ObjectNode json = JsonUtils.createJson();
                //布种
                json.put("partCode", modelPart.getPartCode());
                //裁片明细
                json.put("partName", modelPart.getPartName());
                //分包数量设置
                json.put("itemNumber", modelPart.getItemNumber());
                json.put("generatePrintStatus", modelPart.getGeneratePrintStatus());
                json.put("clothPrintRulesStatus", modelPart.getClothPrintRulesStatus() != null ?  modelPart.getClothPrintRulesStatus() : false);
                json.put("maxItemNumber", modelPart.getMaxItemNumber());
                json.put("partId", modelPart.getId());
                //布种合并单元格
                ObjectNode partNameCellConfig = JsonUtils.createJson();
                partNameCellConfig.put("rowSpan", rowSpan);
                json.putPOJO("partCode_cellConfig", partNameCellConfig);
                //分包设置合并单元格
//                ObjectNode itemNumberCellConfig = JsonUtils.createJson();
//                itemNumberCellConfig.put("rowSpan",rowSpan);
//                json.putPOJO("itemNumber_cellConfig",itemNumberCellConfig);

                ObjectNode maxItemNumberCellConfig = JsonUtils.createJson();
                maxItemNumberCellConfig.put("rowSpan", rowSpan);
                json.putPOJO("maxItemNumber_cellConfig", maxItemNumberCellConfig);
                arrayJson.add(json);
                rowSpan = 0;
            }
        }
        return arrayJson;
    }

    /**
     * 处理新增数据
     *
     * @param addDto 新增dto
     */
    private void handleAdd(ModelPartAddDto addDto) {

        //校验裁片名称是否重复
        ModelPart modelPart = modelPartBiz.queryByModel(ModelPartQueryDto.builder().modelId(addDto.getModelId()).eqPartCode(addDto.getPartCode()).eqPartName(addDto.getPartName()).build());
        if (ObjectUtil.isNotEmpty(modelPart)) {
            throw new ServiceException("裁片名称不可重复");
        }


        //工艺
        if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())) {
            //目前供应商是手填的
            if (StrUtil.isBlank(addDto.getCustomerId()) && StrUtil.isBlank(addDto.getCustomerName())) {
                throw new ServiceException("选择完工艺必须选供应商");
            }
            //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
            if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())){
                DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).dictCode(addDto.getCraftDictionaryDetailCode()).build());
                if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                    addDto.setCraftDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                }
            }
        }

        //客商
        if (StrUtil.isNotBlank(addDto.getCustomerId()) || StrUtil.isNotBlank(addDto.getCustomerName())) {
            if (StrUtil.isBlank(addDto.getCraftDictionaryDetailCode())) {
                throw new ServiceException("选择供应商必须选工艺");
            }
            //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
            if (StrUtil.isNotBlank(addDto.getCustomerId())){
                DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(addDto.getCustomerId());
                if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                    addDto.setCustomerName(dataCustomerViewDto.getName());
                }
            }
        }


        //处理工艺和客商
        handleBatchAddOrUpdateCraftAndCustomer(addDto);


        //物料
//        if (StrUtil.isBlank(addDto.getMaterialId()) && StrUtil.isNotBlank(addDto.getMaterialName())) {
//            throw new ServiceException("当前物料:" + addDto.getMaterialName() + ",在基础数据没有维护");
//        }
//
//        if (StrUtil.isBlank(addDto.getMaterialId())) {
//            throw new ServiceException("当前布种没有对应物料");
//        }
        DataMaterialViewDto dataMaterialViewDto = null;
        if (StrUtil.isNotBlank(addDto.getMaterialId())) {
            dataMaterialViewDto = dataMaterialClient.queryById(addDto.getMaterialId());
        }
        if (dataMaterialViewDto != null) {
            addDto.setMaterialName(dataMaterialViewDto.getName());
            addDto.setMidCategory(dataMaterialViewDto.getMidCategory());
            addDto.setMidCategoryName(dataMaterialViewDto.getMidCategoryName());
        }

    }

    private void handleBatchAddOrUpdateCraftAndCustomer(ModelPartAddDto addDto) {
        if (CollUtil.isNotEmpty(addDto.getCraftAndCustomerList())){

            addDto.getCraftAndCustomerList().forEach(addDtoItem -> {

                //工艺
                if (StrUtil.isNotBlank(addDtoItem.getCraftDictionaryDetailCode())) {
                    //目前供应商是手填的
                    if (StrUtil.isBlank(addDtoItem.getCustomerId()) && StrUtil.isBlank(addDtoItem.getCustomerName())) {
                        throw new ServiceException("选择完工艺必须选供应商");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDtoItem.getCraftDictionaryDetailCode())){
                        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).dictCode(addDto.getCraftDictionaryDetailCode()).build());
                        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                            addDtoItem.setCraftDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                        }
                    }
                }

                //客商
                if (StrUtil.isNotBlank(addDtoItem.getCustomerId()) || StrUtil.isNotBlank(addDtoItem.getCustomerName())) {
                    if (StrUtil.isBlank(addDtoItem.getCraftDictionaryDetailCode())) {
                        throw new ServiceException("选择供应商必须选工艺");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDtoItem.getCustomerId())){
                        DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(addDtoItem.getCustomerId());
                        if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                            addDtoItem.setCustomerName(dataCustomerViewDto.getName());
                        }
                    }
                }
            });
            addDto.setCraftDictionaryDetailCode(addDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailCode).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            addDto.setCraftDictionaryDetailName(addDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            addDto.setCustomerId(addDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerId).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            addDto.setCustomerName(addDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
        }
    }


    private void check(ModelPartModifyDto modifyDto) {
        //校验裁片名称是否重复
        ModelPart modelPart = modelPartBiz.queryById(modifyDto.getId());
        if (modifyDto.getPartName() != null && !modifyDto.getPartName().equals(modelPart.getPartName())) {
            throw new ServiceException("裁片名称不可修改");
        }
        ModelPart modelPartDto = modelPartBiz.queryByModel(ModelPartQueryDto.builder().modelId(modifyDto.getModelId()).eqPartCode(modifyDto.getPartCode()).eqPartName(modifyDto.getPartName()).build());
        if (ObjectUtil.isNotEmpty(modelPartDto) && !modelPartDto.getId().equals(modifyDto.getId())) {
            throw new ServiceException("当前裁片已有布种:" + modifyDto.getPartCode());
        }


        //工艺
        if (StrUtil.isNotBlank(modifyDto.getCraftDictionaryDetailCode())) {
            //目前供应商是手填的
            if (StrUtil.isBlank(modifyDto.getCustomerId()) && StrUtil.isBlank(modifyDto.getCustomerName())) {
                throw new ServiceException("选择完工艺必须选供应商");
            }
            //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
            if (StrUtil.isNotBlank(modifyDto.getCraftDictionaryDetailCode())){
                DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).dictCode(modifyDto.getCraftDictionaryDetailCode()).build());
                if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                    modifyDto.setCraftDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                }
            }
        }

        //客商
        if (StrUtil.isNotBlank(modifyDto.getCustomerId()) || StrUtil.isNotBlank(modifyDto.getCustomerName())) {
            if (StrUtil.isBlank(modifyDto.getCraftDictionaryDetailCode())) {
                throw new ServiceException("选择供应商必须选工艺");
            }
            //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
            if (StrUtil.isNotBlank(modifyDto.getCustomerId())){
                DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(modifyDto.getCustomerId());
                if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                    modifyDto.setCustomerName(dataCustomerViewDto.getName());
                }
            }
        }


        //批量处理工艺和供应商
        handleBatchAddOrUpdateCraftAndCustomer(modifyDto);

        //物料
//        if (StrUtil.isBlank(modifyDto.getMaterialId()) && StrUtil.isNotBlank(modifyDto.getMaterialName())) {
//            throw new ServiceException("当前物料:" + modifyDto.getMaterialName() + ",在基础数据没有维护");
//        }
        //物料
//        if (StrUtil.isBlank(modifyDto.getMaterialId())) {
//            throw new ServiceException("当前布种没有对应物料");
//        }
    }

    private void handleBatchAddOrUpdateCraftAndCustomer(ModelPartModifyDto modifyDto) {
        if (CollUtil.isNotEmpty(modifyDto.getCraftAndCustomerList())){

            modifyDto.getCraftAndCustomerList().forEach(addDto -> {

                //工艺
                if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())) {
                    //目前供应商是手填的
                    if (StrUtil.isBlank(addDto.getCustomerId()) && StrUtil.isBlank(addDto.getCustomerName())) {
                        throw new ServiceException("选择完工艺必须选供应商");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDto.getCraftDictionaryDetailCode())){
                        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.PRINTING_PROCESS.getCode()).dictCode(addDto.getCraftDictionaryDetailCode()).build());
                        if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)) {
                            addDto.setCraftDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
                        }
                    }
                }

                //客商
                if (StrUtil.isNotBlank(addDto.getCustomerId()) || StrUtil.isNotBlank(addDto.getCustomerName())) {
                    if (StrUtil.isBlank(addDto.getCraftDictionaryDetailCode())) {
                        throw new ServiceException("选择供应商必须选工艺");
                    }
                    //兼容老的业务，老的业务是选择供应商，新的是直接手动输入
                    if (StrUtil.isNotBlank(addDto.getCustomerId())){
                        DataCustomerViewDto dataCustomerViewDto = dataCustomerClient.queryById(addDto.getCustomerId());
                        if (ObjectUtil.isNotEmpty(dataCustomerViewDto)) {
                            addDto.setCustomerName(dataCustomerViewDto.getName());
                        }
                    }
                }
            });
            modifyDto.setCraftDictionaryDetailCode(modifyDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailCode).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modifyDto.setCraftDictionaryDetailName(modifyDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCraftDictionaryDetailName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modifyDto.setCustomerId(modifyDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerId).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
            modifyDto.setCustomerName(modifyDto.getCraftAndCustomerList().stream().map(ModelPartCraftAndCustomerDto::getCustomerName).distinct().filter(StrUtil::isNotBlank).collect(Collectors.joining(",")));
        }
    }


    /**
     * 导入数据处理
     *
     * @param importList 导入数据
     */
    private void saveImportData(List<EasyPoiModelPart> importList, String modelId) {
        List<EasyPoiModelPart> poiModelParts = importList.stream().filter(part -> isValidFirstChar(part)).toList();
        if (CollUtil.isNotEmpty(poiModelParts)) {
            throw new ServiceException("裁片名称存在款号内容，请先删除: " + poiModelParts.stream().map(EasyPoiModelPart::getCategory).distinct().collect(Collectors.joining(",")));
        }

        //查询基础数据布种
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.BOM_PART_CODE.getCode()).build());
        if (CollUtil.isEmpty(dataDictionaryDetailViewDtos)) {
            throw new ServiceException("字典布种数据未维护");
        }
        Set<String> partCodeSet = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).collect(Collectors.toSet());


        Model model = modelBiz.queryById(modelId);
        //同步导入套装标识优化
        List<DataDictionaryDetailViewDto> detailViewDtos = new ArrayList<>();
        if (model.getSuitFlag()) {
            detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SUIT_USED.getCode()).build());
        }


        //查询裁片信息
        Set<String> codeAndNameSet = new HashSet<>();
        List<ModelPart> modelParts = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
        if (CollUtil.isNotEmpty(modelParts)) {
            codeAndNameSet = modelParts.stream().map(m -> m.getPartCode() + "-" + m.getPartName()).collect(Collectors.toSet());
        }


        int num = 1;
        //新增
        List<ModelPartAddDto> addDtos = new ArrayList<>();
        //校验错误列表
        List<String> exceptionStrList = new ArrayList<>();
        for (EasyPoiModelPart easyPoiModelPart : importList) {
            //描述
            String describe = easyPoiModelPart.getDescribe();
            //类别
            String category = easyPoiModelPart.getCategory();

            if (StrUtil.isBlank(describe) || StrUtil.isBlank(category)) {
                exceptionStrList.add("第" + num + "行,数据有空");
                num++;
                continue;
            }


            if (describe.length() < 3) {
                exceptionStrList.add("第" + num + "行,描述小于三个字");
                num++;
                continue;
            }


            //描述 -> 布种
//            char partCodeChar = describe.charAt(0);
//            String partCode = String.valueOf(partCodeChar);
//            if (!partCodeSet.contains(partCode)) {
//                exceptionStrList.add("第" + num + "行,描述第一个字符的布种没有在字典数据维护," + partCode + ";");
//                num++;
//                continue;
//            }


            //bom套装标识根据字典数据匹配,匹配数据字典的备注找到编码为T2，匹配不上默认T1
            String suit = getSuit(model, detailViewDtos, easyPoiModelPart.getCategory(), category);

            //导入模版存在同裁片不同布种以空格符做区分然后系统体现两行
            //describe =  OX1 QX2
            String[] split = describe.split(",");

            for (String oldDescribeSplit : split) {
                if (StrUtil.isBlank(oldDescribeSplit)) {
                    continue;
                }

                String describeSplit = oldDescribeSplit.replace(" ", "");
                //描述 -> 布种
                char partCodeChar = describeSplit.charAt(0);
                String partCode = String.valueOf(partCodeChar);
                if (!partCodeSet.contains(partCode)) {
                    exceptionStrList.add("第" + num + "行,描述第一个字符的布种没有在字典数据维护," + partCode + ";");
                    num++;
                    break;
                }


                //类别 ->  裁片名称
                String substring = describeSplit.substring(2);
                String partName = category + "*" + substring;

                //校验是否存在  布种+裁片名称重复了
                String checkCodeAndName = partCode + "-" + partName;
                if (codeAndNameSet.contains(checkCodeAndName)) {
                    exceptionStrList.add("第" + num + "行,组成规则已在数据库维护过,布种:" + partCode + ",裁片名称:" + partName + ";");
                    num++;
                    break;
                }

                //裁片
                ModelPartAddDto modelPartAddDto = new ModelPartAddDto();
                modelPartAddDto.setPartCode(partCode);
                modelPartAddDto.setPartName(partName);
                modelPartAddDto.setModelId(modelId);
                modelPartAddDto.setItemNumber(400);
                //套装标识
                modelPartAddDto.setSuit(suit);

                //裁片数量
                //判断裁片数量是否是数字
                if (substring.matches("\\d+")) {
                    modelPartAddDto.setPartNum(Integer.parseInt(substring));
                }

                addDtos.add(modelPartAddDto);
            }
            num++;

        }

        if (CollUtil.isNotEmpty(exceptionStrList)) {
            throw new ServiceException("导入失败:" + JSON.toJSONString(exceptionStrList));
        }
//        //判断是否要删除裁片名称前面的款号
//        if (Boolean.TRUE.equals(status)) {
//            addDtos.forEach(f -> f.setPartName(f.getPartName().substring(f.getPartName().indexOf("-") + 1)));
//        }

        List<String> partIdList = addDtos.stream().map(modelPartBiz::add).toList();
        // 同步裁片至加工方案
        syncModelPartToWorkScheme(partIdList);

    }

    private static String getSuit(Model model, List<DataDictionaryDetailViewDto> detailViewDtos, String easyPoiModelPart, String category) {
        String suit = "";
        if (model.getSuitFlag() && CollUtil.isNotEmpty(detailViewDtos) && StrUtil.isNotBlank(easyPoiModelPart)) {

            DataDictionaryDetailViewDto detailViewDto = detailViewDtos.stream().filter(d -> String.valueOf(category.charAt(0)).equals(d.getMemo())).findFirst().orElse(null);
            if (detailViewDto != null) {
                suit = detailViewDto.getDictCode();
            } else {
                suit = "T1";
            }
        }
        return suit;
    }

    private String getcheckPartMemo(String modelId) {
        //校验导入比对裁片布种
        String checlPartMemo = "";
        //查询bom里面布种
        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(modelId).build());
        List<String> bomPartCodeList = modelBoms.stream().map(ModelBom::getPartCode).filter(StrUtil::isNotBlank).toList();
        if (CollUtil.isNotEmpty(bomPartCodeList) && bomPartCodeList.size() > 0) {
            //返回提示信息
            Set<String> returnPartCode = new HashSet<>();

            //校验裁片信息是否有裁片
            List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelId).build());
            if (CollUtil.isNotEmpty(modelPartList)) {
                List<String> partCodeList = modelPartList.stream().map(ModelPart::getPartCode).distinct().toList();
                bomPartCodeList.forEach(partCode -> {
                    if (!partCodeList.contains(partCode)) {
                        returnPartCode.add(partCode);
                    }
                });
            } else {
                returnPartCode.addAll(bomPartCodeList);
            }
            checlPartMemo = com.alibaba.fastjson2.JSON.toJSONString(returnPartCode) + "布种无裁片请检查";
        }
        return checlPartMemo;
    }

}
