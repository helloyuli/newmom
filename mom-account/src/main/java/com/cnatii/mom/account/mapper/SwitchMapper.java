package com.cnatii.mom.account.mapper;

import com.cnatii.mom.common.account.dto.add.SwitchAddDto;
import com.cnatii.mom.common.account.dto.modify.SwitchModifyDto;
import com.cnatii.mom.common.account.dto.query.SwitchQueryDto;
import com.cnatii.mom.common.account.dto.view.SwitchViewDto;
import com.cnatii.mom.account.entity.Switch;
import com.cnatii.mom.account.vo.input.SwitchPostVo;
import com.cnatii.mom.account.vo.input.SwitchPutVo;
import com.cnatii.mom.account.vo.output.SwitchGetVo;
import com.cnatii.mom.account.vo.query.SwitchQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 功能开关表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-03-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SwitchMapper {

    SwitchMapper INSTANCE = Mappers.getMapper(SwitchMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link SwitchAddDto }
     */
    SwitchAddDto postVo2Dto(SwitchPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Switch }
     */
    Switch addDto2Entity(SwitchAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Switch }>
     */
    List<Switch> addDtoList2Entity(List<SwitchAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link SwitchModifyDto }
     */
    SwitchModifyDto putVo2Dto(SwitchPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Switch }
     */
    Switch modifyDto2Entity(SwitchModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link SwitchQueryDto }
     */
    SwitchQueryDto queryVo2Dto(SwitchQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link SwitchViewDto }
     */
    SwitchViewDto entity2ViewDto(Switch source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link SwitchViewDto }>
     */
    List<SwitchViewDto> entityList2ViewDtoList(List<Switch> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SwitchGetVo }
     */
    SwitchGetVo entity2Vo(Switch source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SwitchGetVo }>
     */
    List<SwitchGetVo> entityList2VoList(List<Switch> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SwitchGetVo }
     */
    SwitchGetVo viewDto2Vo(SwitchViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SwitchGetVo }>
     */
    List<SwitchGetVo> viewDtoList2Vo(List<SwitchViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link SwitchViewDto }>
     */
    PageInfo<SwitchViewDto> entityPage2ViewPage(PageInfo<Switch> source);
}
