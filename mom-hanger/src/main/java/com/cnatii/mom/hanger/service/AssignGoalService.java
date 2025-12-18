package com.cnatii.mom.hanger.service;

import com.cnatii.mom.hanger.vo.input.AssignGoalPostVo;

/**
 * <p>
 * 吊挂指定打站记录表 服务类
 * </p>
 *
 * @author csy
 * @since 2023-12-06
 */
public interface AssignGoalService {

    /**
     * 批量生成吊挂指定打站记录表
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 新增结果
     */
    Boolean bathAdd(AssignGoalPostVo postVo);

    /**
     * 查询指定打站是否存在跨线打站
     *
     * @param postVo 生成吊挂指定打站记录表vo
     * @return 是否跨线
     */
    String checkCross(AssignGoalPostVo postVo);
}
