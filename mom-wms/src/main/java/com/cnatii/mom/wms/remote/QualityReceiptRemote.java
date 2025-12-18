package com.cnatii.mom.wms.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.biz.DeliveryReceiptBiz;
import com.cnatii.mom.wms.biz.QualityReceiptBiz;
import com.cnatii.mom.wms.entity.DeliveryReceipt;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.mapper.DeliveryReceiptMapper;
import com.cnatii.mom.wms.mapper.QualityReceiptMapper;
import com.cnatii.mom.wms.service.DeliveryReceiptService;
import com.cnatii.mom.wms.service.QualityReceiptService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName DeliveryReceiptRemote
 * @Description
 * @Author lfh
 * @Date 2024-06-04 10:33
 * @Version 1.0
 */
@Slf4j
@RestController
@RequestMapping("/remote/wms_quality_receipt")
public class QualityReceiptRemote {

    @Resource
    private QualityReceiptService qualityReceiptService;

    @PostMapping("/queryList")
    public List<QualityReceiptViewDto> queryList(@RequestBody QualityReceiptQueryDto queryDto) {
        return qualityReceiptService.queryList(queryDto);

    }

}
