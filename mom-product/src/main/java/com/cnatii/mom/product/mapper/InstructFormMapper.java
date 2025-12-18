package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructFormAddDto;
import com.cnatii.mom.common.product.dto.add.InstructFormDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormViewDto;
import com.cnatii.mom.product.entity.InstructForm;
import com.cnatii.mom.product.vo.input.InstructFormPostVo;
import com.cnatii.mom.product.vo.input.InstructFormPutVo;
import com.cnatii.mom.product.vo.output.InstructFormGetVo;
import com.cnatii.mom.product.vo.query.InstructFormQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单表 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormMapper {

    InstructFormMapper INSTANCE = Mappers.getMapper(InstructFormMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormAddDto }
     */
    InstructFormAddDto postVo2Dto(InstructFormPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructForm }
     */
    InstructForm addDto2Entity(InstructFormAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructForm }>
     */
    List<InstructForm> addDtoList2Entity(List<InstructFormAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormModifyDto }
     */
    InstructFormModifyDto putVo2Dto(InstructFormPutVo source);

    /**
     * 将vo2实体dto
     *
     * @param source 来源
     * @return {@link InstructFormDto }
     */
    InstructFormDto putVo2EntityDto(InstructFormPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructForm }
     */
    InstructForm modifyDto2Entity(InstructFormModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormQueryDto }
     */
    InstructFormQueryDto queryVo2Dto(InstructFormQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormViewDto }
     */
    InstructFormViewDto entity2ViewDto(InstructForm source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormViewDto }>
     */
    List<InstructFormViewDto> entityList2ViewDtoList(List<InstructForm> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormGetVo }
     */
    InstructFormGetVo entity2Vo(InstructForm source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormGetVo }>
     */
    List<InstructFormGetVo> entityList2VoList(List<InstructForm> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormGetVo }
     */
    InstructFormGetVo viewDto2Vo(InstructFormViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormGetVo }>
     */
    List<InstructFormGetVo> viewDtoList2Vo(List<InstructFormViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormViewDto }>
     */
    PageInfo<InstructFormViewDto> entityPage2ViewPage(PageInfo<InstructForm> source);

    /**
     * 查看页面2 vo页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormGetVo }>
     */
    PageInfo<InstructFormGetVo> viewPage2VoPage(PageInfo<InstructFormViewDto> source);
}
