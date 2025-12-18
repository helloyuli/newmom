package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.HumanBillClientFallback;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 手工打菲 服务类
 * </p>
 *
 * @author csy
 * @since 2024-07-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hangerHumanBill", contextId = "HumanBillClient", fallback = HumanBillClientFallback.class)
public interface HumanBillClient {

    /**
     * 批量新增手工菲票
     *
     * @param humanBillAddDtos
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<HumanBillAddDto> humanBillAddDtos);

    /**
     * 查询手工菲票列表
     *
     * @param billQueryDto
     * @return
     */
    @PostMapping("/queryList")
    List<HumanBillViewDto> queryList(@RequestBody HumanBillQueryDto billQueryDto);


    /**
     * 删除手工菲票
     *
     * @param idList
     * @return
     */
    @PostMapping("/deleteBatch")
    Boolean deleteBatch(@RequestBody List<String> idList);
}
