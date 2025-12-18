package com.cnatii.mom.data.service;

import com.cnatii.mom.common.data.dto.add.JumpYardAddDto;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import com.cnatii.mom.data.vo.input.JumpYardPutVo;
import com.cnatii.mom.data.vo.input.JumpYardSettingPostVo;
import com.cnatii.mom.data.vo.output.JumpYardGetVo;
import com.cnatii.mom.data.vo.output.JumpYardSettingGetVo;
import jakarta.validation.Valid;

/**
 * <p>
 * 跳码配置主表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-08-05
 */
public interface JumpYardService {

    Boolean saveYard(JumpYardAddDto postJumpYardVo);

    Boolean deleteYard(String id);

    Boolean updateYard(JumpYardPutVo putJumpYardVo);

    Boolean settingSave(@Valid JumpYardSettingPostVo settingSaveVo);

    JumpYardGetVo queryYardDById(String id);

    JumpYardSettingGetVo settingQuery(String jumpYardId);

    DataJumpYardViewDto matchJumpYard(DataJumpYardQueryDto queryDto);
}
