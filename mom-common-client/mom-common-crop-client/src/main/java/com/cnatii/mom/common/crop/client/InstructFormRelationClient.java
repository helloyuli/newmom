package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructFormRelationClientFallback;
import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪床次报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/cropInstructFormRelation", contextId = "InstructFormRelationClient", fallback = InstructFormRelationClientFallback.class)
public interface InstructFormRelationClient {

    /**
     * 查询列表
     *
     * @param queryInstructFormRelationDto 查询指令表单关系dto
     * @return {@link List }<{@link InstructFormRelationViewDto }>
     */
    @PostMapping("/queryList")
    List<InstructFormRelationViewDto> queryList(@RequestBody InstructFormRelationQueryDto queryInstructFormRelationDto);

    /**
     * 添加批次
     *
     * @param addInstructFormRelationDtoList 将指令表单关系数据添加到列表
     * @return {@link Boolean }
     */
    @PostMapping("/addBatch")
    Boolean addBatch(@RequestBody List<InstructFormRelationAddDto> addInstructFormRelationDtoList);

}
