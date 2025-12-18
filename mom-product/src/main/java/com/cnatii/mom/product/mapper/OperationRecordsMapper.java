package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.OperationRecordsAddDto;
import com.cnatii.mom.common.product.dto.modify.OperationRecordsModifyDto;
import com.cnatii.mom.common.product.dto.query.OperationRecordsQueryDto;
import com.cnatii.mom.common.product.dto.view.OperationRecordsViewDto;
import com.cnatii.mom.product.entity.OperationRecords;
import com.cnatii.mom.product.vo.input.OperationRecordsPostVo;
import com.cnatii.mom.product.vo.input.OperationRecordsPutVo;
import com.cnatii.mom.product.vo.output.OperationRecordsGetVo;
import com.cnatii.mom.product.vo.query.OperationRecordsQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购销售订单操作记录 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface OperationRecordsMapper {

    OperationRecordsMapper INSTANCE = Mappers.getMapper(OperationRecordsMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link OperationRecordsAddDto }
     */
    OperationRecordsAddDto postVo2Dto(OperationRecordsPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link OperationRecords }
     */
    OperationRecords addDto2Entity(OperationRecordsAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link OperationRecords }>
     */
    List<OperationRecords> addDtoList2Entity(List<OperationRecordsAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link OperationRecordsModifyDto }
     */
    OperationRecordsModifyDto putVo2Dto(OperationRecordsPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link OperationRecords }
     */
    OperationRecords modifyDto2Entity(OperationRecordsModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link OperationRecordsQueryDto }
     */
    OperationRecordsQueryDto queryVo2Dto(OperationRecordsQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link OperationRecordsViewDto }
     */
    OperationRecordsViewDto entity2ViewDto(OperationRecords source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link OperationRecordsViewDto }>
     */
    List<OperationRecordsViewDto> entityList2ViewDtoList(List<OperationRecords> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link OperationRecordsGetVo }
     */
    OperationRecordsGetVo entity2Vo(OperationRecords source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OperationRecordsGetVo }>
     */
    List<OperationRecordsGetVo> entityList2VoList(List<OperationRecords> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link OperationRecordsGetVo }
     */
    OperationRecordsGetVo viewDto2Vo(OperationRecordsViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link OperationRecordsGetVo }>
     */
    List<OperationRecordsGetVo> viewDtoList2Vo(List<OperationRecordsViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link OperationRecordsViewDto }>
     */
    PageInfo<OperationRecordsViewDto> entityPage2ViewPage(PageInfo<OperationRecords> source);
}
