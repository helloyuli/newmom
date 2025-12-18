package com.cnatii.mom.pdm.service;

import com.cnatii.mom.pdm.vo.input.SewingPickMaterialPostVo;
import com.cnatii.mom.pdm.vo.output.SewingPickTaskGetVo;
import com.cnatii.mom.pdm.vo.query.SewingPickMaterialQueryVo;

import java.util.List;

/**
 * <p>
 * 领料缝制表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SewingPickMaterialService {

    /**
     * 领料缝制领取额-领料缝制表
     * @param postSewingPickMaterialVoList
     * @return
     */
    Boolean receive(List<SewingPickMaterialPostVo> postSewingPickMaterialVoList);

    /**
     * 扫码款条码-查询当前条码状态数据
     *
     * @param queryVo@return
     */
    List<SewingPickTaskGetVo> queryTaskPickDetailByBarcodeId(SewingPickMaterialQueryVo queryVo);

    /**
     * 分配员工
     *
     * @param queryVo 查询vo
     * @return boolean
     * @author lifuhao
     * @date 2024/12/02 20:39:15
     */
    boolean assignEmployees(SewingPickMaterialQueryVo queryVo);

    /**
     * 批量清空分配员工
     *
     * @param queryVo 查询vo
     * @return boolean
     * @author lifuhao
     * @date 2024/12/25 15:12:05
     */
    boolean batchClearing(SewingPickMaterialQueryVo queryVo);
}
