package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBusinessPieceViewDto;
import com.cnatii.mom.data.entity.BusinessPiece;
import com.cnatii.mom.data.vo.input.BusinessPiecePostVo;
import com.cnatii.mom.data.vo.input.BusinessPiecePutVo;
import com.cnatii.mom.data.vo.output.BusinessPieceGetVo;
import com.cnatii.mom.data.vo.query.BusinessPieceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 业务板块库 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BusinessPieceMapper {

    BusinessPieceMapper INSTANCE = Mappers.getMapper(BusinessPieceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataBusinessPieceAddDto }
     */
    DataBusinessPieceAddDto postVo2Dto(BusinessPiecePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BusinessPiece }
     */
    BusinessPiece addDto2Entity(DataBusinessPieceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BusinessPiece }>
     */
    List<BusinessPiece> addDtoList2Entity(List<DataBusinessPieceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataBusinessPieceModifyDto }
     */
    DataBusinessPieceModifyDto putVo2Dto(BusinessPiecePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BusinessPiece }
     */
    BusinessPiece modifyDto2Entity(DataBusinessPieceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataBusinessPieceQueryDto }
     */
    DataBusinessPieceQueryDto queryVo2Dto(BusinessPieceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataBusinessPieceViewDto }
     */
    DataBusinessPieceViewDto entity2ViewDto(BusinessPiece source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataBusinessPieceViewDto }>
     */
    List<DataBusinessPieceViewDto> entityList2ViewDtoList(List<BusinessPiece> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BusinessPieceGetVo }
     */
    BusinessPieceGetVo entity2Vo(BusinessPiece source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BusinessPieceGetVo }>
     */
    List<BusinessPieceGetVo> entityList2VoList(List<BusinessPiece> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BusinessPieceGetVo }
     */
    BusinessPieceGetVo viewDto2Vo(DataBusinessPieceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BusinessPieceGetVo }>
     */
    List<BusinessPieceGetVo> viewDtoList2Vo(List<DataBusinessPieceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataBusinessPieceViewDto }>
     */
    PageInfo<DataBusinessPieceViewDto> entityPage2ViewPage(PageInfo<BusinessPiece> source);
}
