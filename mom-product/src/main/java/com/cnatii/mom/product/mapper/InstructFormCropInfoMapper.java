package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.InstructFormCropInfoAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructFormCropInfoModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructFormCropInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructFormCropInfoViewDto;
import com.cnatii.mom.product.entity.InstructFormCropInfo;
import com.cnatii.mom.product.vo.input.InstructFormCropInfoPostVo;
import com.cnatii.mom.product.vo.input.InstructFormCropInfoPutVo;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoGetReportMergerVo;
import com.cnatii.mom.product.vo.output.InstructFormCropInfoGetVo;
import com.cnatii.mom.product.vo.query.InstructFormCropInfoQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 工作指令单裁剪信息设置表 转换器
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormCropInfoMapper {

    InstructFormCropInfoMapper INSTANCE = Mappers.getMapper(InstructFormCropInfoMapper.class);

    /**
     * 之后，我要去
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropInfoAddDto }>
     */
    List<InstructFormCropInfoAddDto> postVoMereger2Dto(List<InstructFormCropInfoGetReportMergerVo> source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormCropInfo }
     */
    InstructFormCropInfo addDto2Entity(InstructFormCropInfoAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropInfo }>
     */
    List<InstructFormCropInfo> addDtoList2Entity(List<InstructFormCropInfoAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoModifyDto }
     */
    InstructFormCropInfoModifyDto putVo2Dto(InstructFormCropInfoPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFormCropInfo }
     */
    InstructFormCropInfo modifyDto2Entity(InstructFormCropInfoModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoQueryDto }
     */
    InstructFormCropInfoQueryDto queryVo2Dto(InstructFormCropInfoQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoViewDto }
     */
    InstructFormCropInfoViewDto entity2ViewDto(InstructFormCropInfo source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropInfoViewDto }>
     */
    List<InstructFormCropInfoViewDto> entityList2ViewDtoList(List<InstructFormCropInfo> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoGetVo }
     */
    InstructFormCropInfoGetVo entity2Vo(InstructFormCropInfo source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropInfoGetVo }>
     */
    List<InstructFormCropInfoGetVo> entityList2VoList(List<InstructFormCropInfo> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoGetVo }
     */
    InstructFormCropInfoGetVo viewDto2Vo(InstructFormCropInfoViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormCropInfoGetVo }>
     */
    List<InstructFormCropInfoGetVo> viewDtoList2Vo(List<InstructFormCropInfoViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormCropInfoViewDto }>
     */
    PageInfo<InstructFormCropInfoViewDto> entityPage2ViewPage(PageInfo<InstructFormCropInfo> source);

    /**
     * 添加数据到列表2添加数据到
     *
     * @param source 来源
     * @return {@link InstructFormCropInfoAddDto }
     */
    InstructFormCropInfoAddDto addDtoList2addDto(InstructFormCropInfoAddDto source);

}
