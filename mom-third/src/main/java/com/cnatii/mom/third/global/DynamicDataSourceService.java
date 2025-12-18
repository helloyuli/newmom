package com.cnatii.mom.third.global;

import com.baomidou.dynamic.datasource.annotation.DS;
import org.springframework.stereotype.Service;

import java.util.function.Supplier;

@Service
public class DynamicDataSourceService {

    /**
     * 通用动态数据源操作方法
     *
     * @param dsKey  数据源标识
     * @param action 执行的操作
     * @param <T>    返回值类型
     */
    @DS("#dsKey")
    public <T> void execute(String dsKey, Supplier<T> action) {
        action.get();
    }
}