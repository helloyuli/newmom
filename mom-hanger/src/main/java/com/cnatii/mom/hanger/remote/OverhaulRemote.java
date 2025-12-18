package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.common.hanger.dto.query.OverhaulQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulViewDto;
import com.cnatii.mom.hanger.biz.OverhaulBiz;
import com.cnatii.mom.hanger.entity.Overhaul;
import com.cnatii.mom.hanger.mapper.OverhaulMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/overhaul")
public class OverhaulRemote {


    private final OverhaulBiz biz;

    @Autowired
    public OverhaulRemote(OverhaulBiz biz) {
        this.biz = biz;
    }

    /**
     * @describe 根据条件查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/queryList")
    List<OverhaulViewDto> queryList(@RequestBody OverhaulQueryDto queryDto) {
        List<Overhaul> overhauls = biz.queryList(queryDto);
        return OverhaulMapper.INSTANCE.entityList2ViewDtoList(overhauls);
    }

}
