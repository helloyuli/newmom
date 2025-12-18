
package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.cnatii.mom.wms.biz.InReceiptBiz;
import com.cnatii.mom.wms.entity.InReceipt;
import com.cnatii.mom.wms.mapper.InReceiptMapper;
import com.cnatii.mom.wms.service.InReceiptService;
import com.cnatii.mom.wms.service.OutReceiptService;
import com.github.pagehelper.PageInfo;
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
@RequestMapping("/remote/wms_in_receipt")
public class InReceiptRemote {

    @Resource
    private InReceiptBiz inReceiptBiz;
    @Resource
    private InReceiptService inReceiptService;


    @PostMapping("/queryList")
    public List<InReceiptViewDto> queryList(@RequestBody InReceiptQueryDto queryDto){

        List<InReceipt> inReceipts = inReceiptBiz.queryList(queryDto);
        if (CollUtil.isEmpty(inReceipts)){
            return Collections.emptyList();
        }
        return InReceiptMapper.INSTANCE.entityList2ViewDtoList(inReceipts);
    }

    @PostMapping("/page")

    PageInfo<InReceiptViewDto> queryInReceiptPage(@RequestBody InReceiptQueryDto queryInReceiptDto){
        return inReceiptService.queryInReceiptPage(queryInReceiptDto);
    }
}
