package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskAllocationAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskAllocationModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskAllocationQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskAllocationViewDto;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPostVo;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskAllocationPutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskAllocationNewVo;
import com.cnatii.mom.pdm.vo.output.WorkTeamGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskAllocationQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 款式打样任务缝制分配 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSamplingTaskAllocationService {

    /**
     * 提交打样任务缝制分配
     * @param postVoList
     * @return
     */
    Boolean batchSave(List<ModelSamplingTaskAllocationPostVo> postVoList);

    /**
     * 根据打样任务id查询款式打样任务缝制分配
     * @param queryVo
     * @return
     */
    List<ModelSamplingTaskAllocationGetVo> queryTaskAllocation(ModelSamplingTaskAllocationQueryVo queryVo);

    /**
     * 任务分配分页列表
     * @param queryModelSamplingTaskAllocationVo
     * @return
     */
    RestResult<List<ModelSamplingTaskAllocationNewVo>> taskAllocationPage(ModelSamplingTaskAllocationQueryVo queryModelSamplingTaskAllocationVo);

    /**
     * 重新搞分配
     * @param putVo
     * @return
     */
    Boolean afreshAllocation(ModelSamplingTaskAllocationPutVo putVo);

    /**
     * 重新分配查询-可分配班组
     * @param queryVo
     * @return
     */
    RestResult<List<WorkTeamGetVo>> approveAllocationWorkTeam(ModelSamplingTaskAllocationQueryVo queryVo);

    /**
     * 校验人员是否维护班组,和是否已分配班组(未分配则新增缝制分配)
     * @param allocationAddDto
     */
    void checkPersonCreateAllocation(ModelSamplingTaskAllocationAddDto allocationAddDto);

    /**
     * 缝制分配员工(同安))
     * @param putVo
     * @return
     */
    Boolean sewingAllocationPerson(@Valid ModelSamplingTaskAllocationPutVo putVo);

    /**
     * 裁剪分配班组(同安))
     * @param putVo
     * @return
     */
    Boolean taCropAllocationTeam(@Valid ModelSamplingTaskAllocationPutVo putVo);

    /**
     * 根据任务id查询缝制分配员工用户信息
     * @param queryVo
     * @return
     */
    List<JSONObject> taskAllocationUserListByTaskId( ModelSamplingTaskAllocationQueryVo queryVo);
}
