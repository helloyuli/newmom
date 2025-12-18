package com.cnatii.mom.system.remote;

import com.cnatii.mom.common.system.dto.add.SystemWorkAddDto;
import com.cnatii.mom.system.service.UserLoginDailyService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户登录使用报表
 *
 * @author zhuangwj
 * @date 2023/12/23
 */
@RestController
@Slf4j
@RequestMapping("/remote/userLoginDaily")
public class UserLoginDailyRemote {

    @Resource
    private UserLoginDailyService service;

    /**
     * @param addDto
     * @return
     */
    @PostMapping("/init")
    void init(@RequestBody SystemWorkAddDto addDto) {
        service.init(addDto);
    }
}
