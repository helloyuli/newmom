package com.cnatii.mom.third.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.cnatii.mom.common.account.client.AccountDeptClient;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.account.dto.OrgTreeNode;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import com.cnatii.mom.common.enums.account.TenantEnum;
import com.cnatii.mom.common.enums.third.ThirdApiCode;
import com.cnatii.mom.common.log.dto.ThirdApiLogEntity;
import com.cnatii.mom.common.log.service.EsThirdApiLogService;
import com.cnatii.mom.common.third.dto.mdm.*;
import com.cnatii.mom.third.service.MdmService;
import com.cnatii.mom.third.thirdparty.ApiFlagConstant;
import com.cnatii.mom.third.thirdparty.aop.AopConfig;
import com.cnatii.mom.third.thirdparty.aop.IAopClient;
import com.cnatii.mom.third.thirdparty.mdm.model.IMdmPushData;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmResult;
import com.cnatii.mom.third.thirdparty.mdm.model.MdmUserVo;
import jakarta.annotation.Resource;
import jodd.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
public class MdmServiceImpl implements MdmService {
    @Resource
    private EsThirdApiLogService esThirdApiLogService;
    @Resource
    private AccountUserClient accountUserClient;
    @Resource
    private AccountDeptClient accountDeptClient;

    @Resource
    private IAopClient iAopClient;
    @Resource
    private AopConfig aopConfig;
    /**
     * 账号与应用关系_查询
     */
    private final String userParApi = "/anta/mdm/demdm-api/open/api/v2/selectApi/PAR_QUERY/1.0.0";
    /**
     * 组织信息
     */
    private final String orgApi = "/anta/mdm/demdm-api/open/api/v2/selectApi/HR_M_ORG_INFO_QUERY/1.0.0";

    @Override
    public List<MdmResult> saveOrUpdateUserList(List<MdmUserVo> list) {
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.MDM_FLAG)
                .setServerName(ThirdApiCode.MDMUSERDATAPUSH.name())
                .setMethod(ThirdApiCode.MDMUSERDATAPUSH.getCode());

        thirdApiLogEntity.setRequestTime(LocalDateTime.now())
                .setRequestMessage(JSON.toJSONString(list));
        try {
            DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            List<AccountUserViewDto> dataList = list.stream().filter(s -> StringUtils.isNotBlank(s.getRsv06()))
                    .map(s -> AccountUserViewDto.builder().workNo(s.getEmpid())
                            .name(s.getEname())
                            .leavingDate(LocalDate.parse(s.getRsv06(), dateTimeFormatter))
                            .build()).toList();
            thirdApiLogEntity.setMessage("MDM用户数据推送条数：" + list.size() + ";离职帐号数：" + dataList.size());
            if (CollUtil.isNotEmpty(dataList)) {
                accountUserClient.pushMdmUser(dataList);
            }
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        } catch (Exception e) {
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            log.error("{}调用异常", ThirdApiCode.MDMUSERDATAPUSH.name(), e);
        }

