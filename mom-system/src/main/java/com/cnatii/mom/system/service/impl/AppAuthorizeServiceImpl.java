package com.cnatii.mom.system.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.query.AccountUserQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.core.utils.CommonStringUtils;
import com.cnatii.mom.common.system.dto.add.SystemAppAuthorizeAddDto;
import com.cnatii.mom.common.system.dto.modify.InterfaceTabulationModifyDto;
import com.cnatii.mom.common.system.dto.modify.SystemAppAuthorizeModifyDto;
import com.cnatii.mom.common.system.dto.query.InterfaceTabulationQueryDto;
import com.cnatii.mom.common.system.dto.query.SystemAppAuthorizeQueryDto;
import com.cnatii.mom.common.system.dto.view.InterfaceTabulationViewDto;
import com.cnatii.mom.common.system.dto.view.SystemAppAuthorizeViewDto;
import com.cnatii.mom.system.biz.AppAuthorizeBiz;
import com.cnatii.mom.system.biz.InterfaceTabulationBiz;
import com.cnatii.mom.system.entity.AppAuthorize;
import com.cnatii.mom.system.entity.InterfaceTabulation;
import com.cnatii.mom.system.mapper.AppAuthorizeMapper;
import com.cnatii.mom.system.mapper.InterfaceTabulationMapper;
import com.cnatii.mom.system.service.AppAuthorizeService;
import com.cnatii.mom.system.vo.input.AppAuthorizePutStatusVo;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 应用授权 服务实现类
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Service
@RequiredArgsConstructor
public class AppAuthorizeServiceImpl implements AppAuthorizeService {

    private final AppAuthorizeBiz biz;
    private final InterfaceTabulationBiz interfaceTabulationBiz;
    private final AccountUserClient accountUserClient;

    // 授权动作
    private static final String ACTIONTYPE_ONE = "1";

    // 生成动作
    private static final String ACTIONTYPE_TWO = "2";

    // 禁用动作
    private static final String ACTIONTYPE_THREE = "3";

    /**
     * 时间转换格式
     **/
    private static DateTimeFormatter TIME_TTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * 添加
     *
     * @param addDto 添加dto
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 14:49:44
     */
    @Override
    public Boolean add(SystemAppAuthorizeAddDto addDto) {

        // 1.接口名称重复校验
        if (CollUtil.isNotEmpty(addDto.getInterfaceTabulationList())){
            List<String> interfaceTabulationIds = addDto.getInterfaceTabulationList().stream().map(InterfaceTabulationModifyDto::getId).toList();
            Set<String> tabulationSet = CollUtil.newHashSet(interfaceTabulationIds);
            if (tabulationSet.size() < interfaceTabulationIds.size()){
                throw new ServiceException("接口名称存在重复数据");
            }
            addDto.setInterfaceTabulationIds(String.join(",", interfaceTabulationIds));
        }

        // 2.处理授权时间
        if (CollUtil.isNotEmpty(addDto.getAuthTime())) {
            addDto.setStartTime(LocalDateTimeUtil.parse(addDto.getAuthTime().get(0), TIME_TTER));
            addDto.setEndTime(LocalDateTimeUtil.parse(addDto.getAuthTime().get(1), TIME_TTER));
        }

        return biz.add(addDto);
    }

    /**
     * 更新
     *
     * @param modifyDto 修改数据
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 15:14:22
     */
    @Override
    public Boolean update(SystemAppAuthorizeModifyDto modifyDto) {

        // 1.接口名称重复校验
        if (CollUtil.isNotEmpty(modifyDto.getInterfaceTabulationList())){
            List<String> interfaceTabulationIds = modifyDto.getInterfaceTabulationList().stream().map(InterfaceTabulationModifyDto::getId).toList();
            Set<String> tabulationSet = CollUtil.newHashSet(interfaceTabulationIds);
            if (tabulationSet.size() < interfaceTabulationIds.size()){
                throw new ServiceException("接口名称存在重复数据");
            }
            modifyDto.setInterfaceTabulationIds(String.join(",", interfaceTabulationIds));
        }

        // 2.处理授权时间
        if (CollUtil.isNotEmpty(modifyDto.getAuthTime())) {
            modifyDto.setStartTime(LocalDateTimeUtil.parse(modifyDto.getAuthTime().get(0), TIME_TTER));
            modifyDto.setEndTime(LocalDateTimeUtil.parse(modifyDto.getAuthTime().get(1), TIME_TTER));
        }

        return biz.update(modifyDto);
    }

