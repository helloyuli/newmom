package com.cnatii.mom.pdm.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.pdm.vo.query.ModelPlushFillingQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 款式详情充绒表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
public interface ModelPlushFillingService {

    /**
     * 根据款式id查询充绒表详情
     *
     * @param fillingQueryVo@return
     */
    Object queryDetailByModelId(ModelPlushFillingQueryVo fillingQueryVo);
    /**
     * 导出充绒表详情
     * @param fillingQueryVo
     * @param response
     */
    void export(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response);

    /**
     * 尺寸和毛绒使用预览
     *
     * @param fillingQueryVo 填写查询vo
     * @return {@link RestResult }<{@link ObjectNode }>
     * @author lifuhao
     * @date 2025/01/06 14:07:51
     */
    RestResult<ObjectNode> sizeAndPlushUsagePreview(ModelPlushFillingQueryVo fillingQueryVo);
    /**
     * 尺码充绒用量预览导出
     *
     * @param fillingQueryVo 填写查询vo
     * @author lifuhao
     * @date 2025/01/06 14:46:11
     */
    void sizeAndPlushUsagePreviewExport(ModelPlushFillingQueryVo fillingQueryVo, HttpServletResponse response);
    /**
     *  导出充绒用量表
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportPlushFilling(ModelPlushFillingQueryDto queryDto, HttpServletResponse response);


    /**
     * 充绒表新增行或者编辑行
     * @param param
     * @return
     */
    Boolean saveOrUpdate(String param);

    /**
     * 删除款充绒表详情表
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
     * 样片尺码充绒面积导入 -博格导入
     *
     * @param file    文件
     * @param modelId 型号id
     * @author lifuhao
     * @date 2025/01/03 15:06:13
     */
    void sizeSampleAreaImport(MultipartFile file, String modelId);

    /**
     * et样片尺码充绒面积导入
     *
     * @param file    文件
     * @param modelId 型号id
     * @author lifuhao
     * @date 2025/01/03 20:27:22
     */
    void etSizeSampleAreaImport(MultipartFile file, String modelId);


    Boolean recalculate(ModelPlushFillingQueryVo fillingQueryVo);

    /**
     *  上传充绒工艺图片
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    Boolean uploadPlushFillingImage(String param);

    /**
     *  编辑充绒量
     *
     * @param param 参数
     * @return {@link Boolean }
     */
    Boolean editPlushFilling(String param);
}
