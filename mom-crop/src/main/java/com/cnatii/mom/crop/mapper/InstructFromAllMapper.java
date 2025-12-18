package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.AllocationCropBedAddDto;
import com.cnatii.mom.common.crop.dto.add.InstructFromAllAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFromAllModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFromAllQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFromAllViewDto;
import com.cnatii.mom.crop.entity.InstructFromAll;
import com.cnatii.mom.crop.vo.input.AllocationCropBedPostVo;
import com.cnatii.mom.crop.vo.input.InstructFromAllPostVo;
import com.cnatii.mom.crop.vo.input.InstructFromAllPutVo;
import com.cnatii.mom.crop.vo.output.InstructFromAllGetVo;
import com.cnatii.mom.crop.vo.query.InstructFromAllQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪指令任务表 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFromAllMapper {

    InstructFromAllMapper INSTANCE = Mappers.getMapper(InstructFromAllMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFromAllAddDto }
     */
    InstructFromAllAddDto postVo2Dto(InstructFromAllPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFromAll }
     */
    InstructFromAll addDto2Entity(InstructFromAllAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFromAll }>
     */
    List<InstructFromAll> addDtoList2Entity(List<InstructFromAllAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFromAllModifyDto }
     */
    InstructFromAllModifyDto putVo2Dto(InstructFromAllPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link InstructFromAll }
     */
    InstructFromAll modifyDto2Entity(InstructFromAllModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link InstructFromAllQueryDto }
     */
    InstructFromAllQueryDto queryVo2Dto(InstructFromAllQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link InstructFromAllViewDto }
     */
    InstructFromAllViewDto entity2ViewDto(InstructFromAll source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFromAllViewDto }>
     */
    List<InstructFromAllViewDto> entityList2ViewDtoList(List<InstructFromAll> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link InstructFromAllGetVo }
     */
    InstructFromAllGetVo entity2Vo(InstructFromAll source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFromAllGetVo }>
     */
    List<InstructFromAllGetVo> entityList2VoList(List<InstructFromAll> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link InstructFromAllGetVo }
     */
    InstructFromAllGetVo viewDto2Vo(InstructFromAllViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFromAllGetVo }>
     */
    List<InstructFromAllGetVo> viewDtoList2Vo(List<InstructFromAllViewDto> source);

    /**
     * 实体page转换viewDto page
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFromAllViewDto }>
     */
    PageInfo<InstructFromAllViewDto> entityPage2ViewPage(PageInfo<InstructFromAll> source);

    /**
     * allVo转换dto
     *
     * @param source 来源
     * @return {@link AllocationCropBedAddDto }
     */
    AllocationCropBedAddDto allVo2Dto(AllocationCropBedPostVo source);
}
