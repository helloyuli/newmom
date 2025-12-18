package com.cnatii.mom.resource.async;

import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import com.cnatii.mom.resource.es.biz.ThirdApiLogBiz;
import com.cnatii.mom.resource.es.mapper.ThirdApiLogMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * 异步方法类
 *
 * @author liyang
 */
@RequiredArgsConstructor
@Component
@Slf4j
public class ResourceAsync {


    private final ThirdApiLogBiz thirdApiLogBiz;

    /**
     * 异步保存三方api日志
     *
     * @param addDto
     */
    @Async("asyncTaskExecutor")
    public void asyncSaveThirdLog(ThirdApiLogAddDto addDto) {
        thirdApiLogBiz.insert(ThirdApiLogMapper.INSTANCE.addDto2Entity(addDto));
    }

}
