package com.cnatii.mom.resource.remote;


import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import com.cnatii.mom.resource.async.ResourceAsync;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author liyang
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/remote/third/api/log")
public class ThirdApiLogRemote {

    private final ResourceAsync resourceAsync;

    @PostMapping("/create")
    public String asyncSaveThirdLog(@RequestBody ThirdApiLogAddDto addDto) {
        resourceAsync.asyncSaveThirdLog(addDto);
        return "success";
    }

}
