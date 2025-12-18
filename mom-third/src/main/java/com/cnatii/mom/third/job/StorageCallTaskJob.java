package com.cnatii.mom.third.job;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.cnatii.mom.common.core.utils.CommonDateUtils;
import com.cnatii.mom.common.hanger.client.StorageTaskClient;
import com.xxl.job.core.handler.annotation.XxlJob;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;

/**
 * @author zhangyu
 * @describe 空中物流存储杆批次出仓定时任务
 * @date 2023/12/29 16:34
 */
@Component
@Slf4j
public class StorageCallTaskJob {
	
	@Resource
	StorageTaskClient storageTaskClient;
	
    @XxlJob("storageCallTaskJobHandler")
    public void storageCallTaskJobHandler() {
    	log.info("空中物流出仓执行任务启动："+CommonDateUtils.parseDateToStr(CommonDateUtils.YYYY_MM_DD_HH_MM_SS, LocalDateTime.now()));
    	storageTaskClient.storageTaskTiredCarrierAllocation();
    }

}
