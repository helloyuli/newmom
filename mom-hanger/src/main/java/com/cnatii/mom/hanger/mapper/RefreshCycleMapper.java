package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.RefreshCycleAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RefreshCycleModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RefreshCycleViewDto;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.cnatii.mom.hanger.vo.input.RefreshCyclePostVo;
import com.cnatii.mom.hanger.vo.input.RefreshCyclePutVo;
import com.cnatii.mom.hanger.vo.output.RefreshCycleGetVo;
import com.cnatii.mom.hanger.vo.query.RefreshCycleQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 衣架周期检测表 转换器
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RefreshCycleMapper {

    RefreshCycleMapper INSTANCE = Mappers.getMapper(RefreshCycleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link RefreshCycleAddDto }
     */
    RefreshCycleAddDto postVo2Dto(RefreshCyclePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RefreshCycle }
     */
    RefreshCycle addDto2Entity(RefreshCycleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RefreshCycle }>
     */
    List<RefreshCycle> addDtoList2Entity(List<RefreshCycleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link RefreshCycleModifyDto }
     */
    RefreshCycleModifyDto putVo2Dto(RefreshCyclePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RefreshCycle }
     */
    RefreshCycle modifyDto2Entity(RefreshCycleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link RefreshCycleQueryDto }
     */
    RefreshCycleQueryDto queryVo2Dto(RefreshCycleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link RefreshCycleViewDto }
     */
    RefreshCycleViewDto entity2ViewDto(RefreshCycle source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link RefreshCycleViewDto }>
     */
    List<RefreshCycleViewDto> entityList2ViewDtoList(List<RefreshCycle> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RefreshCycleGetVo }
     */
    RefreshCycleGetVo entity2Vo(RefreshCycle source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RefreshCycleGetVo }>
     */
    List<RefreshCycleGetVo> entityList2VoList(List<RefreshCycle> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RefreshCycleGetVo }
     */
    RefreshCycleGetVo viewDto2Vo(RefreshCycleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RefreshCycleGetVo }>
     */
    List<RefreshCycleGetVo> viewDtoList2Vo(List<RefreshCycleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link RefreshCycleViewDto }>
     */
    PageInfo<RefreshCycleViewDto> entityPage2ViewPage(PageInfo<RefreshCycle> source);
}
