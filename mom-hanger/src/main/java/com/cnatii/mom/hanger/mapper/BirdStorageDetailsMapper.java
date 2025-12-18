package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.BirdStorageDetailsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.BirdStorageDetailsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.BirdStorageDetailsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.BirdStorageDetailsViewDto;
import com.cnatii.mom.hanger.entity.BirdStorageDetails;
import com.cnatii.mom.hanger.vo.input.BirdStorageDetailsPostVo;
import com.cnatii.mom.hanger.vo.input.BirdStorageDetailsPutVo;
import com.cnatii.mom.hanger.vo.output.BirdStorageDetailsGetVo;
import com.cnatii.mom.hanger.vo.query.BirdStorageDetailsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 鸟勾存储站位库存明细(衣架级别) 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface BirdStorageDetailsMapper {

    BirdStorageDetailsMapper INSTANCE = Mappers.getMapper(BirdStorageDetailsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsAddDto }
     */
    BirdStorageDetailsAddDto postVo2Dto(BirdStorageDetailsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link BirdStorageDetails }
     */
    BirdStorageDetails addDto2Entity(BirdStorageDetailsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageDetails }>
     */
    List<BirdStorageDetails> addDtoList2Entity(List<BirdStorageDetailsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsModifyDto }
     */
    BirdStorageDetailsModifyDto putVo2Dto(BirdStorageDetailsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link BirdStorageDetails }
     */
    BirdStorageDetails modifyDto2Entity(BirdStorageDetailsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsQueryDto }
     */
    BirdStorageDetailsQueryDto queryVo2Dto(BirdStorageDetailsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsViewDto }
     */
    BirdStorageDetailsViewDto entity2ViewDto(BirdStorageDetails source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageDetailsViewDto }>
     */
    List<BirdStorageDetailsViewDto> entityList2ViewDtoList(List<BirdStorageDetails> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsGetVo }
     */
    BirdStorageDetailsGetVo entity2Vo(BirdStorageDetails source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageDetailsGetVo }>
     */
    List<BirdStorageDetailsGetVo> entityList2VoList(List<BirdStorageDetails> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link BirdStorageDetailsGetVo }
     */
    BirdStorageDetailsGetVo viewDto2Vo(BirdStorageDetailsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link BirdStorageDetailsGetVo }>
     */
    List<BirdStorageDetailsGetVo> viewDtoList2Vo(List<BirdStorageDetailsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link BirdStorageDetailsViewDto }>
     */
    PageInfo<BirdStorageDetailsViewDto> entityPage2ViewPage(PageInfo<BirdStorageDetails> source);
}
