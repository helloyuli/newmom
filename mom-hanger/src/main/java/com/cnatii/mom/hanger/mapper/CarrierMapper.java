package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.HangerCarrierAddDto;
import com.cnatii.mom.common.hanger.dto.modify.HangerCarrierModifyDto;
import com.cnatii.mom.common.hanger.dto.query.HangerCarrierQueryDto;
import com.cnatii.mom.common.hanger.dto.view.HangerCarrierViewDto;
import com.cnatii.mom.common.hanger.dto.view.HangerNgCarrierViewDto;
import com.cnatii.mom.hanger.entity.Carrier;
import com.cnatii.mom.hanger.vo.input.CarrierPostVo;
import com.cnatii.mom.hanger.vo.input.CarrierPutVo;
import com.cnatii.mom.hanger.vo.output.CarrierGetVo;
import com.cnatii.mom.hanger.vo.output.NgCarrierGetVo;
import com.cnatii.mom.hanger.vo.query.CarrierQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import java.util.List;


/**
 * <p>
 * 吊挂衣架信息 转换器
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CarrierMapper {

    CarrierMapper INSTANCE = Mappers.getMapper(CarrierMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCarrierAddDto }
     */
    HangerCarrierAddDto postVo2Dto(CarrierPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Carrier }
     */
    Carrier addDto2Entity(HangerCarrierAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Carrier }>
     */
    List<Carrier> addDtoList2Entity(List<HangerCarrierAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCarrierModifyDto }
     */
    HangerCarrierModifyDto putVo2Dto(CarrierPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Carrier }
     */
    Carrier modifyDto2Entity(HangerCarrierModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link HangerCarrierQueryDto }
     */
    HangerCarrierQueryDto queryVo2Dto(CarrierQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link HangerCarrierViewDto }
     */
    HangerCarrierViewDto entity2ViewDto(Carrier source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link HangerCarrierViewDto }>
     */
    List<HangerCarrierViewDto> entityList2ViewDtoList(List<Carrier> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CarrierGetVo }
     */
    CarrierGetVo entity2Vo(Carrier source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierGetVo }>
     */
    List<CarrierGetVo> entityList2VoList(List<Carrier> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CarrierGetVo }
     */
    CarrierGetVo viewDto2Vo(HangerCarrierViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CarrierGetVo }>
     */
    List<CarrierGetVo> viewDtoList2Vo(List<HangerCarrierViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link HangerCarrierViewDto }>
     */
    PageInfo<HangerCarrierViewDto> entityPage2ViewPage(PageInfo<Carrier> source);
}
