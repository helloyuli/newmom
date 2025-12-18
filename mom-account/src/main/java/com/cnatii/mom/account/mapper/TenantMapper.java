package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.Tenant;
import com.cnatii.mom.account.vo.input.TenantPostVo;
import com.cnatii.mom.account.vo.input.TenantPutVo;
import com.cnatii.mom.account.vo.output.TenantGetVo;
import com.cnatii.mom.account.vo.query.TenantQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountTenantAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountTenantModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountTenantQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 租户表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Mapper
public interface TenantMapper {

    TenantMapper INSTANCE = Mappers.getMapper(TenantMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountTenantAddDto }
     */
    AccountTenantAddDto postVo2Dto(TenantPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Tenant }
     */
    Tenant addDto2Entity(AccountTenantAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Tenant }>
     */
    List<Tenant> addDtoList2Entity(List<AccountTenantAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountTenantModifyDto }
     */
    AccountTenantModifyDto putVo2Dto(TenantPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Tenant }
     */
    Tenant modifyDto2Entity(AccountTenantModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountTenantQueryDto }
     */
    AccountTenantQueryDto queryVo2Dto(TenantQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountTenantViewDto }
     */
    AccountTenantViewDto entity2ViewDto(Tenant source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountTenantViewDto }>
     */
    List<AccountTenantViewDto> entityList2ViewDtoList(List<Tenant> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link TenantGetVo }
     */
    TenantGetVo entity2Vo(Tenant source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TenantGetVo }>
     */
    List<TenantGetVo> entityList2VoList(List<Tenant> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link TenantGetVo }
     */
    TenantGetVo viewDto2Vo(AccountTenantViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link TenantGetVo }>
     */
    List<TenantGetVo> viewDtoList2Vo(List<AccountTenantViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountTenantViewDto }>
     */
    PageInfo<AccountTenantViewDto> entityPage2ViewPage(PageInfo<Tenant> source);
}
