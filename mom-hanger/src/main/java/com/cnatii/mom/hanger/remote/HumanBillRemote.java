package com.cnatii.mom.hanger.remote;


import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.hanger.dto.add.HumanBillAddDto;
import com.cnatii.mom.common.hanger.dto.query.HumanBillQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HumanBillViewDto;
import com.cnatii.mom.hanger.biz.HumanBillBiz;
import com.cnatii.mom.hanger.entity.HumanBill;
import com.cnatii.mom.hanger.mapper.HumanBillMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@Slf4j
@RequestMapping("/remote/hangerHumanBill")
public class HumanBillRemote {

    private final HumanBillBiz biz;

    public HumanBillRemote(HumanBillBiz biz) {
        this.biz = biz;
    }

    /**
     * 批量新增手工菲票
     * @param humanBillAddDtos
     * @return
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<HumanBillAddDto> humanBillAddDtos){

        //批量新增手工菲票
        return biz.batchAdd(humanBillAddDtos);
    }


    /**
     * 查询手工菲票列表
     * @param billQueryDto
     * @return
     */
    @PostMapping("/queryList")
    List<HumanBillViewDto> queryList(@RequestBody HumanBillQueryDto billQueryDto){
        List<HumanBill> humanBills = biz.queryList(billQueryDto);
        if (CollUtil.isEmpty(humanBills)) {
            return new ArrayList<>();
        }

        return HumanBillMapper.INSTANCE.entityList2ViewDtoList(humanBills);
    }


    /**
     * 删除手工菲票
     * @param idList
     * @return
     */
    @PostMapping("/deleteBatch")
    Boolean deleteBatch(@RequestBody List<String> idList){
        return biz.removeBatchByIds(idList);
    }
}
