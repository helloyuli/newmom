package com.cnatii.mom.product.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.pdm.PdmModelBomImportType;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.product.vo.input.ModelBomCopyPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPostVo;
import com.cnatii.mom.product.vo.input.ModelBomPutVo;
import com.cnatii.mom.product.vo.output.ModelBomPdmGetVo;
import com.cnatii.mom.product.vo.output.ModelColourGroupSampleGetVo;
import com.cnatii.mom.product.vo.query.ModelBomQueryVo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式基础信息-BOM表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelBomPdmService {


    /**
     * 根据条件查询款式基础信息-BOM表列表(按照颜色进行tab切换)
     *
     * @param queryModelBomVo 查询条件
     * @return
     */
    RestResult<List<ModelBomPdmGetVo>> queryModelColourGroupList(ModelBomQueryVo queryModelBomVo);

    /**
     * 查询款式BOM信息分页列表
     *
     * @param queryModelBomVo
     * @return
     */
    RestResult<List<ModelColourGroupSampleGetVo>> queryModelColourGroupPage(@Valid ModelBomQueryVo queryModelBomVo);

    /**
     * 款式BOM新增单条数据
     *
     * @param postModelBomVo
     * @return
     */
    Boolean insertModelBom(ModelBomPostVo postModelBomVo);

    /**
     * 删除款式BOM单条数据
     *
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 修改款式BOM单条数据
     *
     * @param putModelBomVo
     * @return
     */
    Boolean updateModelBom(ModelBomPutVo putModelBomVo);

    /**
     * 批量修改款式BOM单条数据
     *
     * @param putVoList
     * @return
     */
    Boolean batchUpdateModelBom(List<ModelBomPutVo> putVoList);

    /**
     * 批量导入款式BOM单条数据
     *
     * @param file
     * @param modelId
     * @param importType
     * @return
     */
    RestResult<String> importExcel(MultipartFile file, String modelId, PdmModelBomImportType importType);

    /**
     * 批量导出款式BOM单条数据
     *
     * @param modelId
     * @param response
     */
    void exportExcel(String modelId, HttpServletResponse response);

    /**
     * 分配库存
     *
     * @param putModelBomVo
     * @return
     */
    Boolean allocationNumber(ModelBomPutVo putModelBomVo);


    /**
     * 将bom同步到sap
     *
     * @param queryDto 查询dto
     */
    String syncBomToSap(ModelBomQueryDto queryDto);

    /**
     * 批量复制款式BOM单条数据
     *
     * @param copyPostVo
     * @return
     */
    RestResult<String> copyModelColourGroup(ModelBomCopyPostVo copyPostVo);

    /**
     * 批量复制款式BOM单条数据
     *
     * @param sourceModelId
     * @param targetModelId
     * @return
     */
    void copyModelColourGroup(String sourceModelId, String targetModelId);
}
