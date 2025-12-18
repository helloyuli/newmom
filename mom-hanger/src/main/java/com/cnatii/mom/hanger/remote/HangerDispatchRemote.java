package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.query.DispatchQueryDto;
import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.DispatchViewDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.biz.DispatchBiz;
import com.cnatii.mom.hanger.entity.Dispatch;
import com.cnatii.mom.hanger.mapper.DispatchMapper;
import com.cnatii.mom.hanger.service.DispatchService;
import com.cnatii.mom.hanger.service.RankService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/hanger_dispatch")
public class HangerDispatchRemote {


    private final DispatchBiz dispatchBiz;

    @Autowired
    public HangerDispatchRemote(DispatchBiz dispatchBiz) {
        this.dispatchBiz = dispatchBiz;
    }


    /**
     * 查询派工记录
     *
     */
    @PostMapping("/queryList")
    List<DispatchViewDto> queryList(@RequestBody DispatchQueryDto queryDto){
        List<Dispatch> dispatches = dispatchBiz.queryList(queryDto);
        return DispatchMapper.INSTANCE.entityList2ViewDtoList(dispatches);
    }
}
