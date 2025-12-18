package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropSupermarketCarAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropSupermarketCarModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropSupermarketCarQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropSupermarketCarViewDto;
import com.cnatii.mom.crop.entity.SupermarketCar;
import com.cnatii.mom.crop.vo.input.SupermarketCarPostVo;
import com.cnatii.mom.crop.vo.input.SupermarketCarPutVo;
import com.cnatii.mom.crop.vo.output.SupermarketCarGetVo;
import com.cnatii.mom.crop.vo.query.SupermarketCarQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁片车管理 转换器
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SupermarketCarMapper {

    SupermarketCarMapper INSTANCE = Mappers.getMapper(SupermarketCarMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketCarAddDto }
     */
    CropSupermarketCarAddDto postVo2Dto(SupermarketCarPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketCar }
     */
    SupermarketCar addDto2Entity(CropSupermarketCarAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketCar }>
     */
    List<SupermarketCar> addDtoList2Entity(List<CropSupermarketCarAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketCarModifyDto }
     */
    CropSupermarketCarModifyDto putVo2Dto(SupermarketCarPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SupermarketCar }
     */
    SupermarketCar modifyDto2Entity(CropSupermarketCarModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropSupermarketCarQueryDto }
     */
    CropSupermarketCarQueryDto queryVo2Dto(SupermarketCarQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link CropSupermarketCarViewDto }
     */
    CropSupermarketCarViewDto entity2ViewDto(SupermarketCar source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CropSupermarketCarViewDto }>
     */
    List<CropSupermarketCarViewDto> entityList2ViewDtoList(List<SupermarketCar> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SupermarketCarGetVo }
     */
    SupermarketCarGetVo entity2Vo(SupermarketCar source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketCarGetVo }>
     */
    List<SupermarketCarGetVo> entityList2VoList(List<SupermarketCar> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link SupermarketCarGetVo }
     */
    SupermarketCarGetVo viewDto2Vo(CropSupermarketCarViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SupermarketCarGetVo }>
     */
    List<SupermarketCarGetVo> viewDtoList2Vo(List<CropSupermarketCarViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropSupermarketCarViewDto }>
     */
    PageInfo<CropSupermarketCarViewDto> entityPage2ViewPage(PageInfo<SupermarketCar> source);
}
