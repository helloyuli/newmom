package com.cnatii.mom.data.remote;

import com.cnatii.mom.data.service.UniversalCodeRuleNumService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 单号生成 前端控制器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@RestController
@RequestMapping("/remote/data_universal_code_rule_num")
public class UniversalCodeRuleNumRemote {

    @Resource
    private UniversalCodeRuleNumService service;

    /**
     * 获取一般流水号
     *
     * @param code 流水的唯一标识符
     * @param num  流水号位数
     * @return general code
     */
    @GetMapping(value = "/generalCode")
    public String getGeneralCode(@RequestParam("code") String code, @RequestParam("num") int num) {
        return service.getGeneralCode(code, num);
    }

    /**
     * 获取编号
     *
     * @param code the code
     * @return the b code
     */
    @GetMapping(value = "/getCode")
    public String getCode(@RequestParam("code") String code) {
        return service.getCode(code);
    }

    /**
     * 批量获取指定数量的编号
     *
     * @param code the code
     * @param num  the num
     * @return the b codes
     */
    @GetMapping(value = "/getCodeList")
    public List<String> getCodeList(@RequestParam("code") String code,
                                    @RequestParam("num") int num) {
        return service.getCodeList(code, num);
    }
}
