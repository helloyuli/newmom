package com.cnatii.mom.pdm.mapper;

import com.cnatii.mom.common.pdm.dto.add.ModelMessageRecordAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelMessageRecordModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageRecordQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageRecordViewDto;
import com.cnatii.mom.pdm.entity.ModelMessageRecord;
import com.cnatii.mom.pdm.vo.input.ModelMessageRecordPostVo;
import com.cnatii.mom.pdm.vo.input.ModelMessageRecordPutVo;
import com.cnatii.mom.pdm.vo.output.ModelMessageRecordGetVo;
import com.cnatii.mom.pdm.vo.query.ModelMessageRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 款式消息记录表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface ModelMessageRecordMapper {

    ModelMessageRecordMapper INSTANCE = Mappers.getMapper(ModelMessageRecordMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link ModelMessageRecordAddDto }
     */
    ModelMessageRecordAddDto postVo2Dto(ModelMessageRecordPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link ModelMessageRecord }
     */
    ModelMessageRecord addDto2Entity(ModelMessageRecordAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link ModelMessageRecord }>
     */
    List<ModelMessageRecord> addDtoList2Entity(List<ModelMessageRecordAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link ModelMessageRecordModifyDto }
     */
    ModelMessageRecordModifyDto putVo2Dto(ModelMessageRecordPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link ModelMessageRecord }
     */
    ModelMessageRecord modifyDto2Entity(ModelMessageRecordModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link ModelMessageRecordQueryDto }
     */
    ModelMessageRecordQueryDto queryVo2Dto(ModelMessageRecordQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link ModelMessageRecordViewDto }
     */
    ModelMessageRecordViewDto entity2ViewDto(ModelMessageRecord source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelMessageRecordViewDto }>
     */
    List<ModelMessageRecordViewDto> entityList2ViewDtoList(List<ModelMessageRecord> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link ModelMessageRecordGetVo }
     */
    ModelMessageRecordGetVo entity2Vo(ModelMessageRecord source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelMessageRecordGetVo }>
     */
    List<ModelMessageRecordGetVo> entityList2VoList(List<ModelMessageRecord> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link ModelMessageRecordGetVo }
     */
    ModelMessageRecordGetVo viewDto2Vo(ModelMessageRecordViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link ModelMessageRecordGetVo }>
     */
    List<ModelMessageRecordGetVo> viewDtoList2Vo(List<ModelMessageRecordViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link ModelMessageRecordViewDto }>
     */
    PageInfo<ModelMessageRecordViewDto> entityPage2ViewPage(PageInfo<ModelMessageRecord> source);
}
