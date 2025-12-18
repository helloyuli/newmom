package com.cnatii.mom.product.service;


import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQueryDto;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.product.vo.input.ModelPdmInsPostVo;
import com.cnatii.mom.product.vo.input.ModelPostVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ModelGetVo;
import com.cnatii.mom.product.vo.query.ModelQueryVo;
import com.cnatii.mom.product.vo.query.ModelSyncVo;
import jakarta.servlet.http.HttpServletResponse;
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
public interface ModelPdmService {

    /**
     * 新增款式基础信息
     *
     * @param modelPostVo
     * @return {@link Boolean }
     * @date 2024/12/10 16:55:51
     */
    Boolean insertModel(ModelPostVo modelPostVo);

    /**
     * 生成开发款式基础信息(同安)
     *
     * @param postModelVo
     * @return
     */
    Boolean taInsertModel(ModelPdmInsPostVo postModelVo);

    /**
     * 更新款式基础信息
     *
     * @param modelPutVo
     * @return {@link Boolean }
     * @date 2024/12/10 16:55:51
     */
    Boolean updateModel(ModelPutVo modelPutVo);

    /**
     * 删除款式基础信息
     *
     * @param id ID
     * @return {@link Boolean }
     * @date 2024/12/10 16:55:51
     */
    Boolean delete(String id);

    /**
     * 分页查询款式基础信息
     *
     * @param modelQueryVo 查询参数
     * @return {@link List<ModelGetVo> }
     * @date 2024/12/10 16:55:51
     */
    RestResult<List<ModelGetVo>> queryModelPage(ModelQueryVo modelQueryVo);

    /**
     * 根据款式基础信息ID查询款式基础信息详情
     *
     * @param id ID
     * @return {@link ModelGetVo }
     * @date 2024/12/10 16:55:51
     */
    ModelGetVo queryById(String id);

    /**
     * 确认款式
     *
     * @param id
     * @return
     */
    Boolean confirm(String id);


    /**
     * 导入PDM款式
     *
     * @param file 文件
     */
    void importPdmModel(MultipartFile file);

    /**
     * 批量设置跟单
     *
     * @param modelAddDto 模型添加数据
     */
    void batchSetOrderTrack(ModelAddDto modelAddDto);

    /**
     * 同步bom
     *
     * @param modelAddDto 模型添加数据
     */
    void syncBom(ModelAddDto modelAddDto);

    /**
     * 复版功能
     *
     * @param modelAddDto 模型添加数据
     */
    void reproduceModel(ModelAddDto modelAddDto);

    /**
     * 批量复版功能
     * @param modelAddDto 模型添加数据
     */
    void batchReproduce(ModelAddDto modelAddDto);

    /**
     * 齐套页面查询款式信息
     *
     * @param queryDto 查询dto
     * @return {@link ModelGetVo }
     * @author lifuhao
     * @date 2024/12/10 16:55:51
     */
    ModelGetVo queryModel(ModelSamplingTaskQueryDto queryDto);

    /**
     * 导入PDM款式尺码
     *
     * @param file 文件
     * @author lifuhao
     * @date 2024/12/24 09:51:01
     */
    void importPdmModelSize(MultipartFile file) throws CheckedException;

    /**
     * 添加样衣任务
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2025/01/03 11:06:03
     */
    Boolean addSampleClothingTask(ModelModifyDto modifyDto);

    /**
     * 导出款式数据
     *
     * @param modelQueryDto 查询dto
     * @param response      响应
     * @author lifuhao
     * @date 2025/05/10 14:08:42
     */
    void exportModel(ModelQueryDto modelQueryDto, HttpServletResponse response);

    /**
     * (同安)同步款式信息")
     *
     * @param queryDto
     * @return
     */
    RestResult taSync(ModelSyncVo queryDto);

    /**
     * (同安)更新款式基础信息
     *
     * @param putModelVo
     * @return
     */
    Boolean taUpdateModel(ModelPutVo putModelVo);

    /**
     * 批量更新标志字段
     *
     *
     * @param modelModifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean taBatchUpdateSign(ModelModifyDto modelModifyDto);    /**
     * 批量更新标志字段
     *
     *
     * @param modelModifyDto 修改dto
     * @return {@link Boolean }
     */
    Boolean taBatchUpdateSuit(ModelModifyDto modelModifyDto);

    /**
     * 导入PDM款式
     *
     * @param file 文件
     */
    void importSewingPrice(MultipartFile file);

    /**
     * 生成封样任务 (同安)
     * @param modelModifyDto 修改dto
     * @return
     */
    Boolean taAddSampleSealingTask(ModelModifyDto modelModifyDto);

    /**
     * 生成产前样任务 (同安)
     * @param modelModifyDto
     * @return
     */
    Boolean taAddPreProductionSampleTask(ModelModifyDto modelModifyDto);
}
