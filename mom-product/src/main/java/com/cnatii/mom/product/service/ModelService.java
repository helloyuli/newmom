package com.cnatii.mom.product.service;


import cn.hutool.json.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.data.dto.view.DataMaterialViewDto;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.other.ModelTemplateDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmBomDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmBomMaterialDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.entity.Model;
import com.cnatii.mom.product.vo.output.ColorMeasure;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.output.RelationModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式基础信息 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelService {

    /**
     * 插入款式基础信息
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertModel(ModelAddDto addDto);

    /**
     * @param modifyDto 更新dto
     * @return {@link Boolean}
     */
    Boolean updateModel(ModelModifyDto modifyDto);

    /**
     * 根据款式id查询款式信息
     *
     * @param modelId 款式id
     * @return 款式基本信息
     */
    ModelViewDto queryById(String modelId);

    /**
     * 分页查询款式
     *
     * @param queryModelDto 查询dto
     * @return 查询列表数据
     */
    PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto);

    /**
     * 按条件查询货号款式
     *
     * @param queryModelDto 查询dto
     * @return 货号对应款式列表
     */
    PageInfo<ModelViewDto> queryArticleNoPage(ModelQueryDto queryModelDto);


    /**
     * 列表查询款式
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    List<ModelViewDto> queryModelList(ModelQueryDto queryDto);


    /**
     * 查询款式列表(无组合数据)
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    List<ModelViewDto> queryModelSimpleList(ModelQueryDto queryDto);

    /**
     * 导入excel
     * 款式批量导入excel
     *
     * @param file 文件
     */
    RestResult<String> importExcel(MultipartFile file);

    /**
     * 同步款式
     *
     * @param queryDto
     * @param generalType (新增款式类型  true:大货款式 | false:样衣款式)
     * @return
     */
    RestResult<String>  sync(ModelSyncVo queryDto,Boolean generalType);

    /**
     * 同步款式
     */
    String syncByZZMes(ThirdZZMesQueryOrderParam queryDto);

    /**
     * 查询款式模板(部件、工序)
     *
     * @param queryDto
     * @return
     */
    ModelTemplateDto queryModelTemplate(ModelQueryDto queryDto);


    Boolean delete(String id);


    /**
     * 导入款式
     * @param file
     * @return
     */
    RestResult<String> importCsvOrExcel(MultipartFile file);

    /**
     * 分页模糊查询款号-仅供下拉使用
     * @param queryModelDto
     * @return
     */
    RestResult<List<JSONObject>> queryModelCodePage(ModelQueryDto queryModelDto);

    /**
     * 批量更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 09:22:10
     */
    Boolean batchUpdate(ModelModifyDto modifyDto);

    /**
     * 同步尺码数据
     *
     * @param queryDto 查询dto
     * @author lifuhao
     * @date 2024/12/07 10:58:44
     */
    void syncModelSize(ModelQueryDto queryDto);

    /**
     * 同步尺码数据
     *
     * @param escmBomList    查询dto
     * @param escmBomList escm bom列表
     */
    void syncModelSize(Model model, List<ThirdEScmBomDto> escmBomList);

    /**
     * 查询模型代码列表不同
     *
     * @param queryModelVo 查询模型vo
     * @return {@link List }<{@link ModelViewDto }>
     * @author lifuhao
     * @date 2025/01/15 09:55:21
     */
    List<ModelGetVo> queryModelCodeListDistinct(ModelQueryVo queryModelVo);

    /**
     * 组装辅料模型BOM
     * @param model
     * @param modelBomItemList
     * @param eScmBomMaterialDto
     * @param bomId
     * @param dataMaterialViewDto
     * @param dataCustomerViewDto
     * @param modelId
     * @param buildItem
     * @param modelColourGroupAddDto
     * @param detailViewDtos
     * @return
     */
    ModelBomAddDto getAccessoriesModelBomAddDto(ModelAddDto model, List<ModelBomItemAddDto> modelBomItemList, ThirdEScmBomMaterialDto eScmBomMaterialDto, String bomId, DataMaterialViewDto dataMaterialViewDto, DataCustomerViewDto dataCustomerViewDto, String modelId, ModelBomItemAddDto buildItem, ModelColourGroupAddDto modelColourGroupAddDto, List<DataDictionaryDetailViewDto> detailViewDtos);

    /**
     * 组装模型BOM
     * @param escmBom
     * @param model
     * @param modelBomItemList
     * @param eScmBomMaterialDto
     * @param i
     * @param modelId
     * @param dataMaterialViewDto
     * @param dataCustomerViewDto
     * @param detailViewDtos
     * @return
     */
    ModelBomAddDto getModelBomAddDto(ThirdEScmBomDto escmBom, ModelAddDto model, List<ModelBomItemAddDto> modelBomItemList, ThirdEScmBomMaterialDto eScmBomMaterialDto, int i, String modelId, DataMaterialViewDto dataMaterialViewDto, DataCustomerViewDto dataCustomerViewDto, List<DataDictionaryDetailViewDto> detailViewDtos);

    /**
     *  获取模型代码下拉框
     *
     * @param queryModelDto 查询dto
     * @return {@link RestResult }<{@link List }<{@link ColorMeasure }>>
     */
    RestResult<List<ColorMeasure>> optionsModelCode(ModelQueryDto queryModelDto);

    /**
     * 批量更新套装
     *
     * @param modelModifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/23 09:22:10
     */
    Boolean taBatchUpdateSuit(ModelModifyDto modelModifyDto);

    /**
     * (同安)大货阶段获取审核状态")
     * @param queryDto
     */
    void taCraftReviewSync(@Valid ModelSyncVo queryDto);

    /**
     *  外单关联大货款式查询
     *
     * @param queryModelDto 查询dto
     * @return {@link RestResult }<{@link List }<{@link RelationModelGetVo }>>
     */
    RestResult<List<RelationModelGetVo>> queryRelationModelPage(ModelQueryDto queryModelDto);

    /**
     *  外单关联大货款式
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean relationModel(ModelModifyDto modifyDto);

    /**
     *  取消外单关联大货款式
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     */
    Boolean unRelationModel(ModelModifyDto modifyDto);

    /**
     *  外单关联大货款式导入
     *
     * @param file  文件
     * @return {@link RestResult }<{@link String }>
     */
    Boolean importRelation(MultipartFile file);

    /**
     *  根据款式查询套装标识
     *
     * @param queryModelDto 查询dto
     * @return {@link RestResult }<{@link ColorMeasure }>
     */
    RestResult<List<ColorMeasure>> querySuit(ModelQueryDto queryModelDto);
}
