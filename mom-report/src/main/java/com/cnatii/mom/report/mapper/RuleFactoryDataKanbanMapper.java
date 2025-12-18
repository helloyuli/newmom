package com.cnatii.mom.report.mapper;

import com.cnatii.mom.common.report.dto.add.RuleFactoryDataKanbanAddDto;
import com.cnatii.mom.common.report.dto.modify.RuleFactoryDataKanbanModifyDto;
import com.cnatii.mom.common.report.dto.query.RuleFactoryDataKanbanQueryDto;
import com.cnatii.mom.common.report.dto.view.RuleFactoryDataKanbanViewDto;
import com.cnatii.mom.report.entity.RuleFactoryDataKanban;
import com.cnatii.mom.report.vo.input.RuleFactoryDataKanbanPostVo;
import com.cnatii.mom.report.vo.input.RuleFactoryDataKanbanPutVo;
import com.cnatii.mom.report.vo.output.RuleFactoryDataKanbanGetVo;
import com.cnatii.mom.report.vo.query.RuleFactoryDataKanbanQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工厂数据看板规则 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-09-06
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RuleFactoryDataKanbanMapper {

    RuleFactoryDataKanbanMapper INSTANCE = Mappers.getMapper(RuleFactoryDataKanbanMapper.class);

    RuleFactoryDataKanbanAddDto postVo2Dto(RuleFactoryDataKanbanPostVo source);

    RuleFactoryDataKanban addDto2Entity(RuleFactoryDataKanbanAddDto source);

    List<RuleFactoryDataKanban> addDtoList2Entity(List<RuleFactoryDataKanbanAddDto> source);

    RuleFactoryDataKanbanModifyDto putVo2Dto(RuleFactoryDataKanbanPutVo source);

    RuleFactoryDataKanban modifyDto2Entity(RuleFactoryDataKanbanModifyDto source);

    RuleFactoryDataKanbanQueryDto queryVo2Dto(RuleFactoryDataKanbanQueryVo source);

    RuleFactoryDataKanbanViewDto entity2ViewDto(RuleFactoryDataKanban source);

    List<RuleFactoryDataKanbanViewDto> entityList2ViewDtoList(List<RuleFactoryDataKanban> source);

    RuleFactoryDataKanbanGetVo entity2Vo(RuleFactoryDataKanban source);

    List<RuleFactoryDataKanbanGetVo> entityList2VoList(List<RuleFactoryDataKanban> source);

    RuleFactoryDataKanbanGetVo viewDto2Vo(RuleFactoryDataKanbanViewDto source);

    List<RuleFactoryDataKanbanGetVo> viewDtoList2Vo(List<RuleFactoryDataKanbanViewDto> source);

    PageInfo<RuleFactoryDataKanbanViewDto> entityPage2ViewPage(PageInfo<RuleFactoryDataKanban> source);
}
