package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.third.service.ZZMesService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 赞助MES调度器
 *
 * @author zhuangwj
 * @date 2025/05/20
 */
@RestController
@RequestMapping("/remote/third/zzmes")
public class ZZMesRemote {
    @Resource
    private ZZMesService zzMesService;


    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    public List<ThirdZZMesPlanOrderDto> getOrderInfo(@RequestBody ThirdZZMesQueryOrderParam queryDto) {
        return zzMesService.getOrderInfo(queryDto);
    }

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getBom")
    public List<ThirdZZMesDevBomDto> getBom(@RequestBody ThirdZZMesQueryOrderParam queryDto) {
        return zzMesService.getBom(queryDto);
    }
}
