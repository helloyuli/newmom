package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.AuditProcessAppointAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessAppointModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessAppointQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessAppointViewDto;
import com.cnatii.mom.data.entity.AuditProcessAppoint;
import com.cnatii.mom.data.vo.input.AuditProcessAppointPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessAppointPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessAppointGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessAppointQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 审核流程配置指定表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-24
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AuditProcessAppointMapper {


    AuditProcessAppointMapper INSTANCE = Mappers.getMapper(AuditProcessAppointMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessAppointAddDto }
     */
    AuditProcessAppointAddDto postVo2Dto(AuditProcessAppointPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessAppoint }
     */
    AuditProcessAppoint addDto2Entity(AuditProcessAppointAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessAppoint }>
     */
    List<AuditProcessAppoint> addDtoList2Entity(List<AuditProcessAppointAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessAppointModifyDto }
     */
    AuditProcessAppointModifyDto putVo2Dto(AuditProcessAppointPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessAppoint }
     */
    AuditProcessAppoint modifyDto2Entity(AuditProcessAppointModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessAppointQueryDto }
     */
    AuditProcessAppointQueryDto queryVo2Dto(AuditProcessAppointQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link AuditProcessAppointViewDto }
     */
    AuditProcessAppointViewDto entity2ViewDto(AuditProcessAppoint source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessAppointViewDto }>
     */
    List<AuditProcessAppointViewDto> entityList2ViewDtoList(List<AuditProcessAppoint> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AuditProcessAppointGetVo }
     */
    AuditProcessAppointGetVo entity2Vo(AuditProcessAppoint source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessAppointGetVo }>
     */
    List<AuditProcessAppointGetVo> entityList2VoList(List<AuditProcessAppoint> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link AuditProcessAppointGetVo }
     */
    AuditProcessAppointGetVo viewDto2Vo(AuditProcessAppointViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessAppointGetVo }>
     */
    List<AuditProcessAppointGetVo> viewDtoList2Vo(List<AuditProcessAppointViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AuditProcessAppointViewDto }>
     */
    PageInfo<AuditProcessAppointViewDto> entityPage2ViewPage(PageInfo<AuditProcessAppoint> source);
}
