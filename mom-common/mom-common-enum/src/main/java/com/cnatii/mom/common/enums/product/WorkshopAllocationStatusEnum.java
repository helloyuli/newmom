package com.cnatii.mom.common.enums.product;

/**
 * 加工方案状态枚举
 * @author hcy
 */
public enum WorkshopAllocationStatusEnum {
    // 包类型:1小包次,2裁片部件包
    TO_BE_IMPROVED("待完善", 1),
    WAIT_AUDIT("待审核", 2),
    AUDITED("已审核", 3),

    REVIEW_FAILED("审核不通过", 4),
    /**
     * 无需设置
     */
    NO_NEED_TO_SET("无需设定", 5);
    private final Integer code;

    /**
     * 名称
     */
    private final String name;

    /**
     * 构造函数
     *
     * @param name 名称
     * @param code 代码
     */
    WorkshopAllocationStatusEnum(String name, Integer code) {
        this.code = code;
        this.name = name;
    }

    /**
     * 通过code返回Name
     *
     * @param code 代码
     * @return {@link String}
     */
    public static String getNameByCode(Integer code) {
        WorkshopAllocationStatusEnum[] values = values();

        for (WorkshopAllocationStatusEnum WorkshopAllocationStatusEnum : values) {
            if (WorkshopAllocationStatusEnum.getCode().equals(code)) {
                return WorkshopAllocationStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * 获取code
     *
     * @return {@link Integer}
     */
    public Integer getCode() {
        return code;
    }

    /**
     * 获取name
     *
     * @return {@link String}
     */
    public String getName() {
        return name;
    }

}
