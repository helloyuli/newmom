package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.hanger.LineType;
import com.cnatii.mom.common.hanger.dto.query.DispatchProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessFlowQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchProcessViewDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessFlowViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.biz.DispatchProcessBiz;
import com.cnatii.mom.hanger.biz.RankProcessFlowBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.entity.DispatchProcess;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.cnatii.mom.hanger.mapper.DispatchProcessMapper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;

/**
 * 派工远程调用
 *
 * @author WangY
 * @date 2025/03/26
 */
@RestController
@Slf4j
@RequestMapping("/remote/hanger_dispatch_process")
public class DispatchProcessRemote {

    @Resource
    private DispatchBiz dispatchBiz;
    @Resource
    private DispatchProcessBiz dispatchProcessBiz;
    @Resource
    private RankProcessFlowBiz rankProcessFlowBiz;


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchList")
    public List<DispatchViewDto> queryDispatchList(@RequestBody DispatchQueryDto queryDto){
        List<Dispatch> dispatches = dispatchBiz.queryList(queryDto);
        return DispatchMapper.INSTANCE.entityList2ViewDtoList(dispatches);
    }


    /**
     * 查询线外派工工序列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link DispatchViewDto }>
     */
    @PostMapping("/queryDispatchProcessList")
    public List<DispatchProcessViewDto> queryDispatchProcessList(@RequestBody DispatchProcessQueryDto queryDto){
        List<DispatchProcess> dispatchProcesses = dispatchProcessBiz.queryList(queryDto);
        return DispatchProcessMapper.INSTANCE.entityList2ViewDtoList(dispatchProcesses);
    }


    /**
     * 查询派工记录
     *
     */
    @PostMapping("/queryRankProcessFlowPage")
    PageInfo<RankProcessFlowViewDto> queryRankProcessFlowPage(@RequestBody DispatchQueryDto queryDto){

        Dispatch dispatch = dispatchBiz.queryByModel(queryDto);
        if (Objects.isNull(dispatch)){
            return null;
        }
        RankProcessFlowQueryDto processQueryDto = RankProcessFlowQueryDto.builder()
                .eqRankId(dispatch.getId())
                .lineType(LineType.OUT_LINE.getCode().byteValue())
                .index(queryDto.getIndex())
                .size(queryDto.getSize())
                .processCode(queryDto.getProcessCode())
                .processName(queryDto.getProcessName())
                .disableFlag(queryDto.getDisableFlag())
                .build();
        processQueryDto.setSortColumn("+sortNum");

        return rankProcessFlowBiz.queryRankProcessFlowPage(processQueryDto);

    }
}
