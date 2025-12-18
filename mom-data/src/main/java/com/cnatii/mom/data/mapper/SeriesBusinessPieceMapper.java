package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataSeriesBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataSeriesBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataSeriesBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataSeriesBusinessPieceViewDto;
import com.cnatii.mom.data.entity.SeriesBusinessPiece;
import com.cnatii.mom.data.vo.input.SeriesBusinessPiecePostVo;
import com.cnatii.mom.data.vo.input.SeriesBusinessPiecePutVo;
import com.cnatii.mom.data.vo.output.SeriesBusinessPieceGetVo;
import com.cnatii.mom.data.vo.query.SeriesBusinessPieceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 系列业务板块关联表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SeriesBusinessPieceMapper {

    SeriesBusinessPieceMapper INSTANCE = Mappers.getMapper(SeriesBusinessPieceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesBusinessPieceAddDto }
     */
    DataSeriesBusinessPieceAddDto postVo2Dto(SeriesBusinessPiecePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SeriesBusinessPiece }
     */
    SeriesBusinessPiece addDto2Entity(DataSeriesBusinessPieceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SeriesBusinessPiece }>
     */
    List<SeriesBusinessPiece> addDtoList2Entity(List<DataSeriesBusinessPieceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesBusinessPieceModifyDto }
     */
    DataSeriesBusinessPieceModifyDto putVo2Dto(SeriesBusinessPiecePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SeriesBusinessPiece }
     */
    SeriesBusinessPiece modifyDto2Entity(DataSeriesBusinessPieceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataSeriesBusinessPieceQueryDto }
     */
    DataSeriesBusinessPieceQueryDto queryVo2Dto(SeriesBusinessPieceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataSeriesBusinessPieceViewDto }
     */
    DataSeriesBusinessPieceViewDto entity2ViewDto(SeriesBusinessPiece source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataSeriesBusinessPieceViewDto }>
     */
    List<DataSeriesBusinessPieceViewDto> entityList2ViewDtoList(List<SeriesBusinessPiece> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SeriesBusinessPieceGetVo }
     */
    SeriesBusinessPieceGetVo entity2Vo(SeriesBusinessPiece source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeriesBusinessPieceGetVo }>
     */
    List<SeriesBusinessPieceGetVo> entityList2VoList(List<SeriesBusinessPiece> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SeriesBusinessPieceGetVo }
     */
    SeriesBusinessPieceGetVo viewDto2Vo(DataSeriesBusinessPieceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SeriesBusinessPieceGetVo }>
     */
    List<SeriesBusinessPieceGetVo> viewDtoList2Vo(List<DataSeriesBusinessPieceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataSeriesBusinessPieceViewDto }>
     */
    PageInfo<DataSeriesBusinessPieceViewDto> entityPage2ViewPage(PageInfo<SeriesBusinessPiece> source);
}
