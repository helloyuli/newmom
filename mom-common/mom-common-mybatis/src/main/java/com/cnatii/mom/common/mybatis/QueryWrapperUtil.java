package com.cnatii.mom.common.mybatis;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class QueryWrapperUtil {

    private static final Logger log = LoggerFactory.getLogger(QueryWrapperUtil.class);
    private static final List<String> IGNORE_FIELDS = List.of("index", "size", "serialVersionUID");

    /**
     * 通用构建QueryWrapper方法，支持不同数据类型的查询条件
     *
     * @param queryDto 查询对象
     * @param <T>      实体类型
     * @return QueryWrapper<T>
     */
    public static <T> QueryWrapper<T> buildQueryWrapper(Object queryDto) {
        return buildQueryWrapper(queryDto, true);
    }

    /**
     * 通用构建QueryWrapper方法，支持不同数据类型的查询条件
     *
     * @param queryDto 查询对象
     * @param <T>      实体类型
     * @return QueryWrapper<T>
     */
    public static <T> QueryWrapper<T> buildQueryWrapperNoSort(Object queryDto) {
        return buildQueryWrapper(queryDto, false);
    }

    public static <T> QueryWrapper<T> buildQueryWrapper(Object queryDto, boolean isSort) {
        QueryWrapper<T> queryWrapper = new QueryWrapper<>();
        if (queryDto == null) {
            return queryWrapper;
        }
        Field[] fields = getCachedFields(queryDto.getClass());
        for (Field field : fields) {
            String fieldName = field.getName();
            // 忽略 index 和 size 字段
            if (IGNORE_FIELDS.contains(fieldName)) {
                continue;
            }
            ReflectionUtils.makeAccessible(field);
            try {
                Object value = field.get(queryDto);
                if (ObjectUtil.isEmpty(value)) {
                    continue;
                }
                QueryWrapperConfig queryWrapperAnnotation = AnnotationUtils.getAnnotation(field, QueryWrapperConfig.class);
                if (queryWrapperAnnotation != null) {
                    addQueryConditionByAnnotation(queryWrapper, value, queryWrapperAnnotation);
                } else {
                    addQueryConditionByDefault(convertToSnakeCase(fieldName), value, queryWrapper);
                }
            } catch (IllegalAccessException e) {
                log.error("构建QueryWrapper方法异常 field: {}", field.getName(), e);
            }
        }

        if (isSort) {
            //处理 sortColumn 字段
            if (queryDto instanceof CommonQueryDto commonQueryDto) {
                if (StringUtils.isBlank(commonQueryDto.getSortColumn())) {
                    queryWrapper.orderByDesc("id");
                } else {
                    List<String> fieldList = Arrays.stream(fields).map(s->convertToSnakeCase(s.getName())).toList();
                    List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(commonQueryDto.getSortColumn());
                    if (CollUtil.isNotEmpty(commonSortDtoList)) {
                        for (CommonSortDto sortDto : commonSortDtoList) {
                            if (!fieldList.contains(sortDto.getSortStr())) {
                                throw new ServiceException("排序字段不存在：" + sortDto.getSortStr());
                            }
                            queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                        }
                    }
                }
            }
        }
        return queryWrapper;
    }

    private static void addQueryConditionByAnnotation(QueryWrapper<?> queryWrapper, Object fieldValue, QueryWrapperConfig queryWrapperConfig) {
        if (queryWrapperConfig.ignore()) {
            return;
        }
        String fieldName = queryWrapperConfig.field();
        switch (queryWrapperConfig.queryWrapperEnum()) {
            case EQ:
                queryWrapper.eq(fieldName, fieldValue);
                break;
            case NE:
                queryWrapper.ne(fieldName, fieldValue);
                break;
            case LIKE:
                queryWrapper.like(fieldName, fieldValue);
                break;
            case GE:
                queryWrapper.ge(fieldName, fieldValue);
                break;
            case GT:
                queryWrapper.gt(fieldName, fieldValue);
                break;
            case LE:
                queryWrapper.le(fieldName, fieldValue);
                break;
            case LT:
                queryWrapper.lt(fieldName, fieldValue);
                break;
            case IN:
                queryWrapper.in(fieldName, (Collection<?>) fieldValue);
                break;
            case NOTIN:
                queryWrapper.notIn(fieldName, (Collection<?>) fieldValue);
                break;
            case ISNULL:
                queryWrapper.eq(fieldName, "");
                break;
            case ISNOTNULL:
                queryWrapper.ne(fieldName, "");
                break;
            default:
                break;
        }
    }

    private static <T> void addQueryConditionByDefault(String dbFieldName, Object value, QueryWrapper<T> queryWrapper) {
        if (dbFieldName.startsWith("eq_")) {
            queryWrapper.eq(dbFieldName.replaceFirst("^eq_", ""), value); // 字段名包含ne使用ne查询
        } else if (dbFieldName.startsWith("ne_")) {
            handleNe(dbFieldName, value, queryWrapper);
        } else if (dbFieldName.toLowerCase().startsWith("start_")) {
            queryWrapper.ge(dbFieldName.replaceFirst("^start_", ""), value); // 时间字段包含start使用ge查询
        } else if (dbFieldName.toLowerCase().startsWith("like_")) {
            queryWrapper.like(dbFieldName.replaceFirst("^like_", ""), value); // 时间字段包含like使用like查询
        } else if (dbFieldName.toLowerCase().startsWith("end_")) {
            queryWrapper.le(dbFieldName.replaceFirst("^end_", ""), value); // 时间字段包含end使用le查询
        } else if (value instanceof String valueData) {
            // 根据字段类型和名称处理查询条件
            // 字符串类型默认都走eq查询 需要like的走注解
            if (StringUtils.isNotBlank(valueData)) {
                queryWrapper.eq(dbFieldName, value); // 其他字符串使用like查询
            }
        } else if (value instanceof Collection) {
            if (CollUtil.isNotEmpty((Collection<?>) value)) {
                if (dbFieldName.endsWith("_list")) {
                    queryWrapper.in(dbFieldName.replaceFirst("_list$", ""), (Collection<?>) value); // 去除List后缀
                } else {
                    queryWrapper.in(dbFieldName, (Collection<?>) value); // 默认处理
                }
            }
        } else if (value instanceof Number) {
            queryWrapper.eq(dbFieldName, value); // 数字类型使用等值查询
        } else if (value instanceof Boolean) {
            queryWrapper.eq(dbFieldName, value); // 布尔类型使用等值查询
        } else if (value instanceof Enum) {
            queryWrapper.eq(dbFieldName, value.toString()); // 枚举类型使用等值查询
        } else {
            queryWrapper.eq(dbFieldName, value); // 其他类型默认使用等值查询
        }
    }

    private static <T> void handleNe(String dbFieldName, Object value, QueryWrapper<T> queryWrapper) {
        dbFieldName = dbFieldName.replaceFirst("^ne_", "");
        if (value instanceof Collection) {
            if (CollUtil.isNotEmpty((Collection<?>) value)) {
                if (dbFieldName.endsWith("_list")) {
                    queryWrapper.notIn(dbFieldName.replaceFirst("_list$", ""), (Collection<?>) value); // 去除List后缀
                } else {
                    queryWrapper.in(dbFieldName, (Collection<?>) value); // 默认处理
                }
            }
        } else {
            queryWrapper.ne(dbFieldName, value); // 字段名包含ne使用ne查询}
        }
    }

    /**
     * 将驼峰命名转换为下划线分隔格式
     *
     * @param fieldName 字段名
     * @return 转换后的字段名
     */
    private static String convertToSnakeCase(String fieldName) {
        return fieldName.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }

    private static final Map<Class<?>, Field[]> FIELD_CACHE = new ConcurrentHashMap<>();

    public static Field[] getCachedFields(Class<?> clazz) {
        return FIELD_CACHE.computeIfAbsent(clazz, Class::getDeclaredFields);
    }
}
