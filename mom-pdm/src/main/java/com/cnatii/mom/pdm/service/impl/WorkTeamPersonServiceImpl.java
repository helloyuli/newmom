package com.cnatii.mom.pdm.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamPersonQueryDto;
import com.cnatii.mom.common.pdm.dto.query.WorkTeamQueryDto;
import com.cnatii.mom.common.pdm.dto.view.WorkTeamPersonViewDto;
import com.cnatii.mom.pdm.biz.WorkTeamBiz;
import com.cnatii.mom.pdm.biz.WorkTeamPersonBiz;
import com.cnatii.mom.pdm.entity.WorkTeam;
import com.cnatii.mom.pdm.entity.WorkTeamPerson;
import com.cnatii.mom.pdm.mapper.PageMapper;
import com.cnatii.mom.pdm.mapper.WorkTeamPersonMapper;
import com.cnatii.mom.pdm.service.WorkTeamPersonService;
import com.cnatii.mom.pdm.vo.output.WorkTeamPersonGetVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 班组人员表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
@RequiredArgsConstructor
public class WorkTeamPersonServiceImpl implements WorkTeamPersonService {

    private final WorkTeamPersonBiz workTeamPersonBiz;
    private final WorkTeamBiz biz;

    /**
     * 查询员工列表
     * @param queryWorkTeamPersonDto
     * @return
     */
    @Override
    public RestResult<List<WorkTeamPersonGetVo>> queryList(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {

        //分页查数据
        PageInfo<WorkTeamPersonViewDto> dtoPageInfo = workTeamPersonBiz.queryWorkTeamPersonPage(queryWorkTeamPersonDto);
        return getListRestResult(dtoPageInfo);
    }

    private RestResult<List<WorkTeamPersonGetVo>> getListRestResult(PageInfo<WorkTeamPersonViewDto> dtoPageInfo) {
        if (dtoPageInfo == null){
            return RestResult.success(null);
        }
        //处理返回数据
        List<WorkTeamPersonGetVo> getVoList = WorkTeamPersonMapper.INSTANCE.viewDtoList2Vo(dtoPageInfo.getList());



        List<WorkTeam> workTeams = biz.queryList(WorkTeamQueryDto.builder().idList(getVoList.stream().map(WorkTeamPersonGetVo::getWorkTeamId).toList()).build());
        Map<String, String> teamMap = workTeams.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));

        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().workTeamIdList(getVoList.stream().map(WorkTeamPersonGetVo::getWorkTeamId).toList()).leaderFlag(true).build());
        Map<String, String> leaderMap = teamPersonList.stream().collect(Collectors.toMap(WorkTeamPerson::getWorkTeamId, WorkTeamPerson::getPersonName, (k1, k2) -> k2));

        for (WorkTeamPersonGetVo workTeamPersonGetVo : getVoList) {
            //班组名称
            workTeamPersonGetVo.setWorkTeamName(teamMap.get(workTeamPersonGetVo.getWorkTeamId()));
            //班组长
            workTeamPersonGetVo.setLeaderPersonName(leaderMap.get(workTeamPersonGetVo.getWorkTeamId()));

        }


        Page page = PageMapper.INSTANCE.mapping(dtoPageInfo);
        return RestResult.success(getVoList, page);
    }

    /**
     * 查询缝制班组下面人员数据
     * @param queryWorkTeamPersonDto
     * @return
     */
    @Override
    public List<JSONObject> queryUserList(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {

        List<WorkTeam> workTeams = biz.queryList(WorkTeamQueryDto.builder().teamType(queryWorkTeamPersonDto.getTeamType()).build());
        if (CollUtil.isEmpty(workTeams)){
            throw new ServiceException("班组数据查询不到");
        }

        //查询班组
        List<WorkTeamPerson> teamPersonList = workTeamPersonBiz.queryList(WorkTeamPersonQueryDto.builder().personName(queryWorkTeamPersonDto.getPersonName()).workTeamIdList(workTeams.stream().map(WorkTeam::getId).toList()).build());
        if (CollUtil.isEmpty(teamPersonList)){
            return null;
        }

        Map<String, String> teamIdAndNameMap = workTeams.stream().collect(Collectors.toMap(WorkTeam::getId, WorkTeam::getTeamName));
        LinkedHashMap<String, JSONObject> linkedHashMap = new LinkedHashMap<>();
        //遍历返回缝制员工数据
        teamPersonList.forEach(teamPerson -> {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id",teamPerson.getPersonId());
            jsonObject.put("personId",teamPerson.getPersonId());
            jsonObject.put("personName",teamPerson.getPersonName());
            jsonObject.put("workTeamId",teamPerson.getWorkTeamId());
            jsonObject.put("workTeamName",teamIdAndNameMap.get(teamPerson.getWorkTeamId()));

            linkedHashMap.put(teamPerson.getPersonId(), jsonObject);
        });
        return linkedHashMap.values().stream().toList();
    }

    /**
     * 查询班组人员关联数据
     * @param queryWorkTeamPersonDto
     * @return
     */
    @Override
    public RestResult<List<WorkTeamPersonGetVo>> queryCorrelationPage(WorkTeamPersonQueryDto queryWorkTeamPersonDto) {

        //分页查数据
        PageInfo<WorkTeamPersonViewDto> dtoPageInfo = workTeamPersonBiz.queryCorrelationPage(queryWorkTeamPersonDto);
        return getListRestResult(dtoPageInfo);
    }
}
