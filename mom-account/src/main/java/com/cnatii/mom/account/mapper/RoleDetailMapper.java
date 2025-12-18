package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.RoleDetail;
import com.cnatii.mom.account.vo.input.RoleDetailDeleteVo;
import com.cnatii.mom.account.vo.input.RoleDetailPostVo;
import com.cnatii.mom.account.vo.input.RoleDetailPutVo;
import com.cnatii.mom.account.vo.output.RoleDetailGetVo;
import com.cnatii.mom.account.vo.query.RoleDetailQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountRoleDetailAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleDetailModifyDto;
import com.cnatii.mom.common.account.dto.modify.RoleDetailDeleteDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleDetailQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleDetailViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 角色权限明细表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-16
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RoleDetailMapper {

    RoleDetailMapper INSTANCE = Mappers.getMapper(RoleDetailMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleDetailAddDto }
     */
    AccountRoleDetailAddDto postVo2Dto(RoleDetailPostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetail }
     */
    RoleDetail addDto2Entity(AccountRoleDetailAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetail }>
     */
    List<RoleDetail> addDtoList2Entity(List<AccountRoleDetailAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleDetailModifyDto }
     */
    AccountRoleDetailModifyDto putVo2Dto(RoleDetailPutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link RoleDetail }
     */
    RoleDetail modifyDto2Entity(AccountRoleDetailModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleDetailQueryDto }
     */
    AccountRoleDetailQueryDto queryVo2Dto(RoleDetailQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountRoleDetailViewDto }
     */
    AccountRoleDetailViewDto entity2ViewDto(RoleDetail source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountRoleDetailViewDto }>
     */
    List<AccountRoleDetailViewDto> entityList2ViewDtoList(List<RoleDetail> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailGetVo }
     */
    RoleDetailGetVo entity2Vo(RoleDetail source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailGetVo }>
     */
    List<RoleDetailGetVo> entityList2VoList(List<RoleDetail> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RoleDetailGetVo }
     */
    RoleDetailGetVo viewDto2Vo(AccountRoleDetailViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleDetailGetVo }>
     */
    List<RoleDetailGetVo> viewDtoList2Vo(List<AccountRoleDetailViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountRoleDetailViewDto }>
     */
    PageInfo<AccountRoleDetailViewDto> entityPage2ViewPage(PageInfo<RoleDetail> source);

    /**
     * 删除vo2 dto
     *
     * @param source 来源
     * @return {@link RoleDetailDeleteDto }
     */
    RoleDetailDeleteDto deleteVo2Dto(RoleDetailDeleteVo source);

    List<RoleDetail> viewDtoList2EntityList(List<AccountRoleDetailViewDto> source);
}
