package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.add.KanbanMaintainAddDto;
import com.cnatii.mom.common.hanger.dto.query.KanbanMaintainQueryDto;
import com.cnatii.mom.common.hanger.dto.view.KanbanMaintainViewDto;
import com.cnatii.mom.hanger.service.KanbanMaintainService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/hangerKanbanMaintain")
public class KanBanMaintainRemote {


    private final KanbanMaintainService service;

    @Autowired
    public KanBanMaintainRemote(KanbanMaintainService service) {
        this.service = service;
    }

    /**
     * @describe 根据日期查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<KanbanMaintainViewDto> queryList(@RequestBody KanbanMaintainQueryDto dto) {
        return service.queryList(dto);
    }

    @PostMapping("/save")
    Boolean save(@RequestBody List<KanbanMaintainAddDto> addDtoList) {
        return service.save(addDtoList);
    }

}
