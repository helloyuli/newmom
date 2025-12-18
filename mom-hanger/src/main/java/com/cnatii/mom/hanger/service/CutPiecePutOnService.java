package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.vo.input.CutPiecePutOnAutoBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnBindVo;
import com.cnatii.mom.hanger.vo.input.CutPiecePutOnQuerySumVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnCombGetVo;
import com.cnatii.mom.hanger.vo.output.CutPiecePutOnGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowCombGetVo;
import com.cnatii.mom.hanger.vo.output.SingleFlowGetVo;
import com.cnatii.mom.hanger.vo.query.CutPiecePutOnQueryVo;

import java.util.List;

/**
 * <p>
 * 吊挂裁片上架 服务类
 * </p>
 *
 * @author csy
 * @since 2023-11-21
 */
public interface CutPiecePutOnService {
    /**
     * 根据条件查询对应的裁片信息并生成单件流数据
     *
     * @param queryVo
     * @return
     */
    List<SingleFlowGetVo> queryByIdAndSingleFlow(CutPiecePutOnQueryVo queryVo);

    /**
     * 根据条件查询上架汇总数据
     *
     * @param queryVo 查询vo
     * @return 汇总上架数据
     */
    SingleFlowCombGetVo queryCutPiecePutOnCount(CutPiecePutOnQueryVo queryVo);

    /**
     * 绑定衣架号并更新裁片上架信息
     *
     * @param bindVo
     * @return
     */
    Boolean bindCarrierAndPutOn(CutPiecePutOnBindVo bindVo);

    /**
     * 自动绑定衣架号并更新裁片上架信息
     *
     * @param bindVo
     * @return
     */
    Boolean autoBindCarrierAndPutOn(CutPiecePutOnAutoBindVo bindVo);

    /**
     * 允许衣架绑定通知前端平板
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    Boolean noticeAllowBindCarrier(String carrierCode, String stationId);

    /**
     * 判断当前衣架是否绑定成功
     *
     * @param carrierCode 衣架编号
     * @param stationId   站位ID
     * @return
     */
    Boolean bindCarrierIsSuccess(String carrierCode, String stationId);

    /**
     * 根据绑定信息查询上裁的下一站信息是否满站
     *
     * @param bindVo
     * @return
     */
    Boolean nextStationIsFull(CutPiecePutOnBindVo bindVo);

    /**
     * 根据菲票码生成单件流并返回信息
     *
     * @param queryVo 扫描vo
     * @return 菲票对应的单件流信息
     */
    CutPiecePutOnGetVo generateByScanFP(CutPiecePutOnQueryVo queryVo);

    /**
     * 根据条件查询裁片上架信息
     *
     * @param queryVo 查询vo
     * @return 上架数据
     */
    CutPiecePutOnCombGetVo queryCutPiecePutOn(CutPiecePutOnAutoBindVo queryVo);

    /**
     * 根据产线ID查询挂片款式明细汇总
     *
     * @param sumVo 款式明细查询汇总
     * @return
     */
    List<CutPiecePutOnGetVo> queryPutOnSumDetails(CutPiecePutOnQuerySumVo sumVo);
}
