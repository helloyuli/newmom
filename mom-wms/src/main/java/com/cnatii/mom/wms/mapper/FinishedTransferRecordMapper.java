package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.FinishedTransferRecordAddDto;
import com.cnatii.mom.common.wms.dto.modify.FinishedTransferRecordModifyDto;
import com.cnatii.mom.common.wms.dto.query.FinishedTransferRecordQueryDto;
import com.cnatii.mom.common.wms.dto.view.FinishedTransferRecordViewDto;
import com.cnatii.mom.wms.entity.FinishedTransferRecord;
import com.cnatii.mom.wms.vo.input.FinishedTransferRecordPostVo;
import com.cnatii.mom.wms.vo.input.FinishedTransferRecordPutVo;
import com.cnatii.mom.wms.vo.output.FinishedTransferRecordGetVo;
import com.cnatii.mom.wms.vo.query.FinishedTransferRecordQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 成品仓调拨记录表 转换器
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface FinishedTransferRecordMapper {


    FinishedTransferRecordMapper INSTANCE = Mappers.getMapper(FinishedTransferRecordMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordAddDto }
     */
    FinishedTransferRecordAddDto postVo2Dto(FinishedTransferRecordPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link FinishedTransferRecord }
     */
    FinishedTransferRecord addDto2Entity(FinishedTransferRecordAddDto source);

    /**
     * addDto列表转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedTransferRecord }>
     */
    List<FinishedTransferRecord> addDtoList2Entity(List<FinishedTransferRecordAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordModifyDto }
     */
    FinishedTransferRecordModifyDto putVo2Dto(FinishedTransferRecordPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link FinishedTransferRecord }
     */
    FinishedTransferRecord modifyDto2Entity(FinishedTransferRecordModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordQueryDto }
     */
    FinishedTransferRecordQueryDto queryVo2Dto(FinishedTransferRecordQueryVo source);

    /**
     * 实体转换视图dto
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordViewDto }
     */
    FinishedTransferRecordViewDto entity2ViewDto(FinishedTransferRecord source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedTransferRecordViewDto }>
     */
    List<FinishedTransferRecordViewDto> entityList2ViewDtoList(List<FinishedTransferRecord> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordGetVo }
     */
    FinishedTransferRecordGetVo entity2Vo(FinishedTransferRecord source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedTransferRecordGetVo }>
     */
    List<FinishedTransferRecordGetVo> entityList2VoList(List<FinishedTransferRecord> source);

    /**
     * viewDto转vo
     *
     * @param source 来源
     * @return {@link FinishedTransferRecordGetVo }
     */
    FinishedTransferRecordGetVo viewDto2Vo(FinishedTransferRecordViewDto source);

    /**
     * viewDto列表转vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link FinishedTransferRecordGetVo }>
     */
    List<FinishedTransferRecordGetVo> viewDtoList2Vo(List<FinishedTransferRecordViewDto> source);

    /**
     * 实体page转viewPage
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link FinishedTransferRecordViewDto }>
     */
    PageInfo<FinishedTransferRecordViewDto> entityPage2ViewPage(PageInfo<FinishedTransferRecord> source);
}
