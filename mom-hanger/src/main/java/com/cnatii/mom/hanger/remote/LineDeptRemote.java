package com.cnatii.mom.hanger.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.query.LineDeptQueryDto;
import com.cnatii.mom.common.hanger.dto.view.LineDeptViewDto;
import com.cnatii.mom.hanger.biz.LineDeptBiz;
import com.cnatii.mom.hanger.entity.LineDept;
import com.cnatii.mom.hanger.mapper.LineDeptMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/hanger_line_dept")
public class LineDeptRemote {


    private final LineDeptBiz biz;

    @Autowired
    public LineDeptRemote(LineDeptBiz biz) {
        this.biz = biz;
    }


    @PostMapping("/queryList")
    List<LineDeptViewDto> queryList(@RequestBody LineDeptQueryDto dto){
        List<LineDept> lineDepts = biz.queryList(dto);
        if (CollUtil.isEmpty(lineDepts)){
            return null;
        }
        return LineDeptMapper.INSTANCE.entityList2ViewDtoList(lineDepts);
    }

}
