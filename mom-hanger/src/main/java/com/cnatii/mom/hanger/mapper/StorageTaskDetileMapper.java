package com.cnatii.mom.hanger.mapper;

import com.cnatii.mom.common.hanger.dto.add.StorageTaskDetileAddDto;
import com.cnatii.mom.common.hanger.dto.modify.StorageTaskDetileModifyDto;
import com.cnatii.mom.common.hanger.dto.query.StorageTaskDetileQueryDto;
import com.cnatii.mom.common.hanger.dto.view.StorageTaskDetileViewDto;
import com.cnatii.mom.hanger.entity.StorageTaskDetile;
import com.cnatii.mom.hanger.vo.input.StorageTaskDetilePostVo;
import com.cnatii.mom.hanger.vo.input.StorageTaskDetilePutVo;
import com.cnatii.mom.hanger.vo.output.StorageTaskDetileGetVo;
import com.cnatii.mom.hanger.vo.query.StorageTaskDetileQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 存储杆呼叫任务从表（任务衣架） 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-03-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface StorageTaskDetileMapper {

    StorageTaskDetileMapper INSTANCE = Mappers.getMapper(StorageTaskDetileMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskDetileAddDto }
     */
    StorageTaskDetileAddDto postVo2Dto(StorageTaskDetilePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link StorageTaskDetile }
     */
    StorageTaskDetile addDto2Entity(StorageTaskDetileAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskDetile }>
     */
    List<StorageTaskDetile> addDtoList2Entity(List<StorageTaskDetileAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskDetileModifyDto }
     */
    StorageTaskDetileModifyDto putVo2Dto(StorageTaskDetilePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link StorageTaskDetile }
     */
    StorageTaskDetile modifyDto2Entity(StorageTaskDetileModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link StorageTaskDetileQueryDto }
     */
    StorageTaskDetileQueryDto queryVo2Dto(StorageTaskDetileQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link StorageTaskDetileViewDto }
     */
    StorageTaskDetileViewDto entity2ViewDto(StorageTaskDetile source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskDetileViewDto }>
     */
    List<StorageTaskDetileViewDto> entityList2ViewDtoList(List<StorageTaskDetile> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link StorageTaskDetileGetVo }
     */
    StorageTaskDetileGetVo entity2Vo(StorageTaskDetile source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskDetileGetVo }>
     */
    List<StorageTaskDetileGetVo> entityList2VoList(List<StorageTaskDetile> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link StorageTaskDetileGetVo }
     */
    StorageTaskDetileGetVo viewDto2Vo(StorageTaskDetileViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link StorageTaskDetileGetVo }>
     */
    List<StorageTaskDetileGetVo> viewDtoList2Vo(List<StorageTaskDetileViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link StorageTaskDetileViewDto }>
     */
    PageInfo<StorageTaskDetileViewDto> entityPage2ViewPage(PageInfo<StorageTaskDetile> source);
}
