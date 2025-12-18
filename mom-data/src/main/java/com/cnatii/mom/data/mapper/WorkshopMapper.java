package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataWorkshopAddDto;
import com.cnatii.mom.common.data.dto.modify.DataWorkshopModifyDto;
import com.cnatii.mom.common.data.dto.query.DataWorkshopQueryDto;
import com.cnatii.mom.common.data.dto.view.DataWorkshopViewDto;
import com.cnatii.mom.data.entity.Workshop;
import com.cnatii.mom.data.vo.input.WorkshopPostVo;
import com.cnatii.mom.data.vo.input.WorkshopPutVo;
import com.cnatii.mom.data.vo.output.WorkshopGetVo;
import com.cnatii.mom.data.vo.query.WorkshopQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工段表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkshopMapper {

    WorkshopMapper INSTANCE = Mappers.getMapper(WorkshopMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataWorkshopAddDto }
     */
    DataWorkshopAddDto postVo2Dto(WorkshopPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Workshop }
     */
    Workshop addDto2Entity(DataWorkshopAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Workshop }>
     */
    List<Workshop> addDtoList2Entity(List<DataWorkshopAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataWorkshopModifyDto }
     */
    DataWorkshopModifyDto putVo2Dto(WorkshopPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Workshop }
     */
    Workshop modifyDto2Entity(DataWorkshopModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataWorkshopQueryDto }
     */
    DataWorkshopQueryDto queryVo2Dto(WorkshopQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataWorkshopViewDto }
     */
    DataWorkshopViewDto entity2ViewDto(Workshop source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataWorkshopViewDto }>
     */
    List<DataWorkshopViewDto> entityList2ViewDtoList(List<Workshop> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorkshopGetVo }
     */
    WorkshopGetVo entity2Vo(Workshop source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopGetVo }>
     */
    List<WorkshopGetVo> entityList2VoList(List<Workshop> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorkshopGetVo }
     */
    WorkshopGetVo viewDto2Vo(DataWorkshopViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopGetVo }>
     */
    List<WorkshopGetVo> viewDtoList2Vo(List<DataWorkshopViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataWorkshopViewDto }>
     */
    PageInfo<DataWorkshopViewDto> entityPage2ViewPage(PageInfo<Workshop> source);
}
