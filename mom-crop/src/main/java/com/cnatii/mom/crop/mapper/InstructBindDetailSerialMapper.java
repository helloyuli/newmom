package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructBindDetailSerialAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructBindDetailSerialModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructBindDetailSerialQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructBindDetailSerialViewDto;
import com.cnatii.mom.crop.entity.InstructBindDetailSerial;
import com.cnatii.mom.crop.vo.input.InstructBindDetailSerialPostVo;
import com.cnatii.mom.crop.vo.input.InstructBindDetailSerialPutVo;
import com.cnatii.mom.crop.vo.output.InstructBindDetailSerialGetVo;
import com.cnatii.mom.crop.vo.query.InstructBindDetailSerialQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructBindDetailSerialMapper {

    InstructBindDetailSerialMapper INSTANCE = Mappers.getMapper(InstructBindDetailSerialMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialAddDto }
     */
    InstructBindDetailSerialAddDto postVo2Dto(InstructBindDetailSerialPostVo source);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailSerialAddDto }>
     */
    List<InstructBindDetailSerialAddDto> postVo2Dto(List<InstructBindDetailSerialPostVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerial }
     */
    InstructBindDetailSerial addDto2Entity(InstructBindDetailSerialAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailSerial }>
     */
    List<InstructBindDetailSerial> addDtoList2Entity(List<InstructBindDetailSerialAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialModifyDto }
     */
    InstructBindDetailSerialModifyDto putVo2Dto(InstructBindDetailSerialPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerial }
     */
    InstructBindDetailSerial modifyDto2Entity(InstructBindDetailSerialModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialQueryDto }
     */
    InstructBindDetailSerialQueryDto queryVo2Dto(InstructBindDetailSerialQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialViewDto }
     */
    InstructBindDetailSerialViewDto entity2ViewDto(InstructBindDetailSerial source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailSerialViewDto }>
     */
    List<InstructBindDetailSerialViewDto> entityList2ViewDtoList(List<InstructBindDetailSerial> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialGetVo }
     */
    InstructBindDetailSerialGetVo entity2Vo(InstructBindDetailSerial source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailSerialGetVo }>
     */
    List<InstructBindDetailSerialGetVo> entityList2VoList(List<InstructBindDetailSerial> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link InstructBindDetailSerialGetVo }
     */
    InstructBindDetailSerialGetVo viewDto2Vo(InstructBindDetailSerialViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructBindDetailSerialGetVo }>
     */
    List<InstructBindDetailSerialGetVo> viewDtoList2Vo(List<InstructBindDetailSerialViewDto> source);

    /**
     * 实体分页转换viewDto分页
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructBindDetailSerialViewDto }>
     */
    PageInfo<InstructBindDetailSerialViewDto> entityPage2ViewPage(PageInfo<InstructBindDetailSerial> source);
}
