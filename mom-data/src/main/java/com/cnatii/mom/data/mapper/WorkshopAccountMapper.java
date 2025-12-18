package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.WorkshopAccountAddDto;
import com.cnatii.mom.common.data.dto.modify.WorkshopAccountModifyDto;
import com.cnatii.mom.common.data.dto.query.WorkshopAccountQueryDto;
import com.cnatii.mom.common.data.dto.view.WorkshopAccountViewDto;
import com.cnatii.mom.data.entity.WorkshopAccount;
import com.cnatii.mom.data.vo.input.WorkshopAccountPostVo;
import com.cnatii.mom.data.vo.input.WorkshopAccountPutVo;
import com.cnatii.mom.data.vo.output.WorkshopAccountGetVo;
import com.cnatii.mom.data.vo.query.WorkshopAccountQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工段用户关联表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-02-29
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface WorkshopAccountMapper {

    WorkshopAccountMapper INSTANCE = Mappers.getMapper(WorkshopAccountMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link WorkshopAccountAddDto }
     */
    WorkshopAccountAddDto postVo2Dto(WorkshopAccountPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link WorkshopAccount }
     */
    WorkshopAccount addDto2Entity(WorkshopAccountAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopAccount }>
     */
    List<WorkshopAccount> addDtoList2Entity(List<WorkshopAccountAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link WorkshopAccountModifyDto }
     */
    WorkshopAccountModifyDto putVo2Dto(WorkshopAccountPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link WorkshopAccount }
     */
    WorkshopAccount modifyDto2Entity(WorkshopAccountModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link WorkshopAccountQueryDto }
     */
    WorkshopAccountQueryDto queryVo2Dto(WorkshopAccountQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link WorkshopAccountViewDto }
     */
    WorkshopAccountViewDto entity2ViewDto(WorkshopAccount source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopAccountViewDto }>
     */
    List<WorkshopAccountViewDto> entityList2ViewDtoList(List<WorkshopAccount> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link WorkshopAccountGetVo }
     */
    WorkshopAccountGetVo entity2Vo(WorkshopAccount source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopAccountGetVo }>
     */
    List<WorkshopAccountGetVo> entityList2VoList(List<WorkshopAccount> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link WorkshopAccountGetVo }
     */
    WorkshopAccountGetVo viewDto2Vo(WorkshopAccountViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link WorkshopAccountGetVo }>
     */
    List<WorkshopAccountGetVo> viewDtoList2Vo(List<WorkshopAccountViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link WorkshopAccountViewDto }>
     */
    PageInfo<WorkshopAccountViewDto> entityPage2ViewPage(PageInfo<WorkshopAccount> source);
}
