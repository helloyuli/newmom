package com.cnatii.mom.product.mapper;

import com.cnatii.mom.common.product.dto.add.PurchaseOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.PurchaseOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.third.dto.escm.ThirdEScmAccessoriesDto;
import com.cnatii.mom.product.entity.PurchaseOrderDetail;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPostVo;
import com.cnatii.mom.product.vo.input.PurchaseOrderDetailPutVo;
import com.cnatii.mom.product.vo.output.*;
import com.cnatii.mom.product.vo.query.PurchaseOrderDetailQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 采购订单明细表 转换器
 * </p>
 *
 * @author WangY
 * @since 2024-05-08
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface PurchaseOrderDetailMapper {

    PurchaseOrderDetailMapper INSTANCE = Mappers.getMapper(PurchaseOrderDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailAddDto }
     */
    PurchaseOrderDetailAddDto postVo2Dto(PurchaseOrderDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetail }
     */
    PurchaseOrderDetail addDto2Entity(PurchaseOrderDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetail }>
     */
    List<PurchaseOrderDetail> addDtoList2Entity(List<PurchaseOrderDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailModifyDto }
     */
    PurchaseOrderDetailModifyDto putVo2Dto(PurchaseOrderDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetail }
     */
    PurchaseOrderDetail modifyDto2Entity(PurchaseOrderDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailQueryDto }
     */
    PurchaseOrderDetailQueryDto queryVo2Dto(PurchaseOrderDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailViewDto }
     */
    PurchaseOrderDetailViewDto entity2ViewDto(PurchaseOrderDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetailViewDto }>
     */
    List<PurchaseOrderDetailViewDto> entityList2ViewDtoList(List<PurchaseOrderDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailGetVo }
     */
    PurchaseOrderDetailGetVo entity2Vo(PurchaseOrderDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetailGetVo }>
     */
    List<PurchaseOrderDetailGetVo> entityList2VoList(List<PurchaseOrderDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link PurchaseOrderDetailGetVo }
     */
    PurchaseOrderDetailGetVo viewDto2Vo(PurchaseOrderDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetailGetVo }>
     */
    List<PurchaseOrderDetailGetVo> viewDtoList2Vo(List<PurchaseOrderDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link PurchaseOrderDetailViewDto }>
     */
    PageInfo<PurchaseOrderDetailViewDto> entityPage2ViewPage(PageInfo<PurchaseOrderDetail> source);

    /**
     * 查看dto列表2导出vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetailExportVo }>
     */
    List<PurchaseOrderDetailExportVo> viewDtoList2ExportVoList(List<PurchaseOrderDetailViewDto> source);

    /**
     * 查看dto列表2导出获取vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link PurchaseOrderDetailsExcelGetVo }>
     */
    List<PurchaseOrderDetailsExcelGetVo> viewDtoList2ExportGetVoList(List<PurchaseOrderDetailViewDto> source);

    List<ThirdEScmAccessoriesGetVo> accessoriesDto2AccessoriesVo(List<ThirdEScmAccessoriesDto> source);
}
