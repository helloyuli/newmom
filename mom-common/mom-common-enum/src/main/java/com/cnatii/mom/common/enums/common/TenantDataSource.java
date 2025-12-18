package com.cnatii.mom.common.enums.common;

import lombok.Getter;

/**
 * 租户数据源枚举
 *
 * @author WangY
 * @date 2025/05/18
 */
@Getter
public enum TenantDataSource {



    /**
     * Req success rest response code.
     */
    CHANG_TING("1501","master", "长汀"),
    TONG_AN("1C00","tenant-ta", "同安");

    private String tenantId;

    private String dataCode;

    private String msg;

    TenantDataSource(String tenantId, String dataCode, String msg) {
        this.tenantId = tenantId;
        this.dataCode = dataCode;
        this.msg = msg;
    }

    /**
     * 通过租户id获取数据源code  如果获取不到则返回主数据源code
     *
     * @param tenantId 租户id
     * @return {@link String }
     */
    public static String getCodeByTenantId(String tenantId){
        TenantDataSource[] values = TenantDataSource.values();

        for (TenantDataSource value : values) {
            if(value.tenantId.equals(tenantId)){
                return value.dataCode;
            }
        }
        return CHANG_TING.getDataCode();
    }


    public String getTenantId() {
        return tenantId;
    }

    public String getDataCode() {
        return dataCode;
    }

    public String getMsg() {
        return msg;
    }
}
