package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.add.StorageTaskAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 存储杆呼叫任务主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
public interface StorageTaskService {
	
	void storageTaskTiredCarrierAllocation();

    /**
     * 出库方案页面方案设置保存存储呼叫任务主表
     * @param addDto
     * @return
     */
    Boolean add(StorageTaskAddDto addDto);

    /**
     * 出库方案查询历史呼叫任务数据列表信息
     * @param queryStorageTaskDto
     * @return
     */
    PageInfo<StorageTaskViewDto> queryStorageTaskModel(StorageTaskQueryDto queryStorageTaskDto);
}
