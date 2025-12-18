package com.cnatii.mom.data.remote;

import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.data.service.JumpYardService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/remote/jump-yard")
public class JumpYardRemote {

    @Resource
    private JumpYardService jumpYardService;


    @PostMapping(value = "/matchJumpYard")
    public DataJumpYardViewDto matchJumpYard(@RequestBody DataJumpYardQueryDto queryDto) {

        return jumpYardService.matchJumpYard(queryDto);
    }
}
