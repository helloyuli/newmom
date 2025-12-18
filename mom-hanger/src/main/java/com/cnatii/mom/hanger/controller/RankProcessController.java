package com.cnatii.mom.hanger.controller;

import com.cnatii.mom.hanger.service.RankProcessService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 人机排位工序表 前端控制器
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@Slf4j
@RestController
@Validated
@RequestMapping("/rankProcess")
@Tag(name = "人机排位工序表")
public class RankProcessController {

    private final RankProcessService service;

    @Autowired(required = false)
    public RankProcessController(RankProcessService service) {
        this.service = service;
    }


}
