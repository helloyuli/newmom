package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormPrintAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormPrintModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormPrintQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormPrintViewMaxDto;
import com.cnatii.mom.crop.entity.InstructFormPrint;
import com.cnatii.mom.crop.vo.input.InstructFormPrintPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormPrintPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintGetVo;
import com.cnatii.mom.crop.vo.output.InstructFormPrintViewMaxVo;
import com.cnatii.mom.crop.vo.query.InstructFormPrintQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪指令单打印记录 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-10-16
 */

@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormPrintMapper {

    InstructFormPrintMapper INSTANCE = Mappers.getMapper(InstructFormPrintMapper.class);



    /**
     * 根据传入的InstructFormPrintViewMaxDto对象，转换并返回一个InstructFormPrintViewMaxVo对象。
     * 此方法用于业务逻辑中将Dto（数据传输对象）转换为Vo（视图对象），以供前端展示使用。
     *
     * @param source InstructFormPrintViewMaxDto对象，包含需要转换的数据。
     * @return 返回转换后的InstructFormPrintViewMaxVo对象。
     */
    InstructFormPrintViewMaxVo max2Vo(InstructFormPrintViewMaxDto source);


    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintAddDto }
     */
    InstructFormPrintAddDto postVo2Dto(InstructFormPrintPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormPrint }
     */
    InstructFormPrint addDto2Entity(InstructFormPrintAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrint }>
     */
    List<InstructFormPrint> addDtoList2Entity(List<InstructFormPrintAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintModifyDto }
     */
    InstructFormPrintModifyDto putVo2Dto(InstructFormPrintPutVo source);


    /**
     * putVo列表转换dto
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintModifyDto }>
     */
    List<InstructFormPrintModifyDto> putVo2Dto(List<InstructFormPrintPutVo> source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormPrint }
     */
    InstructFormPrint modifyDto2Entity(InstructFormPrintModifyDto source);

    /**
     * modifyDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrint }>
     */
    List<InstructFormPrint> modifyDto2Entity(List<InstructFormPrintModifyDto> source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintQueryDto }
     */
    InstructFormPrintQueryDto queryVo2Dto(InstructFormPrintQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormPrintViewDto }
     */
    InstructFormPrintViewDto entity2ViewDto(InstructFormPrint source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintViewDto }>
     */
    List<InstructFormPrintViewDto> entityList2ViewDtoList(List<InstructFormPrint> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormPrintGetVo }
     */
    InstructFormPrintGetVo entity2Vo(InstructFormPrint source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintGetVo }>
     */
    List<InstructFormPrintGetVo> entityList2VoList(List<InstructFormPrint> source);

    /**
     * 实体转换dto
     *
     * @param source 来源
     * @return {@link InstructFormPrintAddDto }
     */
    InstructFormPrintAddDto entity2Dto(InstructFormPrint source);

    /**
     * 实体列表转换dto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintAddDto }>
     */
    List<InstructFormPrintAddDto> entity2Dto(List<InstructFormPrint> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormPrintGetVo }
     */
    InstructFormPrintGetVo viewDto2Vo(InstructFormPrintViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormPrintGetVo }>
     */
    List<InstructFormPrintGetVo> viewDtoList2Vo(List<InstructFormPrintViewDto> source);

    /**
     * vo转换dto
     *
     * @param instructFormPrintGetVo 指示表单打印获取vo
     * @return {@link InstructFormPrintAddDto }
     */
    InstructFormPrintAddDto Vo2Dto(InstructFormPrintGetVo instructFormPrintGetVo);

    /**
     * vo列表转换dto列表
     *
     * @param instructFormPrintGetVo 指示表单打印获取vo
     * @return {@link List }<{@link InstructFormPrintAddDto }>
     */
    List<InstructFormPrintAddDto> Vo2Dto(List<InstructFormPrintGetVo> instructFormPrintGetVo);

    /**
     * 实体page转换viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormPrintViewDto }>
     */
    PageInfo<InstructFormPrintViewDto> entityPage2ViewPage(PageInfo<InstructFormPrint> source);
}
