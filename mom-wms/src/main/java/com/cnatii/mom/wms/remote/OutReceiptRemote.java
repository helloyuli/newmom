
package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutInReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.OutInReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.OutReceiptBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.OutReceipt;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.mapper.OutReceiptMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.service.OutReceiptService;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import java.util.Collections;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * 类名称：OutReceiptRemote
 * <p>
 * 描述：出库单 远程调用接口
 * 创建人: lifuhao
 * 创建时间: 2024/07/29 21:55:58
 */
@Slf4j
@RestController
@RequestMapping("/remote/wms_out_receipt")
public class OutReceiptRemote {

    @Resource
    private OutReceiptService outReceiptService;

    @Resource
    private OutReceiptBiz outReceiptBiz;


    /**
     * 自动出库 定时任务
     *
     * @author lifuhao
     * @date 2024/07/29 21:53:23
     */
    @PostMapping("/outReceiptScheduledTasks")
    public void outReceiptScheduledTasks() {
        outReceiptService.outReceiptScheduledTasks();
    }

    /**
     * 查询不初始化的数据
     * @param queryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<OutReceiptViewDto> queryList(@RequestBody OutReceiptQueryDto queryDto) {

        List<OutReceipt> outReceipts = outReceiptBiz.queryList(queryDto);
        if (CollUtil.isEmpty(outReceipts)){
            return Collections.emptyList();
        }
        return OutReceiptMapper.INSTANCE.entityList2ViewDtoList(outReceipts);

    }


    @PostMapping("/page")
    PageInfo<OutReceiptViewDto> queryOutReceiptPage(@RequestBody OutReceiptQueryDto queryOutReceiptDto){
        return outReceiptService.queryOutReceiptPage(queryOutReceiptDto);
    }

}
