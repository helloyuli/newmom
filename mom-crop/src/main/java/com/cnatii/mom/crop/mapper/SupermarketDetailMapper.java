package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketDetailAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketDetailModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketDetailQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketDetailViewDto;
import com.cnatii.mom.crop.entity.SupermarketDetail;
import com.cnatii.mom.crop.vo.input.SupermarketDetailPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketDetailPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketDetailGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片超市详情 转换器
 * </p>
 *
 * @author csy
 * @since 2023-11-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketDetailMapper {

    SupermarketDetailMapper INSTANCE = Mappers.getMapper(SupermarketDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketDetailAddDto }
     */
    CropSupermarketDetailAddDto postVo2Dto(SupermarketDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketDetail }
     */
    SupermarketDetail addDto2Entity(CropSupermarketDetailAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketDetail }>
     */
    List<SupermarketDetail> addDtoList2Entity(List<CropSupermarketDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketDetailModifyDto }
     */
    CropSupermarketDetailModifyDto putVo2Dto(SupermarketDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketDetail }
     */
    SupermarketDetail modifyDto2Entity(CropSupermarketDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketDetailQueryDto }
     */
    CropSupermarketDetailQueryDto queryVo2Dto(SupermarketDetailQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link CropSupermarketDetailViewDto }
     */
    CropSupermarketDetailViewDto entity2ViewDto(SupermarketDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropSupermarketDetailViewDto }>
     */
    List<CropSupermarketDetailViewDto> entityList2ViewDtoList(List<SupermarketDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SupermarketDetailGetVo }
     */
    SupermarketDetailGetVo entity2Vo(SupermarketDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketDetailGetVo }>
     */
    List<SupermarketDetailGetVo> entityList2VoList(List<SupermarketDetail> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SupermarketDetailGetVo }
     */
    SupermarketDetailGetVo viewDto2Vo(CropSupermarketDetailViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketDetailGetVo }>
     */
    List<SupermarketDetailGetVo> viewDtoList2Vo(List<CropSupermarketDetailViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropSupermarketDetailViewDto }>
     */
    PageInfo<CropSupermarketDetailViewDto> entityPage2ViewPage(PageInfo<SupermarketDetail> source);
}
