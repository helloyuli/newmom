package com.cnatii.mom.crop.remote;

import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.core.domain.model.LoginUser;
import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.cnatii.mom.common.json.utils.JsonUtils;
import com.cnatii.mom.common.satoken.utils.LoginHelper;
import com.cnatii.mom.crop.biz.InstructFormRelationBiz;
import com.cnatii.mom.crop.entity.InstructFormRelation;
import com.cnatii.mom.crop.mapper.InstructFormRelationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 裁剪指令单打印记录 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/cropInstructFormRelation")
public class InstructFormRelationRemote {

    private final InstructFormRelationBiz instructFormRelationBiz;

    @PostMapping("/queryList")
    public List<InstructFormRelationViewDto> queryList(@RequestBody InstructFormRelationQueryDto queryInstructFormRelationDto) {

        List<InstructFormRelation> list = instructFormRelationBiz.queryList(queryInstructFormRelationDto);
        if (CollectionUtil.isEmpty(list)) {
            return null;
        }
        return InstructFormRelationMapper.INSTANCE.entityList2ViewDtoList(list);
    }

    @PostMapping("/addBatch")
    public Boolean addBatch(@RequestBody List<InstructFormRelationAddDto> addInstructFormRelationDtoList) {
        LoginUser user = LoginHelper.getLoginUser();
        log.error(JsonUtils.toJsonString(user));
        String abc = LoginHelper.getTenantId();
        log.error(abc);
        return instructFormRelationBiz.batchAdd(addInstructFormRelationDtoList);
    }



}
