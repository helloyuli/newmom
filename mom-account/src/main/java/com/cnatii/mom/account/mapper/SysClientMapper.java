package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.SysClient;
import com.cnatii.mom.account.vo.input.SysClientPostVo;
import com.cnatii.mom.account.vo.input.SysClientPutVo;
import com.cnatii.mom.account.vo.output.SysClientGetVo;
import com.cnatii.mom.account.vo.query.SysClientQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountSysClientAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountSysClientModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 系统授权表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface SysClientMapper {

    SysClientMapper INSTANCE = Mappers.getMapper(SysClientMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountSysClientAddDto }
     */
    AccountSysClientAddDto postVo2Dto(SysClientPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link SysClient }
     */
    SysClient addDto2Entity(AccountSysClientAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link SysClient }>
     */
    List<SysClient> addDtoList2Entity(List<AccountSysClientAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountSysClientModifyDto }
     */
    AccountSysClientModifyDto putVo2Dto(SysClientPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link SysClient }
     */
    SysClient modifyDto2Entity(AccountSysClientModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountSysClientQueryDto }
     */
    AccountSysClientQueryDto queryVo2Dto(SysClientQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountSysClientViewDto }
     */
    AccountSysClientViewDto entity2ViewDto(SysClient source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountSysClientViewDto }>
     */
    List<AccountSysClientViewDto> entityList2ViewDtoList(List<SysClient> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link SysClientGetVo }
     */
    SysClientGetVo entity2Vo(SysClient source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SysClientGetVo }>
     */
    List<SysClientGetVo> entityList2VoList(List<SysClient> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link SysClientGetVo }
     */
    SysClientGetVo viewDto2Vo(AccountSysClientViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link SysClientGetVo }>
     */
    List<SysClientGetVo> viewDtoList2Vo(List<AccountSysClientViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountSysClientViewDto }>
     */
    PageInfo<AccountSysClientViewDto> entityPage2ViewPage(PageInfo<SysClient> source);
}
