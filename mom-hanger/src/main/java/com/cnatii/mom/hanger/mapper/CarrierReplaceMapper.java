package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.CarrierReplaceAddDto;
import com.cnatii.mom.common.hanger.dto.modify.CarrierReplaceModifyDto;
import com.cnatii.mom.common.hanger.dto.query.CarrierReplaceQueryDto;
import com.cnatii.mom.common.hanger.dto.view.CarrierReplaceViewDto;
import com.cnatii.mom.hanger.entity.CarrierReplace;
import com.cnatii.mom.hanger.vo.input.CarrierReplacePostVo;
import com.cnatii.mom.hanger.vo.input.CarrierReplacePutVo;
import com.cnatii.mom.hanger.vo.output.CarrierReplaceGetVo;
import com.cnatii.mom.hanger.vo.query.CarrierReplaceQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 吊挂衣架更换表流水信息 转换器
 * </p>
 *
 * @author ZhangYu
 * @since 2024-04-18
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CarrierReplaceMapper {

    CarrierReplaceMapper INSTANCE = Mappers.getMapper(CarrierReplaceMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierReplaceAddDto }
     */
    CarrierReplaceAddDto postVo2Dto(CarrierReplacePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CarrierReplace }
     */
    CarrierReplace addDto2Entity(CarrierReplaceAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierReplace }>
     */
    List<CarrierReplace> addDtoList2Entity(List<CarrierReplaceAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierReplaceModifyDto }
     */
    CarrierReplaceModifyDto putVo2Dto(CarrierReplacePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CarrierReplace }
     */
    CarrierReplace modifyDto2Entity(CarrierReplaceModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CarrierReplaceQueryDto }
     */
    CarrierReplaceQueryDto queryVo2Dto(CarrierReplaceQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CarrierReplaceViewDto }
     */
    CarrierReplaceViewDto entity2ViewDto(CarrierReplace source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierReplaceViewDto }>
     */
    List<CarrierReplaceViewDto> entityList2ViewDtoList(List<CarrierReplace> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CarrierReplaceGetVo }
     */
    CarrierReplaceGetVo entity2Vo(CarrierReplace source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierReplaceGetVo }>
     */
    List<CarrierReplaceGetVo> entityList2VoList(List<CarrierReplace> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CarrierReplaceGetVo }
     */
    CarrierReplaceGetVo viewDto2Vo(CarrierReplaceViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierReplaceGetVo }>
     */
    List<CarrierReplaceGetVo> viewDtoList2Vo(List<CarrierReplaceViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CarrierReplaceViewDto }>
     */
    PageInfo<CarrierReplaceViewDto> entityPage2ViewPage(PageInfo<CarrierReplace> source);
}
