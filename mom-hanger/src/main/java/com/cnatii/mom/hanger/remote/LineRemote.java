package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.query.HangerLineQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerLineViewDto;
import com.cnatii.mom.hanger.biz.LineBiz;
import com.cnatii.mom.hanger.entity.Line;
import com.cnatii.mom.hanger.mapper.LineMapper;
import com.cnatii.mom.hanger.service.LineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author sxm
 * @describe
 * @date 2023/12/29 17:17
 **/
@RestController
@Slf4j
@RequestMapping("/remote/line")
public class LineRemote {


    private final LineService service;
    private final LineBiz biz;

    @Autowired
    public LineRemote(LineService service, LineBiz biz) {
        this.service = service;
        this.biz = biz;
    }


    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<HangerLineViewDto> queryList(@RequestBody HangerLineQueryDto dto) {
        return service.queryList(dto);
    }


    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @GetMapping("/queryById/{id}")
    HangerLineViewDto queryById(@PathVariable("id") String id) {
        Line line = biz.queryById(id);
        return LineMapper.INSTANCE.entity2ViewDto(line);
    }
}
