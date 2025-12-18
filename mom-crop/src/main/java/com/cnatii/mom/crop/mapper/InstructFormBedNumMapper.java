package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormBedNumAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormBedNumModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormBedNumQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormBedNumViewDto;
import com.cnatii.mom.crop.entity.InstructFormBedNum;
import com.cnatii.mom.crop.vo.input.InstructFormBedNumPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormBedNumPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormBedNumGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormBedNumQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪任务床次唛架 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormBedNumMapper {


    InstructFormBedNumMapper INSTANCE = Mappers.getMapper(InstructFormBedNumMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedNumAddDto }
     */
    InstructFormBedNumAddDto postVo2Dto(InstructFormBedNumPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormBedNum }
     */
    InstructFormBedNum addDto2Entity(InstructFormBedNumAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedNum }>
     */
    List<InstructFormBedNum> addDtoList2Entity(List<InstructFormBedNumAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedNumModifyDto }
     */
    InstructFormBedNumModifyDto putVo2Dto(InstructFormBedNumPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormBedNum }
     */
    InstructFormBedNum modifyDto2Entity(InstructFormBedNumModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormBedNumQueryDto }
     */
    InstructFormBedNumQueryDto queryVo2Dto(InstructFormBedNumQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link InstructFormBedNumViewDto }
     */
    InstructFormBedNumViewDto entity2ViewDto(InstructFormBedNum source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedNumViewDto }>
     */
    List<InstructFormBedNumViewDto> entityList2ViewDtoList(List<InstructFormBedNum> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormBedNumGetVo }
     */
    InstructFormBedNumGetVo entity2Vo(InstructFormBedNum source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedNumGetVo }>
     */
    List<InstructFormBedNumGetVo> entityList2VoList(List<InstructFormBedNum> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructFormBedNumGetVo }
     */
    InstructFormBedNumGetVo viewDto2Vo(InstructFormBedNumViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormBedNumGetVo }>
     */
    List<InstructFormBedNumGetVo> viewDtoList2Vo(List<InstructFormBedNumViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormBedNumViewDto }>
     */
    PageInfo<InstructFormBedNumViewDto> entityPage2ViewPage(PageInfo<InstructFormBedNum> source);
}