    /**
     * 查询应用程序授权页面 (分页)
     *
     * @param queryAppAuthorizeDto 查询应用程序授权dto
     * @return {@link PageInfo }<{@link SystemAppAuthorizeViewDto }>
     * @author lifuhao
     * @date 2024/09/24 15:27:08
     */
    @Override
    public PageInfo<SystemAppAuthorizeViewDto> queryAppAuthorizePage(SystemAppAuthorizeQueryDto queryAppAuthorizeDto) {
        // 1、处理授权时间
        if (CollUtil.isNotEmpty(queryAppAuthorizeDto.getAuthTime())) {
            queryAppAuthorizeDto.setStartTime(LocalDateTimeUtil.parse(queryAppAuthorizeDto.getAuthTime().get(0), TIME_TTER));
            queryAppAuthorizeDto.setEndTime(LocalDateTimeUtil.parse(queryAppAuthorizeDto.getAuthTime().get(1), TIME_TTER));
        }

        PageInfo<SystemAppAuthorizeViewDto> systemAppAuthorizeViewDtoPageInfo = biz.queryAppAuthorizePage(queryAppAuthorizeDto);
        if (systemAppAuthorizeViewDtoPageInfo == null){
            return null;
        }
        List<SystemAppAuthorizeViewDto> systemAppAuthorizeViewDtoList = systemAppAuthorizeViewDtoPageInfo.getList();

        // 2、封装数据
        encapsulationData(systemAppAuthorizeViewDtoList);
        return systemAppAuthorizeViewDtoPageInfo;
    }

    /**
     * 更新状态
     *
     * @param putStatusVo 将状态设置为vo
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/09/24 16:06:49
     */
    @Override
    public Boolean updateStatus(AppAuthorizePutStatusVo putStatusVo) {
        // 1.根据ID查询对应的信息
        AppAuthorize appAuthorizeDto = biz.queryById(putStatusVo.getId());
        if (!Optional.ofNullable(appAuthorizeDto).isPresent()) {
            throw new ServiceException("应用授权信息不存在");
        }

        // 2.动作类型(1:授权动作|2:生成动作|3:禁用动作)
        if (Objects.equals(ACTIONTYPE_ONE, putStatusVo.getActionType())) {
            if (CommonStringUtils.isBlank(appAuthorizeDto.getSecretKey())) {
                throw new ServiceException("必须生成授权KEY才能审核通过");
            }
            appAuthorizeDto.setAuditStatus(putStatusVo.getActionStatus());
        } else if (Objects.equals(ACTIONTYPE_TWO, putStatusVo.getActionType()) && putStatusVo.getActionStatus()) {
            MD5 secretKeyMD5 = new MD5();
            String secretKey = secretKeyMD5.digestHex(UUID.randomUUID().toString());
            appAuthorizeDto.setSecretKey(secretKey);
        } else if (Objects.equals(ACTIONTYPE_THREE, putStatusVo.getActionType())) {
            appAuthorizeDto.setDisableStatus(putStatusVo.getActionStatus());
        }

        // 3.更新状态
        return biz.updateById(appAuthorizeDto);
    }

    /**
     * 按id查询
     *
     * @param id 身份证件
     * @return {@link SystemAppAuthorizeViewDto }
     * @author lifuhao
     * @date 2024/09/25 11:16:08
     */
    @Override
    public SystemAppAuthorizeViewDto queryById(String id) {
        AppAuthorize appAuthorize = biz.queryById(id);
        if (appAuthorize == null){
            return null;
        }
        SystemAppAuthorizeViewDto systemAppAuthorizeViewDto = AppAuthorizeMapper.INSTANCE.entity2ViewDto(appAuthorize);
        encapsulationData(Collections.singletonList(systemAppAuthorizeViewDto));
        return systemAppAuthorizeViewDto;
    }

