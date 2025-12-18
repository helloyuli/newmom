package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.AuditProcessConfigConfirmAddDto;
import com.cnatii.mom.common.data.dto.modify.AuditProcessConfigConfirmModifyDto;
import com.cnatii.mom.common.data.dto.query.AuditProcessConfigConfirmQueryDto;
import com.cnatii.mom.common.data.dto.view.AuditProcessConfigConfirmViewDto;
import com.cnatii.mom.data.entity.AuditProcessConfigConfirm;
import com.cnatii.mom.data.vo.input.AuditProcessConfigConfirmPostVo;
import com.cnatii.mom.data.vo.input.AuditProcessConfigConfirmPutVo;
import com.cnatii.mom.data.vo.output.AuditProcessConfigConfirmGetVo;
import com.cnatii.mom.data.vo.query.AuditProcessConfigConfirmQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 审核流程配置确认表 转换器
 * </p>
 *
 * @author hcy
 * @since 2025-07-21
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface AuditProcessConfigConfirmMapper {


    AuditProcessConfigConfirmMapper INSTANCE = Mappers.getMapper(AuditProcessConfigConfirmMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmAddDto }
     */
    AuditProcessConfigConfirmAddDto postVo2Dto(AuditProcessConfigConfirmPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirm }
     */
    AuditProcessConfigConfirm addDto2Entity(AuditProcessConfigConfirmAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigConfirm }>
     */
    List<AuditProcessConfigConfirm> addDtoList2Entity(List<AuditProcessConfigConfirmAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmModifyDto }
     */
    AuditProcessConfigConfirmModifyDto putVo2Dto(AuditProcessConfigConfirmPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirm }
     */
    AuditProcessConfigConfirm modifyDto2Entity(AuditProcessConfigConfirmModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmQueryDto }
     */
    AuditProcessConfigConfirmQueryDto queryVo2Dto(AuditProcessConfigConfirmQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmViewDto }
     */
    AuditProcessConfigConfirmViewDto entity2ViewDto(AuditProcessConfigConfirm source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigConfirmViewDto }>
     */
    List<AuditProcessConfigConfirmViewDto> entityList2ViewDtoList(List<AuditProcessConfigConfirm> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmGetVo }
     */
    AuditProcessConfigConfirmGetVo entity2Vo(AuditProcessConfigConfirm source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigConfirmGetVo }>
     */
    List<AuditProcessConfigConfirmGetVo> entityList2VoList(List<AuditProcessConfigConfirm> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link AuditProcessConfigConfirmGetVo }
     */
    AuditProcessConfigConfirmGetVo viewDto2Vo(AuditProcessConfigConfirmViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link AuditProcessConfigConfirmGetVo }>
     */
    List<AuditProcessConfigConfirmGetVo> viewDtoList2Vo(List<AuditProcessConfigConfirmViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AuditProcessConfigConfirmViewDto }>
     */
    PageInfo<AuditProcessConfigConfirmViewDto> entityPage2ViewPage(PageInfo<AuditProcessConfigConfirm> source);
}
