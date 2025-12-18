package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.crop.client.QualityTestProjectClient;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.client.ProductModelColourGroupClient;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskBiz;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQuality;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskQualityMapper;
import com.cnatii.mom.pdm.service.ModelSamplingTaskBomService;
import com.cnatii.mom.pdm.service.ModelSamplingTaskQualityService;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPostVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 打样管理样衣质检返工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
@AllArgsConstructor
public class ModelSamplingTaskQualityServiceImpl implements ModelSamplingTaskQualityService {

    private final ModelSamplingTaskQualityBiz biz;

    private QualityTestProjectClient qualityTestProjectClient;
    private ModelSamplingTaskBomService modelSamplingTaskBomService;
    private ModelSamplingTaskBiz modelSamplingTaskBiz;

    @Resource
    private ProductModelClient modelClient;

    @Resource
    private ProductModelColourGroupClient groupClient;

    private final String QUALITY_TYPE_NAME = "样衣质检";


    /**
     * 新增打样管理样衣质检返工表
     * @param postVo 保存打样管理样衣质检返工表参数
     * @return
     */
    @Override
    public Boolean saveTaskQuality(ModelSamplingTaskQualityPostVo postVo) {

        List<ModelSamplingTaskQualityPostVo> taskQualityList = postVo.getModelSamplingTaskQualityList();
        List<ModelSamplingTaskQualityAddDto> addDtoList = ModelSamplingTaskQualityMapper.INSTANCE.postVoList2Dto(taskQualityList);

        Boolean allSuccess = true;
        if (StrUtil.isBlank(postVo.getSuit())){
            for (ModelSamplingTaskQualityAddDto qualityAddDto : addDtoList) {
                this.add(qualityAddDto);
            }
        }else {
            //安装套装新增样衣质检
            for (ModelSamplingTaskQualityAddDto qualityAddDto : addDtoList) {
                //套装设置
                qualityAddDto.setSuit(postVo.getSuit());
                this.add(qualityAddDto);
            }
        }
        return allSuccess;
    }

    @Override
    public Boolean add(ModelSamplingTaskQualityAddDto addDto) {

        // 获取任务信息（只需要获取一次）
        ModelSamplingTask modelSamplingTask = modelSamplingTaskBiz.queryById(addDto.getSampleingTaskId());
        // 获取当前部件下所有已存在的疵点数据
        ModelSamplingTaskQualityQueryDto queryDto = ModelSamplingTaskQualityQueryDto.builder()
                .sampleingTaskId(addDto.getSampleingTaskId())
                .partCode(addDto.getPartCode())
                .partName(addDto.getPartName())
                .articleNo(addDto.getArticleNo())
                .suit(addDto.getSuit())
                .build();
        List<ModelSamplingTaskQuality> existingQualities = biz.queryList(queryDto);

        // 查询货号
        ModelColourGroupViewDto colourGroupViewDto = groupClient.queryModel(ModelColourGroupQueryDto.builder()
                .modelId(modelSamplingTask.getModelId()).colourArticleNo(addDto.getArticleNo()).build());
        if (colourGroupViewDto == null) {
            throw new ServiceException("获取不到对应的货号信息");
        }
        // 货号和颜色
        String colourArticleNo = colourGroupViewDto.getColourArticleNo();
        String colourDetails = colourGroupViewDto.getColourDetails();

        // 用于记录需要保留的疵点ID
        List<String> keepQualityIds = new ArrayList<>();

        // 处理前端传入的疵点数据
        if (CollUtil.isNotEmpty(addDto.getPartDefectRelations())) {
            for (cn.hutool.json.JSONObject part : addDto.getPartDefectRelations()) {
                String id = part.getStr("id");
                String defectCode = part.getStr("defectCode");
                String defectName = part.getStr("defectName");

                // 判断是否已存在该疵点记录
                ModelSamplingTaskQuality existingQuality = null;
                if (StrUtil.isNotBlank(id)) {
                    // 如果有ID，直接查询该ID是否存在
                    existingQuality = biz.queryById(id);
                    if (existingQuality != null &&
                            // 确保是同一部位的疵点
                            ((StrUtil.isNotBlank(addDto.getPartCode()) && addDto.getPartCode().equals(existingQuality.getPartCode())) ||
                                    (StrUtil.isNotBlank(addDto.getPartName()) && addDto.getPartName().equals(existingQuality.getPartName())))) {
                        keepQualityIds.add(id);
                    }
                } else {
                    // 如果没有ID，根据sampleingTaskId、defectCode、defectName和部位信息查询是否已存在
                    ModelSamplingTaskQualityQueryDto uniqueQueryDto = ModelSamplingTaskQualityQueryDto.builder()
                            .sampleingTaskId(addDto.getSampleingTaskId())
                            .defectCode(defectCode)
                            .defectName(defectName)
                            .partCode(addDto.getPartCode())
                            .partName(addDto.getPartName())
                            .articleNo(addDto.getArticleNo())
                            .build();
                    List<ModelSamplingTaskQuality> existingQualitiesByUnique = biz.queryList(uniqueQueryDto);
                    if (CollUtil.isNotEmpty(existingQualitiesByUnique)) {
                        existingQuality = existingQualitiesByUnique.get(0);
                        keepQualityIds.add(existingQuality.getId().toString());
                    }
                }

                // 如果已存在，则跳过新增
                if (existingQuality != null) {
                    continue;
                }

                // 为每个新疵点创建一个新的 DTO 对象
                ModelSamplingTaskQualityAddDto newAddDto = new ModelSamplingTaskQualityAddDto();

                // 直接单个赋值基础信息
                newAddDto.setSampleingTaskId(addDto.getSampleingTaskId());
                newAddDto.setModelId(modelSamplingTask.getModelId());
                newAddDto.setModelCode(modelSamplingTask.getModelCode());
                newAddDto.setArticleNo(colourArticleNo);
                newAddDto.setColourDetails(colourDetails);
                newAddDto.setQualityTime(LocalDate.now());
                newAddDto.setPartCode(addDto.getPartCode());
                newAddDto.setPartName(addDto.getPartName());

                // 设置当前疵点信息
                newAddDto.setDefectCode(defectCode);
                newAddDto.setDefectName(defectName);
                newAddDto.setSuit(addDto.getSuit());

                // 添加记录
                biz.add(newAddDto);
            }
        }

        // 删除未传入的疵点数据
        return isDeleteSuccess(existingQualities, keepQualityIds);
    }

