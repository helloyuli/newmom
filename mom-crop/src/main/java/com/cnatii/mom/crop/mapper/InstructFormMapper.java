package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.CropInstructFormAddDto;
import com.cnatii.mom.common.crop.dto.add.CropInstructFormPartAddDto;
import com.cnatii.mom.common.crop.dto.modify.CropInstructFormModifyDto;
import com.cnatii.mom.common.crop.dto.query.CropInstructFormQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropInstructFormViewDto;
import com.cnatii.mom.crop.entity.CropInstructForm;
import com.cnatii.mom.crop.vo.input.CropInstructFormPostPartCodeVo;
import com.cnatii.mom.crop.vo.input.CropInstructFormPostSpreaderVo;
import com.cnatii.mom.crop.vo.input.CropInstructFormPostVo;
import com.cnatii.mom.crop.vo.input.CropInstructFormPutVo;
import com.cnatii.mom.crop.vo.output.CropInstructFormGetVo;
import com.cnatii.mom.crop.vo.query.CropInstructFormQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * 裁剪任务单 转换器 (0.3优化 裁剪指令单功能改成裁剪任务单)
 *
 ********废弃: 裁剪指令单 转换器 ****************
 *
 * @author fyname
 * @since 2023-10-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormMapper {

    InstructFormMapper INSTANCE = Mappers.getMapper(InstructFormMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link CropInstructFormAddDto }
     */
    CropInstructFormAddDto postVo2Dto(CropInstructFormPostVo source);

    /**
     * postVo列表转换dto
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructFormAddDto }>
     */
    List<CropInstructFormAddDto> postVo2Dto(List<CropInstructFormPostVo> source);

    /**
     * postVo转换实体
     *
     * @param source 来源
     * @return {@link CropInstructForm }
     */
    CropInstructForm postVo2Entity(CropInstructFormPostVo source);

    /**
     * postVo列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructForm }>
     */
    List<CropInstructForm> postVo2Entity(List<CropInstructFormPostVo> source);

    /**
     * 部位代码转换dto
     *
     * @param source 来源
     * @return {@link CropInstructFormPartAddDto }
     */
    CropInstructFormPartAddDto partCode2Dto(CropInstructFormPostPartCodeVo source);

    /**
     * 部位代码列表转换dto
     *
     * @param souce Souce
     * @return {@link List }<{@link CropInstructFormPartAddDto }>
     */
    List<CropInstructFormPartAddDto> partCode2Dto(List<CropInstructFormPostPartCodeVo> souce);

    /**
     * 部位代码转换实体
     *
     * @param souce Souce
     * @return {@link CropInstructForm }
     */
    CropInstructForm partCode2Entity(CropInstructFormPostPartCodeVo souce);

    /**
     * 部位代码列表转换实体
     *
     * @param souce Souce
     * @return {@link List }<{@link CropInstructForm }>
     */
    List<CropInstructForm> partCode2Entity(List<CropInstructFormPostPartCodeVo> souce);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link CropInstructForm }
     */
    CropInstructForm addDto2Entity(CropInstructFormAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructForm }>
     */
    List<CropInstructForm> addDtoList2Entity(List<CropInstructFormAddDto> source);

    /**
     * 部位dto转换实体
     *
     * @param source 来源
     * @return {@link CropInstructForm }
     */
    CropInstructForm partDto2Entity(CropInstructFormPartAddDto  source);

    /**
     * 部位dto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructForm }>
     */
    List<CropInstructForm> partDto2Entity(List<CropInstructFormPartAddDto>  source);

    /**
     * 拉布vo转换实体
     *
     * @param source 来源
     * @return {@link CropInstructForm }
     */
    CropInstructForm SpreaderVo2Entity(CropInstructFormPostSpreaderVo source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link CropInstructFormModifyDto }
     */
    CropInstructFormModifyDto putVo2Dto(CropInstructFormPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link CropInstructForm }
     */
    CropInstructForm modifyDto2Entity(CropInstructFormModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link CropInstructFormQueryDto }
     */
    CropInstructFormQueryDto queryVo2Dto(CropInstructFormQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link CropInstructFormViewDto }
     */
    CropInstructFormViewDto entity2ViewDto(CropInstructForm source);

    /**
     * 实体列表转换viewDto
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructFormViewDto }>
     */
    List<CropInstructFormViewDto> entity2ViewDto(List<CropInstructForm> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CropInstructFormGetVo }
     */
    CropInstructFormGetVo entity2Vo(CropInstructForm source);

    /**
     * 实体列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructFormGetVo }>
     */
    List<CropInstructFormGetVo> entityList2VoList(List<CropInstructForm> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CropInstructFormGetVo }
     */
    CropInstructFormGetVo viewDto2Vo(CropInstructFormViewDto source);

    /**
     * viewDto列表转换vo
     *
     * @param source 来源
     * @return {@link List }<{@link CropInstructFormGetVo }>
     */
    List<CropInstructFormGetVo> viewDtoList2Vo(List<CropInstructFormViewDto> source);

    /**
     * entityPage转换viewDto
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link CropInstructFormViewDto }>
     */
    PageInfo<CropInstructFormViewDto> entityPage2ViewPage(PageInfo<CropInstructForm> source);
}
