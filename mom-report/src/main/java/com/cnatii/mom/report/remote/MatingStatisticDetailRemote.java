package com.cnatii.mom.report.remote;

import com.cnatii.mom.common.report.dto.add.MatingStatisticDetailAddDto;
import com.cnatii.mom.report.biz.MatingStatisticDetailBiz;
import com.cnatii.mom.report.service.MatingStatisticDetailService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 调度器
 *
 * @author zhuangwj
 * @date 2023/11/24
 */
@RestController
@RequestMapping("/remote/report_mating_statistic_detail")
public class MatingStatisticDetailRemote {
    @Resource
    private MatingStatisticDetailService service;
    /**
     * @param addList
     * @return
     */
    @PostMapping("/addOrUpdate")
    public Boolean addOrUpdate(@RequestBody List<MatingStatisticDetailAddDto> addList) {
        return service.addOrUpdate(addList);
    }

}
