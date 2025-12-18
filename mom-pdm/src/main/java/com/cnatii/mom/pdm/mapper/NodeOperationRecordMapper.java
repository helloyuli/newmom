package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.NodeOperationRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.NodeOperationRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.NodeOperationRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.NodeOperationRecordViewDto;
import com.cnatii.mom.pdm.entity.NodeOperationRecord;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPostVo;
import com.cnatii.mom.pdm.vo.input.NodeOperationRecordPutVo;
import com.cnatii.mom.pdm.vo.output.NodeOperationRecordGetVo;
import com.cnatii.mom.pdm.vo.query.NodeOperationRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 打样任务-色组节点操作记录 转换器
 * </p>
 *
 * @author lfh
 * @since 2025-02-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface NodeOperationRecordMapper {

    NodeOperationRecordMapper INSTANCE = Mappers.getMapper(NodeOperationRecordMapper.class);

    NodeOperationRecordAddDto postVo2Dto(NodeOperationRecordPostVo source);

    NodeOperationRecord addDto2Entity(NodeOperationRecordAddDto source);

    List<NodeOperationRecord> addDtoList2Entity(List<NodeOperationRecordAddDto> source);

    NodeOperationRecordModifyDto putVo2Dto(NodeOperationRecordPutVo source);

    NodeOperationRecord modifyDto2Entity(NodeOperationRecordModifyDto source);

    NodeOperationRecordQueryDto queryVo2Dto(NodeOperationRecordQueryVo source);

    NodeOperationRecordViewDto entity2ViewDto(NodeOperationRecord source);

    List<NodeOperationRecordViewDto> entityList2ViewDtoList(List<NodeOperationRecord> source);

    NodeOperationRecordGetVo entity2Vo(NodeOperationRecord source);

    List<NodeOperationRecordGetVo> entityList2VoList(List<NodeOperationRecord> source);

    NodeOperationRecordGetVo viewDto2Vo(NodeOperationRecordViewDto source);

    List<NodeOperationRecordGetVo> viewDtoList2Vo(List<NodeOperationRecordViewDto> source);

    PageInfo<NodeOperationRecordViewDto> entityPage2ViewPage(PageInfo<NodeOperationRecord> source);
}
