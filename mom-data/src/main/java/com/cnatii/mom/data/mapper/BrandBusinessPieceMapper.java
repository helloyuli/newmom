package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataBrandBusinessPieceAddDto;
import com.cnatii.mom.common.data.dto.modify.DataBrandBusinessPieceModifyDto;
import com.cnatii.mom.common.data.dto.query.DataBrandBusinessPieceQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandBusinessPieceViewDto;
import com.cnatii.mom.data.entity.BrandBusinessPiece;
import com.cnatii.mom.data.vo.input.BrandBusinessPiecePostVo;
import com.cnatii.mom.data.vo.input.BrandBusinessPiecePutVo;
import com.cnatii.mom.data.vo.output.BrandBusinessPieceGetVo;
import com.cnatii.mom.data.vo.query.BrandBusinessPieceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 业务板块品牌关联表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BrandBusinessPieceMapper {

    BrandBusinessPieceMapper INSTANCE = Mappers.getMapper(BrandBusinessPieceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandBusinessPieceAddDto }
     */
    DataBrandBusinessPieceAddDto postVo2Dto(BrandBusinessPiecePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BrandBusinessPiece }
     */
    BrandBusinessPiece addDto2Entity(DataBrandBusinessPieceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BrandBusinessPiece }>
     */
    List<BrandBusinessPiece> addDtoList2Entity(List<DataBrandBusinessPieceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandBusinessPieceModifyDto }
     */
    DataBrandBusinessPieceModifyDto putVo2Dto(BrandBusinessPiecePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BrandBusinessPiece }
     */
    BrandBusinessPiece modifyDto2Entity(DataBrandBusinessPieceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataBrandBusinessPieceQueryDto }
     */
    DataBrandBusinessPieceQueryDto queryVo2Dto(BrandBusinessPieceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataBrandBusinessPieceViewDto }
     */
    DataBrandBusinessPieceViewDto entity2ViewDto(BrandBusinessPiece source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataBrandBusinessPieceViewDto }>
     */
    List<DataBrandBusinessPieceViewDto> entityList2ViewDtoList(List<BrandBusinessPiece> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BrandBusinessPieceGetVo }
     */
    BrandBusinessPieceGetVo entity2Vo(BrandBusinessPiece source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BrandBusinessPieceGetVo }>
     */
    List<BrandBusinessPieceGetVo> entityList2VoList(List<BrandBusinessPiece> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BrandBusinessPieceGetVo }
     */
    BrandBusinessPieceGetVo viewDto2Vo(DataBrandBusinessPieceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BrandBusinessPieceGetVo }>
     */
    List<BrandBusinessPieceGetVo> viewDtoList2Vo(List<DataBrandBusinessPieceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataBrandBusinessPieceViewDto }>
     */
    PageInfo<DataBrandBusinessPieceViewDto> entityPage2ViewPage(PageInfo<BrandBusinessPiece> source);
}
