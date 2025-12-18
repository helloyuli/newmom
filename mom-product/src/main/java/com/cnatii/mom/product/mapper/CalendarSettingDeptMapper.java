package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.data.dto.view.CalendarSettingViewDto;
import com.cnatii.mom.common.product.dto.add.CalendarSettingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.CalendarSettingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.CalendarSettingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.CalendarSettingDeptViewDto;
import com.cnatii.mom.product.entity.CalendarSettingDept;
import com.cnatii.mom.product.vo.input.CalendarSettingDeptPostVo;
import com.cnatii.mom.product.vo.input.CalendarSettingDeptPutVo;
import com.cnatii.mom.product.vo.output.CalendarSettingDeptGetVo;
import com.cnatii.mom.product.vo.output.DataCalendarSettingGetVo;
import com.cnatii.mom.product.vo.query.CalendarSettingDeptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 班组部门-日历设置表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-01-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CalendarSettingDeptMapper {

    CalendarSettingDeptMapper INSTANCE = Mappers.getMapper(CalendarSettingDeptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptAddDto }
     */
    CalendarSettingDeptAddDto postVo2Dto(CalendarSettingDeptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CalendarSettingDept }
     */
    CalendarSettingDept addDto2Entity(CalendarSettingDeptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingDept }>
     */
    List<CalendarSettingDept> addDtoList2Entity(List<CalendarSettingDeptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptModifyDto }
     */
    CalendarSettingDeptModifyDto putVo2Dto(CalendarSettingDeptPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CalendarSettingDept }
     */
    CalendarSettingDept modifyDto2Entity(CalendarSettingDeptModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptQueryDto }
     */
    CalendarSettingDeptQueryDto queryVo2Dto(CalendarSettingDeptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptViewDto }
     */
    CalendarSettingDeptViewDto entity2ViewDto(CalendarSettingDept source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingDeptViewDto }>
     */
    List<CalendarSettingDeptViewDto> entityList2ViewDtoList(List<CalendarSettingDept> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptGetVo }
     */
    CalendarSettingDeptGetVo entity2Vo(CalendarSettingDept source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingDeptGetVo }>
     */
    List<CalendarSettingDeptGetVo> entityList2VoList(List<CalendarSettingDept> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CalendarSettingDeptGetVo }
     */
    CalendarSettingDeptGetVo viewDto2Vo(CalendarSettingDeptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CalendarSettingDeptGetVo }>
     */
    List<CalendarSettingDeptGetVo> viewDtoList2Vo(List<CalendarSettingDeptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CalendarSettingDeptViewDto }>
     */
    PageInfo<CalendarSettingDeptViewDto> entityPage2ViewPage(PageInfo<CalendarSettingDept> source);

    /**
     * 数据视图2数据获取vo
     *
     * @param source 来源
     * @return {@link DataCalendarSettingGetVo }
     */
    DataCalendarSettingGetVo dataView2DataGetVo(CalendarSettingViewDto source);
}