        return list.stream().map(i -> {
            MdmResult mdmResult = new MdmResult();
            mdmResult.setUuid(i.getUuid());
            mdmResult.setSynStatus(0L);
            mdmResult.setSynResult("同步成功");
            mdmResult.setCode(i.getCode());
            return mdmResult;
        }).collect(Collectors.toList());
    }

    @Override
    public AopMdmPageResult<List<GetAppUserResult>> getMdmAppUserList(AopMdmPageRequest<GetAppUserRequest> req) {
        initAopParam(req);
        if (req.getData() != null && StringUtil.isEmpty(req.getData().getAppcode())) {
            req.getData().setAppcode(aopConfig.getAppCode());
        }
        AopMdmPageResult<List<GetAppUserResult>> list = iAopClient.post(aopConfig.getMdmKey() + userParApi, req, new TypeReference<>() {
        });
        list.setAppcode(aopConfig.getAppCode());
        return list;
    }

    private AopMdmPageResult<List<GetOrgResult>> getMdmAOrgList(AopMdmPageRequest<GetOrgRequest> req) {
        initAopParam(req);
        return iAopClient.post(aopConfig.getMdmKey() + orgApi, req, new TypeReference<>() {
        });
    }

    /**
     * 获取所有组织数据并构建组织树
     *
     * @param req 查询请求
     * @return 组织树列表
     */
    @Override
    public List<OrgTreeNode> getMdmOrgTree(AopMdmPageRequest<GetOrgRequest> req) {
        // 分页获取所有组织数据
        List<GetOrgResult> allOrgList = getAllOrgList(req);
        if (CollUtil.isEmpty(allOrgList)) {
            return new ArrayList<>();
        }
        // 构建组织树
        return buildOrgTree(allOrgList);
    }

    /**
     * 分页获取所有组织数据，每次获取500条
     *
     * @param req 查询请求
     * @return 所有组织数据列表
     */
    private List<GetOrgResult> getAllOrgList(AopMdmPageRequest<GetOrgRequest> req) {
        List<GetOrgResult> allOrgList = new ArrayList<>();
        int pageSize = 500;
        int currentPage = 1;
        boolean hasMore = true;

        while (hasMore) {
            // 创建分页请求
            AopMdmPageRequest<GetOrgRequest> pageReq = new AopMdmPageRequest<>();
            if (req.getUuid() != null) {
                pageReq.setUuid(req.getUuid());
            }
            if (req.getFormCode() != null) {
                pageReq.setFormCode(req.getFormCode());
            }
            if (req.getData() != null) {
                pageReq.setData(req.getData());
            }
            pageReq.setPage(String.valueOf(currentPage));
            pageReq.setPageSize(String.valueOf(pageSize));

            // 调用接口获取数据
            AopMdmPageResult<List<GetOrgResult>> result = getMdmAOrgList(pageReq);
            if (result == null || result.getData() == null) {
                break;
            }

            List<GetOrgResult> pageData = result.getData();
            if (CollUtil.isNotEmpty(pageData)) {
                allOrgList.addAll(pageData);
            }

            // 判断是否还有更多数据
            if (pageData.size() < pageSize || Boolean.TRUE.equals(result.getLastPage())) {
                hasMore = false;
            } else {
                currentPage++;
            }
        }

        return allOrgList;
    }

    /**
     * 根据PARENT字段构建组织树
     *
     * @param orgList 组织列表
     * @return 组织树列表
     */
    private List<OrgTreeNode> buildOrgTree(List<GetOrgResult> orgList) {
        if (CollUtil.isEmpty(orgList)) {
            return new ArrayList<>();
        }

        // 转换为树节点并建立映射关系
        Map<String, OrgTreeNode> nodeMap = new HashMap<>();
        Map<String, Boolean> hasParentMap = new HashMap<>();

        // 第一遍遍历：创建所有节点
        for (GetOrgResult org : orgList) {
            OrgTreeNode node = new OrgTreeNode();
            node.setMdmCode(org.getMDM_CODE());
            node.setParent(org.getPARENT());
            node.setMdmName(getDeptNameFromMultiLang(org.getMULTI_LANG()));
            node.setChildren(new ArrayList<>());

            if (org.getMDM_CODE() != null) {
                nodeMap.put(org.getMDM_CODE(), node);
                hasParentMap.put(org.getMDM_CODE(), false);
            }
        }

        // 第二遍遍历：建立父子关系
        for (GetOrgResult org : orgList) {
            OrgTreeNode node = nodeMap.get(org.getMDM_CODE());
            if (node == null) {
                continue;
            }

            String parentCode = org.getPARENT();
            if (StringUtils.isNotBlank(parentCode) && nodeMap.containsKey(parentCode)) {
                // 添加到父节点的子节点列表
                OrgTreeNode parentNode = nodeMap.get(parentCode);
                if (parentNode.getChildren() == null) {
                    parentNode.setChildren(new ArrayList<>());
                }
                parentNode.getChildren().add(node);
                // 标记该节点有父节点
                hasParentMap.put(org.getMDM_CODE(), true);
            }
        }

        // 找出所有根节点（没有父节点的节点）
        List<OrgTreeNode> rootNodes = new ArrayList<>();
        for (GetOrgResult org : orgList) {
            if (org.getMDM_CODE() != null && Boolean.FALSE.equals(hasParentMap.get(org.getMDM_CODE()))) {
                OrgTreeNode rootNode = nodeMap.get(org.getMDM_CODE());
                if (rootNode != null) {
                    rootNodes.add(rootNode);
                }
            }
        }

        return rootNodes;
    }

    /**
     * 从MULTI_LANG中获取LANG为"zh-CN"的STEXT字段作为部门名称
     *
     * @param multiLangList 多语言列表
     * @return 部门名称
     */
    private String getDeptNameFromMultiLang(List<MdmMultiLang> multiLangList) {
        if (CollUtil.isEmpty(multiLangList)) {
            return "";
        }
        return multiLangList.stream()
                .filter(lang -> "zh-CN".equals(lang.getLang()))
                .map(MdmMultiLang::getText)
                .findFirst()
                .orElse("");
    }

    /**
     * 同步组织树到account模块的dept
     *
     * @param req 查询请求
     * @return 同步结果
     */
    @Override
    public Boolean syncMdmOrgToDept(AopMdmPageRequest<GetOrgRequest> req, TenantEnum tenantEnum) {
        try {
            // 获取所有组织数据
            List<OrgTreeNode> allOrgList = getMdmOrgTree(req);
            if (CollUtil.isEmpty(allOrgList)) {
                log.warn("未获取到组织数据");
                return false;
            }

            // 转发数据到account模块进行同步
            return accountDeptClient.syncMdmOrgToDept(tenantEnum.getCode(), allOrgList);
        } catch (Exception e) {
            log.error("同步组织树到dept异常", e);
            return false;
        }
    }

    private <T> void initAopParam(AopMdmPageRequest<T> req) {
        if (StringUtils.isEmpty(req.getUuid())) {
            req.setUuid(UUID.randomUUID().toString());
        }
        if (StringUtils.isEmpty(req.getFormCode())) {
            req.setFormCode("ALL");
        }
        if (StringUtils.isEmpty(req.getPage())) {
            req.setPage("1");
            req.setPageSize("100");
        }
    }


    public <T extends List<R>, R extends IMdmPushData> List<MdmResult> common(Function<T, List<MdmResult>> func, ThirdApiCode apiCode, T list) {
        ThirdApiLogEntity thirdApiLogEntity = new ThirdApiLogEntity(ApiFlagConstant.MDM_FLAG)
                .setServerName(apiCode.name())
                .setMethod(apiCode.getCode());

        thirdApiLogEntity.setRequestTime(LocalDateTime.now())
                .setRequestMessage(JSON.toJSONString(list));

        List<MdmResult> res = null;
        boolean success = true;
        try {
            // 调用MDM服务
            res = func.apply(list);
            if (res == null || res.isEmpty()) {
                success = false;
            }
            thirdApiLogEntity.setResponseMessage(JSON.toJSONString(res));
        } catch (Exception e) {
            success = false;
            log.error("{}调用异常", apiCode.name(), e);
        }
        if (success) {
            esThirdApiLogService.infoLog(thirdApiLogEntity);
        } else {
            esThirdApiLogService.errorLog(thirdApiLogEntity);
            res = list.stream().map(i -> {
                MdmResult mdmResult = new MdmResult();
                mdmResult.setUuid(i.getUuid());
                mdmResult.setSynStatus(1L);
                mdmResult.setSynResult("服务异常");
                mdmResult.setCode(i.getCode());
                return mdmResult;
            }).collect(Collectors.toList());
        }
        return res;
    }
}
