package com.cnatii.mom.hanger.remote;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cnatii.mom.hanger.service.StorageTaskService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/remote/hanger_storage_task")
public class StorageCallTaskRemote {
	
	private final StorageTaskService service;
	
	@Autowired
	public StorageCallTaskRemote(StorageTaskService service){
		this.service = service;
	}
	
    /**
     * @describe 根据状态查询
     * @author sxm
     * @date 2023/12/29 16:47
     **/
    @PostMapping("/storageTaskTiredCarrierAllocation")
    void storageTaskTiredCarrierAllocation() {
    	service.storageTaskTiredCarrierAllocation();
    }

}
