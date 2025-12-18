package com.cnatii.mom.resource.controller;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.resource.es.biz.ThirdApiLogBiz;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Objects;

@RequiredArgsConstructor
@RestController
@RequestMapping("/es")
public class EsController {

    private final ThirdApiLogBiz thirdApiLogBiz;

    @PostMapping("/thirdApiLog")
    public RestResult selectList(@RequestBody Map<String, Object> map) {
        Integer page = (Integer) map.get("page");
        Integer size = (Integer) map.get("size");
        String keyword = (String) map.get("keyword");
        String requestUrl = (String) map.get("requestUrl");
        if (Objects.isNull(page)) {
            page = 1;
        }
        if (Objects.isNull(size)) {
            size = 10;
        }
        return RestResult.success(thirdApiLogBiz.selectList(page, size, keyword, requestUrl));
    }


    @GetMapping("/thirdApiLog/size")
    public RestResult selectListSize(Integer size) {
        if (size == null) {
            size = 10;
        }
        return RestResult.success(thirdApiLogBiz.selectListSize(size));
    }
}
