package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.AuditProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigViewDto;
import com.cnatii.mom.data.entity.AuditProcessConfig;
import com.cnatii.mom.data.vo.input.AuditProcessConfigPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessConfigPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 审核流程配置表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-15
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AuditProcessConfigMapper {


    AuditProcessConfigMapper INSTANCE = Mappers.getMapper(AuditProcessConfigMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigAddDto }
     */
    AuditProcessConfigAddDto postVo2Dto(AuditProcessConfigPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessConfig }
     */
    AuditProcessConfig addDto2Entity(AuditProcessConfigAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfig }>
     */
    List<AuditProcessConfig> addDtoList2Entity(List<AuditProcessConfigAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigModifyDto }
     */
    AuditProcessConfigModifyDto putVo2Dto(AuditProcessConfigPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessConfig }
     */
    AuditProcessConfig modifyDto2Entity(AuditProcessConfigModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigQueryDto }
     */
    AuditProcessConfigQueryDto queryVo2Dto(AuditProcessConfigQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigViewDto }
     */
    AuditProcessConfigViewDto entity2ViewDto(AuditProcessConfig source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigViewDto }>
     */
    List<AuditProcessConfigViewDto> entityList2ViewDtoList(List<AuditProcessConfig> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AuditProcessConfigGetVo }
     */
    AuditProcessConfigGetVo entity2Vo(AuditProcessConfig source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigGetVo }>
     */
    List<AuditProcessConfigGetVo> entityList2VoList(List<AuditProcessConfig> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link AuditProcessConfigGetVo }
     */
    AuditProcessConfigGetVo viewDto2Vo(AuditProcessConfigViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigGetVo }>
     */
    List<AuditProcessConfigGetVo> viewDtoList2Vo(List<AuditProcessConfigViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AuditProcessConfigViewDto }>
     */
    PageInfo<AuditProcessConfigViewDto> entityPage2ViewPage(PageInfo<AuditProcessConfig> source);
}
