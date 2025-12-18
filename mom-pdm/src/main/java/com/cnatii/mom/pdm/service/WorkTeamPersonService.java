package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;

import java.util.List;

/**
 * <p>
 * 班组人员表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WorkTeamPersonService {

    /**
     * 查询员工列表
     * @param queryWorkTeamPersonDto
     * @return
     */
    RestResult<List<WorkTeamPersonGetVo>> queryList(WorkTeamPersonQueryDto queryWorkTeamPersonDto);

    /**
     * 查询班组分配下面人员数据
     * @param queryWorkTeamPersonDto
     * @return
     */
    List<JSONObject> queryUserList(WorkTeamPersonQueryDto queryWorkTeamPersonDto);

    /**
     * 查询班组关联人员列表
     * @param queryWorkTeamPersonDto
     * @return
     */
    RestResult<List<WorkTeamPersonGetVo>> queryCorrelationPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto);
}
