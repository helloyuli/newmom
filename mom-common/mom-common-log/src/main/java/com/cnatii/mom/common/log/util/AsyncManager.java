package com.cnatii.mom.common.log.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.TimerTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 异步任务管理器
 *
 * @author ruoyi
 */
@Component
public class AsyncManager {

	/**
	 * 操作延迟10毫秒
	 */
	private static final int OPERATE_DELAY_TIME = 10;

	/**
	 * 异步操作任务调度线程池
	 */
	@Autowired
	private ScheduledExecutorService scheduledExecutorService;

	/**
	 * 执行任务
	 * @param task 任务
	 */
	public void execute(TimerTask task) {
		scheduledExecutorService.schedule(task, OPERATE_DELAY_TIME, TimeUnit.MILLISECONDS);
	}

	/**
	 * 停止任务线程池
	 */
	public void shutdown() {
		Threads.shutdownAndAwaitTermination(scheduledExecutorService);
	}

}
