package com.cnatii.mom.product.service.impl;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.query.*;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.biz.*;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.cnatii.mom.product.entity.ModelPart;
import com.cnatii.mom.product.service.ModelPartNewService;
import com.cnatii.mom.product.service.ModelPartService;
import com.cnatii.mom.product.vo.input.ModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ModelGetNew;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.*;
import java.util.function.Function;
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
public class ModelPartNewServiceImpl implements ModelPartNewService {

    @Resource
    private  ModelBiz modelBiz;
    @Resource
    private ModelPartBiz modelPartBiz;
    @Resource
    private ModelPartService modelPartService;
    @Resource
    private ModelColourGroupBiz modelColourGroupBiz;

    /**
     * 注：这里 modelStatus  为裁片确认状态
     * 查询款式裁片列表
     * @param queryModelDto
     * @return
     */
    @Override
    public PageInfo<ModelGetNew> queryPartPage(ModelQueryDto queryModelDto) {
        if (StrUtil.isNotBlank(queryModelDto.getModelCode())){
            queryModelDto.setLikeModelCode(queryModelDto.getModelCode());
            queryModelDto.setModelCode(null);
        }
        PageInfo<ModelViewDto> pageInfo = modelBiz.queryModelPage(queryModelDto);
        if (pageInfo==null){
            return null;
        }

        //查询货号
        List<ModelColourGroup> modelColourGroups = modelColourGroupBiz.queryList(ModelColourGroupQueryDto.builder().modelIdList(pageInfo.getList().stream().map(ModelViewDto::getId).toList()).build());
        Map<String, List<ModelColourGroup>> mdoelIdGroupColour = modelColourGroups.stream().collect(Collectors.groupingBy(ModelColourGroup::getModelId));


        PageInfo<ModelGetNew> pageInfoReturn = new PageInfo<>();
        BeanUtil.copyProperties(pageInfo, pageInfoReturn);

        List<ModelGetNew> modelGetNews = BeanUtil.copyToList(pageInfo.getList(), ModelGetNew.class);
        modelGetNews.forEach(f -> {
            //确认状态
            f.setModelStatusName(f.getSeparatePackStatus() == null || !f.getSeparatePackStatus()  ? "待确认" : "已确认");
            //按钮状态
            //1- 编辑、确认
            //2- 编辑
            f.setBtnsStatus(f.getSeparatePackStatus() == null || !f.getSeparatePackStatus()  ? 1 : 2);

            List<ModelColourGroup> colourGroupList = mdoelIdGroupColour.get(f.getId());
            if (CollUtil.isNotEmpty(colourGroupList)){
                List<String> articleNoList = colourGroupList.stream().map(ModelColourGroup::getColourArticleNo).sorted().toList();
                f.setArticleNoList(articleNoList);
            }
        });
        pageInfoReturn.setList(modelGetNews);
        return pageInfoReturn;
    }

    /**
     * 确认裁片状态
     * @param modelPutVo
     * @return
     */
    @Override
    public Boolean confirmPartStatus(ModelPutVo modelPutVo) {
        //确认裁片状态
        if (modelPutVo.getId() == null){
            throw new ServiceException("id不能为空");
        }
        Model model = modelBiz.queryById(modelPutVo.getId());
        if (model == null){
            throw new ServiceException("查询不到款式，更新失败");
        }
        //separatePackStatus 设置为裁片确认状态
        return modelBiz.updateById(Model.builder().id(model.getId()).separatePackStatus(true).build());
    }

    /**
     * 新增裁片数据
     * @param addDto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean taInsertPartModel(ModelPartAddDto addDto) {
        return modelPartService.insertPartModel(addDto,Boolean.FALSE);
    }

    /**
     * 删除裁片数据
     * @param id
     * @return
     */
    @Override
    public Boolean taDelete(String id) {
        return modelPartService.delete(id,Boolean.FALSE);
    }

