package com.cnatii.mom.product.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.product.dto.add.ModelBomAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelBomService {

    /**
     * 新增款式bom
     *
     * @param addDto 添加dto
     * @return {@link Boolean}
     */
    Boolean insertModelBom(ModelBomAddDto addDto);


    /**
     * 修改款式bom
     *
     * @param modifyDto 修改dto
     * @return {@link Boolean}
     */
    Boolean updateModelBom(ModelBomModifyDto modifyDto);

    /**
     * 根据条件查询款式bom列表信息
     *
     * @param modelBomQueryDto 查询dto
     * @return 款式bom集合
     */
    List<ModelBomViewDto> queryList(ModelBomQueryDto modelBomQueryDto);

    /**
     * 删除BOM
     *
     * @param id id
     * @return {@link Boolean}
     */
    Boolean delete(String id);

    /**
     * 导入excel
     * 款式BOM批量导入excel
     *
     *syncPdmBom 是否同步pdm物料
     * @param file 文件
     */
    RestResult<String> importExcel(MultipartFile file, String modelId, Boolean syncPdmBom, PdmModelBomImportType importType);

    /**
     * 根据条件查款式bom列表
     *
     * @param queryModelBomDto 查询dto
     * @return
     */
    PageInfo<ModelBomViewDto> queryModelBomPage(ModelBomQueryDto queryModelBomDto);

    /**
     * 款式BOM查询单条数据
     *
     * @param id id
     * @return
     */
    ModelBomViewDto queryById(String id);


    /**
     * 根据款式id查询BOM列表title
     *
     * @param modelId 款式id
     * @param b
     * @return 返回bom列表title
     */
    Object queryBomTitleByModelId(String modelId, boolean b);

    /**
     * 根据条件查询可变bom列表
     *
     * @param queryModelBomDto 查询dto
     * @return
     */
    PageInfo<ObjectNode> queryVariableBomPage(ModelBomQueryDto queryModelBomDto);

    /**
     * 查询款式bom-布种
     * @param queryModelBomDto 查询款式基础信息-BOM表vo
     * @return 款式BOM - 布种表列表
     */
    List<ModelBomViewDto> queryBomPartCodeList(ModelBomQueryDto queryModelBomDto);

    List<ModelBomViewDto> queryModelColourGroupList(ModelBomQueryDto queryModelBomDto);

    Boolean deleteOne(ObjectNode objectNode);


    /**
     * 查询布种以及对应的物料信息
     * @return
     */
    List<ObjectNode> queryByPartCodeDict(ModelBomQueryVo queryModelBomVo);

    HashMap<String, HashMap<String, String>> getMapHashMap(ModelBomQueryDto modelBomQueryDto);

    /**
     * 拆分套装标识的货号数据
     * @param modelId
     */
    void splitSuitModelArticle(String modelId);

    /**
     * 导出指定款式下所有色组（货号）的BOM明细到Excel
     * @param modelId 款式ID
     * @param response HttpServletResponse
     */
    void exportBomExcel(String modelId, HttpServletResponse response);

    /**
     *  查询BOM-布种
     *
     * @param queryModelBomDto 查询款式基础信息-BOM表vo
     * @return {@link List }<{@link ObjectNode }>
     */
    List<ObjectNode> optionsBomPartCode(ModelBomQueryDto queryModelBomDto);

    /**
     * 查询BOM-布种
     *
     * @param queryModelBomDto 模型BOM查询DTO
     * @return {@link List }<{@link ModelBomGetVo }>
     */
    List<ModelBomGetVo> queryKittingStatusBomList(ModelBomQueryDto queryModelBomDto);

    /**
     * 批量设置齐套布种状态
     *
     * @param modelBomPutVo 模型BOM修改DTO
     * @return {@link String }
     */
    Boolean batchKittingStatus(ModelBomPutVo modelBomPutVo);
}
