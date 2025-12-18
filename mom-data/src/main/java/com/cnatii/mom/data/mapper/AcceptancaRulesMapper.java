package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.AcceptancaRulesAddDto;
import com.cnatii.mom.common.data.dto.modify.AcceptancaRulesModifyDto;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import com.cnatii.mom.data.entity.AcceptancaRules;
import com.cnatii.mom.data.vo.input.AcceptancaRulesPostVo;
import com.cnatii.mom.data.vo.input.AcceptancaRulesPutVo;
import com.cnatii.mom.data.vo.output.AcceptancaRulesGetVo;
import com.cnatii.mom.data.vo.query.AcceptancaRulesQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 仓储允收规则 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AcceptancaRulesMapper {

    AcceptancaRulesMapper INSTANCE = Mappers.getMapper(AcceptancaRulesMapper.class);

    AcceptancaRulesAddDto postVo2Dto(AcceptancaRulesPostVo source);

    AcceptancaRules addDto2Entity(AcceptancaRulesAddDto source);

    List<AcceptancaRules> addDtoList2Entity(List<AcceptancaRulesAddDto> source);

    AcceptancaRulesModifyDto putVo2Dto(AcceptancaRulesPutVo source);

    AcceptancaRules modifyDto2Entity(AcceptancaRulesModifyDto source);

    AcceptancaRulesAddDto modifyDto2Dto(AcceptancaRulesModifyDto source);

    AcceptancaRulesQueryDto queryVo2Dto(AcceptancaRulesQueryVo source);

    AcceptancaRulesViewDto entity2ViewDto(AcceptancaRules source);

    List<AcceptancaRulesViewDto> entityList2ViewDtoList(List<AcceptancaRules> source);

    AcceptancaRulesGetVo entity2Vo(AcceptancaRules source);

    List<AcceptancaRulesGetVo> entityList2VoList(List<AcceptancaRules> source);

    AcceptancaRulesGetVo viewDto2Vo(AcceptancaRulesViewDto source);

    List<AcceptancaRulesGetVo> viewDtoList2Vo(List<AcceptancaRulesViewDto> source);

    PageInfo<AcceptancaRulesViewDto> entityPage2ViewPage(PageInfo<AcceptancaRules> source);
}