    private boolean isDeleteSuccess(List<ModelSamplingTaskQuality> existingQualities, List<String> keepQualityIds) {
        boolean deleteSuccess = true;
        if (CollUtil.isNotEmpty(existingQualities)) {
            for (ModelSamplingTaskQuality quality : existingQualities) {
                if (!keepQualityIds.contains(quality.getId())) {
                    // 删除不需要保留的疵点数据
                    boolean deleted = biz.delete(quality.getId());
                    if (!deleted) {
                        deleteSuccess = false;
                    }

                }
            }
        }
        return deleteSuccess;
    }

    /**
     * 查询质检返工记录汇总
     *
     * @param queryVo 查询参数
     * @return 质检返工记录
     */
    @Override
    public JSONObject queryQualityRecord(ModelSamplingTaskQualityQueryVo queryVo) {

        if (StrUtil.isBlank(queryVo.getSampleingTaskId())){
            throw new ServiceException("任务主键不能为空");
        }

        List<ModelSamplingTaskQuality> samplingTaskQualities = biz.queryList(ModelSamplingTaskQualityQueryDto.builder().sampleingTaskId(queryVo.getSampleingTaskId()).build());

        JSONObject returnObject = new JSONObject();
        //当前时间
        returnObject.put("localDate", LocalDateTime.now());
        returnObject.put("qualityType", "样衣质检");
        //账号
        returnObject.put("userNme", LoginHelper.getNickname());
        returnObject.put("todayRework", 0);
        returnObject.put("totalRework", 0);
//        //查询返工数量
//        if (CollUtil.isNotEmpty(samplingTaskQualities)){
//            //今日累计返工
//            returnObject.put("todayRework", samplingTaskQualities.stream().filter(m -> m.getQualityTime().equals(LocalDate.now())).count());
//            //款累计返工
//            returnObject.put("totalRework", samplingTaskQualities.size());
//        }

        LocalDate now = LocalDate.now();
        if (CollUtil.isNotEmpty(samplingTaskQualities)) {
            Set<String> todayReworkKeys = new HashSet<>();
            Set<String> totalReworkKeys = new HashSet<>();

            for (ModelSamplingTaskQuality quality : samplingTaskQualities) {
                String key = quality.getSampleingTaskId() + "_" + quality.getCreateTime();
                LocalDateTime todayTime = quality.getCreateTime();
                if (todayTime != null && now.equals(todayTime.toLocalDate())) {
                    todayReworkKeys.add(key);
                }
                totalReworkKeys.add(key);
            }
            //今日累计返工
            returnObject.put("todayRework", todayReworkKeys.size());
            //款累计返工
            returnObject.put("totalRework", totalReworkKeys.size());
        }
        return returnObject;
    }

    /**
     *  查询质检返工疵点记录
     *
     * @param queryDto 查询参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityViewDto }>
     */
    @Override
    public PageInfo<ModelSamplingTaskQualityViewDto> queryQualityDefect(ModelSamplingTaskQualityQueryDto queryDto) {
        PageInfo<ModelSamplingTaskQualityViewDto> pageInfo = biz.queryQualityDefectPage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        List<ModelSamplingTaskQualityViewDto> viewList = pageInfo.getList();
        // 提取款式主键
        List<String> modelIdList = viewList.stream().map(ModelSamplingTaskQualityViewDto::getModelId).distinct().toList();

        List<ModelViewDto> modelViewDtoList = modelClient.queryList(ModelQueryDto.builder().idList(modelIdList).build());
        Map<String, ModelViewDto> modelViewDtoMap = new HashMap<>();
        if (CollUtil.isNotEmpty(modelViewDtoList)) {
            modelViewDtoMap = modelViewDtoList.stream().collect(Collectors.toMap(ModelViewDto::getId, Function.identity()));
        }

        for (ModelSamplingTaskQualityViewDto viewDto : viewList) {

            ModelViewDto modelViewDto = modelViewDtoMap.get(viewDto.getModelId());
            if (modelViewDto == null) {
                continue;
            }
            viewDto.setStyleClassifyName(modelViewDto.getStyleClassifyName());
            viewDto.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            viewDto.setBrandName(modelViewDto.getBrandName());
            viewDto.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            viewDto.setQualityTypeName(QUALITY_TYPE_NAME);

        }

        return pageInfo;
    }

}
