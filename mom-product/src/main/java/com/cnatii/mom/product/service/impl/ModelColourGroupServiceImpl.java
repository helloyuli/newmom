package com.cnatii.mom.product.service.impl;

import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson2.JSONObject;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.utils.SystemUtils;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.enums.wms.Coefficient;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupCopyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.biz.ModelBiz;
import com.cnatii.mom.product.biz.ModelColourGroupBiz;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.mapper.ModelColourGroupMapper;
import com.cnatii.mom.product.service.ModelBomPdmService;
import com.cnatii.mom.product.service.ModelColourGroupService;
import com.cnatii.mom.product.vo.input.ModelColourGroupImportVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupExportVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;


/**
 * <p>
 * 款式基础信息-关联色域 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Service
@Slf4j
public class ModelColourGroupServiceImpl implements ModelColourGroupService {

    private final ModelColourGroupBiz modelColourGroupBiz;

    private final ModelBiz modelBiz;

    @Lazy
    @Resource
    private ModelBomPdmService modelBomPdmService;
    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    public ModelColourGroupServiceImpl(ModelColourGroupBiz modelColourGroupBiz, ModelBiz modelBiz) {
        this.modelColourGroupBiz = modelColourGroupBiz;
        this.modelBiz = modelBiz;
    }

    @Override
    public List<ModelColourGroupViewDto> queryList(ModelColourGroupQueryDto queryDto) {
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(queryDto);
        if (CollUtil.isEmpty(modelColourGroups)) {
            return null;
        }

        List<ModelColourGroupViewDto> viewDtoArrayList = new ArrayList<>(modelColourGroups.size());
        for (ModelColourGroup modelColourGroup : modelColourGroups) {

            ModelColourGroupViewDto modelColourGroupViewDto = ModelColourGroupMapper.INSTANCE.entity2ViewDto(modelColourGroup);

//            initVoResult(modelColourGroupViewDto);

            viewDtoArrayList.add(modelColourGroupViewDto);

        }

        return viewDtoArrayList;
    }

    /**
     * 按条件查询货号的主身布种
     *
     * @param queryDto
     * @return
     */
    @Override
    public Map<String, String> queryArticleNoIndexPartCode(ModelColourGroupQueryDto queryDto) {
        Map<String, String> articleNoAndPartCodeMap = new HashMap<>();
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(queryDto);

        if (CollUtil.isNotEmpty(modelColourGroups)) {
            //设置货号+布种
            articleNoAndPartCodeMap.putAll(modelColourGroups.stream().collect(Collectors.toMap(ModelColourGroup::getColourArticleNo, ModelColourGroup::getIndexPartCode, (k1, k2) -> k1)));

        }
        return articleNoAndPartCodeMap;
    }

    /**
     * 款式货号维护for价格查询页面
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelColourGroupViewDto }>
     * @author lifuhao
     * @date 2025/03/20 16:14:55
     */
    @Override
    public PageInfo<ModelColourGroupViewDto> queryFobPricePageList(ModelColourGroupQueryDto queryDto) {

        if (initquery(queryDto)) {
            return null;
        }

        PageInfo<ModelColourGroupViewDto> modelColourGroupViewDtoPageInfo = modelColourGroupBiz.queryModelColourGroupByModelIdPage(queryDto);
        if (modelColourGroupViewDtoPageInfo == null) {
            return null;
        }
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = modelColourGroupViewDtoPageInfo.getList();

        initResponse(modelColourGroupViewDtoList);

        return modelColourGroupViewDtoPageInfo;
    }

    private void initResponse(List<ModelColourGroupViewDto> modelColourGroupViewDtoList) {
        Map<String, Model> modelMap = new HashMap<>();
        List<String> modelIdList = modelColourGroupViewDtoList.stream().map(ModelColourGroupViewDto::getModelId).distinct().toList();
        if (CollUtil.isNotEmpty(modelIdList)) {
            List<Model> models = modelBiz.queryList(ModelQueryDto.builder().idList(modelIdList).build());
            if (CollUtil.isNotEmpty(models)) {
                modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));
            }
        }

        Map<String, Model> finalModelMap = modelMap;
        modelColourGroupViewDtoList.forEach(m -> {
            if (finalModelMap.containsKey(m.getModelId())) {
                Model model = finalModelMap.get(m.getModelId());
                m.setModelCode(model.getModelCode());
                m.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                m.setBrandName(model.getBrandName());
                m.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
        });
    }

    private boolean initquery(ModelColourGroupQueryDto queryDto) {
        if (StrUtil.isNotBlank(queryDto.getModelCode()) || StrUtil.isNotBlank(queryDto.getBrandId())
                || StrUtil.isNotBlank(queryDto.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryDto.getStageDictionaryDetailCode())) {

            List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder()
                    .modelCode(queryDto.getModelCode())
                    .eqBrandId(queryDto.getBrandId())
                    .eqQuarterDictionaryDetailCode(queryDto.getQuarterDictionaryDetailCode())
                    .eqStageDictionaryDetailCode(queryDto.getStageDictionaryDetailCode()).build());

            if (CollUtil.isEmpty(modelList)) {
                return true;
            }

            queryDto.setModelIdList(modelList.stream().map(Model::getId).toList());
        }

        // memo 字段为 1 的为开发管理的阶段 这个要过滤掉
        List<String> dictCodeList = new ArrayList<>();
        List<DataDictionaryDetailViewDto> dataDictionaryDetailViewDtos = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCode(SelectDataSource.DEVELOPMENT_PHASE.getCode()).memo("1").build());
        if (CollUtil.isNotEmpty(dataDictionaryDetailViewDtos)) {
            dictCodeList = dataDictionaryDetailViewDtos.stream().map(DataDictionaryDetailViewDto::getDictCode).distinct().toList();
        }
        queryDto.setNoStageDictionaryDetailCode(dictCodeList);
        return false;
    }

    /**
     * 查询货号fob价格数据 不分页
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelColourGroupViewDto }>
     * @author lifuhao
     * @date 2025/04/03 09:51:25
     */
    @Override
    public List<ModelColourGroupViewDto> queryFobPriceList(ModelColourGroupQueryDto queryDto) {
        if (initquery(queryDto)) {
            return null;
        }
        List<ModelColourGroupViewDto> modelColourGroupViewDtoList = modelColourGroupBiz.queryModelColourGroupByModelId(queryDto);
        if (CollUtil.isEmpty(modelColourGroupViewDtoList)) {
            return null;
        }
        initResponse(modelColourGroupViewDtoList);

        return modelColourGroupViewDtoList;
    }

    @Override
    public void fobPriceExportReport(ModelColourGroupQueryDto queryDto, HttpServletResponse response) {
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = queryFobPriceList(queryDto);
        if (CollUtil.isEmpty(modelColourGroupViewDtos)) {
            throw new IllegalArgumentException("参数异常，没有查询到数据");
        }

        List<ModelColourGroupExportVo> modelColourGroupExportVoList = new ArrayList<>();
        for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtos) {
            ModelColourGroupExportVo modelColourGroupExportVo = new ModelColourGroupExportVo();
            BeanUtils.copyProperties(modelColourGroupViewDto, modelColourGroupExportVo);
            modelColourGroupExportVoList.add(modelColourGroupExportVo);
        }
        ExcelUtil.exportExcel(modelColourGroupExportVoList, "实际产值导出", ModelColourGroupExportVo.class, response);
    }

    @Override
    public Boolean importValue(MultipartFile file) {
        List<ModelColourGroupImportVo> thisMonthProductionList = getImportVos(file);
        if (thisMonthProductionList == null) {
            return false;
        }

        List<String> coloursArticleNoList = thisMonthProductionList.stream().map(ModelColourGroupImportVo::getColourArticleNo).distinct().toList();
        List<String> stageDictionaryDetailNameList = thisMonthProductionList.stream().map(ModelColourGroupImportVo::getStageDictionaryDetailName).distinct().toList();
        List<String> quarterDictionaryDetailNameList = thisMonthProductionList.stream().map(ModelColourGroupImportVo::getQuarterDictionaryDetailName).distinct().toList();

        if (CollUtil.isEmpty(coloursArticleNoList)) {
            throw new CheckedException("货号不能为空");
        }
        if (CollUtil.isEmpty(stageDictionaryDetailNameList)) {
            throw new CheckedException("阶段不能为空");
        }
        if (CollUtil.isEmpty(quarterDictionaryDetailNameList)) {
            throw new CheckedException("季度不能为空");
        }
        List<DataDictionaryDetailViewDto> dictDetailList = dataDictionaryDetailClient.queryList(DataDictionaryDetailQueryDto.builder()
                .dictionaryCodeList(CollUtil.toList(SelectDataSource.DEVELOPMENT_PHASE.getCode(), SelectDataSource.QUARTER.getCode())).build());
        Map<String, List<DataDictionaryDetailViewDto>> DictDetailMap = dictDetailList.stream().collect(Collectors.groupingBy(DataDictionaryDetailViewDto::getDictName));
        List<String> stageCodeList = new ArrayList<>();
        for (String stageName : stageDictionaryDetailNameList) {
            if (DictDetailMap.containsKey(stageName)) {
                stageCodeList.add(DictDetailMap.get(stageName).get(0).getDictCode());
            }
        }
        List<String> quarterCodeList = new ArrayList<>();
        for (String quarterName : quarterDictionaryDetailNameList) {
            if (DictDetailMap.containsKey(quarterName)) {
                quarterCodeList.add(DictDetailMap.get(quarterName).get(0).getDictCode());
            }
        }
        List<Model> models = modelBiz.queryList(ModelQueryDto.builder().quarterDictionaryDetailCodeList(quarterCodeList)
                .stageDictionaryDetailCodeList(stageCodeList).build());

        if (CollUtil.isEmpty(models)) {
            throw new CheckedException("没有查询到对应季度、阶段的款式信息");
        }
        Map<String, Model> modelMap = models.stream().collect(Collectors.toMap(Model::getId, Function.identity()));

        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder()
                .colourArticleNoList(coloursArticleNoList)
                .modelIdList(models.stream().map(Model::getId).distinct().toList())
                .build());
        if (CollUtil.isEmpty(modelColourGroups)) {
            throw new CheckedException("没有查询到对应货号的款式信息");
        }

        Map<String, List<ModelColourGroupViewDto>> modelColourGroupViewDtoMap = getMap(modelColourGroups, modelMap);
        // 根据货号,季度,阶段 分组
        Map<String, List<ModelColourGroupImportVo>> modelColourGroupImportVoMap = thisMonthProductionList.stream()
                .collect(Collectors.groupingBy(s -> s.getColourArticleNo() + s.getQuarterDictionaryDetailName() + s.getStageDictionaryDetailName()));

        List<ModelColourGroup> updateModelColourGroupList = new ArrayList<>();
        for (String key : modelColourGroupImportVoMap.keySet()) {
            BigDecimal fobPrice = modelColourGroupImportVoMap.get(key).get(0).getFobPrice();
            if (modelColourGroupViewDtoMap.containsKey(key)) {
                for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtoMap.get(key)) {
                    updateModelColourGroupList.add(ModelColourGroup.builder().id(modelColourGroupViewDto.getId()).fobPrice(fobPrice).build());
                }
            }
        }

        if (CollUtil.isNotEmpty(updateModelColourGroupList)) {
            modelColourGroupBiz.updateBatchById(updateModelColourGroupList);
        }
        return true;
    }

    private static Map<String, List<ModelColourGroupViewDto>> getMap(List<ModelColourGroup> modelColourGroups, Map<String, Model> modelMap) {
        List<ModelColourGroupViewDto> modelColourGroupViewDtos = ModelColourGroupMapper.INSTANCE.entityList2ViewDtoList(modelColourGroups);
        for (ModelColourGroupViewDto modelColourGroupViewDto : modelColourGroupViewDtos) {
            if (modelMap.containsKey(modelColourGroupViewDto.getModelId())) {
                Model model = modelMap.get(modelColourGroupViewDto.getModelId());
                modelColourGroupViewDto.setQuarterDictionaryDetailName(model.getQuarterDictionaryDetailName());
                modelColourGroupViewDto.setStageDictionaryDetailName(model.getStageDictionaryDetailName());
            }
        }

        Map<String, List<ModelColourGroupViewDto>> modelColourGroupViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelColourGroupViewDtos)) {
            modelColourGroupViewDtoMap = modelColourGroupViewDtos.stream().collect(Collectors.groupingBy(s -> s.getColourArticleNo() + s.getQuarterDictionaryDetailName() + s.getStageDictionaryDetailName()));
        }
        return modelColourGroupViewDtoMap;
    }

    private static List<ModelColourGroupImportVo> getImportVos(MultipartFile file) {
        InputStream fileStream;
        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<ModelColourGroupImportVo> thisMonthProductionList = null;
        try {
            thisMonthProductionList = ExcelImportUtil.importExcel(fileStream, ModelColourGroupImportVo.class, params);
        } catch (Exception e) {
            log.error("料率导入失败:{}", e.getMessage());
            return null;
        }
        return thisMonthProductionList;
    }

    public String getPath(String ph) {
        String path = null;
        if (SystemUtils.isWindows()) {

            path = Coefficient.WPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }

        }
        if (SystemUtils.isLinux()) {
            path = Coefficient.LPATH.getValue() + ph + "/";
            File file = new File(path);
            if (!file.exists()) {
                try {
                    org.apache.commons.io.FileUtils.forceMkdir(new File(path));
                } catch (IOException e) {
                    log.error(e.getMessage(), e);
                    throw new ServiceException(e.getMessage());
                }
            }
        }
        return path;
    }

    /**
     * 数据转换接口
     *
     * @param modelColourGroupViewDto
     */
    private void initVoResult(ModelColourGroupViewDto modelColourGroupViewDto) {
//        //工艺字典数据转换处理
//        DataDictionaryViewDto dictionaryViewDto = dataDictionaryClient.queryByModel(DataDictionaryQueryDto.builder().eqCode(modelColourGroupViewDto.getColourDictionaryCode()).build());
//        if (dictionaryViewDto != null){
//            DataDictionaryDetailQueryDto detailQueryDto = DataDictionaryDetailQueryDto
//                    .builder()
//                    .eqDirCode(modelColourGroupViewDto.getColourDictionaryDetailCode())
//                    .dictionaryId(dictionaryViewDto.getId())
//                    .build();
//            DataDictionaryDetailViewDto dataDictionaryDetailViewDto = dataDictionaryDetailClient.queryByModel(detailQueryDto);
//            if (ObjectUtil.isNotEmpty(dataDictionaryDetailViewDto)){
//                modelColourGroupViewDto.setColourDictionaryDetailName(dataDictionaryDetailViewDto.getDictName());
//            }
//        }

    }


    /**
     * 获取色号列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link JSONObject }>
     */
    @Override
    public List<JSONObject> getColourArticleNoList(ModelColourGroupQueryDto queryDto) {
        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder()
                .eqModelId(queryDto.getModelId())
                .build();
        colourGroupQueryDto.setSortColumn("+colour_dictionary_detail_code,+suit");
        List<ModelColourGroup> colourGroupList = modelColourGroupBiz.queryList(colourGroupQueryDto);
        if (CollUtil.isEmpty(colourGroupList)) {
            throw new ServiceException("参数异常，款式不存在");
        }
        List<JSONObject> returnArray = new ArrayList<>();
        for (ModelColourGroup modelColourGroup : colourGroupList) {
            JSONObject tmpObj = new JSONObject();
            tmpObj.put("code", modelColourGroup.getColourArticleNo());
            tmpObj.put("name", modelColourGroup.getColourArticleNo());
            tmpObj.put("suit", modelColourGroup.getSuit());
            tmpObj.put("articleNo", modelColourGroup.getColourArticleNo());
            returnArray.add(tmpObj);
        }
        return returnArray;
    }

    @Override
    public void copyModelColourGroup(ModelColourGroupCopyDto bomCopyDto) {
        modelBomPdmService.copyModelColourGroup(bomCopyDto.getSourceModelId(), bomCopyDto.getTargetModelId());
    }
}
