package com.cnatii.mom.third.remote;

import com.cnatii.mom.third.service.TaHangerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 同安圣瑞斯吊挂接口
 *
 * @author csy
 * @date 2025/12/09
 */
@RestController
@RequestMapping("/remote/third/taHanger")
public class TaHangerRemote {
    private final TaHangerService taHangerService;

    @Autowired
    public TaHangerRemote(TaHangerService taHangerService) {
        this.taHangerService = taHangerService;
    }

    /**
     * 新增制单信息
     *
     * @param paramMap 新增制单信息
     * @return Boolean
     */
    @PostMapping("/addMom")
    public Boolean addMom(Map<String, Object> paramMap) {
        return taHangerService.addMom(paramMap);
    }
}
