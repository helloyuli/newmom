package com.cnatii.mom.hanger.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.query.RankProcessQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessViewDto;
import com.cnatii.mom.hanger.biz.RankProcessBiz;
import com.cnatii.mom.hanger.entity.RankProcess;
import com.cnatii.mom.hanger.mapper.RankProcessMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author admin
 */
@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("/remote/hanger_rank_process")
public class RankProcessRemote {

    private final RankProcessBiz processBiz;


    /**
     * 查询人机排位工序流列表（不分页）
     *
     * @param queryDto 查询人机排位工序流vo
     * @return 人机排位工序流列表
     */
    @PostMapping("/queryList")
    public List<RankProcessViewDto> queryList(@RequestBody RankProcessQueryDto queryDto) {
        List<RankProcess> rankProcesses = processBiz.queryList(queryDto);
        if (CollUtil.isEmpty(rankProcesses)){
            return null;
        }
        return RankProcessMapper.INSTANCE.entityList2ViewDtoList(rankProcesses);
    }

}
