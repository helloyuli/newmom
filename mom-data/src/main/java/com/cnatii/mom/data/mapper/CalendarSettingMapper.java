package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.CalendarSettingAddDto;
import com.cnatii.mom.common.data.dto.modify.CalendarSettingModifyDto;
import com.cnatii.mom.common.data.dto.query.CalendarSettingQueryDto;
import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.data.entity.CalendarSetting;
import com.cnatii.mom.data.vo.input.CalendarSettingPostVo;
import com.cnatii.mom.data.vo.input.CalendarSettingPutVo;
import com.cnatii.mom.data.vo.output.CalendarSettingGetVo;
import com.cnatii.mom.data.vo.query.CalendarSettingQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 日历设置表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-09
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CalendarSettingMapper {

    CalendarSettingMapper INSTANCE = Mappers.getMapper(CalendarSettingMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingAddDto }
     */
    CalendarSettingAddDto postVo2Dto(CalendarSettingPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CalendarSetting }
     */
    CalendarSetting addDto2Entity(CalendarSettingAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSetting }>
     */
    List<CalendarSetting> addDtoList2Entity(List<CalendarSettingAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingModifyDto }
     */
    CalendarSettingModifyDto putVo2Dto(CalendarSettingPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CalendarSetting }
     */
    CalendarSetting modifyDto2Entity(CalendarSettingModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingQueryDto }
     */
    CalendarSettingQueryDto queryVo2Dto(CalendarSettingQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CalendarSettingViewDto }
     */
    CalendarSettingViewDto entity2ViewDto(CalendarSetting source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingViewDto }>
     */
    List<CalendarSettingViewDto> entityList2ViewDtoList(List<CalendarSetting> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CalendarSettingGetVo }
     */
    CalendarSettingGetVo entity2Vo(CalendarSetting source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingGetVo }>
     */
    List<CalendarSettingGetVo> entityList2VoList(List<CalendarSetting> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CalendarSettingGetVo }
     */
    CalendarSettingGetVo viewDto2Vo(CalendarSettingViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingGetVo }>
     */
    List<CalendarSettingGetVo> viewDtoList2Vo(List<CalendarSettingViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CalendarSettingViewDto }>
     */
    PageInfo<CalendarSettingViewDto> entityPage2ViewPage(PageInfo<CalendarSetting> source);
}
