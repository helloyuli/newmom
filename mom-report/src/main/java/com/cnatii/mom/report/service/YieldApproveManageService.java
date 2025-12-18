package com.cnatii.mom.report.service;

import com.cnatii.mom.report.vo.input.YieldApproveAddVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyArticleNoVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyBillDateVo;
import com.cnatii.mom.report.vo.input.YieldApproveModifyStateVo;
import com.cnatii.mom.report.vo.output.YieldApproveUndoneVo;
import com.cnatii.mom.report.vo.query.YieldApproveDisableProcessQueryVo;

import java.util.List;

/**
 * <p>
 * 吊挂产量上报表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
public interface YieldApproveManageService {
    /**
     * 同步工资系统
     *
     */
    Integer syncWageYield();
    /**
     * 清空禁用工序报工产量
     *
     * @param vo
     */
    void clearDisableProcessData(YieldApproveUndoneVo vo);

    /**
     * 查询禁用工序报工
     *
     * @param queryVo
     * @return
     */
    List<YieldApproveUndoneVo> queryDisableProcess(YieldApproveDisableProcessQueryVo queryVo);

    /**
     * 产量上报管理接口
     *
     * @param addVo
     * @return
     */
    Boolean manageYieldApprove(YieldApproveAddVo addVo);

    /**
     * 反审核
     *
     * @param vo
     * @return
     */
    void antiReview(YieldApproveModifyStateVo vo);

    /**
     * 修改账单日期
     *
     * @param vo
     * @return
     */
    void modifyBillDate(YieldApproveModifyBillDateVo vo);
    /**
     * 修改货号
     *
     * @param vo
     * @return
     */
    void modifyArticleNo(YieldApproveModifyArticleNoVo vo);

}
