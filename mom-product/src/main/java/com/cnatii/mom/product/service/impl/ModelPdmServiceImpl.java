package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.enums.BooleanEnum;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.*;
import com.cnatii.mom.common.data.dto.add.DataMaterialAddDto;
import com.cnatii.mom.common.data.dto.modify.DataMaterialModifyDto;
import com.cnatii.mom.common.data.dto.query.*;
import com.cnatii.mom.common.data.dto.view.*;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.crop.PartCodeStatus;
import com.cnatii.mom.common.enums.data.*;
import com.cnatii.mom.common.enums.pdm.NodeNameColorEnum;
import com.cnatii.mom.common.enums.pdm.SamplingTaskProocessStatus;
import com.cnatii.mom.common.enums.pdm.SamplingTaskStatus;
import com.cnatii.mom.common.enums.product.PreJobStatus;
import com.cnatii.mom.common.enums.product.Stage;
import com.cnatii.mom.common.enums.product.TaskTypeEnum;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.pdm.client.*;
import com.cnatii.mom.common.pdm.dto.add.*;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskProocessModifyDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.*;
import com.cnatii.mom.common.pdm.dto.view.*;
import com.cnatii.mom.common.product.dto.add.*;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.common.third.client.ThirdEScmClient;
import com.cnatii.mom.common.third.dto.escm.*;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.dao.ModelDao;
import com.cnatii.mom.product.entity.*;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.mapper.ModelMapper;
import com.cnatii.mom.product.mapper.ModelSizeMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.ModelPdmService;
import com.cnatii.mom.product.service.ModelService;
import com.cnatii.mom.product.vo.input.ModelPdmInsPostVo;
import com.cnatii.mom.product.vo.input.ModelPostVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.input.ModelSewingPriceImportVo;
import com.cnatii.mom.product.vo.input.poi.EasyPoiPdmModel;
import com.cnatii.mom.product.vo.input.poi.EasyPoiPdmModelSize;
import com.cnatii.mom.product.vo.output.ModelExportVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.ModelSizeGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式基础信息 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
@Slf4j
public class ModelPdmServiceImpl implements ModelPdmService {


    @Resource
    private ModelService modelService;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private ModelBiz modelBiz;
    @Resource
    private ModelSizeBiz modelSizeBiz;
    @Resource
    private PdmModelConfirmClient pdmModelConfirmClient;
    @Resource
    private PdmModelDetailSizeClient pdmModelDetailSizeClient;
    @Resource
    private PdmModelSizeGroupClient pdmModelSizeGroupClient;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private DataStyleClassifyClient dataStyleClassifyClient;

    @Resource
    private DataBusinessPieceClient dataBusinessPieceClient;

    @Resource
    private DataSeriesClient seriesClient;

    @Resource
    private DataTopicClient dataTopicClient;

    @Resource
    private DataDictionaryDetailClient dictionaryDetailClient;

    @Resource
    private ThirdEScmClient thirdEScmClient;

    @Resource
    private DataCustomerClient dataCustomerClient;

    @Resource
    private ModelBomBiz modelBomBiz;

    @Resource
    private DataMaterialClient dataMaterialClient;

    @Resource
    private ModelBomItemBiz modelBomItemBiz;

    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    @Resource
    private PdmModelPrintEmbroideryClient pdmModelPrintEmbroideryClient;

    @Resource
    private PdmModelPlushFillingClient pdmModelPlushFillingClient;

    @Resource
    private PdmModelPlushFillingDetailClient pdmModelPlushFillingDetailClient;

    @Resource
    private PdmModelNodeExplainClient pdmModelNodeExplainClient;

    @Resource
    private PdmModelSizeGroupDetailClient pdmModelSizeGroupDetailClient;

    @Resource
    private PdmModelSamplingTaskProocessClient pdmModelSamplingTaskProocessClient;

    @Resource
    private PdmModelSamplingTaskClient pdmModelSamplingTaskClient;

    @Resource
    private ModelDevelopOrderClient modelDevelopOrderClient;

    @Resource
    private PdmModelBarCodeClient pdmModelBarCodeClient;

    @Resource
    private PdmModelDetailBarCodeClient pdmModelDetailBarCodeClient;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataSizeClient dataSizeClient;

    @Resource
    private DataProcessConfigClient configClient;

    @Resource
    private PurchaseUnitClient purchaseUnitClient;

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private SampleProductionReportClient sampleProductionReportClient;

    @Resource
    private PreJobBiz preJobBiz;

    @Resource
    private PrePlanSizeBiz prePlanSizeBiz;

    @Resource
    private ModelDao modelDao;
    private static final String SIZE_TYPE_NAME = "大货";

    @Override
    public Boolean insertModel(ModelPostVo postModelVo) {
        // 1、新增处理
        ModelAddDto addDto = ModelMapper.INSTANCE.postVo2Dto(postModelVo);
        addDto.setSourceType(Source.INSERT.getCode());
        if (StrUtil.isNotBlank(addDto.getMerchandiser())) {
            AccountUserViewDto userViewDto = accountUserClient.getUserById(addDto.getMerchandiser());
            if (ObjectUtil.isNotEmpty(userViewDto)) {
                addDto.setMerchandiserName(userViewDto.getName());
            }
        }
        if (StrUtil.isNotBlank(addDto.getPatternMaker())) {
            AccountUserViewDto userViewDto = accountUserClient.getUserById(addDto.getPatternMaker());
            if (ObjectUtil.isNotEmpty(userViewDto)) {
                addDto.setPatternMakerName(userViewDto.getName());
            }
        }
        // 复制人员
        copyAddAccount(addDto);
        return modelService.insertModel(addDto);
    }

    /**
     * 生成开发款式基础信息(同安)
     *
     * @param postModelVo
     * @return
     */
    @Override
    public Boolean taInsertModel(ModelPdmInsPostVo postModelVo) {
        // 1、新增处理
        ModelAddDto addDto = ModelMapper.INSTANCE.postVo2Dto(postModelVo);
        addDto.setSourceType(Source.INSERT.getCode());
        addDto.setId(IdUtil.getSnowflakeNextIdStr());
        Boolean insertModelFlag = modelService.insertModel(addDto);
        if (!insertModelFlag) {
            throw new ServiceException("新增开发款式失败");
        }
        //新增开发订单
        ModelSamplingTaskAddDto taskAddDto = ModelSamplingTaskAddDto.builder()
                .modelId(addDto.getId())
                .build();
        insertModelFlag = pdmModelSamplingTaskClient.modelAddSyncTaskBatchAdd(taskAddDto);
        return insertModelFlag;
    }


    /**
     * 复制人员(新增)
     *
     * @param addDto 新增dto
     */
    private void copyAddAccount(ModelAddDto addDto) {
        if (StrUtil.isNotBlank(addDto.getMerchandiserName()) && StrUtil.isNotBlank(addDto.getMerchandiser())) {
            return;
        }
        // 复制版式和跟单员
        ModelQueryDto modelQueryDto = ModelQueryDto.builder().eqModelCode(addDto.getModelCode()).build();
        modelQueryDto.setSortColumn("-create_time");
        List<Model> modelList = modelBiz.queryList(modelQueryDto);
        if (CollUtil.isEmpty(modelList)) {
            return;
        }
        if (StrUtil.isBlank(addDto.getMerchandiserName())) {
            addDto.setMerchandiser(modelList.get(0).getMerchandiser());
            addDto.setMerchandiserName(modelList.get(0).getMerchandiserName());
        }

        if (StrUtil.isBlank(addDto.getPatternMakerName())) {
            addDto.setPatternMaker(modelList.get(0).getPatternMaker());
            addDto.setPatternMakerName(modelList.get(0).getPatternMakerName());
        }

    }


    /**
     * 复制人员（更新）
     *
     * @param modifyDto 更新dto
     */
    private void copyUpdateAccount(ModelModifyDto modifyDto) {
        if (StrUtil.isNotBlank(modifyDto.getMerchandiserName()) && StrUtil.isNotBlank(modifyDto.getMerchandiser())) {
            return;
        }
        // 复制版式和跟单员
        ModelQueryDto modelQueryDto = ModelQueryDto.builder().eqModelCode(modifyDto.getModelCode()).build();
        modelQueryDto.setSortColumn("-create_time");
        List<Model> modelList = modelBiz.queryList(modelQueryDto);
        if (CollUtil.isEmpty(modelList)) {
            return;
        }
        if (StrUtil.isBlank(modifyDto.getMerchandiserName())) {
            modifyDto.setMerchandiser(modelList.get(0).getMerchandiser());
            modifyDto.setMerchandiserName(modelList.get(0).getMerchandiserName());
        }

        if (StrUtil.isBlank(modifyDto.getPatternMakerName())) {
            modifyDto.setPatternMaker(modelList.get(0).getPatternMaker());
            modifyDto.setPatternMakerName(modelList.get(0).getPatternMakerName());
        }

    }

    @Override
    public Boolean updateModel(ModelPutVo putModelVo) {
        // 1、更新处理
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);
        //每次修改,默认将确认款式状态改为待确认
//        modifyDto.setModelStatus(Boolean.FALSE);

        if (StrUtil.isNotBlank(putModelVo.getMerchandiser()) || StrUtil.isNotBlank(putModelVo.getPatternMaker())) {
            Map<String, AccountUserViewDto> userMap = new HashMap<>();
            List<AccountUserViewDto> accountUserViewDtoList = accountUserClient.getAllInfo(Arrays.asList(modifyDto.getMerchandiser(), modifyDto.getPatternMaker()).stream().filter(StrUtil::isNotBlank).toList());
            if (CollUtil.isNotEmpty(accountUserViewDtoList)) {
                userMap = accountUserViewDtoList.stream().collect(Collectors.toMap(AccountUserViewDto::getId, user -> user));
            }
            modifyDto.setMerchandiser(putModelVo.getMerchandiser());
            modifyDto.setMerchandiserName(userMap.containsKey(modifyDto.getMerchandiser()) ? userMap.get(modifyDto.getMerchandiser()).getName() : null);
            modifyDto.setPatternMaker(putModelVo.getPatternMaker());
            modifyDto.setPatternMakerName(userMap.containsKey(modifyDto.getPatternMaker()) ? userMap.get(modifyDto.getPatternMaker()).getName() : null);
        }
        if (StrUtil.isBlank(putModelVo.getMerchandiser())) {
            modifyDto.setMerchandiserName(null);
        }
        if (StrUtil.isBlank(putModelVo.getPatternMaker())) {
            modifyDto.setPatternMakerName(null);
        }
//        copyUpdateAccount(modifyDto);
        // 更新打样任务流程配置中的版师
        if (StrUtil.isNotBlank(modifyDto.getPatternMaker()) || StrUtil.isNotBlank(modifyDto.getMerchandiser())) {
            ModelAddDto modelAddDto = new ModelAddDto();
            BeanUtils.copyProperties(modifyDto, modelAddDto);
            modelAddDto.setIdList(Collections.singletonList(modelAddDto.getId()));
            updateModelSamplingTaskProocess(modelAddDto);
        }

        modifyDto.setDeliveryDate(putModelVo.getDeliveryDate());


        //货号赋值
        if (CollUtil.isNotEmpty(modifyDto.getModelColourList())) {
            modifyDto.setModelColourGroupList(modifyDto.getModelColourList());
        }
        if (ObjUtil.isNotEmpty(modifyDto.getDeliveryDate())) {
            // 维护交期日期
            this.modelDeliveryDateUpdateHandle(modifyDto.getId(), modifyDto.getDeliveryDate());
        }

