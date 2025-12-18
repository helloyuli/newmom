package com.cnatii.mom.hanger.remote;

import com.cnatii.mom.hanger.service.TAHangerService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

/**
 * <p>
 * 同安吊挂产量明细 远程接口
 * </p>
 *
 * @author zhuangwj
 * @since 2025-12-11
 */
@RestController
@Slf4j
@RequestMapping("/remote/taHanger")
public class TaHangerRemote {

    @Resource
    private TAHangerService taHangerService;

    /**
     * 批量汇总产量明细数据到MySQL（YieldDay和YieldHour）
     * 从ES查询数据并汇总
     *
     * @param preLastId 最后一条记录ID
     * @return 是否成功
     */
    @PostMapping("/batchSummarizeWorkDetail")
    public Integer batchSummarizeWorkDetail(@RequestBody int preLastId) throws IOException {
        return taHangerService.batchSummarizeWorkDetail(preLastId);
    }

}

