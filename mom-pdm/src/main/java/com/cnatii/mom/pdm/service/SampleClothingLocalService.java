package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.modify.SampleClothingLocalModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingLocalQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingLocalViewDto;
import com.cnatii.mom.pdm.entity.SampleClothingLocal;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostAppVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPostVo;
import com.cnatii.mom.pdm.vo.input.SampleClothingLocalPutVo;
import com.cnatii.mom.pdm.vo.output.SampleClothingLocalGetVo;
import com.cnatii.mom.pdm.vo.query.ModelStockQueryVo;
import com.cnatii.mom.pdm.vo.query.SampleClothingLocalQueryVo;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import java.util.List;

/**
 * <p>
 * 样衣库位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SampleClothingLocalService {

    /**
     * 款样衣库存列表-分页
     *
     * @param modelStockQueryVo
     * @return
     */
    PageInfo<ObjectNode> modelStockPage(ModelStockQueryVo modelStockQueryVo);

    /**
     * 款样衣列表-根据款id
     *
     * @param modelStockQueryVo
     * @return
     */
    List<SampleClothingLocalGetVo> stockList(ModelStockQueryVo modelStockQueryVo);

    /**
     * 根据条件分页查询样衣库位表列表
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    PageInfo<SampleClothingLocalGetVo> queryStockPage(SampleClothingLocalQueryVo querySampleClothingLocalVo);


    /**
     * 查询出口库存清单
     *
     * @param querySampleClothingLocalVo 查询服装样品本地vo
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    List<SampleClothingLocalGetVo> queryExportStockList(SampleClothingLocalQueryVo querySampleClothingLocalVo);

    /**
     * 导出样衣库位表列表
     *
     * @param querySampleClothingLocalVo 查询服装样品本地vo
     * @param response                   响应
     */
    void exportStockList(SampleClothingLocalQueryVo querySampleClothingLocalVo, HttpServletResponse response);

    /**
     * 样衣出入库记录列表
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    PageInfo<SampleClothingLocalGetVo> queryStockLogPage(SampleClothingLocalQueryVo querySampleClothingLocalVo);

    /**
     * 样衣出入库记录导出
     *
     * @param response
     * @param querySampleClothingLocalVo
     */
    void exportXls(HttpServletResponse response, SampleClothingLocalQueryVo querySampleClothingLocalVo);

    /**
     * 样衣在库数量统计
     *
     * @param querySampleClothingLocalVo
     * @return
     */
    Object queryStockCount(SampleClothingLocalQueryVo querySampleClothingLocalVo);

    /**
     * 样衣批量入库
     *
     * @param sampleClothingLocalPostVos
     * @return
     */
    Boolean batchAdd(List<SampleClothingLocalPostVo> sampleClothingLocalPostVos);


    /**
     * 样衣批量操作
     *
     * @param sampleClothingLocalPutVos
     * @return
     */
    Boolean batchUpdate(Integer stockStatus, List<SampleClothingLocalPutVo> sampleClothingLocalPutVos);


    /**
     * 扫码出库查询待出库列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    List<SampleClothingLocalGetVo> queryList(SampleClothingLocalQueryDto querySampleClothingLocalDto);

    /**
     * 查询借出列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    List<SampleClothingLocalGetVo> queryLendList(SampleClothingLocalQueryDto querySampleClothingLocalDto);

    /**
     * 查询样衣详情
     *
     * @param id
     * @return
     */
    SampleClothingLocalGetVo queryById(String id);


    /**
     * 出库-扫码在库列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    List<SampleClothingLocalGetVo> queryOutBoundList(SampleClothingLocalQueryDto querySampleClothingLocalDto);

    /**
     * 借出-扫码查询在库列表
     *
     * @param querySampleClothingLocalDto
     * @return
     */
    List<SampleClothingLocalGetVo> queryStockList(SampleClothingLocalQueryDto querySampleClothingLocalDto);

    /**
     * 编辑样衣库存信息
     *
     * @param putSampleClothingLocalVo
     * @return
     */
    Boolean update(SampleClothingLocalPutVo putSampleClothingLocalVo);

    /**
     * 批量移动库存明细库位
     *
     * @param param
     * @return
     */
    Boolean batchLocalMove(String param);

    /**
     * 根据样衣编号查询样衣库存明细
     *
     * @param param
     * @return
     */
    SampleClothingLocalGetVo queryBySampleNo(String param);

    /**
     * 根据样衣编号查询样衣库存明细
     *
     * @param queryVo
     * @return
     */
    List<SampleClothingLocalGetVo> queryBySampleNoForApp(SampleClothingLocalQueryVo queryVo);

    /**
     * 装箱
     *
     * @param queryVo
     * @return
     */
    Boolean packing(SampleClothingLocalPutVo queryVo);

    /**
     * 库存明细-操作1=批量出库,2=批量移库,3=批量报废,4=批量归还,5=重新入库
     *
     * @param putVo
     * @return
     */
    Boolean inventoryDetailsOpera(SampleClothingLocalPutVo putVo);

    /**
     * 批量绑定样衣-装箱码
     *
     * @param
     * @return
     */
    Boolean batchBinding(SampleClothingLocalPostAppVo postVo);

    /**
     * 批量报废
     *
     * @param postVo
     * @return
     */
    Boolean batchScrap(@Valid SampleClothingLocalPostAppVo postVo);

    /**
     *  归还中-扫码查询当前用户样衣借出列表
     *
     * @param querySampleClothingLocalDto 查询服装样品本地dto
     * @return {@link List }<{@link SampleClothingLocalGetVo }>
     */
    List<SampleClothingLocalGetVo> queryLoanOutList(SampleClothingLocalQueryDto querySampleClothingLocalDto);

    /**
     *  归还-申请归还
     *
     * @param modifyDto 修改样衣库存dto
     * @return {@link Boolean }
     */
    Boolean applyReturn(SampleClothingLocalModifyDto modifyDto);
}
