package com.cnatii.mom.wms.mapper;

import com.cnatii.mom.common.wms.dto.add.QualityReceiptAddDto;
import com.cnatii.mom.common.wms.dto.modify.QualityReceiptModifyDto;
import com.cnatii.mom.common.wms.dto.query.QualityReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.QualityReceiptViewDto;
import com.cnatii.mom.wms.entity.QualityReceipt;
import com.cnatii.mom.wms.vo.input.QualityReceiptPostVo;
import com.cnatii.mom.wms.vo.input.QualityReceiptPutVo;
import com.cnatii.mom.wms.vo.output.QualityReceiptGetVo;
import com.cnatii.mom.wms.vo.query.QualityReceiptQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * WMS检验单 转换器
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface QualityReceiptMapper {

    QualityReceiptMapper INSTANCE = Mappers.getMapper(QualityReceiptMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link QualityReceiptAddDto }
     */
    QualityReceiptAddDto postVo2Dto(QualityReceiptPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link QualityReceipt }
     */
    QualityReceipt addDto2Entity(QualityReceiptAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link QualityReceipt }>
     */
    List<QualityReceipt> addDtoList2Entity(List<QualityReceiptAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link QualityReceiptModifyDto }
     */
    QualityReceiptModifyDto putVo2Dto(QualityReceiptPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link QualityReceipt }
     */
    QualityReceipt modifyDto2Entity(QualityReceiptModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link QualityReceiptQueryDto }
     */
    QualityReceiptQueryDto queryVo2Dto(QualityReceiptQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link QualityReceiptViewDto }
     */
    QualityReceiptViewDto entity2ViewDto(QualityReceipt source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityReceiptViewDto }>
     */
    List<QualityReceiptViewDto> entityList2ViewDtoList(List<QualityReceipt> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link QualityReceiptGetVo }
     */
    QualityReceiptGetVo entity2Vo(QualityReceipt source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityReceiptGetVo }>
     */
    List<QualityReceiptGetVo> entityList2VoList(List<QualityReceipt> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link QualityReceiptGetVo }
     */
    QualityReceiptGetVo viewDto2Vo(QualityReceiptViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link QualityReceiptGetVo }>
     */
    List<QualityReceiptGetVo> viewDtoList2Vo(List<QualityReceiptViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link QualityReceiptViewDto }>
     */
    PageInfo<QualityReceiptViewDto> entityPage2ViewPage(PageInfo<QualityReceipt> source);
}
