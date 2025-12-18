package com.cnatii.mom.common.mybatis.typeHandler;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 字符串列表与拼接字符串的转换器
 *
 * @author WangY
 * @date 2023/09/21
 */
public class ListToStringHandler extends BaseTypeHandler<List<String>> {
    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, List<String> strings, JdbcType jdbcType) throws SQLException {
        ps.setString(i, StrUtil.join(",", strings));
    }

    @Override
    public List<String> getNullableResult(ResultSet resultSet, String s) throws SQLException {
        return stringToList(resultSet.getString(s));
    }


    @Override
    public List<String> getNullableResult(ResultSet resultSet, int i) throws SQLException {
        return stringToList(resultSet.getString(i));
    }

    @Override
    public List<String> getNullableResult(CallableStatement cs, int i) throws SQLException {
        return stringToList(cs.getString(i));
    }

    /**
     * 通过具体的分隔符将字符串转成列表
     *
     * @param string 一串
     * @return {@link List}<{@link String}>
     */
    private List<String> stringToList(String string) {
        List<String> returnList = new ArrayList<>();
        if (string.contains(",")) {
            returnList = Arrays.stream(string.split(",")).toList();
        } else {
            returnList = CollUtil.toList(string);
        }
        return returnList;
    }
}
