package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.product.biz.InstructFormBiz;
import com.cnatii.mom.product.entity.InstructForm;
import com.cnatii.mom.product.mapper.InstructFormMapper;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @ClassName InstructFormRemote
 * @Description TODO
 * @Author fyname
 * @Date 2023-11-15 19:37
 * @Version 1.0
 */

@RestController
@RequestMapping("/remote/product_instruct_form")
public class InstructFormRemote {

    @Resource
    private InstructFormBiz instructFormBiz;

    /**
     * 1 被使用,0 未使用
     *
     * @param instructFormModifyDto
     * @return
     */
    @PostMapping("/updateUsed")
    public Boolean updateUsed(@RequestBody InstructFormModifyDto instructFormModifyDto) {
        Boolean up = instructFormBiz.update(instructFormModifyDto);
        return up;
    }

    /**
     * 根据条件查询工作指令单表 信息
     *
     * @param queryInstructFormDto 查询工作指令单表dto
     * @return 工作指令单表 信息
     */
    @PostMapping("/queryByModel")
    public InstructFormViewDto queryByModel(@RequestBody InstructFormQueryDto queryInstructFormDto) {
        InstructForm instructForm = instructFormBiz.queryByModel(queryInstructFormDto);
        return InstructFormMapper.INSTANCE.entity2ViewDto(instructForm);
    }
}
