package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountDeptClientFallback;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.add.AccountDeptAddDto;
import com.cnatii.mom.common.account.dto.add.getHrParam;
import com.cnatii.mom.common.account.dto.modify.AccountDeptModifyDto;
import com.cnatii.mom.common.account.dto.query.AccountDeptQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountDeptViewDto;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 部门表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/dept", contextId = "AccountDeptClient", fallback = AccountDeptClientFallback.class)
public interface AccountDeptClient {

    /**
     * 查询所有部门信息
     *
     * @param queryAccountDeptDto
     * @return
     */
    @PostMapping(value = "/get-all")
    List<AccountDeptViewDto> getAll(@RequestBody AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 同步部门
     *
     * @param param
     */
    @PostMapping("/syncDept")
    Boolean syncDept(@RequestBody getHrParam param);

    /**
     * 同步主数据部门
     *
     * @param param
     */
    @PostMapping("/syncMdpDept")
    Boolean syncMdpDept(@RequestBody getHrParam param);

    /**
     * 根据条件查询对应的部门信息
     *
     * @param queryAccountDeptDto
     * @return
     */
    @PostMapping("/getDept")
    AccountDeptViewDto getAccountDept(@RequestBody AccountDeptQueryDto queryAccountDeptDto);

    /**
     * 查询dept树
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountDeptViewDto }>
     */
    @PostMapping("/queryDeptTree")
    List<AccountDeptViewDto> queryDeptTree(@RequestBody AccountDeptQueryDto queryDto);

    /**
     * 通过主键查询部门记录
     *
     * @param queryDto 查询dto
     * @return {@link AccountDeptViewDto }
     */
    @PostMapping("/queryById")
    AccountDeptViewDto queryById(@RequestBody AccountDeptQueryDto queryDto);

    /**
     * 双周计划专用  用于获取特定班组数据
     *
     * @param queryAccountDeptVo 查询账户部门
     * @return {@link RestResult }<{@link List }<{@link AccountDeptViewDto }>>
     * @author lifuhao
     * @date 2025/02/17 20:03:11
     */
    @PostMapping("/queryListByLineId")
    List<AccountDeptViewDto> queryListByLineId(@RequestBody AccountDeptQueryDto queryAccountDeptVo);

    /**
     * 查询部门树状数据数据
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryDeptOneList")
    List<AccountDeptViewDto> queryDeptOneList(@RequestBody AccountDeptQueryDto queryDto);

    /**
     * 新增部门
     *
     * @param addDto 新增部门DTO
     * @return 新增结果
     */
    @PostMapping("/add")
    Boolean add(@RequestBody AccountDeptAddDto addDto);

    /**
     * 更新部门
     *
     * @param modifyDto 更新部门DTO
     * @return 更新结果
     */
    @PostMapping("/update")
    Boolean update(@RequestBody AccountDeptModifyDto modifyDto);

    /**
     * 同步MDM组织数据到部门
     *
     * @param orgList MDM组织数据列表
     * @return 同步结果
     */
    @PostMapping("/syncMdmOrgToDept")
    Boolean syncMdmOrgToDept(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody List<OrgTreeNode> orgList);
}