        return modelService.updateModel(modifyDto);
    }


    /**
     * (同安)更新款式基础信息
     *
     * @param putModelVo
     * @return
     */
    @Override
    public Boolean taUpdateModel(ModelPutVo putModelVo) {
        // 1、更新处理
        ModelModifyDto modifyDto = ModelMapper.INSTANCE.putVo2Dto(putModelVo);
        //每次修改,默认将确认款式状态改为待确认
        modifyDto.setModelStatus(Boolean.FALSE);

        modifyDto.setDeliveryDate(putModelVo.getDeliveryDate());
        //货号赋值
        if (CollUtil.isNotEmpty(modifyDto.getModelColourList())) {
            modifyDto.setModelColourGroupList(modifyDto.getModelColourList());
        }
        return modelService.updateModel(modifyDto);
    }

    @Override
    public Boolean delete(String id) {
        List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtos = pdmModelSamplingTaskClient.queryList(ModelSamplingTaskQueryDto.builder().modelId(id).build());
        if (CollUtil.isEmpty(modelSamplingTaskViewDtos)) {
            return modelService.delete(id);
        }
        List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtoList = modelSamplingTaskViewDtos.stream().filter(s -> s.getTaskStatus().equals(2) && !s.getSamplingStatus().equals(SamplingTaskStatus.PREPARE.getCode())).toList();
        if (CollUtil.isNotEmpty(modelSamplingTaskViewDtoList)) {
            throw new CheckedException("该款式对应的打样任务将已进行生产,不能删除");
        }

        // 删除打样任务
        List<String> samplingTaskIdList = modelSamplingTaskViewDtos.stream().map(ModelSamplingTaskViewDto::getId).toList();

        // 删除款尺码
        List<String> barcodeIdList = new ArrayList<>();
        List<ModelBarcodeViewDto> modelBarcodeViewDtos = pdmModelBarCodeClient.queryList(ModelBarcodeQueryDto.builder().modelId(id).sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isNotEmpty(modelBarcodeViewDtos)) {
            barcodeIdList = modelBarcodeViewDtos.stream().map(ModelBarcodeViewDto::getId).distinct().toList();
        }

        // 删除款尺码明细
        List<String> detailBarcodeIdList = new ArrayList<>();
        if (CollUtil.isNotEmpty(barcodeIdList)) {
            List<ModelDetailBarcodeViewDto> modelDetailBarcodeViewDtos = pdmModelDetailBarCodeClient.queryList(ModelDetailBarcodeQueryDto.builder().modelId(id).modelBarcodeIdList(barcodeIdList).build());
            if (CollUtil.isNotEmpty(modelDetailBarcodeViewDtos)) {
                detailBarcodeIdList = modelDetailBarcodeViewDtos.stream().map(ModelDetailBarcodeViewDto::getId).distinct().toList();
            }
        }


        // 删除尺码表
        List<String> detailSizeIdList = new ArrayList<>();
        List<ModelDetailSizeViewDto> modelDetailSizeViewDtos = pdmModelDetailSizeClient.queryList(ModelDetailSizeQueryDto.builder().modelId(id).sampleingTaskIdList(samplingTaskIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizeViewDtos)) {
            detailSizeIdList = modelDetailSizeViewDtos.stream().map(ModelDetailSizeViewDto::getId).distinct().toList();
        }

        if (CollUtil.isNotEmpty(detailSizeIdList)) {
            pdmModelDetailSizeClient.batchDelete(detailSizeIdList);
        }
        if (CollUtil.isNotEmpty(samplingTaskIdList)) {
            pdmModelSamplingTaskClient.batchDelete(samplingTaskIdList);
        }
        if (CollUtil.isNotEmpty(detailBarcodeIdList)) {
            pdmModelDetailBarCodeClient.batchDelete(detailBarcodeIdList);
        }
        if (CollUtil.isNotEmpty(barcodeIdList)) {
            pdmModelBarCodeClient.batchDelete(barcodeIdList);
        }

        return modelService.delete(id);
    }

    @Override
    public RestResult<List<ModelGetVo>> queryModelPage(ModelQueryVo queryModelVo) {

        //1、信息转换处理
        ModelQueryDto queryModelDto = ModelMapper.INSTANCE.queryVo2Dto(queryModelVo);
        //sql注入
        queryModelDto.setSortColumn(queryModelVo.getSortColumn());
        //2、查询处理
        PageInfo<ModelViewDto> pageInfo = modelService.queryModelPage(queryModelDto);

        List<ModelGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = ModelMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());

            // 3、数据处理
            initializeResponseData(getVoList);
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);

    }

    private void initializeResponseData(List<ModelGetVo> getVoList) {
        //查询款式确认信息
        List<String> mdeolIdList = getVoList.stream().map(ModelGetVo::getId).toList();
        ModelConfirmQueryDto queryDto = ModelConfirmQueryDto.builder().modelIdList(mdeolIdList).confirmType(1).build();
        queryDto.setSortColumn("+modelId,-createTime");
        List<ModelConfirmViewDto> confirmViewDtos = pdmModelConfirmClient.queryList(queryDto);

        //款式确认
        Map<String, List<ModelConfirmViewDto>> modelConfirmMap = new HashMap<>();
        if (CollUtil.isNotEmpty(confirmViewDtos)) {
            modelConfirmMap = confirmViewDtos.stream().collect(Collectors.groupingBy(ModelConfirmViewDto::getModelId));
        }
        //款式尺码
        //款式尺码信息
        Map<String, List<ModelSizeGetVo>> modelIdSizeGroup = new HashMap<>();
        List<ModelSize> modelSizeList = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(getVoList.stream().map(ModelGetVo::getId).toList()).build());
        if (modelSizeList != null) {
            List<ModelSizeGetVo> modelSizeGetVoList = ModelSizeMapper.INSTANCE.entityList2VoList(modelSizeList);
            modelIdSizeGroup = modelSizeGetVoList.stream().collect(Collectors.groupingBy(ModelSizeGetVo::getModelId));
        }

        //款式确认分析
        Map<String, List<ModelConfirmViewDto>> finalModelConfirmMap = modelConfirmMap;
        Map<String, List<ModelSizeGetVo>> finalModelIdSizeGroup = modelIdSizeGroup;
        initializeVoLsit(getVoList, finalModelConfirmMap, finalModelIdSizeGroup);
    }

    private static void initializeVoLsit(List<ModelGetVo> getVoList, Map<String, List<ModelConfirmViewDto>> finalModelConfirmMap, Map<String, List<ModelSizeGetVo>> finalModelIdSizeGroup) {
        getVoList.forEach(f -> {
            f.setUrgentFlagName(f.getUrgentFlag() ? "急单" : "正常");
            f.setSuitFlagName(f.getSuitFlag() ? "是" : "否");

            //查询款式确认信息
            List<ModelConfirmViewDto> modelConfirmViewDtos = finalModelConfirmMap.get(f.getModelId());
            if (CollUtil.isNotEmpty(modelConfirmViewDtos)) {
                ModelConfirmViewDto viewDto = modelConfirmViewDtos.iterator().next();
//                    f.setModelStatus(Boolean.TRUE);
                f.setConfirmStaff(viewDto.getCreator());
                f.setConfirmStaffName(viewDto.getCreateName());
                f.setConfirmDate(viewDto.getCreateTime());
            }
//                else {
////                    f.setModelStatus(Boolean.FALSE);
//                }
            f.setModelStatusName(f.getModelStatus() ? "已确认" : "待确认");
            f.setModelColourList(f.getModelColourGroupList());
            f.setModelColourGroupList(null);

            //尺码赋值
            f.setModelSizeList(finalModelIdSizeGroup.get(f.getModelId()));

            //不是手动新增,则不显示编辑按钮
            if (!f.getSourceType().equals(Source.INSERT.getCode())) {
                f.setBtnsStatus(1);
            } else {
                //展示
                f.setBtnsStatus(0);
            }

            // 是否淘汰为是时，对应版师列直接显示禁用。
            if (f.getEliminateStatus() != null && f.getEliminateStatus()) {
                f.setPatternMakerName_cellConfig(JsonUtils.createJson().put("disabled", true));
            }
            if (f.getEliminateStatus() != null) {
                f.setEliminateStatusName(f.getEliminateStatus() ? "是" : "否");
            }
            if (f.getPreOrderPayment() != null) {
                f.setPreOrderPaymentName(f.getPreOrderPayment() ? "是" : "否");
            }
            // 是否光身
            if (f.getNaked() != null) {
                f.setNakedName(f.getNaked() ? "是" : "否");
            }


        });
    }

    @Override
    public ModelGetVo queryById(String id) {
        //1、查询处理
        ModelViewDto modelViewDto = modelService.queryById(id);
        if (modelViewDto == null) {
            return null;
        }
        ModelGetVo modelGetVo = ModelMapper.INSTANCE.viewDto2Vo(modelViewDto);
        modelGetVo.setUrgentFlagName(modelGetVo.getUrgentFlag() ? "急单" : "否");
        Integer orderNum = pdmModelDetailSizeClient.queryOrderCount(ModelDetailSizeQueryDto.builder().modelId(modelGetVo.getId()).build());
        modelGetVo.setOrderNum(orderNum);
        return modelGetVo;
    }

    /**
     * 确认款式
     *
     * @param id
     * @return
     */
    @Override
    public Boolean confirm(String id) {
        return commonLogic.confirm(id);
    }

    /**
     * 导入PDM款式
     *
     * @param file 文件
     */
    @Override
    public void importPdmModel(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }

        //1.获取导入数据
        ImportParams params = new ImportParams();
        List<EasyPoiPdmModel> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiPdmModel.class, params);
        } catch (Exception e) {
            log.error("款式导入失败：" + e.getMessage());
            throw new CheckedException("款式导入失败:" + e.getMessage());
        }

        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }

        //最后一行做兼容(长汀导入最后一行款式可能是数量统计，不需要处理的)
        //自己的导入的模板，填充的数据，一般是有数据
        EasyPoiPdmModel pdmModel = importList.get(importList.size() - 1);
        if (pdmModel != null && (StrUtil.isBlank(pdmModel.getModelCode())
                || StrUtil.isBlank(pdmModel.getBrandName())
                || StrUtil.isBlank(pdmModel.getQuarterDictionaryDetailName())
                || StrUtil.isBlank(pdmModel.getStageDictionaryDetailName()))) {
            importList = importList.subList(0, importList.size() - 1);
        }

        //2.验证导入数据合法性
        Map<String, Model> modelMap = verifyDataGetModelMap(importList);

        //3.匹配导入数据内容补全
        patternData(importList, modelMap);

        //4.批量插入数据
        List<ModelAddDto> batchSaveList = ModelMapper.INSTANCE.pdmModelImportVoList2AddDto(importList);
        modelBiz.batchAdd(batchSaveList);
    }

    /**
     * 验证数据 并获取款式map
     *
     * @param importList 进口清单
     * @author lifuhao
     * @date 2024/12/05 14:02:41
     */
    private Map<String, Model> verifyDataGetModelMap(List<EasyPoiPdmModel> importList) {
        Map<String, EasyPoiPdmModel> importModelMap = new HashMap<>();
        List<String> modelCodeList = new ArrayList<>();
        // 获取阶段字典数据用于校验
        Map<String, DataDictionaryDetailViewDto> stageDictMap = getStageDictMap();

        // 校验品牌和品名
        List<DataBrandViewDto> dataBrandViewDtos = dataBrandClient.queryList(DataBrandQueryDto.builder().build());
        List<DataStyleClassifyViewDto> classifyViewDtoList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().build());
        if (CollUtil.isEmpty(dataBrandViewDtos) || CollUtil.isEmpty(classifyViewDtoList)) {
            throw new CheckedException("请先维护品牌和品名数据基础数据");
        }
        Map<String, DataBrandViewDto> brandMap = dataBrandViewDtos.stream().filter(b -> StrUtil.isNotBlank(b.getEscmBrandName()))
                .collect(Collectors.toMap(DataBrandViewDto::getEscmBrandName, Function.identity(), (k1, k2) -> k1));

        Map<String, DataStyleClassifyViewDto> classifyMap = classifyViewDtoList.stream()
                .collect(Collectors.toMap(DataStyleClassifyViewDto::getName, Function.identity(), (k1, k2) -> k1));

        //1.校验导入数据是否存在非法或者重复数据
        importList.forEach(easyPoiPdmModel -> {
            //款号|品牌|季度|阶段数据导入必填
            checkData(easyPoiPdmModel, stageDictMap, brandMap, classifyMap);
            //款号|品牌|季度|阶段组成唯一键并判断导入的数据里面是否存在相同的,相同则抛出异常。
            String importModelKey = easyPoiPdmModel.getModelCode() + "-" + easyPoiPdmModel.getQuarterDictionaryDetailName()
                    + "-" + easyPoiPdmModel.getBrandName() + "-" + easyPoiPdmModel.getStageDictionaryDetailName();
            if (importModelMap.containsKey(importModelKey)) {
                throw new CheckedException("导入数据存在(款号|品牌|季节|阶段)重复,请检查款号:" + easyPoiPdmModel.getModelCode());
            } else {
                importModelMap.put(importModelKey, easyPoiPdmModel);
                modelCodeList.add(easyPoiPdmModel.getModelCode());
            }
        });

        //2.校验数据库中是否存在和导入重复数据
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).build());
        if (CollUtil.isEmpty(modelList)) {
            return new HashMap<>();
        }

        Map<String, Model> modelMap = new HashMap<>();
        modelList.forEach(model -> {
            String modelKey = model.getModelCode() + "-" + model.getQuarterDictionaryDetailName()
                    + "-" + model.getBrandName() + "-" + model.getStageDictionaryDetailName();

            if (importModelMap.containsKey(modelKey)) {
                throw new CheckedException("已经存在(款号|品牌|季节|阶段)相同数据,请检查款号:" + model.getModelCode());
            }

            //获取款号对应的数据为下面赋值使用
            if (StrUtil.isNotBlank(model.getPatternMaker()) || StrUtil.isNotBlank(model.getMerchandiser())) {
                modelMap.put(model.getModelCode(), model);
            }
        });

        //3.返回款号对应数据为赋值使用
        return modelMap;
    }

    private static void checkData(EasyPoiPdmModel easyPoiPdmModel, Map<String, DataDictionaryDetailViewDto> stageDictMap, Map<String, DataBrandViewDto> brandMap, Map<String, DataStyleClassifyViewDto> classifyMap) {
        if (StrUtil.isBlank(easyPoiPdmModel.getModelCode())
                || StrUtil.isBlank(easyPoiPdmModel.getBrandName())
                || StrUtil.isBlank(easyPoiPdmModel.getQuarterDictionaryDetailName())
                || StrUtil.isBlank(easyPoiPdmModel.getStageDictionaryDetailName())) {
            throw new CheckedException("导入款式数据(款号|品牌|季节|阶段)必填!");
        }
        // 校验阶段是否存在于字典中
        if (!stageDictMap.containsKey(easyPoiPdmModel.getStageDictionaryDetailName())) {
            throw new CheckedException("导入数据中阶段:" + easyPoiPdmModel.getStageDictionaryDetailName() + "在字典中不存在，请检查款号:" + easyPoiPdmModel.getModelCode());
        }
        String tenantId = LoginHelper.getTenantId();
        if (TenantEnum.TONGAN.getCode().equals(tenantId) && !brandMap.containsKey(easyPoiPdmModel.getBrandName())) {
            throw new CheckedException("导入数据中品牌:" + easyPoiPdmModel.getBrandName() + "在品牌基础数据ESCM品牌字段中不存在，请检查款号:" + easyPoiPdmModel.getModelCode());
        }

        if (TenantEnum.TONGAN.getCode().equals(tenantId) && !classifyMap.containsKey(easyPoiPdmModel.getStyleClassifyName())) {
            throw new CheckedException("导入数据中品名:" + easyPoiPdmModel.getStyleClassifyName() + "在品名基础数据中不存在，请检查款号:" + easyPoiPdmModel.getModelCode());
        }
    }

    private Map<String, DataDictionaryDetailViewDto> getStageDictMap() {
        DataDictionaryDetailQueryDto stageDictQuery = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).build();
        List<DataDictionaryDetailViewDto> stageDictList = dataDictionaryDetailClient.queryList(stageDictQuery);
        Map<String, DataDictionaryDetailViewDto> stageDictMap;
        if (CollUtil.isNotEmpty(stageDictList)) {
            stageDictMap = stageDictList.stream()
                    .collect(Collectors.toMap(DataDictionaryDetailViewDto::getDictName, Function.identity(), (k1, k2) -> k1));
        } else {
            stageDictMap = new HashMap<>();
        }
        return stageDictMap;
    }

    /**
     * 批量设置跟单
     *
     * @param modelAddDto 模型添加数据
     */
    @Override
    public void batchSetOrderTrack(ModelAddDto modelAddDto) {
        if (CollUtil.isEmpty(modelAddDto.getIdList())) {
            throw new CheckedException("请选择要设置跟单的款式");
        }
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelAddDto.getIdList()).build());
        if (CollUtil.isEmpty(models)) {
            throw new CheckedException("没有找到对应的款式记录");
        }
        for (Model model : models) {
            model.setMerchandiser(modelAddDto.getMerchandiser());
            model.setMerchandiserName(modelAddDto.getMerchandiserName());
            model.setPatternMaker(modelAddDto.getPatternMaker());
            model.setPatternMakerName(modelAddDto.getPatternMakerName());
            model.setDeliveryDate(modelAddDto.getDeliveryDate());
        }

        // 更新打样任务流程配置中的版师
        updateModelSamplingTaskProocess(modelAddDto);

        modelBiz.updateBatchById(models);
    }

    private void updateModelSamplingTaskProocess(ModelAddDto modelAddDto) {
        // 查询是否存在打样任务主键信息
        List<ModelSamplingTaskViewDto> samplingTaskViewDtoList = pdmModelSamplingTaskClient.queryList(ModelSamplingTaskQueryDto.builder()
                .modelIdList(modelAddDto.getIdList()).build());
        if (CollUtil.isEmpty(samplingTaskViewDtoList)) {
            return;
        }
        Map<String, List<ModelSamplingTaskProocessViewDto>> processGroup = getProcessGroup(samplingTaskViewDtoList);
        // 过滤开单节点
        List<ModelSamplingTaskProocessModifyDto> processModifyDtoList = new ArrayList<>();
        List<ModelSamplingTaskModifyDto> modifyDtoList = new ArrayList<>();
        for (ModelSamplingTaskViewDto samplingTaskViewDto : samplingTaskViewDtoList) {
            // 查询对应的打样任务流程节点
            List<ModelSamplingTaskProocessViewDto> processViewDtoList = processGroup.get(samplingTaskViewDto.getId());
            if (CollUtil.isEmpty(processViewDtoList)) {
                continue;
            }
            // 过滤出开单节点
            updateResponsibilityPerson(processViewDtoList, modelAddDto, NodeNameColorEnum.KD.getName(), true, processModifyDtoList);
            // 过滤印绣花
            updateResponsibilityPerson(processViewDtoList, modelAddDto, NodeNameColorEnum.YXH.getName(), true, processModifyDtoList);
            // 获取版师
            updateResponsibilityPerson(processViewDtoList, modelAddDto, NodeNameColorEnum.BS.getName(), false, processModifyDtoList);

            // 设置对应打样任务对应的默认流程节点责任人
            if (StrUtil.isBlank(samplingTaskViewDto.getCurrentProcessNode())) {
                continue;
            }
            // 拆分流程节点
            List<String> processNodeList = StrUtil.split(samplingTaskViewDto.getCurrentProcessNode(), ",");
            Set<String> personIdList = new HashSet<>();
            for (String processNode : processNodeList) {
                ModelSamplingTaskProocessViewDto taskProcessViewDto = processViewDtoList.stream().filter(processViewDto ->
                        processViewDto.getDataProcessConfigId().equals(processNode)).findFirst().orElse(null);
                if (taskProcessViewDto == null) {
                    continue;
                }
                if (StrUtil.isNotBlank(taskProcessViewDto.getDefaultResponsibilityPersonId())) {
                    personIdList.addAll(Set.of(taskProcessViewDto.getDefaultResponsibilityPersonId().split(",")));
                }
            }
            if (CollUtil.isNotEmpty(personIdList)) {
                modifyDtoList.add(ModelSamplingTaskModifyDto.builder()
                        .id(samplingTaskViewDto.getId())
                        .currentProcessNode(samplingTaskViewDto.getCurrentProcessNode())
                        .defaultResponsibilityPersonId(String.join(",", personIdList))
                        .build());
            }
        }
        if (CollUtil.isNotEmpty(processModifyDtoList)) {
            pdmModelSamplingTaskProocessClient.batchUpdate(processModifyDtoList);
        }
        if (CollUtil.isNotEmpty(modifyDtoList)) {
            pdmModelSamplingTaskClient.updateBatchById(modifyDtoList);
        }
    }

    /**
     *  获取流程节点映射列表
     *
     * @param samplingTaskViewDtoList 打样任务列表
     * @return {@link Map }<{@link String }, {@link List }<{@link ModelSamplingTaskProocessViewDto }>>
     */
    private Map<String, List<ModelSamplingTaskProocessViewDto>> getProcessGroup(List<ModelSamplingTaskViewDto> samplingTaskViewDtoList) {
        List<String> idList = samplingTaskViewDtoList.stream().map(ModelSamplingTaskViewDto::getId).distinct().toList();
        List<ModelSamplingTaskProocessViewDto> proocessViewDtoList = pdmModelSamplingTaskProocessClient.queryList(ModelSamplingTaskProocessQueryDto
                .builder().sampleingTaskIdList(idList).build());
        if (CollUtil.isEmpty(proocessViewDtoList)) {
            return new HashMap<>();
        }
        return proocessViewDtoList.stream().collect(Collectors
                .groupingBy(ModelSamplingTaskProocessViewDto::getSampleingTaskId));
    }

    /**
     *  获取模型信息
     *
     * @param idList 主键列表
     * @return {@link Map }<{@link String }, {@link Model }>
     */
    private Map<String, Model> getModelMap(List<String> idList) {
        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(modelList)) {
            return new HashMap<>();
        }
        return modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
    }

    /**
     * 更改责任人
     * @param processViewDtoList 流程节点
     * @param model 模型信息
     */
    private void updateResponsibilityPerson(List<ModelSamplingTaskProocessViewDto> processViewDtoList,
                                            ModelAddDto model, String processName, boolean updateFlag,
                                            List<ModelSamplingTaskProocessModifyDto> processModifyDtoList) {
        ModelSamplingTaskProocessViewDto kdProcessViewDto = processViewDtoList.stream().filter(process ->
                processName.equals(process.getProcessName())).findFirst().orElse(null);
        if (kdProcessViewDto == null || Objects.equals(kdProcessViewDto.getModelTaskFlag(), SamplingTaskProocessStatus.COMPLETE.getCode())) {
            return;
        }
        if (updateFlag) {
            updatePersonInfo(kdProcessViewDto, model.getMerchandiser(), model.getMerchandiserName());
        } else {
            updatePersonInfo(kdProcessViewDto, model.getPatternMaker(), model.getPatternMakerName());
        }

        processModifyDtoList.add(ModelSamplingTaskProocessModifyDto.builder()
                .id(kdProcessViewDto.getId())
                .defaultResponsibilityPersonId(kdProcessViewDto.getDefaultResponsibilityPersonId())
                .defaultResponsibilityPersonName(kdProcessViewDto.getDefaultResponsibilityPersonName())
                .build());
    }

    /**
     *  修改流程节点责任人信息
     *
     * @param processViewDto 流程节点
     * @param personId 修改人id
     * @param personName 修改人信息
     */
    private void updatePersonInfo(ModelSamplingTaskProocessViewDto processViewDto, String personId, String personName) {
        if (StrUtil.isNotBlank(personId)) {
            processViewDto.setDefaultResponsibilityPersonId(personId);
        }

        if (StrUtil.isNotBlank(personName)) {
            processViewDto.setDefaultResponsibilityPersonName(personName);
        }
    }




    /**
     * 同步bom
     *
     * @param modelAddDto 模型添加数据
     */
    @Override
    public void syncBom(ModelAddDto modelAddDto) {
        if (CollUtil.isEmpty(modelAddDto.getIdList())) {
            throw new CheckedException("请选择要同步的款式");
        }

        // 查询开发类型的阶段
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                .memo("1").build());
        List<String> dictCodeList = CollUtil.isNotEmpty(dataDictionaryDetailViewDtos) ?
                dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList() : new ArrayList<>();

        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelAddDto.getIdList()).build());
        if (CollUtil.isNotEmpty(models)) {
            for (Model model : models) {
                ThirdEScmQueryStyleDto queryEscm = new ThirdEScmQueryStyleDto();
                queryEscm.setStage(model.getStageDictionaryDetailName());
                queryEscm.setSeason(model.getQuarterDictionaryDetailName());
                queryEscm.setStyleNo(model.getModelCode());
                List<ThirdEScmBomDto> escmBomList;
                try {
                    escmBomList = thirdEScmClient.getBomByStyleNo(queryEscm);
                    if (CollUtil.isEmpty(escmBomList)) {
                        throw new CheckedException("获取同步数据失败，款号：" + model.getModelCode() + " 获取数据为空。");
                    }
                } catch (Exception e) {
                    throw new CheckedException("款号：" + model.getModelCode() + "，原因：" + e.getMessage(), e);
                }
                ThirdEScmBomDto escmBom = escmBomList.get(0);
                deleteAndAddBom(model, escmBom);
                //同步印绣花和技转意见
                syncEmbroidery(model, escmBom, dictCodeList);
                //同步尺码
                modelService.syncModelSize(model, escmBomList);
            }
            modelBiz.updateBatchById(models);

            // 更新研发管理任务 (校验在pdm处理即可)
            pdmModelSamplingTaskClient.modelUpdateSyncTaskBatch(ModelSamplingTaskModifyDto.builder().modelIdList(models.stream().map(Model::getId).toList()).build());
        }
    }


    /**
     * 同步印绣花和技转意见
     *
     * @param model   模型
     * @param escmBom escm良好
     */
    private void syncEmbroidery(Model model, ThirdEScmBomDto escmBom, List<String> dictCodeList) {
        if (CollUtil.isNotEmpty(escmBom.getYxhInfo())) {
            List<ModelPrintEmbroideryAddDto> batchAddList = new ArrayList<>();
            for (ThirdEScmBomYxhDto yxhDto : escmBom.getYxhInfo()) {
                ModelPrintEmbroideryAddDto tmpAdd = new ModelPrintEmbroideryAddDto();
                tmpAdd.setModelId(model.getId());
                tmpAdd.setModelCode(model.getModelCode());
                tmpAdd.setPrintEmbroideryType(yxhDto.getIndEmbType());
                tmpAdd.setPrintEmbroideryNo(yxhDto.getIndEmbNo());
                tmpAdd.setPrintEmbroiderySpecification(yxhDto.getTecRequirement());
                tmpAdd.setPrintEmbroiderySize(yxhDto.getSize());
                tmpAdd.setUsePart(yxhDto.getAppPart());
                tmpAdd.setEmbroideryProperties(yxhDto.getIndEmbPro());
                tmpAdd.setUnit(yxhDto.getIndEmbUnit());
                if (StrUtil.isNotBlank(yxhDto.getIndEmbNum())) {
                    tmpAdd.setNumber(Integer.valueOf(yxhDto.getIndEmbNum()));
                }
                tmpAdd.setCustomerName(yxhDto.getSupplierYH());
                if (StrUtil.isNotBlank(yxhDto.getHighestTemp())) {
                    tmpAdd.setTemperature(new BigDecimal(yxhDto.getHighestTemp()));
                }
                tmpAdd.setPartCode(yxhDto.getPartCode());
                batchAddList.add(tmpAdd);
            }
            if (CollUtil.isNotEmpty(batchAddList)) {
                pdmModelPrintEmbroideryClient.batchAdd(batchAddList);
            }
        }

        // 从BOM接口获取技转评审意见；如果是研发阶段的款，则获取PingShenInfo下对应阶段的View值到技转意见中；
        // 如果是大货阶段款，则获取FinView的值到技转意见；
        if (dictCodeList.contains(model.getStageDictionaryDetailCode())) {
            if (CollUtil.isNotEmpty(escmBom.getPingShenInfo())) {
                String views = escmBom.getPingShenInfo()
                        .stream()
                        .filter(dto -> StrUtil.isNotBlank(dto.getStage()) && dto.getStage().equals(model.getStageDictionaryDetailName()))
                        .map(ThirdEScmBomPingShenDto::getView)
                        .filter(StrUtil::isNotBlank)
                        .distinct()
                        .collect(Collectors.joining(","));
                model.setTechnologyTransferMemo(views);
            }
        } else {
            if (StrUtil.isNotBlank(escmBom.getFinView())) {
                model.setTechnologyTransferMemo(escmBom.getFinView());
            }
        }
    }


    /**
     * 删除和添加bom
     * 先删除原有bom bom明细 色组信息
     *
     * @param model   模型
     * @param escmBom escm良好
     * @author lifuhao
     * @date 2024/12/09 09:36:43
     */
    private void deleteAndAddBom(Model model, ThirdEScmBomDto escmBom) {

        // 色组有可能也会删除 修改这些 直接使用删除原有数据 再新增的方式
        //转换model
        ModelAddDto modelAddDto = ModelMapper.INSTANCE.entity2Dto(model);
        //颜色
        List<ModelColourGroupAddDto> modelColourGroupList = getModelColourGroupAddDtos(escmBom, modelAddDto);

        //查询历史的货号不删除进行替换(这里做一个处理，货号不要全量删除，全量删除研发管理使用就会出问题)
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());
        //需要删除的货号
        List<String> delGroupIdList = modelColourGroups.stream().map(ModelColourGroup::getId).collect(Collectors.toList());
        //需要新增的货号
        List<ModelColourGroupAddDto> modelColourGroupAddDtos = getModelColourGroupAddDtoList(modelColourGroupList, modelColourGroups, delGroupIdList);
        modelAddDto.setModelColourList(modelColourGroupAddDtos);

        //bom材料
        List<ModelBomAddDto> modelBomList = new ArrayList<>();
        List<ModelBomItemAddDto> modelBomItemList = new ArrayList<>();
        String errMessage = handleSyncBom(escmBom, modelAddDto, modelBomList, modelBomItemList);
        if (StringUtils.isNotBlank(errMessage)) {
            throw new CheckedException(errMessage);
        }
        //需新增的数据
        if (CollUtil.isNotEmpty(modelColourGroupAddDtos)) {
            modelColourGroupBiz.batchAdd(modelColourGroupAddDtos);
        }
        //需删除的数据
        if (CollUtil.isNotEmpty(delGroupIdList)) {
            modelColourGroupBiz.removeBatchByIds(delGroupIdList);
        }
        handleModelBom(model, modelBomList);

        handleModelBomItem(model, modelBomItemList);
    }

    private List<ModelColourGroupAddDto> getModelColourGroupAddDtos(ThirdEScmBomDto escmBom, ModelAddDto modelAddDto) {
        List<ModelColourGroupAddDto> modelColourGroupList = new ArrayList<>();
        DataDictionaryDetailQueryDto dictionaryDetailQueryDto = DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.COLOUR_GROUP.getCode()).build();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList = dataDictionaryDetailClient.queryList(dictionaryDetailQueryDto);
        for (ThirdEScmBomColorDto colorArray : escmBom.getColorArrays()) {
            ModelColourGroupAddDto build = getModelColourGroupAddDto(dataDictionaryDetailViewDtoList, colorArray, escmBom, modelAddDto.getId());
            modelColourGroupList.add(build);
        }
        return modelColourGroupList;
    }

    private static List<ModelColourGroupAddDto> getModelColourGroupAddDtoList(List<ModelColourGroupAddDto> modelColourGroupList, List<ModelColourGroup> modelColourGroups, List<String> delGroupIdList) {
        List<ModelColourGroupAddDto> modelColourGroupAddDtos = new ArrayList<>(modelColourGroupList.size());
        //货号id映射
        Map<String, String> articleNocolourGroupAddDtoMap = modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getId));
        modelColourGroupList.forEach(modelColourGroupAddDto -> {
            //更改货号主键
            if (articleNocolourGroupAddDtoMap.containsKey(modelColourGroupAddDto.getColourArticleNo())) {
                //不需要更新的
                modelColourGroupAddDto.setId(articleNocolourGroupAddDtoMap.get(modelColourGroupAddDto.getColourArticleNo()));
                delGroupIdList.remove(modelColourGroupAddDto.getId());
            } else {
                //新增的数据
                modelColourGroupAddDtos.add(modelColourGroupAddDto);
            }
        });
        return modelColourGroupAddDtos;
    }

    private void handleModelBom(Model model, List<ModelBomAddDto> modelBomList) {
        List<ModelBom> modelBoms = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isNotEmpty(modelBoms)) {
            // 如果有bom信息 先删除原有bom信息
            if (CollUtil.isNotEmpty(modelBomList)) {
                // 删除bom
                QueryWrapper<ModelBom> bomQueryWrapper = new QueryWrapper<>();
                bomQueryWrapper.lambda().eq(ModelBom::getModelId, model.getId());
                modelBomBiz.deleteByQueryWrapper(bomQueryWrapper);
                for (ModelBomAddDto modelBomAddDto : modelBomList) {
                    modelBomAddDto.setRowColorType(2);
                }
                //bom入库
                modelBomBiz.batchAdd(modelBomList);
            }
        } else {
            modelBomBiz.batchAdd(modelBomList);
        }
    }

    private void handleModelBomItem(Model model, List<ModelBomItemAddDto> modelBomItemList) {
        List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isNotEmpty(modelBomItems)) {
            // 如果有bom明细信息 先删除原有bom明细信息
            if (CollUtil.isNotEmpty(modelBomItemList)) {
                // 删除bom明细
                QueryWrapper<ModelBomItem> bomItemQueryWrapper = new QueryWrapper<>();
                bomItemQueryWrapper.lambda().eq(ModelBomItem::getModelId, model.getId());
                modelBomItemBiz.deleteByQueryWrapper(bomItemQueryWrapper);

                // bom明细入库
                modelBomItemBiz.batchAdd(modelBomItemList);
            }
        } else {
            modelBomItemBiz.batchAdd(modelBomItemList);
        }
    }


    private ModelColourGroupAddDto getModelColourGroupAddDto(List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtoList, ThirdEScmBomColorDto colorArray, ThirdEScmBomDto escmBom, String model) {
        DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailViewDtoList.stream()
                .filter(s -> s.getDictName().equals(colorArray.getColorName())).findFirst().orElse(null);
        if (dataDictionaryDetailViewDto == null) {
            throw new CheckedException("字典获取不到色组信息：" + colorArray.getColorName());
        }
        ModelColourGroupAddDto build = ModelColourGroupAddDto.builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .colourDictionaryDetailCode(dataDictionaryDetailViewDto.getDictCode())//色组号
                .colourDictionaryDetailName(colorArray.getColorName())//色组名称
                .colourDetails(colorArray.getColorValue())//色域信息
                .colourArticleNo(getColourArticleNo(escmBom, colorArray))//货号
                .oldArticleNo(getColourArticleNo(escmBom, colorArray))
                .modelId(model)//款式ID
                .sort(dataDictionaryDetailViewDto.getDictSort())
                .build();
        return build;
    }

    /**
     * 拼接货号
     *
     * @param escmBom
     * @param escmColor
     * @return
     */
    private String getColourArticleNo(ThirdEScmBomDto escmBom, ThirdEScmBomColorDto escmColor) {
        return getColourArticleNo(escmBom, escmColor.getColorNo());
    }

    /**
     * 复版功能
     *
     * @param modelAddDto 模型添加数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reproduceModel(ModelAddDto modelAddDto) {

        if (Objects.equals("1", modelAddDto.getRequestSource())) {
            // 走生成样衣的逻辑
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelAddDto.getIdList()).build());
            // 获取当前操作的款号
            if (CollUtil.isNotEmpty(models)) {
                List<String> modelCodeList = models.stream().map(Model::getModelCode).distinct().toList();
                List<Model> stageModels = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).stageDictionaryDetailCode(Stage.DAH_YY_SAMPLE.getCode()).build());
                if (CollUtil.isNotEmpty(stageModels)) {
                    List<String> modelCodes = stageModels.stream().map(Model::getModelCode).distinct().toList();
                    throw new CheckedException("当前款号" + StringUtils.join(",", modelCodes) + "已生成大货样衣，请勿重复操作");
                }
            }
            for (Model model : models) {
                model.setStageDictionaryDetailCode(Stage.DAH_YY_SAMPLE.getCode());
                model.setStageDictionaryDetailName(Stage.DAH_YY_SAMPLE.getName());
                model.setMerchandiser(modelAddDto.getMerchandiser());
                model.setMerchandiserName(modelAddDto.getMerchandiserName());
                model.setPatternMaker(modelAddDto.getPatternMaker());
                model.setPatternMakerName(modelAddDto.getPatternMakerName());
                // 复制数据
                corpParamList(model);
            }
        } else if (Objects.equals("2", modelAddDto.getRequestSource())) {
            // 走生成封样样衣的逻辑
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelAddDto.getIdList()).build());
            // 获取当前操作的款号
            if (CollUtil.isNotEmpty(models)) {
                List<String> modelCodeList = models.stream().map(Model::getModelCode).distinct().toList();
                List<Model> stageModels = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).stageDictionaryDetailCode(Stage.SEALED_SAMPLE.getCode()).build());
                if (CollUtil.isNotEmpty(stageModels)) {
                    List<String> modelCodes = stageModels.stream().map(Model::getModelCode).distinct().toList();
                    throw new CheckedException("当前款号" + StringUtils.join(",", modelCodes) + "已生成封样，请勿重复操作");
                }
            }
            for (Model model : models) {
                model.setStageDictionaryDetailCode(Stage.SEALED_SAMPLE.getCode());
                model.setStageDictionaryDetailName(Stage.SEALED_SAMPLE.getName());
                model.setMerchandiser(modelAddDto.getMerchandiser());
                model.setMerchandiserName(modelAddDto.getMerchandiserName());
                model.setPatternMaker(modelAddDto.getPatternMaker());
                model.setPatternMakerName(modelAddDto.getPatternMakerName());
                // 复制数据
                corpParamList(model);
            }
        } else {
            // 走复版的逻辑
            if (StrUtil.isBlank(modelAddDto.getId())) {
                throw new CheckedException("请选择要复版的款式");
            }
            Model model = modelBiz.queryById(modelAddDto.getId());
            if (model == null) {
                throw new CheckedException("没有找到对应的款式记录");
            }
            model.setDeliveryDate(modelAddDto.getDeliveryDate());
            int reproduceTimes = 1;
            //获取最大的复版次数
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().modelCode(model.getModelCode())
                    .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                    .build());
            if (CollUtil.isNotEmpty(models)) {
                reproduceTimes = models.stream().filter(m -> m.getReproduceTimes() != null).max(Comparator.comparingInt(Model::getReproduceTimes)).map(Model::getReproduceTimes).orElse(0) + 1;
            }
            model.setReproduceTimes(reproduceTimes);
            // 复制数据
            corpParamList(model);
        }
    }

    /**
     *  批量复版功能
     *
     * @param modelAddDto 模型添加数据
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchReproduce(ModelAddDto modelAddDto) {
        List<String> idList = modelAddDto.getIdList();
        LocalDate deliveryDate = modelAddDto.getDeliveryDate();
        if (CollUtil.isEmpty(idList) || deliveryDate == null) {
            throw new CheckedException("请选择要复版的款式和交期");
        }
        if (idList.size() > 16) {
            throw new CheckedException("请不要选择超过15个款式");
        }
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(idList).build());
        if (CollUtil.isEmpty(models)) {
            throw new CheckedException("没有找到对应的款式记录");
        }

        for (Model model : models) {
            model.setDeliveryDate(deliveryDate);
            Integer maxReproduceTimes = modelDao.queryMaxReproduceTimes(model.getModelCode(), model.getStageDictionaryDetailCode());
            int reproduceTimes = (maxReproduceTimes != null ? maxReproduceTimes : 0) + 1;
            model.setReproduceTimes(reproduceTimes);
            // 复制数据
            corpParamList(model);
        }

    }

    /**
     * 齐套页面查询款式信息
     *
     * @param queryDto 查询dto
     * @return {@link ModelGetVo }
     * @author lifuhao
     * @date 2024/12/10 16:56:33
     */
    @Override
    public ModelGetVo queryModel(ModelSamplingTaskQueryDto queryDto) {
        ModelGetVo modelGetVo = queryById(queryDto.getModelId());
        if (modelGetVo == null) {
            return null;
        }
        List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtos = pdmModelSamplingTaskClient.queryList(ModelSamplingTaskQueryDto.builder().id(queryDto.getId()).build());
        if (CollUtil.isNotEmpty(modelSamplingTaskViewDtos)) {
            ModelSamplingTaskViewDto modelSamplingTaskViewDto = modelSamplingTaskViewDtos.get(0);
            modelGetVo.setFabricStatus(modelSamplingTaskViewDto.getFabricStatus());
            modelGetVo.setAccessoriesStatus(modelSamplingTaskViewDto.getAccessoriesStatus());
        }
        modelGetVo.setSamplingTaskId(queryDto.getId());
        return modelGetVo;
    }

    /**
     * 生成样衣任务
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/03 11:06:41
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean addSampleClothingTask(ModelModifyDto modifyDto) {
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modifyDto.getIdList()).build());
        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        if (CollUtil.isNotEmpty(models)) {

            // 取开发管理的阶段版师和跟单员不为空的款式数据 用于复制
            List<Model> oldModelList = modelBiz.queryList(ModelQueryDto.builder()
                    .modelCodeList(models.stream().map(Model::getModelCode).distinct().toList())
                    .stageDictionaryDetailCodeList(dictCodeList).build());
            Model oldModel = new Model();
            if (CollUtil.isNotEmpty(oldModelList)) {
                oldModel = oldModelList.stream()
                        .filter(s -> StrUtil.isNotBlank(s.getPatternMaker()) && StrUtil.isNotBlank(s.getMerchandiser()))
                        .findFirst()
                        .orElse(null);
            }

            List<String> finalDictCodeList = dictCodeList;
            List<Model> newModels = models.stream().filter(s -> !finalDictCodeList.contains(s.getStageDictionaryDetailCode())).toList();
            if (CollUtil.isNotEmpty(newModels)) {

                List<String> modelIdList = newModels.stream().map(Model::getId).distinct().toList();
                ModelAddDto build = ModelAddDto.builder().idList(modelIdList).requestSource(modifyDto.getRequestSource()).build();
                if (oldModel != null) {
                    build.setPatternMaker(oldModel.getPatternMaker());
                    build.setPatternMakerName(oldModel.getPatternMakerName());
                    build.setMerchandiserName(oldModel.getMerchandiserName());
                    build.setMerchandiser(oldModel.getMerchandiser());
                }
                reproduceModel(build);
            }
        }
        return Boolean.TRUE;
    }

    @Override
    public void exportModel(ModelQueryDto modelQueryDto, HttpServletResponse response) {
        List<Model> models = modelBiz.queryList(modelQueryDto);
        if (CollUtil.isEmpty(models)) {
            throw new CheckedException("没有找到对应的款式记录");
        }
        List<ModelGetVo> modelGetVos = ModelMapper.INSTANCE.entityList2VoList(models);
        initializeResponseData(modelGetVos);
        List<ModelExportVo> list = ModelMapper.INSTANCE.getVoList2ExportVoList(modelGetVos);
        //导出数据
        ExcelUtil.exportExcel(list, "款式管理数据", ModelExportVo.class, response);
    }

    /**
     * (同安)同步款式信息")
     *
     * @param queryDto
     * @return
     */
    @Override
    public RestResult taSync(ModelSyncVo queryDto) {
        //同步款式，并生成打样任务
        return modelService.sync(queryDto, false);
    }

    /**
     * 导入PDM款式尺码
     *
     * @param file 文件
     * @author lifuhao
     * @date 2024/12/24 09:51:17
     */
    @Override
    public void importPdmModelSize(MultipartFile file) throws CheckedException {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiPdmModelSize> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiPdmModelSize.class, params);
        } catch (Exception e) {
            log.error("款式尺码导入失败：" + e.getMessage());
            throw new CheckedException("款式尺码导入失败:" + e.getMessage());
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }

        // 默认删除最后一行的数据
        if (importList.size() > 1) {
            importList.remove(importList.size() - 1);
        }
        importList = importList.stream().filter(i -> StrUtil.isNotBlank(i.getModelCode()) && StrUtil.isNotBlank(i.getArticleNo())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }

        // 处理数据
        processingSizeData(importList);
    }

    /**
     * 处理尺码数据
     *
     * @param importList 导入数据
     * @author lifuhao
     * @date 2024/12/24 19:58:36
     */
    private void processingSizeData(List<EasyPoiPdmModelSize> importList) {
        // 按照款号分组
        List<String> modelCodeList = importList.stream().map(EasyPoiPdmModelSize::getModelCode).distinct().toList();
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }

        // 基础尺码信息库
        Map<String, List<DataSizeViewDto>> dataSizeMap = new HashMap<>();
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().build());
        if (CollUtil.isNotEmpty(dataSizeViewDtos)) {
            dataSizeMap = dataSizeViewDtos.stream().collect(Collectors.groupingBy(DataSizeViewDto::getName));
        }

        // 对应款式的数据
        Map<String, List<Model>> modelMap = new HashMap<>();
        Map<String, List<ModelColourGroup>> modelColourGroupMap = new HashMap<>();
        Map<String, List<ModelDetailSizeViewDto>> modelDeatilSizeViewDtoMap = new HashMap<>();
        Map<String, List<ModelSize>> modelSizeMap = new HashMap<>();
        List<String> modelIdList = new ArrayList<>();

        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().modelCodeList(modelCodeList).stageDictionaryDetailCodeList(dictCodeList).build());
        if (CollUtil.isNotEmpty(modelList)) {
            modelIdList = modelList.stream().map(Model::getId).distinct().toList();
            // 获取当前色组信息
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(modelIdList).build());
            // 获取当前细码数据
            List<ModelDetailSizeViewDto> modelDetailSizeViewDtos = pdmModelDetailSizeClient.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).chaseOrder(false).build());
            // 获取基础款式尺码数据
            List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelIdList(modelIdList).build());
            if (CollUtil.isNotEmpty(modelSizes)) {
                modelSizeMap = modelSizes.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getDataSizeName()));
            }
            if (CollUtil.isNotEmpty(modelDetailSizeViewDtos)) {
                modelDeatilSizeViewDtoMap = modelDetailSizeViewDtos.stream().collect(Collectors.groupingBy(m -> m.getArticleNo() + "-" + m.getMeasure()));
            }
            if (CollUtil.isNotEmpty(modelColourGroups)) {
                modelColourGroupMap = modelColourGroups.stream().collect(Collectors.groupingBy(s -> s.getModelId() + "-" + s.getColourArticleNo()));
            }
            modelMap = modelList.stream().collect(Collectors.groupingBy(Model::getModelCode));
        }

        Map<String, List<Model>> finalModelMap = modelMap;
        Map<String, List<ModelColourGroup>> finalModelColourGroupMap = modelColourGroupMap;
        Map<String, List<ModelDetailSizeViewDto>> finalModelDeatilSizeViewDtoMap = modelDeatilSizeViewDtoMap;
        List<ModelDetailSizeViewDto> updateModelDetailSizeViewDtos = new ArrayList<>();
        List<ModelDetailSizeAddDto> modelDetailSizeAddDtos = new ArrayList<>();
        List<ModelSizeAddDto> addModelSizeDtoList = new ArrayList<>();
        Map<String, List<ModelSize>> finalModelSizeMap = modelSizeMap;
        Map<String, List<DataSizeViewDto>> finalDataSizeMap = dataSizeMap;

        // 根据款号分组
        importList.stream().collect(Collectors.groupingBy(EasyPoiPdmModelSize::getModelCode)).forEach((modelCode, easyPoiPdmModelSizes) -> {

            // 判断款式是否存在 不存在跳过
            if (!finalModelMap.containsKey(modelCode)) {
                return;
            }

            Model model = finalModelMap.get(modelCode).get(0);

            // 按照货号分组
            easyPoiPdmModelSizes.stream().collect(Collectors.groupingBy(EasyPoiPdmModelSize::getArticleNo)).forEach((articleNo, easyPoiPdmModelSizeList) -> {

                // 获取色组数据
                ModelColourGroup modelColourGroup = getModelColourGroup(articleNo, easyPoiPdmModelSizeList, finalModelColourGroupMap, model);

                // 根据尺码分组并获取尺码的汇总数量
                Map<String, Integer> sizeQtyMap = new HashMap<>();
                modelSizeQty(easyPoiPdmModelSizeList, sizeQtyMap);

                ModelColourGroup finalModelColourGroup = modelColourGroup;
                sizeQtyMap.forEach((size, qty) -> {
                    // 判断基础尺码是否存在 不存在则新增
                    if (!finalModelSizeMap.containsKey(model.getId() + "-" + size) && addModelSizeDtoList.stream().noneMatch(s -> s.getDataSizeName().equals(size))) {
                        if (!finalDataSizeMap.containsKey(size)) {
                            return;
                        }

                        DataSizeViewDto dataSizeViewDto = finalDataSizeMap.get(size).get(0);
                        addModelSizeDtoList.add(ModelSizeAddDto.builder()
                                .modelId(model.getId())
                                .dataSizeName(size)
                                .sizeDictionaryDetailCode(dataSizeViewDto.getSizeType())
                                .dataSizeId(dataSizeViewDto.getId())
                                .build());
                    }
                    // 判断要新增还是更新数量
                    if (finalModelDeatilSizeViewDtoMap.containsKey(articleNo + "-" + size)) {
                        ModelDetailSizeViewDto modelDetailSizeViewDto = finalModelDeatilSizeViewDtoMap.get(articleNo + "-" + size).get(0);
                        modelDetailSizeViewDto.setQuantity(qty);
                        updateModelDetailSizeViewDtos.add(modelDetailSizeViewDto);
                    } else {
                        ModelDetailSizeAddDto modelDetailSizeAddDto = new ModelDetailSizeAddDto();
                        modelDetailSizeAddDto.setModelId(model.getId());
                        modelDetailSizeAddDto.setArticleNo(articleNo);
                        modelDetailSizeAddDto.setColorGroupId(finalModelColourGroup.getId());
                        modelDetailSizeAddDto.setColorName(finalModelColourGroup.getColourDetails());
                        modelDetailSizeAddDto.setArticleNo(finalModelColourGroup.getColourArticleNo());
                        modelDetailSizeAddDto.setMeasure(size);
                        modelDetailSizeAddDto.setQuantity(qty);
                        modelDetailSizeAddDtos.add(modelDetailSizeAddDto);
                    }
                });
            });
        });

        // 批量数据入库
        if (CollUtil.isNotEmpty(addModelSizeDtoList)) {
            modelSizeBiz.batchAdd(addModelSizeDtoList);
        }
        if (CollUtil.isNotEmpty(updateModelDetailSizeViewDtos)) {
            pdmModelDetailSizeClient.updateBatchById(updateModelDetailSizeViewDtos);
        }
        if (CollUtil.isNotEmpty(modelDetailSizeAddDtos)) {
            pdmModelDetailSizeClient.batchAdd(modelDetailSizeAddDtos);
        }

        // 最后一步 反查最新的尺码数据 做pdm确认操作 (更新款条码 款条码明细这些数据)
        confirmSize(modelIdList);
    }

    /**
     * 获取模型颜色组
     *
     * @param articleNo                文章编号
     * @param easyPoiPdmModelSizeList  简易poi pdm模型尺寸列表
     * @param finalModelColourGroupMap 最终模型颜色组图
     * @param model                    模型
     * @return {@link ModelColourGroup }
     * @author lifuhao
     * @date 2024/12/24 20:05:35
     */
    private ModelColourGroup getModelColourGroup(String articleNo, List<EasyPoiPdmModelSize> easyPoiPdmModelSizeList, Map<String, List<ModelColourGroup>> finalModelColourGroupMap, Model model) {
        ModelColourGroup modelColourGroup = new ModelColourGroup();
        if (!finalModelColourGroupMap.containsKey(model.getId() + "-" + articleNo)) {
            // 不存在货号 则要新增
            ModelColourGroupAddDto modelColourGroupAddDto = new ModelColourGroupAddDto();
            modelColourGroupAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            modelColourGroupAddDto.setModelId(model.getId());
            modelColourGroupAddDto.setColourArticleNo(articleNo);
            modelColourGroupAddDto.setIndexPartCode("A");
            modelColourGroupAddDto.setOldArticleNo(articleNo);
            modelColourGroupAddDto.setColourDetails(easyPoiPdmModelSizeList.get(0).getColor());
            modelColourGroupBiz.add(modelColourGroupAddDto);
            modelColourGroup = ModelColourGroupMapper.INSTANCE.addDto2Entity(modelColourGroupAddDto);
        } else {
            modelColourGroup = finalModelColourGroupMap.get(model.getId() + "-" + articleNo).get(0);
        }
        return modelColourGroup;
    }

    /**
     * 确认尺寸
     *
     * @param modelIdList 型号id列表
     * @author lifuhao
     * @date 2024/12/24 20:00:41
     */
    private void confirmSize(List<String> modelIdList) {
        // 反查pdm现在最新从尺码数据
        List<ModelDetailSizeViewDto> modelDetailSizeViewDtos = pdmModelDetailSizeClient.queryList(ModelDetailSizeQueryDto.builder().modelIdList(modelIdList).build());
        if (CollUtil.isNotEmpty(modelDetailSizeViewDtos)) {

            // 按款号分组
            modelDetailSizeViewDtos.stream().collect(Collectors.groupingBy(ModelDetailSizeViewDto::getModelId)).forEach((modelId, modelDetailSizeViewDtos1) -> {
                ModelDetailSizeModifyDto modelDetailSizeModifyDto = new ModelDetailSizeModifyDto();
                JSONArray jsonArray = new JSONArray();
                // 按货号分组  并组装json数据 调用pdm款式尺码的确认接口
                modelDetailSizeViewDtos1.stream().collect(Collectors.groupingBy(ModelDetailSizeViewDto::getArticleNo)).forEach((articleNo, easyPoiPdmModelSizes) -> {
                    JSONObject jsonObject = new JSONObject();
                    for (ModelDetailSizeViewDto modelDetailSizeViewDto : easyPoiPdmModelSizes) {
                        jsonObject.put(modelDetailSizeViewDto.getMeasure(), modelDetailSizeViewDto.getQuantity());
                    }
                    jsonObject.put("articleNo", articleNo);
                    jsonObject.put("colorGroupId", easyPoiPdmModelSizes.get(0).getColorGroupId());
                    jsonObject.put("colorName", easyPoiPdmModelSizes.get(0).getColorName());
                    jsonObject.put("remark", "");
                    jsonArray.add(jsonObject);
                });
                modelDetailSizeModifyDto.setModelId(modelId);
                modelDetailSizeModifyDto.setChaseOrder(false);
                modelDetailSizeModifyDto.setSampleingTaskId(null);
                modelDetailSizeModifyDto.setDataSourceArray(jsonArray);
                pdmModelDetailSizeClient.importUpdateDetailSize(modelDetailSizeModifyDto);
            });
        }
    }

    /**
     * 处理导入的尺码数量
     *
     * @param easyPoiPdmModelSizeList 简易poi pdm模型尺寸列表
     * @param sizeQtyMap              尺寸数量图
     * @author lifuhao
     * @date 2024/12/24 10:43:38
     */
    private static void modelSizeQty(List<EasyPoiPdmModelSize> easyPoiPdmModelSizeList, Map<String, Integer> sizeQtyMap) {
        Map<String, List<EasyPoiPdmModelSize>> sizeMap = easyPoiPdmModelSizeList.stream().collect(Collectors.groupingBy(EasyPoiPdmModelSize::getSize));
        sizeMap.forEach((size, easyPoiPdmModelSizeList1) -> {
            Integer qtyall = 0;
            for (EasyPoiPdmModelSize easyPoiPdmModelSize : easyPoiPdmModelSizeList1) {
                List<Integer> quantities = Arrays.asList(
                        easyPoiPdmModelSize.getPopqty(),
                        easyPoiPdmModelSize.getDisplayqty(),
                        easyPoiPdmModelSize.getMockqty(),
                        easyPoiPdmModelSize.getOverseasqty(),
                        easyPoiPdmModelSize.getNormalqty(),
                        easyPoiPdmModelSize.getTryonqty(),
                        easyPoiPdmModelSize.getTrainingqty(),
                        easyPoiPdmModelSize.getAgentqty(),
                        easyPoiPdmModelSize.getLeadertryonqty(),
                        easyPoiPdmModelSize.getShowqty(),
                        easyPoiPdmModelSize.getVerifyqty()
                );
                qtyall += quantities.stream()
                        .filter(Objects::nonNull)  // 过滤掉为null的值
                        .mapToInt(Integer::intValue)  // 转换为int
                        .sum();
            }
            sizeQtyMap.put(size, qtyall);
        });
    }

    /**
     * 复制参数列表
     *
     * @param model 模型
     * @author lifuhao
     * @date 2024/12/02 11:10:34
     */
    private void corpParamList(Model model) {
        //复制款式数据
        Model modelCopy = new Model();
        BeanUtils.copyProperties(model, modelCopy);
        modelCopy.setId(IdUtil.getSnowflakeNextIdStr());
        modelCopy.setCreator(null);
        modelCopy.setCreateTime(null);
        modelCopy.setUpdater(null);
        modelCopy.setUpdateTime(null);
        modelCopy.setModelStatus(Boolean.FALSE);
        ModelAddDto newModel = ModelMapper.INSTANCE.entity2AddDto(modelCopy);
        newModel.setId(modelCopy.getId());
        modelBiz.add(newModel);

        // 复制款式基础信息-关联色域
        ModelColourGroup minSortModelColourGroup = addModelColourGroup(model, newModel);

        // 根据旧的色组id获取新的色组id
        Map<String, String> newColourIdMap = getOldByOldColourGroupIdMap(model, newModel);

        // 复制细码表数据
        addModelDetailSize(model, newModel, newColourIdMap, minSortModelColourGroup);

        // 复制尺码数据
        addModelSize(model, newModel);

        // 复制尺寸信息
        addModelSizeGroup(model, newModel);

        //复制Bom数据
        addModelBom(model, newModel, newColourIdMap);

        //复制印绣花信息
        addModelPrintEmbroidery(model, newModel);

        //复制充绒表
        addModelPlushFilling(model, newModel);

        //复制设计说明
        addModelNodeExplain(model, newModel);

    }

    /**
     * 添加款式尺码数据
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 19:32:48
     */
    private void addModelSize(Model model, ModelAddDto newModel) {
        // 获取旧的尺码数据
        List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelSizes)) {
            return;
        }

        // 复制数据
        List<ModelSizeAddDto> addModelSizeDtoList = new ArrayList<>();
        if (CollUtil.isNotEmpty(modelSizes)) {
            for (ModelSize modelSize : modelSizes) {
                ModelSizeAddDto modelSizeAddDto = new ModelSizeAddDto();
                BeanUtils.copyProperties(modelSize, modelSizeAddDto);
                modelSizeAddDto.setModelId(newModel.getId());
                modelSizeAddDto.setCreator(null);
                modelSizeAddDto.setCreateName(null);
                modelSizeAddDto.setUpdater(null);
                modelSizeAddDto.setUpdateTime(null);
                addModelSizeDtoList.add(modelSizeAddDto);
            }
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelSizeDtoList)) {
            modelSizeBiz.batchAdd(addModelSizeDtoList);
        }

    }

    /**
     * 根据旧的色组id获取新的色组id
     *
     * @param model
     * @param newModel
     * @return
     */
    private Map<String, String> getOldByOldColourGroupIdMap(Model model, ModelAddDto newModel) {
        // 获取旧的色组数据
        List<ModelColourGroup> oldModelColourList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());
        Map<String, List<ModelColourGroup>> newMmodelColourGroupMap = new HashMap<>();

        // 获取新的色组数据
        List<ModelColourGroup> newModelColourList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(newModel.getId()).build());
        if (CollUtil.isNotEmpty(newModelColourList)) {
            newMmodelColourGroupMap = newModelColourList.stream().collect(Collectors.groupingBy(ModelColourGroup::getColourArticleNo));
        }
        Map<String, String> newColourIdMap = new HashMap<>();
        Map<String, List<ModelColourGroup>> finalNewMmodelColourGroupMap = newMmodelColourGroupMap;
        if (CollUtil.isNotEmpty(oldModelColourList)) {
            for (ModelColourGroup modelColourGroup : oldModelColourList) {
                if (finalNewMmodelColourGroupMap.containsKey(modelColourGroup.getColourArticleNo())) {
                    List<ModelColourGroup> modelColourGroups = finalNewMmodelColourGroupMap.get(modelColourGroup.getColourArticleNo());
                    newColourIdMap.put(modelColourGroup.getId(), modelColourGroups.get(0).getId());
                }
            }
        }
        return newColourIdMap;
    }

    /**
     * 复制设计说明
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:50
     */
    private void addModelNodeExplain(Model model, ModelAddDto newModel) {
        // 获取旧的设计说明数据
        List<ModelNodeExplainViewDto> modelNodeExplainViewDtos = pdmModelNodeExplainClient.queryList(ModelNodeExplainQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelNodeExplainViewDtos)) {
            return;
        }

        // 复制数据
        List<ModelNodeExplainAddDto> addModelNodeExplainDtoList = new ArrayList<>();
        for (ModelNodeExplainViewDto modelNodeExplainViewDto : modelNodeExplainViewDtos) {
            ModelNodeExplainAddDto modelNodeExplainAddDto = new ModelNodeExplainAddDto();
            BeanUtils.copyProperties(modelNodeExplainViewDto, modelNodeExplainAddDto);
            modelNodeExplainAddDto.setModelId(newModel.getId());
            modelNodeExplainAddDto.setCreator(null);
            modelNodeExplainAddDto.setCreateName(null);
            modelNodeExplainAddDto.setUpdater(null);
            modelNodeExplainAddDto.setUpdateTime(null);
            addModelNodeExplainDtoList.add(modelNodeExplainAddDto);
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelNodeExplainDtoList)) {
            pdmModelNodeExplainClient.batchAdd(addModelNodeExplainDtoList);
        }

    }

    /**
     * 添加模型毛绒填充物
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:44
     */
    private void addModelPlushFilling(Model model, ModelAddDto newModel) {
        // 获取旧的充绒表数据
        List<ModelPlushFillingViewDto> modelPlushFillingViewDtos = pdmModelPlushFillingClient.queryList(ModelPlushFillingQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelPlushFillingViewDtos)) {
            return;
        }
        List<String> plushFillingDetailIdList = modelPlushFillingViewDtos.stream().map(ModelPlushFillingViewDto::getId).distinct().toList();
        List<ModelPlushFillingDetailViewDto> modelPlushFillingDetailViewDtos = pdmModelPlushFillingDetailClient.queryList(ModelPlushFillingDetailQueryDto.builder().plushFillingIdList(plushFillingDetailIdList).build());
        Map<String, List<ModelPlushFillingDetailViewDto>> modelPlushFillingDetailViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelPlushFillingDetailViewDtos)) {
            modelPlushFillingDetailViewDtoMap = modelPlushFillingDetailViewDtos.stream().collect(Collectors.groupingBy(ModelPlushFillingDetailViewDto::getPlushFillingId));
        }

        // 复制数据
        List<ModelPlushFillingAddDto> addModelPlushFillingDtoList = new ArrayList<>();
        List<ModelPlushFillingDetailAddDto> addModelPlushFillingDetailDtoList = new ArrayList<>();
        for (ModelPlushFillingViewDto modelPlushFillingViewDto : modelPlushFillingViewDtos) {
            ModelPlushFillingAddDto modelPlushFillingAddDto = new ModelPlushFillingAddDto();
            BeanUtils.copyProperties(modelPlushFillingViewDto, modelPlushFillingAddDto);
            modelPlushFillingAddDto.setModelId(newModel.getId());
            modelPlushFillingAddDto.setCreator(null);
            modelPlushFillingAddDto.setCreateName(null);
            modelPlushFillingAddDto.setUpdater(null);
            modelPlushFillingAddDto.setUpdateTime(null);
            modelPlushFillingAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            addModelPlushFillingDtoList.add(modelPlushFillingAddDto);

            // 复制充绒表明细数据
            if (modelPlushFillingDetailViewDtoMap.containsKey(modelPlushFillingViewDto.getId())) {
                for (ModelPlushFillingDetailViewDto modelPlushFillingDetailViewDto : modelPlushFillingDetailViewDtoMap.get(modelPlushFillingViewDto.getId())) {
                    ModelPlushFillingDetailAddDto modelPlushFillingDetailAddDto = new ModelPlushFillingDetailAddDto();
                    BeanUtils.copyProperties(modelPlushFillingDetailViewDto, modelPlushFillingDetailAddDto);
                    modelPlushFillingDetailAddDto.setPlushFillingId(modelPlushFillingAddDto.getId());
                    modelPlushFillingDetailAddDto.setCreator(null);
                    modelPlushFillingDetailAddDto.setCreateName(null);
                    modelPlushFillingDetailAddDto.setUpdater(null);
                    modelPlushFillingDetailAddDto.setUpdateTime(null);
                    modelPlushFillingDetailAddDto.setModelId(newModel.getId());
                    addModelPlushFillingDetailDtoList.add(modelPlushFillingDetailAddDto);
                }
            }
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelPlushFillingDtoList)) {
            pdmModelPlushFillingClient.batchAdd(addModelPlushFillingDtoList);
        }
        if (CollUtil.isNotEmpty(addModelPlushFillingDetailDtoList)) {
            pdmModelPlushFillingDetailClient.batchAdd(addModelPlushFillingDetailDtoList);
        }

    }

    /**
     * 添加模型印花刺绣
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:37
     */
    private void addModelPrintEmbroidery(Model model, ModelAddDto newModel) {
        // 获取旧的印花刺绣数据
        List<ModelPrintEmbroideryViewDto> modelPrintEmbroideryViewDtos = pdmModelPrintEmbroideryClient.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelPrintEmbroideryViewDtos)) {
            return;
        }

        // 复制数据
        List<ModelPrintEmbroideryAddDto> addModelPrintEmbroideryDtoList = new ArrayList<>();
        for (ModelPrintEmbroideryViewDto modelPrintEmbroideryViewDto : modelPrintEmbroideryViewDtos) {
            ModelPrintEmbroideryAddDto modelPrintEmbroideryAddDto = new ModelPrintEmbroideryAddDto();
            BeanUtils.copyProperties(modelPrintEmbroideryViewDto, modelPrintEmbroideryAddDto);
            modelPrintEmbroideryAddDto.setModelId(newModel.getId());
            modelPrintEmbroideryAddDto.setCreator(null);
            modelPrintEmbroideryAddDto.setCreateName(null);
            modelPrintEmbroideryAddDto.setUpdater(null);
            modelPrintEmbroideryAddDto.setUpdateTime(null);
            addModelPrintEmbroideryDtoList.add(modelPrintEmbroideryAddDto);
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelPrintEmbroideryDtoList)) {
            pdmModelPrintEmbroideryClient.batchAdd(addModelPrintEmbroideryDtoList);
        }
    }

    /**
     * 添加模型颜色组
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:30
     */
    private ModelColourGroup addModelColourGroup(Model model, ModelAddDto newModel) {
        // 获取旧的色组数据
        List<ModelColourGroup> modelColourList = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelColourList)) {
            return null;
        }
        // 复制数据
        List<ModelColourGroupAddDto> addModelColourGroupDtoList = new ArrayList<>();
        for (ModelColourGroup modelColourGroup : modelColourList) {
            ModelColourGroupAddDto modelColourGroupAddDto = new ModelColourGroupAddDto();
            BeanUtils.copyProperties(modelColourGroup, modelColourGroupAddDto);
            modelColourGroupAddDto.setModelId(newModel.getId());
            modelColourGroupAddDto.setCreator(null);
            modelColourGroupAddDto.setCreateName(null);
            modelColourGroupAddDto.setUpdater(null);
            modelColourGroupAddDto.setUpdateTime(null);
            modelColourGroupAddDto.setId(null);
            addModelColourGroupDtoList.add(modelColourGroupAddDto);
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelColourGroupDtoList)) {
            modelColourGroupBiz.batchAdd(addModelColourGroupDtoList);
        }
        return modelColourList.stream().min(Comparator.comparing(ModelColourGroup::getSort)).orElse(null);
    }

    /**
     * 添加模型bom
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:10
     */
    private void addModelBom(Model model, ModelAddDto newModel, Map<String, String> newColourIdMap) {
        // 获取旧的bom数据
        List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelBomList)) {
            return;
        }
        //获取旧的bom明细数据 并组装成map
        List<ModelBomItem> modelBomItemList = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(model.getId()).build());
        Map<String, List<ModelBomItem>> modelBomItemMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelBomItemList)) {
            modelBomItemMap = modelBomItemList.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));
        }

        // 复制数据
        List<ModelBomAddDto> addModelBomDtoList = new ArrayList<>();
        List<ModelBomItemAddDto> addModelBomItemDtoList = new ArrayList<>();
        for (ModelBom modelBom : modelBomList) {
            ModelBomAddDto modelBomAddDto = new ModelBomAddDto();
            BeanUtils.copyProperties(modelBom, modelBomAddDto);
            modelBomAddDto.setModelId(newModel.getId());
            modelBomAddDto.setCreator(null);
            modelBomAddDto.setCreateName(null);
            modelBomAddDto.setUpdater(null);
            modelBomAddDto.setUpdateTime(null);
            modelBomAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            addModelBomDtoList.add(modelBomAddDto);
            // 复制bom明细数据
            if (modelBomItemMap.containsKey(modelBom.getId())) {
                for (ModelBomItem modelBomItem : modelBomItemMap.get(modelBom.getId())) {
                    ModelBomItemAddDto modelBomItemAddDto = new ModelBomItemAddDto();
                    BeanUtils.copyProperties(modelBomItem, modelBomItemAddDto);
                    modelBomItemAddDto.setModelId(newModel.getId());
                    modelBomItemAddDto.setCreator(null);
                    modelBomItemAddDto.setCreateName(null);
                    modelBomItemAddDto.setUpdater(null);
                    modelBomItemAddDto.setUpdateTime(null);
                    modelBomItemAddDto.setModelBomId(modelBomAddDto.getId());
                    if (newColourIdMap.containsKey(modelBomItem.getModelColourGroupId())) {
                        modelBomItemAddDto.setModelColourGroupId(newColourIdMap.get(modelBomItem.getModelColourGroupId()));
                    }
                    addModelBomItemDtoList.add(modelBomItemAddDto);
                }
            }
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelBomDtoList)) {
            modelBomBiz.batchAdd(addModelBomDtoList);
        }
        if (CollUtil.isNotEmpty(addModelBomItemDtoList)) {
            modelBomItemBiz.batchAdd(addModelBomItemDtoList);
        }
    }

    /**
     * 复制尺寸信息
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:23:03
     */
    private void addModelSizeGroup(Model model, ModelAddDto newModel) {
        // 获取旧的尺寸信息
        List<ModelSizeGroupViewDto> modelSizeGroupViewDtos = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelSizeGroupViewDtos)) {
            return;
        }
        List<String> modelSizeGroupIdList = modelSizeGroupViewDtos.stream().map(ModelSizeGroupViewDto::getId).distinct().toList();

        // 获取旧的尺寸信息明细 并组装成map
        List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewDtos =
                pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelSizeGroupIdList(modelSizeGroupIdList).build());
        Map<String, List<ModelSizeGroupDetailViewDto>> modelSizeGroupDetailViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSizeGroupDetailViewDtos)) {
            modelSizeGroupDetailViewDtoMap =
                    modelSizeGroupDetailViewDtos.stream().collect(Collectors.groupingBy(ModelSizeGroupDetailViewDto::getModelSizeGroupId));
        }

        // 复制数据
        List<ModelSizeGroupAddDto> addModelSizeGroupDtoList = new ArrayList<>();
        List<ModelSizeGroupDetailAddDto> addModelSizeGroupDetailDtoList = new ArrayList<>();
        for (ModelSizeGroupViewDto modelSizeGroupViewDto : modelSizeGroupViewDtos) {
            ModelSizeGroupAddDto modelSizeGroupAddDto = new ModelSizeGroupAddDto();
            BeanUtils.copyProperties(modelSizeGroupViewDto, modelSizeGroupAddDto);
            modelSizeGroupAddDto.setModelId(newModel.getId());
            modelSizeGroupAddDto.setCreator(null);
            modelSizeGroupAddDto.setCreateName(null);
            modelSizeGroupAddDto.setUpdater(null);
            modelSizeGroupAddDto.setUpdateTime(null);
            modelSizeGroupAddDto.setId(IdUtil.getSnowflakeNextIdStr());
            addModelSizeGroupDtoList.add(modelSizeGroupAddDto);

            if (modelSizeGroupDetailViewDtoMap.containsKey(modelSizeGroupViewDto.getId())) {
                for (ModelSizeGroupDetailViewDto modelSizeGroupDetailViewDto : modelSizeGroupDetailViewDtoMap.get(modelSizeGroupViewDto.getId())) {
                    ModelSizeGroupDetailAddDto modelSizeGroupDetailAddDto = new ModelSizeGroupDetailAddDto();
                    BeanUtils.copyProperties(modelSizeGroupDetailViewDto, modelSizeGroupDetailAddDto);
                    modelSizeGroupDetailAddDto.setModelSizeGroupId(modelSizeGroupAddDto.getId());
                    modelSizeGroupDetailAddDto.setCreator(null);
                    modelSizeGroupDetailAddDto.setCreateName(null);
                    modelSizeGroupDetailAddDto.setUpdater(null);
                    modelSizeGroupDetailAddDto.setUpdateTime(null);
                    modelSizeGroupDetailAddDto.setModelId(newModel.getId());
                    addModelSizeGroupDetailDtoList.add(modelSizeGroupDetailAddDto);
                }
            }
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelSizeGroupDtoList)) {
            pdmModelSizeGroupClient.batchAdd(addModelSizeGroupDtoList);
        }
        if (CollUtil.isNotEmpty(addModelSizeGroupDetailDtoList)) {
            pdmModelSizeGroupDetailClient.batchAdd(addModelSizeGroupDetailDtoList);
        }

    }

    /**
     * 复制细码表数据
     *
     * @param model    模型
     * @param newModel 新型号
     * @author lifuhao
     * @date 2024/12/02 11:22:51
     */
    private void addModelDetailSize(Model model, ModelAddDto newModel, Map<String, String> newColourIdMap, ModelColourGroup minSortModelColourGroup) {
        // 获取旧的细码表数据
        List<ModelDetailSizeViewDto> modelDetailSizeViewDtos = pdmModelDetailSizeClient.queryList(ModelDetailSizeQueryDto.builder().modelId(model.getId()).chaseOrder(false).build());
        if (CollUtil.isEmpty(modelDetailSizeViewDtos)) {
            return;
        }
        List<String> basicSizeList = null;
        DataBrandViewDto brandViewDto = dataBrandClient.queryById(model.getBrandId());
        if (brandViewDto != null && StrUtil.isNotBlank(brandViewDto.getSizeTypeCode())) {
            List<DataSizeViewDto> sizeList = dataSizeClient.querySizeList(DataSizeQueryDto.builder().sizeType(brandViewDto.getSizeTypeCode()).build());
            if (CollUtil.isNotEmpty(sizeList)) {
                basicSizeList = sizeList.stream().filter(i -> BooleanEnum.YES.getIntCode().equals(i.getBasicSizeFlag())).map(DataSizeViewDto::getName).toList();
            }
        }
        // 复制数据
        List<ModelDetailSizeAddDto> addModelDetailSizeDtoList = new ArrayList<>();
        for (ModelDetailSizeViewDto modelDetailSizeViewDto : modelDetailSizeViewDtos) {
            ModelDetailSizeAddDto modelDetailSizeAddDto = new ModelDetailSizeAddDto();
            BeanUtils.copyProperties(modelDetailSizeViewDto, modelDetailSizeAddDto);
            modelDetailSizeAddDto.setQuantity(0);
            modelDetailSizeAddDto.setModelId(newModel.getId());
            modelDetailSizeAddDto.setCreator(null);
            modelDetailSizeAddDto.setCreateName(null);
            modelDetailSizeAddDto.setUpdater(null);
            modelDetailSizeAddDto.setUpdateTime(null);
            modelDetailSizeAddDto.setSampleingTaskId(null);
            modelDetailSizeAddDto.setChaseOrder(null);
            if (modelDetailSizeViewDto.getColorGroupId().equals(minSortModelColourGroup.getId())) {
                if (CollUtil.isNotEmpty(basicSizeList) && basicSizeList.contains(modelDetailSizeAddDto.getMeasure())) {
                    modelDetailSizeAddDto.setQuantity(1);
                }
            }
            if (newColourIdMap.containsKey(modelDetailSizeViewDto.getColorGroupId())) {
                String newColourId = newColourIdMap.get(modelDetailSizeViewDto.getColorGroupId());
                modelDetailSizeAddDto.setColorGroupId(newColourId);
            } else {
                continue;
            }
            addModelDetailSizeDtoList.add(modelDetailSizeAddDto);
        }

        // 数据批量入库
        if (CollUtil.isNotEmpty(addModelDetailSizeDtoList)) {
            pdmModelDetailSizeClient.batchAdd(addModelDetailSizeDtoList);
        }
    }

    /**
     * 处理新增BOM数据
     */
    private String handleSyncBom(ThirdEScmBomDto escmBom, ModelAddDto model, List<ModelBomAddDto> modelBomList, List<ModelBomItemAddDto> modelBomItemList) {
        List<ThirdEScmBomMaterialDto> materialInfo = escmBom.getMaterialInfo();
        if (CollUtil.isEmpty(materialInfo)) {
            return ("ESCM查询款式BOM数据为空");
        }
        String modelId = model.getId();
        List<DataCustomerViewDto> supplierList = dataCustomerClient.queryList(DataCustomerQueryDto.builder()
                .customerType(CustomerType.SUPPLIER.getCode())
                .build());

        //同步导入套装标识优化
        List<DataDictionaryDetailViewDto> detailViewDtos = new ArrayList<>();
        if (model.getSuitFlag() != null && model.getSuitFlag()) {
            detailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCode(SelectDataSource.SUIT_USED.getCode()).build());
        }

        // 查询单位
        Map<String, PurchaseUnitViewDto> unitMap = getUnitMap(materialInfo);

        for (ThirdEScmBomMaterialDto eScmBomMaterialDto : materialInfo) {
            //供应商
            DataCustomerViewDto dataCustomerViewDto = getDataCustomerViewDto(eScmBomMaterialDto, supplierList);
            if (StrUtil.isNotBlank(eScmBomMaterialDto.getMaterialNo())) {
                String materialNo = eScmBomMaterialDto.getMaterialNo();
                eScmBomMaterialDto.setMaterialNo(materialNo.split("\\(")[0]);
            }

            PurchaseUnitViewDto purchaseUnitViewDto = unitMap.get(eScmBomMaterialDto.getUnit());
            //获取物料信息
            List<DataMaterialViewDto> materialList = getMaterialViewDtoList(eScmBomMaterialDto, purchaseUnitViewDto);
            if (materialList == null || materialList.isEmpty()) {
                return ("同步失败，找不到材料编码：" + eScmBomMaterialDto.getMaterialSapCode() + ";Escm编码：" + eScmBomMaterialDto.getMaterialNo());
            }
            DataMaterialViewDto dataMaterialViewDto = materialList.get(0);
            //校验判断名称是否一致，如不一致则修改物料名称
            if (!dataMaterialViewDto.getName().equals(eScmBomMaterialDto.getMaterialName())){
                dataMaterialViewDto.setName(eScmBomMaterialDto.getMaterialName());
                dataMaterialClient.update(DataMaterialModifyDto.builder().id(dataMaterialViewDto.getId()).name(dataMaterialViewDto.getName()).build());
            }

            if (CollUtil.isEmpty(eScmBomMaterialDto.getColorItems())) {
                //部分辅料  ColorItems 没有传数据，直接同步查询全部货号即可
                for (int i = 0; i < model.getModelColourList().size(); i++) {
                    //自动生成UUID
                    String bomId = IdUtil.getSnowflakeNextIdStr();
                    ModelColourGroupAddDto modelColourGroupAddDto = model.getModelColourList().get(i);
                    ModelBomItemAddDto buildItem = ModelBomItemAddDto.builder()
                            .modelId(modelId)
                            .modelBomId(bomId)
                            .colourDictionaryDetailCode(modelColourGroupAddDto.getColourDictionaryDetailCode())
                            .colourDictionaryDetailName(modelColourGroupAddDto.getColourDictionaryDetailName())
                            .modelColourGroupId(modelColourGroupAddDto.getId())
                            .colourArticleNo(modelColourGroupAddDto.getColourArticleNo())
                            .oldArticleNo(modelColourGroupAddDto.getOldArticleNo())
                            .colourDetails(modelColourGroupAddDto.getColourDetails())
                            .sort(i)
                            .build();
                    modelBomItemList.add(buildItem);

                    //获取辅料bom
                    ModelBomAddDto modeData = modelService.getAccessoriesModelBomAddDto(model, modelBomItemList, eScmBomMaterialDto, bomId, dataMaterialViewDto, dataCustomerViewDto, modelId, buildItem, modelColourGroupAddDto, detailViewDtos);

                    modelBomList.add(modeData);
                }

            } else {
                for (int i = 0; i < eScmBomMaterialDto.getColorItems().size(); i++) {
                    ModelBomAddDto modeData = modelService.getModelBomAddDto(escmBom, model, modelBomItemList, eScmBomMaterialDto, i, modelId, dataMaterialViewDto, dataCustomerViewDto, detailViewDtos);
                    modelBomList.add(modeData);
                }
            }


        }
        return null;
    }

    private List<DataMaterialViewDto> getMaterialViewDtoList(ThirdEScmBomMaterialDto eScmBomMaterialDto, PurchaseUnitViewDto purchaseUnitViewDto) {
        List<DataMaterialViewDto> list = dataMaterialClient.queryList(DataMaterialQueryDto.builder()
                .escmCode(eScmBomMaterialDto.getMaterialNo()).build());
        if (CollUtil.isEmpty(list)) {
            List<DataMaterialAddDto> addList = new ArrayList<>();
            DataMaterialAddDto materialAddDto = DataMaterialAddDto.builder()
                    .name(eScmBomMaterialDto.getMaterialName())
                    .code(eScmBomMaterialDto.getMaterialSapCode())
                    .escmCode(eScmBomMaterialDto.getMaterialNo())
//                        .bigCategoryCode("面料".equals(eScmBomMaterialDto.getMaterialsType()) ? "ZF01" : "ZF02")
                    .materialCategoryCode("面料".equals(eScmBomMaterialDto.getMaterialsType()) ? "ZF01" : "ZF02")
                    .source(Source.INSERT.getCode())
                    //escm那边默认单位为中文,需要在基础物料转换维护一下
                    .escmBomUnitName(eScmBomMaterialDto.getUnit())
                    .unit(eScmBomMaterialDto.getUnit())
                    .weight(eScmBomMaterialDto.getWeight())
                    .width(eScmBomMaterialDto.getMarkWidth())
                    .component(eScmBomMaterialDto.getYarnPeriod())
                    .build();

            //这里同安查询的物料信息是escm编码，长汀的后面用顺畅了，都需要按照这样的来
            if (LoginHelper.getTenantId().equals(TenantEnum.TONGAN.getCode())) {
                materialAddDto.setCode(eScmBomMaterialDto.getMaterialNo());
                materialAddDto.setEscmCode(eScmBomMaterialDto.getMaterialNo());
                materialAddDto.setSapCode(eScmBomMaterialDto.getMaterialSapCode());
            }


            //后期sapcode可能是为空的，要已escmcode为标准
            if (StrUtil.isBlank(eScmBomMaterialDto.getMaterialSapCode())) {
                materialAddDto.setCode(eScmBomMaterialDto.getMaterialNo());
            }
            if (purchaseUnitViewDto != null) {
                materialAddDto.setUnitName(purchaseUnitViewDto.getUnitName());
                materialAddDto.setUnit(purchaseUnitViewDto.getUnitCode());
            }


            addList.add(materialAddDto);

            dataMaterialClient.addOrUpdate(addList);
            list = dataMaterialClient.queryList(DataMaterialQueryDto.builder()
                    .escmCode(eScmBomMaterialDto.getMaterialNo()).build());
        }
        return list;
    }

    private static DataCustomerViewDto getDataCustomerViewDto(ThirdEScmBomMaterialDto eScmBomMaterialDto, List<DataCustomerViewDto> supplierList) {
        DataCustomerViewDto dataCustomerViewDto = supplierList.stream()
                .filter(s -> StrUtil.isNotBlank(eScmBomMaterialDto.getSupplierSapCode())
                        && s.getCode().contains(eScmBomMaterialDto.getSupplierSapCode()))
                .findFirst().orElse(null);
        if (dataCustomerViewDto == null) {
            dataCustomerViewDto = DataCustomerViewDto.builder()
                    .code(eScmBomMaterialDto.getSupplierSapCode())
                    .name(eScmBomMaterialDto.getSupplier())
                    .simpleName(eScmBomMaterialDto.getSupplier())
                    .build();

        }
        return dataCustomerViewDto;
    }


    /**
     * 获取单位Map列表
     *
     * @return {@link Map }<{@link String }, {@link String }>
     */
    private Map<String, PurchaseUnitViewDto> getUnitMap(List<ThirdEScmBomMaterialDto> materialInfo) {
        List<String> unitList = materialInfo
                .stream()
                .map(ThirdEScmBomMaterialDto::getUnit)
                .filter(StrUtil::isNotBlank)
                .distinct().toList();
        if (CollUtil.isEmpty(unitList)) {
            return new HashMap<>();
        }
        List<PurchaseUnitViewDto> purchaseUnitViewDtoList = purchaseUnitClient.queryList(PurchaseUnitQueryDto
                .builder().purchaseUnitList(unitList).disableStatus(true).build());
        if (CollUtil.isEmpty(purchaseUnitViewDtoList)) {
            return new HashMap<>();
        }

        return purchaseUnitViewDtoList.stream()
                .collect(Collectors.toMap(PurchaseUnitViewDto::getPurchaseUnit, Function.identity(), (key, value) -> value));
    }


    private ModelBomAddDto getModelBomAddDto(ThirdEScmBomDto escmBom, ModelAddDto model, List<ModelBomItemAddDto> modelBomItemList, ThirdEScmBomMaterialDto eScmBomMaterialDto, int i, String modelId, DataMaterialViewDto dataMaterialViewDto, DataCustomerViewDto dataCustomerViewDto, List<DataDictionaryDetailViewDto> detailViewDtos) {
        //自动生成UUID
        String bomId = IdUtil.getSnowflakeNextIdStr();

        ThirdEScmBomMaterialColorDto eScmBomMaterialColorDto = eScmBomMaterialDto.getColorItems().get(i);
        ModelColourGroupAddDto modelColourGroupAddDto = model.getModelColourList().stream().filter(s -> s.getColourDictionaryDetailCode().equals(eScmBomMaterialColorDto.getColorNo())).findFirst().orElse(null);
        ModelBomItemAddDto buildItem = ModelBomItemAddDto.builder()
                .modelId(modelId)
                .modelBomId(bomId)
                .colourDictionaryDetailCode(eScmBomMaterialColorDto.getColorNo())
                .colourDictionaryDetailName(eScmBomMaterialColorDto.getColorName())
                .itemColour(eScmBomMaterialColorDto.getColorValue())//色域信息
                .colourArticleNo(getColourArticleNo(escmBom, eScmBomMaterialColorDto))//货号
                .oldArticleNo(getColourArticleNo(escmBom, eScmBomMaterialColorDto))
                .sort(i)
                .build();
        if (modelColourGroupAddDto != null) {
            buildItem.setColourDetails(modelColourGroupAddDto.getColourDetails());
            buildItem.setColourDictionaryDetailCode(modelColourGroupAddDto.getColourDictionaryDetailCode());
            buildItem.setColourDictionaryDetailName(modelColourGroupAddDto.getColourDictionaryDetailName());
            buildItem.setModelColourGroupId(modelColourGroupAddDto.getId());
            buildItem.setColourArticleNo(modelColourGroupAddDto.getColourArticleNo());
        }
        modelBomItemList.add(buildItem);

        ModelBomAddDto modeData = ModelBomAddDto.builder()
                .id(bomId)
                .oneAmountUsed(new BigDecimal(eScmBomMaterialDto.getMenge()))//单件用量
                .batchAmountUsed(new BigDecimal(eScmBomMaterialDto.getPurchaseAmount()))//开发采购用量
                .materialId(dataMaterialViewDto.getId())
                .materialCode(dataMaterialViewDto.getCode())//物料编号
                .materialName(dataMaterialViewDto.getName())//物料名称
                .materialTexture(eScmBomMaterialDto.getMaterialTexture())//材料纹理
                .unit(dataMaterialViewDto.getUnit())//单位
                .purchaseUnit(eScmBomMaterialDto.getUnit()) // 采购单位
                .specsType(dataMaterialViewDto.getSpecsType())//规格
                .width(eScmBomMaterialDto.getMarkWidth())//幅宽
                .weight(eScmBomMaterialDto.getWeight())//克重
                .customerId(dataCustomerViewDto.getId())//材料商ID
                .customerName(dataCustomerViewDto.getSimpleName())//材料商
                .partCode(eScmBomMaterialDto.getPartCode())//部位代码
                .escmPartCode(eScmBomMaterialDto.getPartCode())//部位代码
                .usedPart(eScmBomMaterialDto.getAppPart())//使用部位
                .modelBomItemList(modelBomItemList)//颜色
                .modelId(modelId)//modeid
                .fabricFunctionality(eScmBomMaterialDto.getFabricFunctionality())//面料功能性
                .fabricFinish(eScmBomMaterialDto.getFabricFinish())//面料后整理
                .materialsDesc(eScmBomMaterialDto.getMaterialsDesc())//材料使用说明
                .build();

        //bom接口改造(这里将货号颜色兼容到bom表里面(冗余一下))
        modeData.setItemColour(eScmBomMaterialColorDto.getColorValue());
        modeData.setModelColourGroupId(buildItem.getModelColourGroupId());
        modeData.setColourArticleNo(buildItem.getOldArticleNo());

        if (StrUtil.isNotBlank(modeData.getUnit())) {
            String unit = modeData.getUnit().toUpperCase();
            if ("KG".equals(unit)) {
                //escm 同步过来的bom,单位如果是kg,需要重新计算幅宽和克重
//            1、当面料单位为KG时，裁剪计划中的会存在单位转换。 裁剪计划用量=唛架长*幅宽（M单位）*克重（KG单位）
//            2、单位换算时幅宽统一以M为单位进行换算，克重以KG单位换算。
                //系统解决
//            1、ESCM给到的幅宽内置换算公式=(幅宽*2.54)/100
//            2、ESCM给到的克重内置换算公式=克重/1000
                String newWidth = modeData.getWidth();
                String newWeight = modeData.getWeight();
                //幅宽
                if (StrUtil.isNotBlank(newWidth)) {
                    BigDecimal widthDecimal = new BigDecimal(newWidth);
                    BigDecimal scaler1 = new BigDecimal("2.54");
                    BigDecimal scaler2 = new BigDecimal(100);
                    BigDecimal newWidthDecimal = widthDecimal.multiply(scaler1).divide(scaler2);
                    modeData.setWidth(newWidthDecimal.toString());
                }
                //克重
                if (StrUtil.isNotBlank(newWeight)) {
                    BigDecimal weightDecimal = new BigDecimal(newWeight);
                    BigDecimal scaler1 = new BigDecimal(1000);
                    BigDecimal newWeightDecimal = weightDecimal.divide(scaler1);
                    modeData.setWeight(newWeightDecimal.toString());
                }
            }
        }

        //主身面料 (使用部位包含 #主身,则表示为主身布种代码)
        if (PartCodeStatus.INDEX.getValue().equals(eScmBomMaterialDto.getPartCode()) || (StrUtil.isNotBlank(modeData.getUsedPart()) && modeData.getUsedPart().contains(PartCodeStatus.INDEX_NAME.getCode()))) {
            model.setMainFabricName(dataMaterialViewDto.getName());
            model.setMainFabricId(dataMaterialViewDto.getId());
        }
        //修复部位代码，只取ESCM第一位
        if (StringUtils.isNotEmpty(modeData.getPartCode())) {
            modeData.setPartCode(modeData.getPartCode().replaceAll("\\d", ""));
//            modeData.setPartCode(modeData.getPartCode().substring(0, 1));
        }


        //bom套装标识根据字典数据匹配
        if (model.getSuitFlag() != null && model.getSuitFlag() && CollUtil.isNotEmpty(detailViewDtos) && StrUtil.isNotBlank(modeData.getUsedPart())) {
            String suitType = detailViewDtos.stream().filter(d -> modeData.getUsedPart().contains(d.getDictName())).map(DataDictionaryDetailViewDto::getDictCode).distinct().collect(Collectors.joining(","));
            modeData.setSuitType(suitType);
            modeData.setSuitTypeName(suitType);
        }
        return modeData;
    }

    /**
     * 拼接货号
     *
     * @param escmBom
     * @param escmColor
     * @return
     */
    private String getColourArticleNo(ThirdEScmBomDto escmBom, ThirdEScmBomMaterialColorDto escmColor) {
        return getColourArticleNo(escmBom, escmColor.getColorNo());
    }

    private String getColourArticleNo(ThirdEScmBomDto escmBom, String colorNo) {
        //格式款号+colorNo
        //安踏colorNo=1，2
        //斐乐colorNo=LK,NV
        switch (escmBom.getBrand()) {
            case "安踏":
            case "安踏童装":
            case "安踏快反":
                return escmBom.getStyleNo() + "-" + colorNo;
            case "斐乐":
            case "斐乐童装":
                return escmBom.getStyleNo() + colorNo;
            default:
                throw new CheckedException("找不到货号拼接规则，品牌：" + escmBom.getBrand());
        }
    }

    /**
     * 匹配数据
     *
     * @param importList 进口清单
     */
    private void patternData(List<EasyPoiPdmModel> importList, Map<String, Model> modelMap) {
        //品牌
        List<DataBrandViewDto> brandList = getBrandList(importList);
        //业务板块
        List<DataBusinessPieceViewDto> businessPreceList = getDataBusinessPieceViewDtoList(importList);
        //品名
        List<DataStyleClassifyViewDto> styleClassifyList = getStyleClassifyList(importList);
        //系列
        List<DataSeriesViewDto> seriesList = getSeriesList(importList);
        //主题
        List<DataTopicViewDto> topicList = getTopicList(importList);
        //阶段，季度,针梭织，性别，
        Map<String, List<DataDictionaryDetailViewDto>> dictMap = getDictMap();

        for (EasyPoiPdmModel importModel : importList) {
            //匹配品牌
            patternBrand(importModel, brandList);
            //匹配业务板块
            patternBusinessPiece(importModel, businessPreceList);
            //匹配品名
            patternStyleClassify(importModel, styleClassifyList);
            //匹配系列
            patternSeries(importModel, seriesList);
            //匹配主题
            patternTopic(importModel, topicList);
            //匹配阶段
            patternStage(importModel, dictMap);
            //匹配季度
            patternQuarter(importModel, dictMap);
            //匹配针梭织
            patternKnitting(importModel, dictMap);
            //匹配性别
            patternGender(importModel, dictMap);
            //设计师填录时存在空格情况
            importModel.setDesigner(StrUtil.isBlank(importModel.getDesigner()) ? null : importModel.getDesigner().trim());
            importModel.setSourceType(Source.INSERT.getCode());

            // 导入文件的是否淘汰：校验-是 非校验-否
            if ("校验".equals(importModel.getIsEliminate())) {
                importModel.setEliminateStatus(true);
            } else if ("非校验".equals(importModel.getIsEliminate())) {
                importModel.setEliminateStatus(false);
            }

            // 导入文件的是否淘汰：校验-是 非校验-否
            if ("校验".equals(importModel.getIsPreOrderPayment())) {
                importModel.setPreOrderPayment(true);
            } else if ("非校验".equals(importModel.getIsPreOrderPayment())) {
                importModel.setPreOrderPayment(false);
            }
            // 导入文件是否光身
            if ("是".equals(importModel.getIsNaked())) {
                importModel.setNaked(true);
            } else if ("否".equals(importModel.getIsNaked())) {
                importModel.setNaked(false);
            }

            //如果相同款号已经存在则赋值已经存在的版师和跟单员工
            if (!modelMap.isEmpty() && importModel.getEliminateStatus() != null && !importModel.getEliminateStatus()
                    && modelMap.containsKey(importModel.getModelCode())) {
                Model model = modelMap.get(importModel.getModelCode());
                importModel.setPatternMaker(model.getPatternMaker());
                importModel.setPatternMakerName(model.getPatternMakerName());
                importModel.setMerchandiser(model.getMerchandiser());
                importModel.setMerchandiserName(model.getMerchandiserName());
            }
        }
    }

    /**
     * 模式性别
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param dictMap         dict文件夹
     */
    private void patternGender(EasyPoiPdmModel easyPoiPdmModel, Map<String, List<DataDictionaryDetailViewDto>> dictMap) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getSexDictionaryDetailName())) {
            if (CollUtil.isNotEmpty(dictMap)) {
                List<DataDictionaryDetailViewDto> sexList = dictMap.get(DefaultDictionary.GENDER.getCode());
                if (CollUtil.isNotEmpty(sexList)) {
                    List<DataDictionaryDetailViewDto> sexViewDtoList = sexList.stream().filter(i -> i.getDictName().equals(easyPoiPdmModel.getSexDictionaryDetailName())).toList();
                    if (CollUtil.isNotEmpty(sexViewDtoList)) {
                        easyPoiPdmModel.setSexDictionaryDetailCode(sexViewDtoList.get(0).getDictCode());
                    }
                }
            }
        }
    }

    /**
     * 图案针织
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param dictMap         dict文件夹
     */
    private void patternKnitting(EasyPoiPdmModel easyPoiPdmModel, Map<String, List<DataDictionaryDetailViewDto>> dictMap) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getKnitWovenDictionaryDetailName())) {
            if (CollUtil.isNotEmpty(dictMap)) {
                List<DataDictionaryDetailViewDto> knitList = dictMap.get(DefaultDictionary.KNITTING.getCode());
                if (CollUtil.isNotEmpty(knitList)) {
                    List<DataDictionaryDetailViewDto> knitViewDtoList = knitList.stream().filter(i -> i.getDictName().equals(easyPoiPdmModel.getKnitWovenDictionaryDetailName())).toList();
                    if (CollUtil.isNotEmpty(knitViewDtoList)) {
                        easyPoiPdmModel.setKnitWovenDictionaryDetailCode(knitViewDtoList.get(0).getDictCode());
                    }
                }
            }
        }
    }

    /**
     * 图案季度
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param dictMap         dict文件夹
     */
    private void patternQuarter(EasyPoiPdmModel easyPoiPdmModel, Map<String, List<DataDictionaryDetailViewDto>> dictMap) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getQuarterDictionaryDetailName())) {
            if (CollUtil.isNotEmpty(dictMap)) {
                List<DataDictionaryDetailViewDto> quarterList = dictMap.get(DefaultDictionary.QUARTER.getCode());
                if (CollUtil.isNotEmpty(quarterList)) {
                    List<DataDictionaryDetailViewDto> quarterViewDtoList = quarterList.stream().filter(i -> i.getDictName().equals(easyPoiPdmModel.getQuarterDictionaryDetailName())).toList();
                    if (CollUtil.isNotEmpty(quarterViewDtoList)) {
                        easyPoiPdmModel.setQuarterDictionaryDetailCode(quarterViewDtoList.get(0).getDictCode());
                    }
                }
            }
        }
    }

    /**
     * 图案阶段
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param dictMap         dict文件夹
     */
    private void patternStage(EasyPoiPdmModel easyPoiPdmModel, Map<String, List<DataDictionaryDetailViewDto>> dictMap) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getStageDictionaryDetailName())) {
            if (CollUtil.isNotEmpty(dictMap)) {
                List<DataDictionaryDetailViewDto> stageList = dictMap.get(DefaultDictionary.DEVELOPMENT_PHASE.getCode());
                if (CollUtil.isNotEmpty(stageList)) {
                    List<DataDictionaryDetailViewDto> stageViewDtoList = stageList.stream().filter(i -> i.getDictName().equals(easyPoiPdmModel.getStageDictionaryDetailName())).toList();
                    if (CollUtil.isNotEmpty(stageViewDtoList)) {
                        easyPoiPdmModel.setStageDictionaryDetailCode(stageViewDtoList.get(0).getDictCode());
                    }
                }
            }
        }
    }

    /**
     * 模式主题
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param topicList       主题列表
     */
    private void patternTopic(EasyPoiPdmModel easyPoiPdmModel, List<DataTopicViewDto> topicList) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getTopicName())) {
            if (CollUtil.isNotEmpty(topicList)) {
                List<DataTopicViewDto> topicViewDtoList = topicList.stream().filter(i -> i.getName().equals(easyPoiPdmModel.getTopicName())).toList();
                if (CollUtil.isNotEmpty(topicViewDtoList)) {
                    easyPoiPdmModel.setTopicId(topicViewDtoList.get(0).getId());
                }
            }
        }
    }

    /**
     * 图案系列
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param seriesList      系列列表
     */
    private void patternSeries(EasyPoiPdmModel easyPoiPdmModel, List<DataSeriesViewDto> seriesList) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getSeriesName())) {
            if (CollUtil.isNotEmpty(seriesList)) {
                List<DataSeriesViewDto> seriesViewDtoList = seriesList.stream().filter(i -> i.getName().equals(easyPoiPdmModel.getSeriesName())).toList();
                if (CollUtil.isNotEmpty(seriesViewDtoList)) {
                    easyPoiPdmModel.setSeriesId(seriesViewDtoList.get(0).getId());
                }
            }
        }
    }

    /**
     * 图案样式分类
     *
     * @param easyPoiPdmModel   easy-then pdm模型
     * @param styleClassifyList 样式分类列表
     */
    private void patternStyleClassify(EasyPoiPdmModel easyPoiPdmModel, List<DataStyleClassifyViewDto> styleClassifyList) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getStyleClassifyName())) {
            if (CollUtil.isNotEmpty(styleClassifyList)) {
                List<DataStyleClassifyViewDto> styleClassifyViewDtoList = styleClassifyList.stream().filter(i -> i.getName().equals(easyPoiPdmModel.getStyleClassifyName())).toList();
                if (CollUtil.isNotEmpty(styleClassifyViewDtoList)) {
                    easyPoiPdmModel.setStyleClassifyId(styleClassifyViewDtoList.get(0).getId());
                }
            }
        }
    }

    /**
     * 图案业务片
     *
     * @param easyPoiPdmModel   easy-then pdm模型
     * @param businessPreceList 业务流程列表
     */
    private void patternBusinessPiece(EasyPoiPdmModel easyPoiPdmModel, List<DataBusinessPieceViewDto> businessPreceList) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getBusinessPieceName())) {
            if (CollUtil.isNotEmpty(businessPreceList)) {
                List<DataBusinessPieceViewDto> businessPieceViewDtoList = businessPreceList.stream().filter(i -> i.getName().equals(easyPoiPdmModel.getBusinessPieceName())).toList();
                if (CollUtil.isNotEmpty(businessPieceViewDtoList)) {
                    easyPoiPdmModel.setBusinessPieceId(businessPieceViewDtoList.get(0).getId());
                }
            }
        }
    }

    /**
     * 图案品牌
     *
     * @param easyPoiPdmModel easy-then pdm模型
     * @param brandList       品牌列表
     */
    private void patternBrand(EasyPoiPdmModel easyPoiPdmModel, List<DataBrandViewDto> brandList) {
        if (StrUtil.isNotBlank(easyPoiPdmModel.getBrandName())) {
            if (CollUtil.isNotEmpty(brandList)) {
                List<DataBrandViewDto> brandViewDtoList = brandList.stream().filter(i -> i.getEscmBrandName().equals(easyPoiPdmModel.getBrandName())).toList();
                if (CollUtil.isNotEmpty(brandViewDtoList)) {
                    easyPoiPdmModel.setBrandId(brandViewDtoList.get(0).getId());
                }
            }
        }
    }

    /**
     * 获取字典地图
     *
     * @return {@link Map }<{@link String }, {@link List }<{@link DataDictionaryDetailViewDto }>>
     */
    private Map<String, List<DataDictionaryDetailViewDto>> getDictMap() {
        List<String> selectCode = CollUtil.toList(DefaultDictionary.QUARTER.getCode(), DefaultDictionary.DEVELOPMENT_PHASE.getCode(),
                DefaultDictionary.KNITTING.getCode(), DefaultDictionary.GENDER.getCode());
        List<DataDictionaryDetailViewDto> dictList = dictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder().dictionaryCodeList(selectCode).build());
        Map<String, List<DataDictionaryDetailViewDto>> dictMap = null;
        if (CollUtil.isNotEmpty(dictList)) {
            dictMap = dictList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictionaryCode));
        }
        return dictMap;
    }

    /**
     * 获取主题列表
     *
     * @param importList 进口清单
     * @return {@link List }<{@link DataTopicViewDto }>
     */
    private List<DataTopicViewDto> getTopicList(List<EasyPoiPdmModel> importList) {
        List<String> topicNameList = importList.stream().map(EasyPoiPdmModel::getTopicName).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataTopicViewDto> topicList = null;
        if (CollUtil.isNotEmpty(topicNameList)) {
            topicList = dataTopicClient.queryList(DataTopicQueryDto.builder().nameList(topicNameList).build());
        }
        return topicList;
    }

    /**
     * 获取系列列表
     *
     * @param importList 进口清单
     * @return {@link List }<{@link DataSeriesViewDto }>
     */
    private List<DataSeriesViewDto> getSeriesList(List<EasyPoiPdmModel> importList) {
        List<String> seriesNameList = importList.stream().map(EasyPoiPdmModel::getSeriesName).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataSeriesViewDto> seriesList = null;
        if (CollUtil.isNotEmpty(seriesNameList)) {
            seriesList = seriesClient.queryList(DataSeriesQueryDto.builder().nameList(seriesNameList).build());
        }
        return seriesList;
    }

    /**
     * 获取样式分类列表
     *
     * @param importList 进口清单
     * @return {@link List }<{@link DataStyleClassifyViewDto }>
     */
    private List<DataStyleClassifyViewDto> getStyleClassifyList(List<EasyPoiPdmModel> importList) {
        List<String> styleClassifyNameList = importList.stream().map(EasyPoiPdmModel::getStyleClassifyName).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataStyleClassifyViewDto> styleClassifyList = null;
        if (CollUtil.isNotEmpty(styleClassifyNameList)) {
            styleClassifyList = dataStyleClassifyClient.queryList(DataStyleClassifyQueryDto.builder().nameList(styleClassifyNameList).build());
        }
        return styleClassifyList;
    }

    /**
     * 获取数据业务块视图dto列表
     *
     * @param importList 进口清单
     * @return {@link List }<{@link DataBusinessPieceViewDto }>
     */
    private List<DataBusinessPieceViewDto> getDataBusinessPieceViewDtoList(List<EasyPoiPdmModel> importList) {
        List<String> businessPieceNameList = importList.stream().map(EasyPoiPdmModel::getBusinessPieceName).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataBusinessPieceViewDto> businessPreceList = null;
        if (CollUtil.isNotEmpty(businessPieceNameList)) {
            businessPreceList = dataBusinessPieceClient.queryList(DataBusinessPieceQueryDto.builder().nameList(businessPieceNameList).build());
        }
        return businessPreceList;
    }

    /**
     * 获取品牌列表
     *
     * @param importList 进口清单
     * @return {@link List }<{@link DataBrandViewDto }>
     */
    private List<DataBrandViewDto> getBrandList(List<EasyPoiPdmModel> importList) {
        List<String> brandNameList = importList.stream().map(EasyPoiPdmModel::getBrandName).filter(StrUtil::isNotBlank).distinct().toList();
        List<DataBrandViewDto> brandList = null;
        if (CollUtil.isNotEmpty(brandNameList)) {
            brandList = dataBrandClient.queryList(DataBrandQueryDto.builder().escmBrandNameList(brandNameList).build());
        }
        return brandList;
    }


    /**
     * 批量更新标志字段
     *
     * @param modelModifyDto 修改模型dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean taBatchUpdateSign(ModelModifyDto modelModifyDto) {
        // 查询当前的款式模型
        List<Model> modelList = modelBiz.queryList(ModelQueryDto
                .builder().idList(modelModifyDto.getIdList()).build());
        if (CollUtil.isEmpty(modelList)) {
            throw new ServiceException("查询款式失败");
        }

        List<Model> updateModelList = modelList.stream()
                .map(model -> Model.builder()
                        .id(model.getId())
                        .urgentFlag(modelModifyDto.getUrgentFlag())
                        .deliveryDate(modelModifyDto.getDeliveryDate())
                        .build())
                .toList();

        // 查询对应的打样任务主表
        List<String> modelIdList = modelList.stream().map(Model::getId).distinct().toList();

        List<ModelSamplingTaskViewDto> samplingTaskViewDtoList = pdmModelSamplingTaskClient.queryList(ModelSamplingTaskQueryDto
                .builder()
                .modelIdList(modelIdList)
                .frequency(1)
                .build());

        if (CollUtil.isNotEmpty(samplingTaskViewDtoList)) {
            List<String> samplingTaskViewIdList = samplingTaskViewDtoList.stream()
                    .map(ModelSamplingTaskViewDto::getId).distinct().toList();
            // 查询对应的打样任务节点表
            List<ModelSamplingTaskProocessViewDto> taskProocessViewDtoList = pdmModelSamplingTaskProocessClient
                    .queryList(ModelSamplingTaskProocessQueryDto
                            .builder().sampleingTaskIdList(samplingTaskViewIdList).build());

            // 更新打样任务中的是否急单和对应的交期
            List<ModelSamplingTaskModifyDto> samplingTaskModifyDtoList = samplingTaskViewDtoList.stream()
                    .map(samp -> ModelSamplingTaskModifyDto.builder()
                            .id(samp.getId())
                            .deliveryTime(modelModifyDto.getDeliveryDate())
                            .build()
                    ).toList();
            pdmModelSamplingTaskClient.updateBatchById(samplingTaskModifyDtoList);
            updateProcess(modelModifyDto, taskProocessViewDtoList);
        }


        return modelBiz.updateBatchById(updateModelList);
    }

    /**
     * 批量更新套装标识
     *
     * @param modelModifyDto 修改模型dto
     * @return {@link Boolean }
     */
    @Override
    public Boolean taBatchUpdateSuit(ModelModifyDto modelModifyDto) {
        return modelService.taBatchUpdateSuit(modelModifyDto);
    }

    /**
     * 更新打样任务流程列表
     *
     * @param modelModifyDto          更新模型dto
     * @param taskProocessViewDtoList 流程列表
     */
    private void updateProcess(ModelModifyDto modelModifyDto, List<ModelSamplingTaskProocessViewDto> taskProocessViewDtoList) {
        if (CollUtil.isNotEmpty(taskProocessViewDtoList) && modelModifyDto.getDeliveryDate() != null) {
            Map<String, ProcessConfigViewDto> processConfigViewDtoMap = getProcessConfigViewDtoMap();
            List<ModelSamplingTaskProocessModifyDto> taskProocessModifyDtos = taskProocessViewDtoList.stream()
                    .map(taskProcessViewDto -> {
                        ProcessConfigViewDto configViewDto = processConfigViewDtoMap.get(taskProcessViewDto.getDataProcessConfigId());
                        if (configViewDto == null) {
                            return null;
                        }
                        LocalDate planStartDate = modifyPlanDate(configViewDto.getPlanBeginType(), modelModifyDto.getDeliveryDate(), configViewDto.getPlanBeginTime());
                        LocalDate planEndDate = modifyPlanDate(configViewDto.getPlanFinishType(), modelModifyDto.getDeliveryDate(), configViewDto.getPlanFinishTime());
                        if (planStartDate == null && planEndDate == null) {
                            return null;
                        }
                        return ModelSamplingTaskProocessModifyDto.builder()
                                .id(taskProcessViewDto.getId())
                                .planBeginDateTime(planStartDate)
                                .planFinishDateTime(planEndDate)
                                .build();
                    })
                    .filter(Objects::nonNull)
                    .toList();

            if (CollUtil.isNotEmpty(taskProocessModifyDtos)) {
                pdmModelSamplingTaskProocessClient.batchUpdate(taskProocessModifyDtos);
            }
        }
    }

    /**
     * 获取基础数据流程配置表
     *
     * @return {@link Map }<{@link String }, {@link ProcessConfigViewDto }>
     */
    private Map<String, ProcessConfigViewDto> getProcessConfigViewDtoMap() {
        ProcessConfigQueryDto queryDto = ProcessConfigQueryDto.builder().build();
        queryDto.setSortColumn("+sortNum");
        queryDto.setDisableStatus(Boolean.FALSE);
        queryDto.setProcessType(ProcessType.SAMPLE_MAKING_PROCESS.getCode().byteValue());
        List<ProcessConfigViewDto> processConfigViewDtoList = configClient.queryList(queryDto);
        Map<String, ProcessConfigViewDto> processConfigViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(processConfigViewDtoList)) {
            processConfigViewDtoMap = processConfigViewDtoList.stream().collect(Collectors.toMap(ProcessConfigViewDto::getId, Function.identity()));
        }
        return processConfigViewDtoMap;
    }


    /**
     * 计算计划日期
     *
     * @param deliveryDate 交货日期
     * @param planDate     计划日期
     * @return {@link LocalDate }
     */
    private LocalDate modifyPlanDate(Integer planType, LocalDate deliveryDate, Integer planDate) {
        if (!PlanRemindTypeEnum.DELIVERY_TIME_BEFORE.getCode().equals(planType)) {
            return null;
        }
        return deliveryDate.minusDays(planDate);
    }


    /**
     * 更新款式交期日期 同步信息
     *
     * @param modelId
     * @param deliveryDate
     */
    public void modelDeliveryDateUpdateHandle(String modelId, LocalDate deliveryDate) {
        Model model = modelBiz.queryById(modelId);
        if (model == null) {
            throw new ServiceException("款式不存在");
        }
        if (ObjUtil.equals(deliveryDate, model.getDeliveryDate())) {
            return;
        }

        // 同步跟新样衣任务的：交期日期
        List<ModelSamplingTaskViewDto> modelSamplingTaskViewDtoList = pdmModelSamplingTaskClient.queryList(
                ModelSamplingTaskQueryDto.builder()
                        .modelId(modelId)
                        .build()
        );
        if (CollectionUtil.isNotEmpty(modelSamplingTaskViewDtoList)) {
            pdmModelSamplingTaskClient.updateBatchById(modelSamplingTaskViewDtoList.stream().map(task -> {
                ModelSamplingTaskModifyDto modifyDto = new ModelSamplingTaskModifyDto();
                modifyDto.setId(task.getId());
                modifyDto.setDeliveryTime(deliveryDate);
                return modifyDto;
            }).toList());
        }

        // 同步更新各个流程节点 开始、结束时间
        List<ModelSamplingTaskProocessViewDto> modelSamplingTaskProocessViewDtoList = pdmModelSamplingTaskProocessClient.queryList(
                ModelSamplingTaskProocessQueryDto.builder()
                        .modelId(modelId)
                        .neModelTaskFlag(SamplingTaskProocessStatus.COMPLETE.getCode())
                        .build()
        ).stream().filter(f -> (f.getPlanBeginTime() != null && f.getPlanBeginType() != null) || (f.getPlanFinishTime() != null && f.getPlanFinishType() != null)).toList();
        if (CollectionUtil.isNotEmpty(modelSamplingTaskProocessViewDtoList)) {
            pdmModelSamplingTaskProocessClient.batchUpdate(modelSamplingTaskProocessViewDtoList.stream().map(task -> {
                ModelSamplingTaskProocessModifyDto modifyDto = new ModelSamplingTaskProocessModifyDto();
                modifyDto.setId(task.getId());
                //计划开始时间
                modifyDto.setPlanBeginDateTime(planTimeHandle(task.getPlanBeginTime(), task.getPlanBeginType(), deliveryDate));
                //计划结束时间
                modifyDto.setPlanFinishDateTime(planTimeHandle(task.getPlanFinishTime(), task.getPlanFinishType(), deliveryDate));
                return modifyDto;
            }).toList());
        }
    }

    /**
     * 计算计划时间
     * 参考 ：com.cnatii.mom.pdm.service.impl.ModelSamplingTaskServiceImpl#getLocalDate(java.lang.Integer, java.lang.Integer, com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAddDto)
     *
     * @param planBeginTime
     * @param planBeginType
     * @param deliveryTime
     * @return
     */
    private static LocalDate planTimeHandle(Integer planBeginTime, Integer planBeginType, LocalDate deliveryTime) {
        LocalDate dateTime = null;
        //设置计划开始时间
        if (planBeginTime != null && deliveryTime != null) {
            //更新计划开始时间
            if (PlanRemindTypeEnum.CREATE_ORDRE_AFTER.getCode().equals(planBeginType)) {
                //创建订单后
                LocalDateTime localDateTime = LocalDateTime.now().plusDays(planBeginTime);
                dateTime = localDateTime.toLocalDate();
            } else if (PlanRemindTypeEnum.PROCESS_DEVELOP_AFTER.getCode().equals(planBeginType)) {
                //流程开发后(订单确认当前时间)
                dateTime = LocalDate.now().plusDays(planBeginTime);
            } else if (PlanRemindTypeEnum.DELIVERY_TIME_BEFORE.getCode().equals(planBeginType)) {
                //交期提前
                if (deliveryTime != null) {
                    dateTime = deliveryTime.minusDays(planBeginTime);
                }
            }
        }
        return dateTime;
    }

    /**
     * 导入PDM款式
     *
     * @param file 文件
     */
    @Override
    public void importSewingPrice(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }

        //1.获取导入数据
        ImportParams params = new ImportParams();
        List<ModelSewingPriceImportVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, ModelSewingPriceImportVo.class, params);
        } catch (Exception e) {
            log.error("款式导入失败：" + e.getMessage());
            throw new CheckedException("款式导入失败:" + e.getMessage());
        }

        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        // 调用方法保存导入的数据
        // 2. 处理导入数据
        for (ModelSewingPriceImportVo importVo : importList) {
            // 根据品牌、季度、阶段、款号构建查询条件
            ModelQueryDto queryDto = ModelQueryDto.builder()
                    .eqBrandName(importVo.getBrandName())
                    .quarterDictionaryDetailName(importVo.getQuarterDictionaryDetailName())
                    .stageDictionaryDetailName(importVo.getStageDictionaryDetailName())
                    .modelCode(importVo.getModelCode())
                    .build();

            // 查询 model 款式表
            List<Model> models = modelBiz.queryList(queryDto);

            if (CollUtil.isNotEmpty(models)) {
                for (Model model : models) {
                    if (model != null) {
                        // 如果存在，更新车缝单价字段
                        model.setSewingUnitPrice(importVo.getSewingUnitPrice());

                        // 保存更新
                        modelBiz.updateById(model);

                        // 同步更新样衣产量报表
                        SampleProductionReportModifyDto reportDto = new SampleProductionReportModifyDto();
                        reportDto.setModelId(model.getId());
                        reportDto.setModelCode(model.getModelCode());
                        reportDto.setStyleClassifyName(model.getStyleClassifyName());
                        sampleProductionReportClient.updateReport(reportDto);

                    } else {
                        // 如果不存在，提示该款式信息不存在
                        String message = String.format("款式信息不存在: 品牌=%s, 季度=%s, 阶段=%s, 款号=%s",
                                importVo.getBrandName(), importVo.getQuarterDictionaryDetailName(),
                                importVo.getStageDictionaryDetailName(), importVo.getModelCode());
                        throw new CheckedException(message);
                    }
                }
            } else {
                // 如果不存在，提示该款式信息不存在
                String message = String.format("款式信息不存在: 品牌=%s, 季度=%s, 阶段=%s, 款号=%s",
                        importVo.getBrandName(), importVo.getQuarterDictionaryDetailName(),
                        importVo.getStageDictionaryDetailName(), importVo.getModelCode());
                throw new CheckedException(message);
            }
        }
    }

    /**
     * 生成封样任务 (同安)
     *
     * @param modelModifyDto 修改dto
     * @return boolean
     */
    @Override
    public Boolean taAddSampleSealingTask(ModelModifyDto modelModifyDto) {
        if (CollUtil.isNotEmpty(modelModifyDto.getIdList())) {
            //查询基础数据字典
            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                            .eqDictName("封样").build());
            if (CollUtil.isEmpty(dataDictionaryDetailViewDtos)){
                throw new ServiceException("封样阶段,基础数据字典不存在");
            }
            for (String s : modelModifyDto.getIdList()) {
                modelModifyDto.setId(s);
                addPreJobSealingTask(modelModifyDto,dataDictionaryDetailViewDtos.get(0));
            }
        }

        return Boolean.TRUE;
    }

    /**
     * 生成封样任务处理方法
     *
     * @param modelModifyDto
     */
    private void addPreJobSealingTask(ModelModifyDto modelModifyDto, DataDictionaryDetailViewDto detailViewDto) {

        // 1. 定义默认尺码数量规则（根据性别）
        Map<String, Map<String, Integer>> defaultSizeRules = Map.of(
                "女", Map.of("XS", 1, "M", 2),
                "男", Map.of("S", 1, "L", 2)
        );
        // 2.数据校验
        GetVerifyAndGetResult verifyResult = getGetVerifyAndGetResult(modelModifyDto, TaskTypeEnum.FY.getCode(), detailViewDto,defaultSizeRules);
        Model model = verifyResult.model();
        Map<String, Integer> sizeNumMap = verifyResult.sizeNumMap();
        List<ModelColourGroup> modelColourGroups = verifyResult.modelColourGroups();

        List<ModelSizeAddDto> addModelSizeDtoList = new ArrayList<>();
        List<PrePlanSizeAddDto> prePlanSizeAddDtoList = new ArrayList<>();
        // 3. 生成封样任务
        List<PreJobAddDto> preJobAddDtoList = getPreJobAddDtos(modelColourGroups, model);
        // 4. 生成封样任务尺码数据
        prePlanSizeList(sizeNumMap, model, preJobAddDtoList, addModelSizeDtoList, prePlanSizeAddDtoList);

        // 5.保存数据
        if (CollUtil.isNotEmpty(addModelSizeDtoList)) {
            modelSizeBiz.batchAdd(addModelSizeDtoList);
        }
        if (CollUtil.isNotEmpty(preJobAddDtoList)) {
            preJobBiz.batchAdd(preJobAddDtoList);
        }
        if (CollUtil.isNotEmpty(prePlanSizeAddDtoList)) {
            prePlanSizeBiz.batchAdd(prePlanSizeAddDtoList);
        }
    }

    private void prePlanSizeList(Map<String, Integer> sizeNumMap, Model model, List<PreJobAddDto> preJobAddDtoList,
                                 List<ModelSizeAddDto> addModelSizeDtoList,
                                 List<PrePlanSizeAddDto> prePlanSizeAddDtoList) {
        // 1. 处理尺码数据
        Map<String, List<DataSizeViewDto>> dataSizeMap = getDataSizeMap(sizeNumMap);
        // 获取现有尺码信息
        List<ModelSize> modelSizes = modelSizeBiz.queryList(
                ModelSizeQueryDto.builder().modelId(model.getId()).build()
        );
        Map<String, Integer> sizeSortMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelSizes)) {
            Map<String, Integer> existingSizeMap = modelSizes.stream()
                    .collect(Collectors.toMap(ModelSize::getDataSizeName, ModelSize::getSort));

            int maxSort = modelSizes.stream()
                    .mapToInt(ModelSize::getSort)
                    .max()
                    .orElse(0);

            List<String> existingSizes = modelSizes.stream().map(ModelSize::getDataSizeName).distinct().toList();
            // 遍历 sizeNumMap，检查哪些尺码在 modelSizes 中不存在
            for (Map.Entry<String, Integer> entry : sizeNumMap.entrySet()) {
                String sizeName = entry.getKey();
                if (!dataSizeMap.containsKey(sizeName)) {
                    continue;
                }
                DataSizeViewDto dataSizeViewDto = dataSizeMap.get(sizeName).get(0);
                // 如果不存在，则添加
                if (!existingSizes.contains(sizeName)) {
                    maxSort++;
                    ModelSizeAddDto modelSizeAddDto = ModelSizeAddDto.builder()
                            .modelId(model.getId())
                            .sizeDictionaryDetailCode(dataSizeViewDto.getSizeType())
                            .sizeDictionaryDetailName(SIZE_TYPE_NAME)
                            .dataSizeId(dataSizeViewDto.getId())
                            .dataSizeName(sizeName)
                            .sort(maxSort)
                            .build();
                    addModelSizeDtoList.add(modelSizeAddDto);
                    existingSizeMap.put(sizeName, maxSort); // 更新映射
                }
            }
        }

        // 2. 构建产前计划尺码数据
        preJobAddDtoList.forEach(preJob -> {
            sizeNumMap.forEach((size, num) -> {
                prePlanSizeAddDtoList.add(PrePlanSizeAddDto.builder()
                        .preJobId(preJob.getId())
                        .tenantId(model.getTenantId())
                        .modelId(model.getId())
                        .articleNo(preJob.getArticleNo())
                        .colorDetail(preJob.getColor())
                        .measure(size)
                        .sort(sizeSortMap.getOrDefault(preJob.getModelId() + "," + size, 0))
                        .sumNum(num)
                        .build());
            });
        });
    }

    private List<PreJobAddDto> getPreJobAddDtos(List<ModelColourGroup> modelColourGroups, Model model) {
        // 获取最大业务流水号
        AtomicInteger serialNumber = new AtomicInteger(preJobBiz.queryMaxSerialNumber(
                PreJobQueryDto.builder().tenantId(model.getTenantId()).build()));
        
        List<PreJobAddDto> preJobAddDtoList = new ArrayList<>();
        modelColourGroups.forEach(modelColourGroup -> {
            // 自增序列号
            serialNumber.incrementAndGet();

            // 2.生成产前样  取第一个货号生成
            preJobAddDtoList.add(PreJobAddDto.builder()
                    .id(IdUtil.getSnowflakeNextIdStr())
                    .tenantId(model.getTenantId())
                    .jobNo(generateSerialNumber(serialNumber.get()))
                    .taskType(TaskTypeEnum.FY.getCode())
                    .modelId(model.getId())
                    .modelCode(model.getModelCode())
                    .styleClassifyId(model.getStyleClassifyId())
                    .styleClassifyName(model.getStyleClassifyName())
                    .brandId(model.getBrandId())
                    .brandName(model.getBrandName())
                    .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                    .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                    .articleNo(modelColourGroup.getColourArticleNo())
                    .color(modelColourGroup.getColourDetails())
                    .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                    .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                    .serialNumber(serialNumber.get())
                    .status(PreJobStatus.TO_BEGIN.getCode())
                    .build());
        });
        return preJobAddDtoList;
    }

    /**
     *  获取大货类型款式尺码
     * @param sizeNumMap
     * @return
     */
    private Map<String, List<DataSizeViewDto>> getDataSizeMap(Map<String, Integer> sizeNumMap) {
        Map<String, List<DataSizeViewDto>> dataSizeMap = new HashMap<>();

        //查询大货尺码类型基础数据字典code
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(
                DataDictionaryDetailQueryDto.builder()
                        .dictionaryCode(SelectDataSource.SIZE_TYPE.getCode())
                        .eqDictName(SIZE_TYPE_NAME).build());
        if (CollUtil.isEmpty(dataDictionaryDetailViewDtos)){
            throw new ServiceException("尺码类型获取失败，请联系管理员");
        }

        // 查询尺码数据信息
        List<String> sizeKeyList = new ArrayList<>(sizeNumMap.keySet());
        List<DataSizeViewDto> dataSizeViewDtos = dataSizeClient.querySizeList(DataSizeQueryDto.builder().
                nameList(sizeKeyList).sizeType(dataDictionaryDetailViewDtos.get(0).getDictCode()).build());
        // 构建实际存在的尺码名称集合
        List<String> existingSizeList = new ArrayList<>();
        if (CollUtil.isNotEmpty(dataSizeViewDtos)) {
            existingSizeList = dataSizeViewDtos.stream()
                    .map(DataSizeViewDto::getName)
                    .distinct().toList();

            dataSizeMap = dataSizeViewDtos.stream().collect(Collectors.groupingBy(DataSizeViewDto::getName));
        }
        // 查找缺失的尺码
        List<String> finalExistingSizeList = existingSizeList;
        List<String> missingSizes = sizeKeyList.stream()
                .filter(sizeKey -> !finalExistingSizeList.contains(sizeKey))
                .toList();

        if (CollUtil.isNotEmpty(missingSizes)) {
            throw new ServiceException("大货类型尺码:" + StringUtils.join(missingSizes, ",") + "基础数据不存在");
        }
        return dataSizeMap;
    }

    private Model handleAddNewFyModel(ModelModifyDto modelModifyDto, DataDictionaryDetailViewDto detailViewDto) {
        Model oldModel = modelBiz.queryById(modelModifyDto.getId());


        Model model = modelBiz.queryByModel(ModelQueryDto.builder()
                .modelCode(oldModel.getModelCode())
                .styleClassifyId(oldModel.getStyleClassifyId())
                .brandId(oldModel.getBrandId())
                .quarterDictionaryDetailCode(oldModel.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailCode(detailViewDto.getDictCode())
                .stageDictionaryDetailName(detailViewDto.getDictName())
                .build());


        if (Objects.isNull(model)){
            //查询货号
            List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelId(oldModel.getId()).build());
            //查询bom
            List<ModelBom> modelBomList = modelBomBiz.queryList(ModelBomQueryDto.builder().modelId(oldModel.getId()).build());
            //查询bomitem
            List<ModelBomItem> modelBomItems = modelBomItemBiz.queryList(ModelBomItemQueryDto.builder().modelId(oldModel.getId()).build());
            //查询尺码
            List<ModelSize> modelSizes = modelSizeBiz.queryList(ModelSizeQueryDto.builder().modelId(oldModel.getId()).build());


            //查询款式尺寸表
            List<ModelSizeGroupViewDto> sizeGroupViewDtos = pdmModelSizeGroupClient.queryList(ModelSizeGroupQueryDto.builder().modelId(oldModel.getId()).build());
            List<ModelSizeGroupDetailViewDto> modelSizeGroupDetailViewDtos = pdmModelSizeGroupDetailClient.queryList(ModelSizeGroupDetailQueryDto.builder().modelId(oldModel.getId()).build());
            //查询款式印绣花表
            List<ModelPrintEmbroideryViewDto> printEmbroideryViewDtos = pdmModelPrintEmbroideryClient.queryList(ModelPrintEmbroideryQueryDto.builder().modelId(oldModel.getId()).build());
            //查询款式充绒表
            List<ModelPlushFillingViewDto> modelPlushFillingViewDtos = pdmModelPlushFillingClient.queryList(ModelPlushFillingQueryDto.builder().modelId(oldModel.getId()).build());
            List<ModelPlushFillingDetailViewDto> modelPlushFillingDetailViewDtos = pdmModelPlushFillingDetailClient.queryList(ModelPlushFillingDetailQueryDto.builder().modelId(oldModel.getId()).build());


            Model newModel = BeanUtil.copyProperties(oldModel, Model.class);
            //将大货阶段的款式，全部同步一份为封样阶段的数据
            newModel.setId(IdUtil.getSnowflakeNextIdStr());
            newModel.setDeliveryDate(oldModel.getDeliveryDate());
            newModel.setStageDictionaryDetailCode(detailViewDto.getDictCode());
            newModel.setStageDictionaryDetailName(detailViewDto.getDictName());
            modelBiz.save(newModel);

            //色域新增
            if (CollUtil.isNotEmpty(modelColourGroups)){
                List<ModelColourGroup> newModelColourGroups = BeanUtil.copyToList(modelColourGroups, ModelColourGroup.class);
                newModelColourGroups.forEach(f ->{
                    f.setId(IdUtil.getSnowflakeNextIdStr());
                    f.setModelId(newModel.getId());
                });
                modelColourGroupBiz.saveBatch(newModelColourGroups);

                Map<String, ModelColourGroup> modelColourGroupMap = newModelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, Function.identity(), (k1, k2) -> k2));
                //bom信息
                if (CollUtil.isNotEmpty(modelBomList) && CollUtil.isNotEmpty(modelBomItems)){
                    List<ModelBom> newModelBoms = BeanUtil.copyToList(modelBomList, ModelBom.class);
                    List<ModelBomItem> newModelBomItems = BeanUtil.copyToList(modelBomItems, ModelBomItem.class);
                    Map<String, List<ModelBomItem>> bomIdGroup = newModelBomItems.stream().collect(Collectors.groupingBy(ModelBomItem::getModelBomId));

                    //bom信息、bomitem信息处理
                    List<ModelBomItem> bomItemArrayList = new ArrayList<>(newModelBomItems.size());
                    newModelBoms.forEach(bom ->{
                        List<ModelBomItem> bomItems = bomIdGroup.get(bom.getId());
                        String articleNo = StrUtil.isNotBlank(bom.getColourArticleNo()) ? bom.getColourArticleNo() : bomItems.get(0).getColourArticleNo();

                        ModelColourGroup modelColourGroup = modelColourGroupMap.get(articleNo);

                        bom.setId(IdUtil.getSnowflakeNextIdStr());
                        bom.setModelId(newModel.getId());
                        bom.setColourArticleNo(modelColourGroup.getColourArticleNo());
                        bom.setModelColourGroupId(modelColourGroup.getId());

                        bomItems.forEach(bomItem -> {
                            bomItem.setId(IdUtil.getSnowflakeNextIdStr());
                            bomItem.setModelId(newModel.getId());
                            bomItem.setModelBomId(bom.getId());
                            bomItem.setColourArticleNo(modelColourGroup.getColourArticleNo());
                            bomItem.setModelColourGroupId(modelColourGroup.getId());
                        });
                        bomItemArrayList.addAll(bomItems);
                    });
                    modelBomBiz.saveBatch(newModelBoms);
                    modelBomItemBiz.saveBatch(bomItemArrayList);
                }
            }

            //尺码
            if (CollUtil.isNotEmpty(modelSizes)){
                List<ModelSize> newModelSizes = BeanUtil.copyToList(modelSizes, ModelSize.class);
                newModelSizes.forEach(f ->{
                    f.setId(IdUtil.getSnowflakeNextIdStr());
                    f.setModelId(newModel.getId());
                });
                modelSizeBiz.saveBatch(newModelSizes);
            }

            //尺寸
            if (CollUtil.isNotEmpty(sizeGroupViewDtos) && CollUtil.isNotEmpty(modelSizeGroupDetailViewDtos)){
                List<ModelSizeGroupAddDto> newModelSizeGroups = BeanUtil.copyToList(sizeGroupViewDtos, ModelSizeGroupAddDto.class);
                List<ModelSizeGroupDetailAddDto> newModelSizeGroupDetails = BeanUtil.copyToList(modelSizeGroupDetailViewDtos, ModelSizeGroupDetailAddDto.class);

                HashMap<String, String> sizeGroupMap = new HashMap<>();
                newModelSizeGroups.forEach(f -> {
                    String snowflakeNextIdStr = IdUtil.getSnowflakeNextIdStr();
                    sizeGroupMap.put(f.getId(),snowflakeNextIdStr);
                    f.setId(snowflakeNextIdStr);
                    f.setModelId(newModel.getId());
                });
                newModelSizeGroupDetails.forEach(f ->{
                    f.setModelSizeGroupId(sizeGroupMap.get(f.getModelSizeGroupId()));
                    f.setModelId(newModel.getId());
                });
                pdmModelSizeGroupClient.batchAdd(newModelSizeGroups);
                pdmModelSizeGroupDetailClient.batchAdd(newModelSizeGroupDetails);
            }

            //印绣花
            if (CollUtil.isNotEmpty(printEmbroideryViewDtos)){
                List<ModelPrintEmbroideryAddDto> newModelPrintEmbroideryAddDtos = BeanUtil.copyToList(printEmbroideryViewDtos, ModelPrintEmbroideryAddDto.class);
                newModelPrintEmbroideryAddDtos.forEach(f -> {
                    f.setModelId(newModel.getId());
                });
                pdmModelPrintEmbroideryClient.batchAdd(newModelPrintEmbroideryAddDtos);
            }
            //充绒数据
            if (CollUtil.isNotEmpty(modelPlushFillingViewDtos) && CollUtil.isNotEmpty(modelPlushFillingDetailViewDtos)){
                List<ModelPlushFillingAddDto> newModelPlushFillings = BeanUtil.copyToList(modelPlushFillingViewDtos, ModelPlushFillingAddDto.class);
                List<ModelPlushFillingDetailAddDto> newModelPlushFillingDetails = BeanUtil.copyToList(modelPlushFillingDetailViewDtos, ModelPlushFillingDetailAddDto.class);
                HashMap<String, String> plushFillingMap = new HashMap<>();
                newModelPlushFillings.forEach(f ->{
                    String snowflakeNextIdStr = IdUtil.getSnowflakeNextIdStr();
                    plushFillingMap.put(f.getId(),snowflakeNextIdStr);
                    f.setId(snowflakeNextIdStr);
                    f.setModelId(newModel.getId());
                });
                newModelPlushFillingDetails.forEach(f ->{
                    f.setPlushFillingId(plushFillingMap.get(f.getPlushFillingId()));
                    f.setModelId(newModel.getId());
                });
                pdmModelPlushFillingClient.batchAdd(newModelPlushFillings);
                pdmModelPlushFillingDetailClient.batchAdd(newModelPlushFillingDetails);
            }

            //货号设置
            model = newModel;
        }

        //如果没有封样款式，这边设置一下新的款id
        modelModifyDto.setId(model.getId());

        return model;
    }

    /**
     * 生成产前样任务 (同安)
     *
     * @param modelModifyDto 修改dto
     * @return boolean
     */
    @Override
    public Boolean taAddPreProductionSampleTask(ModelModifyDto modelModifyDto) {
        if (CollUtil.isNotEmpty(modelModifyDto.getIdList())) {
            //查询基础数据字典
            List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(
                    DataDictionaryDetailQueryDto.builder()
                            .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode())
                            .eqDictName("封样").build());
            if (CollUtil.isEmpty(dataDictionaryDetailViewDtos)){
                throw new ServiceException("封样阶段,基础数据字典不存在");
            }
            for (String s : modelModifyDto.getIdList()) {
                modelModifyDto.setId(s);
                addPreJobSampleTask(modelModifyDto,dataDictionaryDetailViewDtos.get(0));
            }
        }
        return Boolean.TRUE;
    }

    /**
     * 生成产前样任务  处理方法
     *
     * @param modelModifyDto
     */
    private void addPreJobSampleTask(ModelModifyDto modelModifyDto,DataDictionaryDetailViewDto detailViewDto) {

        // 1. 定义默认尺码数量规则（根据性别） 数量默认为：女XS-2 男L-2
        Map<String, Map<String, Integer>> defaultSizeRules = Map.of(
                "女", Map.of("XS", 2),
                "男", Map.of("L", 2)
        );

        // 2.数据校验
        GetVerifyAndGetResult result = getGetVerifyAndGetResult(modelModifyDto, TaskTypeEnum.CCY.getCode(),detailViewDto,defaultSizeRules);
        List<ModelColourGroup> modelColourGroups = result.modelColourGroups();
        Model model = result.model();
        Map<String, Integer> sizeNumMap = result.sizeNumMap();

        // 3.构建产前样任务
        PreJobAddDto preJob = getPreJobAddDto(modelColourGroups, model);

        List<ModelSizeAddDto> addModelSizeDtoList = new ArrayList<>();
        List<PrePlanSizeAddDto> prePlanSizeAddDtoList = new ArrayList<>();
        // 4. 生成产前样任务尺码数据
        prePlanSizeList(sizeNumMap, model, List.of(preJob), addModelSizeDtoList, prePlanSizeAddDtoList);

        // 5.保存数据
        preJobBiz.add(preJob);
        if (CollUtil.isNotEmpty(addModelSizeDtoList)){
            modelSizeBiz.batchAdd(addModelSizeDtoList);
        }
        if (CollUtil.isNotEmpty(prePlanSizeAddDtoList)) {
            prePlanSizeBiz.batchAdd(prePlanSizeAddDtoList);
        }
    }

    private PreJobAddDto getPreJobAddDto(List<ModelColourGroup> modelColourGroups, Model model) {
        ModelColourGroup modelColourGroup = modelColourGroups.stream().sorted(Comparator.comparing(ModelColourGroup::getColourArticleNo)).findFirst().orElse(null);
        // 获取最大业务流水号
        Integer serialNumber = preJobBiz.queryMaxSerialNumber(PreJobQueryDto.builder().tenantId(model.getTenantId()).build());

        // 2.生成产前样  取第一个货号生成
        PreJobAddDto preJob = PreJobAddDto.builder()
                .id(IdUtil.getSnowflakeNextIdStr())
                .tenantId(model.getTenantId())
                .jobNo(generateSerialNumber(serialNumber + 1))
                .taskType(TaskTypeEnum.CCY.getCode())
                .modelId(model.getId())
                .modelCode(model.getModelCode())
                .styleClassifyId(model.getStyleClassifyId())
                .styleClassifyName(model.getStyleClassifyName())
                .brandId(model.getBrandId())
                .brandName(model.getBrandName())
                .quarterDictionaryDetailName(model.getQuarterDictionaryDetailName())
                .quarterDictionaryDetailCode(model.getQuarterDictionaryDetailCode())
                .articleNo(modelColourGroup.getColourArticleNo())
                .color(modelColourGroup.getColourDetails())
                .stageDictionaryDetailCode(model.getStageDictionaryDetailCode())
                .stageDictionaryDetailName(model.getStageDictionaryDetailName())
                .serialNumber(serialNumber + 1)
                .status(PreJobStatus.TO_BEGIN.getCode())
                .build();
        return preJob;
    }

    /**
     * 生成产前任务 统一校验
     *
     * @param modelModifyDto 请求数据
     * @param taskType       任务类型
     * @return 业务数据
     */
    private GetVerifyAndGetResult getGetVerifyAndGetResult(ModelModifyDto modelModifyDto,
                                                           Integer taskType,
                                                           DataDictionaryDetailViewDto detailViewDto,
                                                           Map<String, Map<String, Integer>> defaultSizeRules) {
        if (StrUtil.isBlank(modelModifyDto.getId())) {
            throw new CheckedException("参数错误 请联系管理员");
        }
        //新增并获取封样款式
        Model model = handleAddNewFyModel(modelModifyDto, detailViewDto);
        List<PreJob> preJobs = preJobBiz.queryList(PreJobQueryDto.builder().modelId(model.getId()).taskType(taskType).build());
        if (CollUtil.isNotEmpty(preJobs)) {
            throw new CheckedException("款号:" + model.getModelCode() + "已存在" + TaskTypeEnum.getNameByCode(taskType) + "任务");
        }

        Map<String, Integer> sizeNumMap = defaultSizeRules.getOrDefault(model.getSexDictionaryDetailName(), Collections.emptyMap());
        if (CollUtil.isEmpty(sizeNumMap)) {
            throw new ServiceException("款式:" + model.getModelCode() + "性别有误，请检查数据");
        }
        //如果生成产前样，需要校验封样任务是否存在或未完成(取已完成的货号进行生成产前任务)
        List<String> articleNoList = new ArrayList<>();
        if (TaskTypeEnum.CCY.getCode().equals(taskType)){
            List<PreJob> fyPreJobs = preJobBiz.queryList(PreJobQueryDto.builder().modelId(model.getId()).taskType(TaskTypeEnum.FY.getCode()).build());
            if (CollUtil.isEmpty(fyPreJobs)){
                throw new ServiceException("款号:"+model.getModelCode()+"不存在封样任务");
            }
            articleNoList.addAll(fyPreJobs.stream().map(PreJob::getArticleNo).toList());

        }

        // 如果是生成封样任务 需要校验工艺单审核状态是否审核
//        if (TaskTypeEnum.FY.getCode().equals(taskType) && !model.getProcessOrderReviewStatus()){
//            throw new CheckedException("款号:"+model.getModelCode()+"工艺单未审核");
//        }
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().colourArticleNoList(articleNoList).modelId(model.getId()).build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new CheckedException("款号:" + model.getModelCode() + "对应货号信息不存在");
        }
        GetVerifyAndGetResult result = new GetVerifyAndGetResult(model, modelColourGroups, sizeNumMap);
        return result;
    }

    private record GetVerifyAndGetResult(
            Model model,
            List<ModelColourGroup> modelColourGroups,
            Map<String, Integer> sizeNumMap) {
    }


    /**
     * 生成编号，格式为 CQ+两位年份+两位月份+四位流水号
     *
     * @param sequence 流水号（需保证是四位数字，不足四位前面补0）
     * @return 生成的编号字符串
     */
    public String generateSerialNumber(int sequence) {
        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();
        // 格式化年份为两位数
        String year = now.format(DateTimeFormatter.ofPattern("yy"));
        // 格式化月份为两位数
        String month = now.format(DateTimeFormatter.ofPattern("MM"));
        // 格式化流水号为四位数（不足补0）
        String seq = String.format("%04d", sequence);
        // 拼接最终编号
        return "CQ" + year + month + seq;
    }
}
