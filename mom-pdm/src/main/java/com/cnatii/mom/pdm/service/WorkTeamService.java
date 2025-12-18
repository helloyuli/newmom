package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.WorkTeamAddDto;
import com.cnatii.mom.common.pdm.dto.modify.WorkTeamModifyDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamViewDto;
import com.cnatii.mom.pdm.vo.input.WorkTeamPostVo;
import com.cnatii.mom.pdm.vo.input.WorkTeamPutVo;
import com.cnatii.mom.pdm.vo.output.AccountUserGetVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.WorkTeamQueryVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 班组管理表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface WorkTeamService {

    /**
     * 分页查询数据
     * @param queryWorkTeamVo
     * @return
     */
    RestResult<List<WorkTeamGetVo>> queryWorkTeamPage(WorkTeamQueryVo queryWorkTeamVo);

    /**
     * 查询列表
     * @param queryWorkTeamDto
     * @return
     */
    List<WorkTeamGetVo> queryList(WorkTeamQueryDto queryWorkTeamDto);

    /**
     * 删除班组
     * @param id
     * @return
     */
    Boolean delete(String id);

    /**
     * 新增班组
     * @param postWorkTeamVo
     * @return
     */
    Boolean add(WorkTeamPostVo postWorkTeamVo);


    /**
     * 查询详情
     * @param id
     * @return
     */
    WorkTeamGetVo queryById(String id);

    /**
     * 更新班组
     * @param putWorkTeamVo
     * @return
     */
    Boolean update(WorkTeamPutVo putWorkTeamVo);

    /**
     * 查询用户数据
     * @param postWorkTeamVo
     * @return
     */
    List<AccountUserGetVo> queryAccountList(WorkTeamPostVo postWorkTeamVo);

}
