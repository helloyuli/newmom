package com.cnatii.mom.product.service;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.vo.input.CropModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ModelGetNew;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelPartService {

    /**
     * 根据条件查询款式部位
     *
     * @param modelPartQueryDto 查询条件dto
     * @return 款式部位集合
     */
    List<ModelPartViewDto> queryList(ModelPartQueryDto modelPartQueryDto);

    /**
     * 导入excel
     * 款式部位批量导入excel
     *
     * @param file 文件
     */
    RestResult<String> importCsvOrExcel(MultipartFile file,String modelId);

    /**
     * 根据条件分页查询款式部位 列表
     *
     * @param queryModelPartDto 查询dto
     * @return
     */
    PageInfo<ModelPartViewDto> queryModelPartPage(ModelPartQueryDto queryModelPartDto);

    /**
     * 插入款式部位基础信息
     *
     * @param addDto 新增dto
     * @return {@link Boolean}
     */
    Boolean insertPartModel(ModelPartAddDto addDto,Boolean syncPartToWorkScheme);

    /**
     * 更新款式部位基础信息
     *
     * @param modifyDto 更新dto
     * @return {@link Boolean}
     */
    Boolean updatePartModel(ModelPartModifyDto modifyDto);

    /**
     * 根据id删除裁片
     * @param id
     * @return
     */
    Boolean delete(String id,Boolean syncPartToWorkScheme);

    /**
     * 模板:
     *[
     *   {
     *     "partCode": "A",                                       布种
     *     "partNameCellConfig": {                                布种合并单元格
     *       "rowSpan": 10 ---> 合并多少个单元格
     *     },
     *     "partName": "H-档拼-1",                                裁片明细
     *     "itemNumber": "20",                                   itemNumber
     *     "itemNumberCellConfig": {                             分包设置合并单元格
     *       "rowSpan": 10 -->合并多少个单元格
     *     }
     *   },
     *   {
     *     "partCode": "A",
     *     "partNameCellConfig": {
     *       "rowSpan": 0
     *     },
     *     "partName": "H-档拼-2",
     *     "itemNumber": "20",
     *     "itemNumberCellConfig": {
     *       "rowSpan": 0
     *     }
     *   }
     * ]
     *
     * 根据款式id查询裁片模型
     * @param modelId 款式id
     * @return
     */
    ArrayNode querySeparatePackByModelId(String modelId);

    /**
     * 模板:
     * {
     *   "modelId": "123456",                     款式ID
     *   "dataList": [
     *     {
     *       "partCode": "A",                    布种
     *       "partName": "H-档拼-1",              裁片明细
     *       "itemNumber": "20"                  裁片分包设置数量
     *     },
     *     {
     *       "partCode": "A",
     *       "partName": "H-档拼-2",
     *       "itemNumber": "20"
     *     }
     *   ]
     * }
     * 保存裁片分包信息
     * @param dataJson
     * @return
     */
    Boolean saveSeparatePack(ObjectNode dataJson);

    /**
     *
     * {
     * "modelId":"123456",  款式id
     * "number":100         数量
     * }
     * 批量保存裁片分包数量
     * @param dataJson 请求参数
     * @return 返回状态
     */
    Boolean batchSaveSeparatePackNumber(ObjectNode dataJson);

    /**
     * 导出裁片明细
     * @param partQueryDto
     * @param response
     */
    void exportPart(ModelPartQueryDto partQueryDto, HttpServletResponse response);

    /**
     * 批量删除裁片信息
     * @param idList
     * @return
     */
    Boolean batchDelete(List<String> idList);

    /**
     * 导入裁片校验
     * @param file
     * @param modelId
     * @return
     */
    RestResult<ObjectNode> importCsvOrExcelVerify(MultipartFile file, String modelId);

    /**
     * 复制裁片明细
     * @param partPostVo
     */
    void copyInformation(CropModelPartPutVo partPostVo);

    /**
     * ET-通过excel导入款式裁片数据
     * @param file
     * @param modelId
     * @return
     */
    RestResult<String> etImport(MultipartFile file, String modelId);

    /**
     * 裁片分包配置 已有款式复制
     * @param partPostVo
     * @return
     */
    Boolean batchModelPartCopy(CropModelPartPutVo partPostVo);

    /**
     * 裁片导入新
     * @param file
     * @param modelId
     * @return
     */
    RestResult<String> importExcelTaNew(MultipartFile file, String modelId);


    /**
     * 查询裁片对应打印状态的布种
     *
     * @param partQueryDto 查询dto
     * @return {@link List }<{@link String }>
     */
    List<String> queryPrintStatusPart(ModelPartQueryDto partQueryDto);

    /**
     * 裁片批量保存裁片
     * @param putModelPartVo
     * @return
     */
    Boolean taBatchUpdateList(ModelPartPutVo putModelPartVo);

    /**
     * 批量修改裁片
     * @param putModelPartVo
     * @return
     */
    Boolean taUpdateListByModel(ModelPartPutVo putModelPartVo);
}
