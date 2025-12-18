package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.query.RankQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankViewDto;
import com.cnatii.mom.hanger.service.RankService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/hangerRank")
public class RankRemote {


    private final RankService service;

    @Autowired
    public RankRemote(RankService service) {
        this.service = service;
    }


    @PostMapping("/queryList")
    List<RankViewDto> queryList(@RequestBody RankQueryDto rankQueryDto) {
        return service.queryList(rankQueryDto);
    }
}
