package com.cnatii.mom.third.service;

import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.third.dto.mdm.*;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmResult;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmUserVo;

import java.util.List;

public interface MdmService {

    /**
     * MDM推送用户数据
     */
    List<MdmResult> saveOrUpdateUserList(List<MdmUserVo> list);

    /**
     * 人员应用关系_查询
     */
    AopMdmPageResult<List<GetAppUserResult>> getMdmAppUserList(AopMdmPageRequest<GetAppUserRequest> req);

    /**
     * 获取所有组织数据并构建组织树
     *
     * @param req 查询请求
     * @return 组织树列表
     */
    List<OrgTreeNode> getMdmOrgTree(AopMdmPageRequest<GetOrgRequest> req);

    /**
     * 同步组织树到account模块的dept
     *
     * @param req 查询请求
     * @return 同步结果
     */
    Boolean syncMdmOrgToDept(AopMdmPageRequest<GetOrgRequest> req, TenantEnum tenantEnum);
}
