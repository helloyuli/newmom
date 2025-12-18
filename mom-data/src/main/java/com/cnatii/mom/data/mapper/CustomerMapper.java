package com.cnatii.mom.data.mapper;

import com.cnatii.mom.common.data.dto.add.DataCustomerAddDto;
import com.cnatii.mom.common.data.dto.modify.DataCustomerModifyDto;
import com.cnatii.mom.common.data.dto.query.DataCustomerQueryDto;
import com.cnatii.mom.common.data.dto.view.DataCustomerViewDto;
import com.cnatii.mom.data.entity.Customer;
import com.cnatii.mom.data.vo.input.CustomerPostVo;
import com.cnatii.mom.data.vo.input.CustomerPutVo;
import com.cnatii.mom.data.vo.output.CustomerGetVo;
import com.cnatii.mom.data.vo.query.CustomerQueryVo;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 客商档案 转换器
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface CustomerMapper {

    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link DataCustomerAddDto }
     */
    DataCustomerAddDto postVo2Dto(CustomerPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Customer }
     */
    Customer addDto2Entity(DataCustomerAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Customer }>
     */
    List<Customer> addDtoList2Entity(List<DataCustomerAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link DataCustomerModifyDto }
     */
    DataCustomerModifyDto putVo2Dto(CustomerPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Customer }
     */
    Customer modifyDto2Entity(DataCustomerModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link DataCustomerQueryDto }
     */
    DataCustomerQueryDto queryVo2Dto(CustomerQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link DataCustomerViewDto }
     */
    DataCustomerViewDto entity2ViewDto(Customer source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link DataCustomerViewDto }>
     */
    List<DataCustomerViewDto> entityList2ViewDtoList(List<Customer> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link CustomerGetVo }
     */
    CustomerGetVo entity2Vo(Customer source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CustomerGetVo }>
     */
    List<CustomerGetVo> entityList2VoList(List<Customer> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link CustomerGetVo }
     */
    CustomerGetVo viewDto2Vo(DataCustomerViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link CustomerGetVo }>
     */
    List<CustomerGetVo> viewDtoList2Vo(List<DataCustomerViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link DataCustomerViewDto }>
     */
    PageInfo<DataCustomerViewDto> entityPage2ViewPage(PageInfo<Customer> source);
}
