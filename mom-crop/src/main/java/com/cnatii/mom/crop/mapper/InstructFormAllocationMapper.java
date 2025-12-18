package com.cnatii.mom.crop.mapper;

import com.cnatii.mom.common.crop.dto.add.InstructFormAllocationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormAllocationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormAllocationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormAllocationViewDto;
import com.cnatii.mom.crop.entity.InstructFormAllocation;
import com.cnatii.mom.crop.vo.input.InstructFormAllocationPostVo;
import com.cnatii.mom.crop.vo.input.InstructFormAllocationPutVo;
import com.cnatii.mom.crop.vo.output.InstructFormAllocationGetVo;
import com.cnatii.mom.crop.vo.query.InstructFormAllocationQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 裁剪任务单分配表 转换器
 * </p>
 *
 * @author hcy
 * @since 2024-07-19
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface InstructFormAllocationMapper {

    InstructFormAllocationMapper INSTANCE = Mappers.getMapper(InstructFormAllocationMapper.class);

    /**
     * 请求VO转换Dto
     *
     * @param source 来源
     * @return {@link InstructFormAllocationAddDto }
     */
    InstructFormAllocationAddDto postVo2Dto(InstructFormAllocationPostVo source);

    /**
     * 新增Dto转换成实体
     *
     * @param source 来源
     * @return {@link InstructFormAllocation }
     */
    InstructFormAllocation addDto2Entity(InstructFormAllocationAddDto source);

    /**
     * 新增Dto列表转换成实体列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormAllocation }>
     */
    List<InstructFormAllocation> addDtoList2Entity(List<InstructFormAllocationAddDto> source);

    /**
     * 修改VO修改为DTO
     *
     * @param source 来源
     * @return {@link InstructFormAllocationModifyDto }
     */
    InstructFormAllocationModifyDto putVo2Dto(InstructFormAllocationPutVo source);

    /**
     * 修改Dto转换成实体
     *
     * @param source 来源
     * @return {@link InstructFormAllocation }
     */
    InstructFormAllocation modifyDto2Entity(InstructFormAllocationModifyDto source);

    /**
     * 查询VO转换成DTO
     *
     * @param source 来源
     * @return {@link InstructFormAllocationQueryDto }
     */
    InstructFormAllocationQueryDto queryVo2Dto(InstructFormAllocationQueryVo source);

    /**
     * 实体对象转换视图对象
     *
     * @param source 来源
     * @return {@link InstructFormAllocationViewDto }
     */
    InstructFormAllocationViewDto entity2ViewDto(InstructFormAllocation source);

    /**
     * 实体对象列表转换视图对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormAllocationViewDto }>
     */
    List<InstructFormAllocationViewDto> entityList2ViewDtoList(List<InstructFormAllocation> source);

    /**
     * 实体对象转换成VO对象
     *
     * @param source 来源
     * @return {@link InstructFormAllocationGetVo }
     */
    InstructFormAllocationGetVo entity2Vo(InstructFormAllocation source);

    /**
     * 实体对象列表转换成VO对象列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormAllocationGetVo }>
     */
    List<InstructFormAllocationGetVo> entityList2VoList(List<InstructFormAllocation> source);

    /**
     * 视图DTO转换成VO
     *
     * @param source 来源
     * @return {@link InstructFormAllocationGetVo }
     */
    InstructFormAllocationGetVo viewDto2Vo(InstructFormAllocationViewDto source);

    /**
     * 视图DTO列表转换VO列表
     *
     * @param source 来源
     * @return {@link List }<{@link InstructFormAllocationGetVo }>
     */
    List<InstructFormAllocationGetVo> viewDtoList2Vo(List<InstructFormAllocationViewDto> source);

    /**
     * 实体分页对象转换成视图分页对象
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link InstructFormAllocationViewDto }>
     */
    PageInfo<InstructFormAllocationViewDto> entityPage2ViewPage(PageInfo<InstructFormAllocation> source);
}
