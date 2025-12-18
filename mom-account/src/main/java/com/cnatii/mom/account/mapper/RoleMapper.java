package com.cnatii.mom.account.mapper;

import com.cnatii.mom.account.entity.Role;
import com.cnatii.mom.account.vo.input.RolePostVo;
import com.cnatii.mom.account.vo.input.RolePutVo;
import com.cnatii.mom.account.vo.output.RoleGetVo;
import com.cnatii.mom.account.vo.query.RoleQueryVo;
import com.cnatii.mom.common.account.dto.add.AccountRoleAddDto;
import com.cnatii.mom.common.account.dto.modify.AccountRoleModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import com.github.pagehelper.PageInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * <p>
 * 角色权限表 转换器
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Mapper(builder = @org.mapstruct.Builder(disableBuilder = true))
public interface RoleMapper {

    RoleMapper INSTANCE = Mappers.getMapper(RoleMapper.class);

    /**
     * postVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleAddDto }
     */
    AccountRoleAddDto postVo2Dto(RolePostVo source);

    /**
     * addDto转换实体
     *
     * @param source 来源
     * @return {@link Role }
     */
    Role addDto2Entity(AccountRoleAddDto source);

    /**
     * addDtoList转换实体
     *
     * @param source 来源
     * @return {@link List }<{@link Role }>
     */
    List<Role> addDtoList2Entity(List<AccountRoleAddDto> source);

    /**
     * putVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleModifyDto }
     */
    AccountRoleModifyDto putVo2Dto(RolePutVo source);

    /**
     * modifyDto转换实体
     *
     * @param source 来源
     * @return {@link Role }
     */
    Role modifyDto2Entity(AccountRoleModifyDto source);

    /**
     * queryVo转换dto
     *
     * @param source 来源
     * @return {@link AccountRoleQueryDto }
     */
    AccountRoleQueryDto queryVo2Dto(RoleQueryVo source);

    /**
     * 实体转换viewDto
     *
     * @param source 来源
     * @return {@link AccountRoleViewDto }
     */
    AccountRoleViewDto entity2ViewDto(Role source);

    /**
     * 实体列表转换viewDto列表
     *
     * @param source 来源
     * @return {@link List }<{@link AccountRoleViewDto }>
     */
    List<AccountRoleViewDto> entityList2ViewDtoList(List<Role> source);

    /**
     * 实体转换vo
     *
     * @param source 来源
     * @return {@link RoleGetVo }
     */
    RoleGetVo entity2Vo(Role source);

    /**
     * 实体列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleGetVo }>
     */
    List<RoleGetVo> entityList2VoList(List<Role> source);

    /**
     * viewDto转换vo
     *
     * @param source 来源
     * @return {@link RoleGetVo }
     */
    RoleGetVo viewDto2Vo(AccountRoleViewDto source);

    /**
     * viewDto列表转换vo列表
     *
     * @param source 来源
     * @return {@link List }<{@link RoleGetVo }>
     */
    List<RoleGetVo> viewDtoList2Vo(List<AccountRoleViewDto> source);

    /**
     * 实体页面转换视图页面
     *
     * @param source 来源
     * @return {@link PageInfo }<{@link AccountRoleViewDto }>
     */
    PageInfo<AccountRoleViewDto> entityPage2ViewPage(PageInfo<Role> source);

    List<Role> viewDtoList2EntityList(List<AccountRoleViewDto> source);
}
