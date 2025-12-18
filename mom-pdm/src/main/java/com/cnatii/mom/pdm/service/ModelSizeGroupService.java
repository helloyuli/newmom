package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.pdm.vo.output.ModelSizeGroupCountryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupCountryQueryVo;
import com.cnatii.mom.pdm.vo.query.ModelSizeGroupQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式尺寸表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSizeGroupService {

    /**
     * 根据尺寸库id查询尺寸库详情
     * @param modelId
     * @return
     */
    RestResult<ObjectNode> queryDetailByModelId(String modelId);
    /**
     * 查询尺寸库详情
     */
    RestResult<ObjectNode> queryDetail(ModelSizeGroupQueryDto queryModelSizeGroupVo);

    /**
     * 同安根据尺寸库id查询尺寸库详情
     *
     * @param modelId
     * @return
     */
    RestResult<ObjectNode> taQueryDetailByModelId(String modelId);

    /**
     * 新增或者修改尺寸
     * @param param
     * @return
     */
    Boolean saveOrUpdate(String param);

    /**
     * 删除款式尺寸库详情表
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 批量编辑或者批量保存
     * @param param
     * @return
     */
    Boolean batchSaveOrUpdate(String param);

    /**
     * 导入款式尺寸表详情
     * @param file
     * @param modelId
     */
    void importDetail(MultipartFile file, String modelId);

    /**
     * 同安导入款式尺寸表详情
     *
     * @param file
     * @param modelId
     */
    void taImportDetail(MultipartFile file, String modelId);

    /**
     * 导出款式尺寸表详情
     * @param queryModelSizeGroupVo
     * @param response
     */
    void export(ModelSizeGroupQueryVo queryModelSizeGroupVo, HttpServletResponse response);

    /**
     * 同步款式至尺寸库
     * @param node
     * @return
     */
    Boolean syncSizeGroup(ObjectNode node);

    /**
     * 同步获取款式至尺寸库详情
     * @param param
     * @return
     */
    Boolean syncObtainSizeGroupDetail(String param);

    /**
     * 巡检用于获取尺寸信息接口
     *
     * @param param param
     * @return {@link RestResult }<{@link ? }>
     * @author lifuhao
     * @date 2024/09/12 21:14:34
     */
    RestResult<Object> queryDetailByModelIdAndSize(String param);

    /**
     * 批量删除
     *
     * @param idList id列表
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/03/05 11:02:29
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 打印规格表(款主键|尺码)
     *
     * @param queryModelSizeGroupVo 查询条件
     */
    RestResult<com.alibaba.fastjson.JSONObject> taQueryPrintDetail(ModelSizeGroupQueryVo queryModelSizeGroupVo);


    /**
     * 复制款式尺寸表
     *
     * @param sourceModelId
     * @param targetModelId
     */
    void copyModelSizeGroup(String sourceModelId, String targetModelId);

    /**
     * 通过款号（模糊查询）查询ModelSizeGroup里面的国家+款号+阶段信息
     *
     * @param queryVo 查询参数
     * @return 国家+款号+阶段信息列表
     */
    List<ModelSizeGroupCountryVo> queryModelSizeGroupCountry(ModelSizeGroupCountryQueryVo queryVo);
}