    /**
     * 已有款式复制查询裁片列表
     * @param modelPartQueryDto
     * @return
     */
    @Override
    public PageInfo<JSONObject> queryPartArticlePage(ModelPartQueryDto modelPartQueryDto) {


        ModelColourGroupQueryDto colourGroupQueryDto = ModelColourGroupQueryDto.builder()
                .modelId(modelPartQueryDto.getModelId())
                .neModelId(modelPartQueryDto.getNeModelId())
                .build();

        if (StrUtil.isNotBlank(modelPartQueryDto.getModelId())){
            //如果查询当前款的，需要将货号带入
            colourGroupQueryDto.setNeColourArticleNo(modelPartQueryDto.getArticleNo());
        }
        if (StrUtil.isNotBlank(modelPartQueryDto.getNeModelId())){
            //款式模糊查询
            colourGroupQueryDto.setLikeColourArticleNo(modelPartQueryDto.getLikeArticleNo());
        }
        PageInfo<ModelColourGroupViewDto> modelColourGroupPage = modelColourGroupBiz.queryModelColourGroupPage(colourGroupQueryDto);
        if (modelColourGroupPage == null){
            return null;
        }


        List<Model> modelList = modelBiz.queryList(ModelQueryDto.builder().idList(modelColourGroupPage.getList().stream().map(ModelColourGroupViewDto::getModelId).toList()).build());
        Map<String, Model> modelMap = modelList.stream().collect(Collectors.toMap(Model::getId, Function.identity()));


        List<JSONObject> articleListJSON = new ArrayList<>();

        modelColourGroupPage.getList().forEach(f -> {
            JSONObject returnJSON = new JSONObject();
            articleListJSON.add(returnJSON);
            returnJSON.put("id", f.getId());
            returnJSON.put("modelId", f.getModelId());
            returnJSON.put("articleNo", f.getColourArticleNo());

            Model model = modelMap.get(f.getModelId());
            if (model != null){
                returnJSON.put("colourDetails", f.getColourDetails());
                returnJSON.put("styleClassifyName", model.getStyleClassifyName());
                returnJSON.put("stageDictionaryDetailName", model.getStageDictionaryDetailName());
                returnJSON.put("brandName", model.getBrandName());
                returnJSON.put("quarterDictionaryDetailName", model.getQuarterDictionaryDetailName());
            }
        });


        PageInfo<JSONObject> objectPageInfo = new PageInfo<>();
        BeanUtil.copyProperties(modelColourGroupPage, objectPageInfo);
        objectPageInfo.setList(articleListJSON);

        return objectPageInfo;
    }

    /**
     * 已有款式复制裁片
     * @param copyVo
     */
    @Override
    public void copyArticleNoPart(ModelPartPutVo copyVo) {

        if (StrUtil.isBlank(copyVo.getModelId()) || StrUtil.isBlank(copyVo.getArticleNo()) || StrUtil.isBlank(copyVo.getColourGroupId())){
            throw new ServiceException("当前款、货号不能为空，或中数据colourGroupId不能为空");
        }


        //查询选货号裁片
        ModelColourGroup modelColourGroup = modelColourGroupBiz.queryById(copyVo.getColourGroupId());
        if (modelColourGroup == null){
            throw new ServiceException("查询不到选择款货号数据");
        }
        List<ModelPart> selectModelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(modelColourGroup.getModelId()).articleNo(modelColourGroup.getColourArticleNo()).build());
        if (CollUtil.isEmpty(selectModelPartList)){
            throw new ServiceException("查询不到选择款货号裁片数据");
        }

        //已有裁片名称+ 布种数组
        List<String> partNameAndPartCodeStrList = new ArrayList<>();
        //查询当前款裁片查询过滤
        List<ModelPart> modelPartList = modelPartBiz.queryList(ModelPartQueryDto.builder().modelId(copyVo.getModelId()).articleNo(copyVo.getArticleNo()).build());
        if (CollUtil.isNotEmpty(modelPartList)){
            partNameAndPartCodeStrList.addAll(modelPartList.stream().map(m -> m.getPartName() + m.getPartCode()).toList());
        }

        for (ModelPart modelPart : selectModelPartList) {
            //如果已存在裁片名称+裁片 不新增处理
            if (partNameAndPartCodeStrList.contains(modelPart.getPartName() + modelPart.getPartCode())){
                continue;
            }

            //复制的裁片数据-新增
            ModelPart properties = BeanUtil.copyProperties(modelPart, ModelPart.class);
            properties.setModelId(copyVo.getModelId());
            properties.setArticleNo(copyVo.getArticleNo());
            properties.setId(IdUtil.getSnowflakeNextIdStr());
            modelPartBiz.save(properties);
        }

    }
}
