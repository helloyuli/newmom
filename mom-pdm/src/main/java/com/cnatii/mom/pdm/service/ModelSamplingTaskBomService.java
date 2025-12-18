package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.MaterialAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskBomAddDto;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskBomModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomViewDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.entity.ModelPrintEmbroidery;
import com.cnatii.mom.pdm.entity.ModelSamplingTask;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskBomGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskBomQueryVo;
import jakarta.validation.Valid;

import java.util.HashMap;
import java.util.List;
import java.util.Set;

/**
 * <p>
 * 开发订单打样物料数据 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-08
 */
public interface ModelSamplingTaskBomService {
    /**
     * 修改开发订单打样物料数据信息
     *
     * @param modifyDto 修改开发订单打样物料数据信息
     * @return 修改开发订单打样物料数据信息
     */
    Boolean update(ModelSamplingTaskBomModifyDto modifyDto);

    /**
     * 修改开发订单打样物料数据信息
     *
     * @param modifyDto 批量修改开发订单打样物料数据信息
     * @return 批量修改开发订单打样物料数据信息
     */
    Boolean updateInventory(ModelSamplingTaskBomModifyDto modifyDto);

    /**
     * 批量修改开发订单打样物料数据信息
     * @param modifyDto
     * @return
     */
    Boolean batchUpdateInventory(ModelSamplingTaskBomModifyDto modifyDto);


    /**
     * 查询对应任务的部位、代码
     *
     * @param queryDto 查询条件
     * @return
     */
    List<JSONObject> queryBomPartNameList(ModelSamplingTaskBomQueryDto queryDto);

    /**
     * 查询开发订单打样物料数据列表
     *
     * @param queryVo 查询条件
     * @return
     */
    List<ModelSamplingTaskBomGetVo> queryTaskMaterialList(ModelSamplingTaskBomQueryVo queryVo);

    /**
     * 批量新增开发订单打样物料数据信息    并同步pdm物料管理
     *
     * @param bomAddDtoList 批量新增开发订单打样物料数据信息
     * @return 批量新增开发订单打样物料数据信息
     */
    Boolean batchAdd(List<ModelSamplingTaskBomAddDto> bomAddDtoList);

    /**
     * 处理开发订单打样物料数据信息    并同步pdm物料管理
     *
     * @param modelSamplingTask      开发订单信息
     * @param modelPrintEmbroideries 打样信息
     * @param bomViewDtoList         物料信息
     * @param filterKey              过滤字段
     * @param taskBomAddDtos         批量新增开发订单打样物料数据信息
     * @param modelViewDto           模型信息
     * @param printEmbroideryList    打绣信息
     *
     * @return 批量新增开发订单打样物料数据信息
     */
    void handleBomAddAndEmbroideryAdd(ModelSamplingTask modelSamplingTask,
                                      List<ModelPrintEmbroidery> modelPrintEmbroideries,
                                      List<ModelBomViewDto> bomViewDtoList,
                                      Set<String> filterKey,
                                      List<ModelSamplingTaskBomAddDto> taskBomAddDtos,
                                      ModelViewDto modelViewDto,
                                      List<ModelSamplingTaskEmbroideryAddDto> printEmbroideryList,
                                      HashMap<String, MaterialAddDto> addDtoHashMap,
                                      List<String> filterArticleNoList);

    /**
     * 同步开发订单打样物料数据信息
     * @param modifyDto
     * @return
     */
    Boolean syncTaskBom(ModelSamplingTaskBomModifyDto modifyDto);
    /**
     * 处理开发订单打样物料数据信息    并同步pdm物料管理
     *
     * @param queryModelSamplingTaskBomDto
     *
     * @return 批量新增开发订单打样物料数据信息
     */
    List<JSONObject> queryQualityRecord(ModelSamplingTaskBomQueryDto queryModelSamplingTaskBomDto);

    /**
     * 根据条件查询开发订单打样物料数据列表(结合封样物料和其他物料)
     * @param queryVo
     * @return
     */
    List<ModelSamplingTaskBomGetVo> queryTaskAndPreBomList(ModelSamplingTaskBomQueryVo queryVo);


//    /**
//     * 开发订单打样物料数据
//     * @param modifyDto
//     * @return
//     */
//    Boolean addTaskBom(ModelSamplingTaskBomModifyDto modifyDto);
}
