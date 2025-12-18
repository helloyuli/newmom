package com.cnatii.mom.common.account.dto;

import lombok.Data;

import java.util.List;

/**
 * 组织树节点
 */
@Data
public class OrgTreeNode {
    /**
     * 组织编码
     */
    private String mdmCode;

    /**
     * 上级组织单位
     */
    private String parent;

    /**
     * 名称多语言
     */
    private String mdmName;

    /**
     * 子节点列表
     */
    private List<OrgTreeNode> children;
}

