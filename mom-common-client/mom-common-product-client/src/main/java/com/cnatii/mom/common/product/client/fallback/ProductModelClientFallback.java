package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.query.ZZMesSyncParam;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.common.product.dto.view.other.ModelConditionDto;
import com.github.pagehelper.PageInfo;
import org.springframework.stereotype.Component;

import java.util.List;


/**
 * <p>
 * 款式基础信息
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
@Component
public class ProductModelClientFallback implements ProductModelClient {

    @Override
    public String syncByZZMes(String customHeader, ZZMesSyncParam queryDto) {
        throw new RuntimeException();
    }

    @Override
    public List<ModelViewDto> queryAllModelList(ModelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ModelConditionDto queryModelConditionList(ModelViewDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ModelViewDto queryById(String id) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public ModelViewDto queryByCode(String code) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public boolean create(ModelAddDto addDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 根据条件查询款式列表
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link ModelViewDto}>
     */
    @Override
    public List<ModelViewDto> queryList(ModelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<String> queryIdList(ModelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public PageInfo<ModelViewDto> page(ModelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public PageInfo<ModelViewDto> page(String jobTenantId, ModelQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 更新款式数据
     *
     * @param modifyDto
     */
    @Override
    public Boolean update(ModelModifyDto modifyDto) {
        throw new RuntimeException();
    }

    /**
     * 配套统计分页
     *
     * @param queryDto
     * @return
     */
    @Override
    public PageInfo<ModelViewDto> statisticsPage(ModelQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateBatch(List<ModelModifyDto> modifyDtos) {
        return false;
    }

    /**
     * 分页查询款式分页
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelViewDto }>
     */
    @Override
    public PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询模型简单列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelViewDto }>
     */
    @Override
    public List<ModelViewDto> queryModelSimpleList(ModelQueryDto queryDto) {
        throw new RuntimeException();
    }

}
