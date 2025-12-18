package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.UniversalCodeRuleAddDto;
import com.cnatii.mom.common.data.dto.modify.UniversalCodeRuleModifyDto;
import com.cnatii.mom.common.data.dto.query.UniversalCodeRuleQueryDto;
import com.cnatii.mom.common.data.dto.view.UniversalCodeRuleViewDto;
import com.cnatii.mom.data.entity.UniversalCodeRule;
import com.cnatii.mom.data.vo.input.UniversalCodeRulePostVo;
import com.cnatii.mom.data.vo.input.UniversalCodeRulePutVo;
import com.cnatii.mom.data.vo.output.UniversalCodeRuleGetVo;
import com.cnatii.mom.data.vo.query.UniversalCodeRuleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 通用代码生成规则 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UniversalCodeRuleMapper {

    UniversalCodeRuleMapper INSTANCE = Mappers.getMapper(UniversalCodeRuleMapper.class);

    UniversalCodeRuleAddDto postVo2Dto(UniversalCodeRulePostVo source);

    UniversalCodeRule addDto2Entity(UniversalCodeRuleAddDto source);

    List<UniversalCodeRule> addDtoList2Entity(List<UniversalCodeRuleAddDto> source);

    UniversalCodeRuleModifyDto putVo2Dto(UniversalCodeRulePutVo source);

    UniversalCodeRule modifyDto2Entity(UniversalCodeRuleModifyDto source);

    UniversalCodeRuleQueryDto queryVo2Dto(UniversalCodeRuleQueryVo source);

    UniversalCodeRuleViewDto entity2ViewDto(UniversalCodeRule source);

    List<UniversalCodeRuleViewDto> entityList2ViewDtoList(List<UniversalCodeRule> source);

    UniversalCodeRuleGetVo entity2Vo(UniversalCodeRule source);

    List<UniversalCodeRuleGetVo> entityList2VoList(List<UniversalCodeRule> source);

    UniversalCodeRuleGetVo viewDto2Vo(UniversalCodeRuleViewDto source);

    List<UniversalCodeRuleGetVo> viewDtoList2Vo(List<UniversalCodeRuleViewDto> source);

    PageInfo<UniversalCodeRuleViewDto> entityPage2ViewPage(PageInfo<UniversalCodeRule> source);
}
