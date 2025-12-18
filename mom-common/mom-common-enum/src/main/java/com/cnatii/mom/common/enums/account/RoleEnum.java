package com.cnatii.mom.common.enums.account;


/**
 * 部门枚举
 * 使用中文缩写替代，英文不好弄
 *
 * @author hcy
 */
public enum RoleEnum {
    /**
     * Sgzy role enum.
     */
    SGZY("生管专员", 0),
    /**
     * Cjzz role enum.
     */
    CJZZ("裁剪组长", 1),
    /**
     * Cizy role enum.
     */
    CIZY("CI专员", 2),
    /**
     * Cijlry role enum.
     */
    CIJLRY("CI经理人员", 3),
    /**
     * Bs role enum.
     */
    BS("版师", 4),
    /**
     * Yfjl role enum.
     */
    JSBJL("技术部经理", 5),
    /**
     * Jgfa role enum.
     */

    JGFA("加工方案", 6),

    /**
     * Jgfa role enum.
     */
    MJS("唛架师", 7),
    /**
     * Cgs role enum.
     */
    CGS("采购师", 8),
    /**
     * Ckgly role enum.
     */
    CKGLY("仓库管理员", 9),
    /**
     * Cbh role enum.
     */
    CBH("成本核价", 10),
    /**
     * Cbjl role enum.
     */
    CBJL("成本经理", 11),
    /**
     * Ptbjl role enum.
     */
    PTBJL("配套部经理", 12),
    /**
     * Ptbjl role enum.
     */
    PTBSJY("配套部书记员", 13),
    /**
     * mbzz
     */
    MBZZ("模板组长", 14),
    /**
     * GYS
     */
    GYS("工艺师", 15),
    /**
     * mjy
     */
    MJY("模具员", 16),
    /**
     * IE经理
     */
    IE_MANAGER("IE经理", 17),
    /**
     * 生产部经理
     */
    PRODUCT_MANAGER("生产部经理", 18),
    /**
     * 系统管理员
     */
    SYSTEM_MANAGER("系统管理员", 19),
    SGJL("生管经理", 20),
    CGJL("采购经理", 21),
    XWZZ("线外组长", 22),
    YBCRZZ("压标充绒组长", 23),

    /**
     * 成本IE
     */
    CBIE("成本IE", 24),

    /**
     * 财务
     */
    FINANCE("财务", 25),

    IQC("IQC", 26),

    /**
     * 样衣仓管员
     */
    YWCGW("样衣仓管员", 27),

    /**
     * 配套部课长
     */
    PTBKZ("配套部课长", 28),

    /**
     * 仓储课长
     */
    CCKZ("仓储课长", 29),

    /**
     * 仓储专员
     */
    CCZZ("仓储专员", 30),

    /**
     * 菲票打印员
     */
    FPTYDSY("菲票打印员", 31),

    /**
     * 生产部书记员
     */
    SCBSJY("生产部书记员", 32),

    /**
     * 裁片超市组长
     */
    CPCSZZ("裁片超市组长", 33),

    /**
     * 印绣花专员
     */
    YXHZZ("印绣花专员", 34);

    private final Integer code;
    private final String name;

    RoleEnum(String name, Integer code) {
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
        RoleEnum[] values = values();

        for (RoleEnum userStatusEnum : values) {
            if (userStatusEnum.getCode().equals(code)) {
                return userStatusEnum.getName();
            }
        }
        return null;
    }

    /**
     * Gets code.
     *
     * @return the code
     */
    public Integer getCode() {
        return code;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

}
