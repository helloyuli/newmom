package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPrintEmbroideryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPrintEmbroideryQueryDto;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryCopyPostVo;
import com.cnatii.mom.pdm.vo.input.ModelPrintEmbroideryPostVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式印绣花表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelPrintEmbroideryService {

    /**
     * 导出款式印绣花数据
     *
     * @param response
     * @param queryModelPrintEmbroideryDto
     */
    void exportXls(HttpServletResponse response, ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto);

    /**
     * 批量导入款式印绣花数据
     *
     * @param file
     * @param modelId
     * @return
     */
    Boolean importPrintEmbroidery(MultipartFile file, String modelId);

    /**
     * 批量保存款式印绣花表
     *
     * @param tableData
     * @return
     */
    Boolean batchSaveOrUpdate(List<ModelPrintEmbroideryPostVo> tableData);

    /**
     * 新增款式印绣花表
     *
     * @param addDto
     * @return
     */
    Boolean add(ModelPrintEmbroideryAddDto addDto);
    
    /**
     * 复制印绣花
     *
     * @param copyVo 复制参数
     * @return a {@link Boolean}
     */
    Boolean copy(ModelPrintEmbroideryCopyPostVo copyVo);

    /**
     * 修改款式印绣花表
     *
     * @param modifyDto
     * @return
     */
    Boolean update(ModelPrintEmbroideryModifyDto modifyDto);

    /**
     * 根据id删除印绣花数据
     *
     * @param id
     * @return
     */
    Boolean delete(String id);

    Boolean compareEmbroidery(List<ModelPrintEmbroidery> viewDtoList, ModelPrintEmbroideryQueryDto queryModelPrintEmbroideryDto);

    /**
     *  下达任务生成绣印花任务
     *
     * @param modifyDto 修改
     * @return {@link Boolean }
     */
    Boolean releaseTask(ModelPrintEmbroideryModifyDto modifyDto);

    /**
     * 复制款式印绣花
     *
     * @param sourceModelId
     * @param targetModelId
     * @return
     */
    boolean copyModelEmbroidery(String sourceModelId, String targetModelId);
}