    /**
     * 封装数据
     *
     * @param systemAppAuthorizeViewDtoList 系统应用程序授权查看数据列表
     * @author lifuhao
     * @date 2024/09/24 15:55:13
     */
    private void encapsulationData(List<SystemAppAuthorizeViewDto> systemAppAuthorizeViewDtoList) {
        // 1、获取所有接口的id
        List<String> interfaceTabulationIds = systemAppAuthorizeViewDtoList.stream().filter(s -> StrUtil.isNotBlank(s.getInterfaceTabulationIds()))
                .flatMap(s -> Arrays.stream(s.getInterfaceTabulationIds().split(","))).distinct().toList();

        // 2、获取所有授权用户的id
        List<String> userIds = systemAppAuthorizeViewDtoList.stream().filter(s -> StrUtil.isNotBlank(s.getAuthorizedUser()))
                .map(s -> s.getAuthorizedUser()).distinct().toList();

        // 3.获取授权用户信息键值对
        Map<String, AccountUserViewDto> accountUserViewDtoMap = new HashMap<>();
        List<AccountUserViewDto> accountUserViewDtos = accountUserClient.queryList(AccountUserQueryDto.builder().idList(userIds).build());
        if (CollUtil.isNotEmpty(accountUserViewDtos)){
             accountUserViewDtoMap = accountUserViewDtos.stream().collect(Collectors.toMap(AccountUserViewDto::getId, Function.identity()));
        }

        // 4、获取接口名称键值对 key:id value:entity
        Map<String, InterfaceTabulation> interfaceNameMap = new HashMap<>();
        if (CollUtil.isNotEmpty(interfaceTabulationIds)){
            List<InterfaceTabulation> interfaceTabulations = interfaceTabulationBiz.queryList(InterfaceTabulationQueryDto.builder().idList(interfaceTabulationIds).build());
            if (CollUtil.isNotEmpty(interfaceTabulations)){
                interfaceNameMap = interfaceTabulations.stream().collect(Collectors.toMap(InterfaceTabulation::getId, Function.identity()));
            }
        }

        // 5、处理数据
        for (SystemAppAuthorizeViewDto s : systemAppAuthorizeViewDtoList) {
            // 审核状态名称
            if (s.getAuditStatus()) {
                s.setAuditStatusName("已审核");
            } else {
                s.setAuditStatusName("待审核");
            }

            // 授权有效期
            if (s.getStartTime() != null && s.getEndTime() != null){
                s.setStartAndEndTime(s.getStartTime().format(TIME_TTER) + " - " + s.getEndTime().format(TIME_TTER));
            }

            // 授权接口名称组合
            if (StrUtil.isNotBlank(s.getInterfaceTabulationIds())) {
                List<String> interfaceTabulationNameList = new ArrayList<>();
                List<InterfaceTabulationViewDto> interfaceTabulationViewDtos = new ArrayList<>();
                for (String interfaceTabulationId : s.getInterfaceTabulationIds().split(",")) {
                    if (interfaceNameMap.containsKey(interfaceTabulationId)) {
                        InterfaceTabulation interfaceTabulation = interfaceNameMap.get(interfaceTabulationId);
                        interfaceTabulationNameList.add(interfaceTabulation.getInterfaceName());
                        interfaceTabulationViewDtos.add(InterfaceTabulationMapper.INSTANCE.entity2ViewDto(interfaceTabulation));
                    }
                }
                s.setInterfaceTabulationList(interfaceTabulationViewDtos);
                s.setInterfaceTabulationNames(String.join(",", interfaceTabulationNameList));
            }

            // 授权用户名称
            if (accountUserViewDtoMap.containsKey(s.getAuthorizedUser())){
                AccountUserViewDto accountUserViewDto = accountUserViewDtoMap.get(s.getAuthorizedUser());
                s.setAuthorizedUserName(accountUserViewDto.getName());

            }

            s.setAuthTime(Arrays.asList(s.getStartTime().format(TIME_TTER), s.getEndTime().format(TIME_TTER)));
        }
    }
}
