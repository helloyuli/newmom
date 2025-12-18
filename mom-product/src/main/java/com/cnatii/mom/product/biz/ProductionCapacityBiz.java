package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.product.dto.add.ProductionCapacityAddDto;
import com.cnatii.mom.product.dto.modify.ProductionCapacityModifyDto;
import com.cnatii.mom.product.dto.query.ProductionCapacityQueryDto;
import com.cnatii.mom.product.dto.view.ProductionCapacityViewDto;
import com.cnatii.mom.product.entity.ProductionCapacity;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 生产产能表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-10-15
 */
public interface ProductionCapacityBiz extends IService<ProductionCapacity> {

    /**
     * 新增生产产能表信息
     *
     * @param addProductionCapacityDto 新增生产产能表信息
     * @return 新增生产产能表信息
     */
    Boolean add(ProductionCapacityAddDto addProductionCapacityDto);


    /**
     * 批量新增生产产能表信息
     *
     * @param addProductionCapacityDtoList 批量新增生产产能表信息
     * @return 批量新增生产产能表信息
     */
    Boolean batchAdd(List<ProductionCapacityAddDto> addProductionCapacityDtoList);


    /**
     * 更新生产产能表信息
     *
     * @param modifyProductionCapacityDto 更新生产产能表信息
     * @return 更新生产产能表信息
     */
    Boolean update(ProductionCapacityModifyDto modifyProductionCapacityDto);


    /**
     * 删除生产产能表信息
     *
     * @param id 生产产能表Id
     * @return 删除生产产能表信息
     */
    Boolean delete(String id);


    /**
     * 根据生产产能表ID查询生产产能表信息
     *
     * @param id 生产产能表ID
     * @return 根据生产产能表ID查询生产产能表信息
     */
    ProductionCapacity queryById(String id);


    /**
     * 根据条件查询生产产能表 信息
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表 信息
     */
    ProductionCapacity queryByModel(ProductionCapacityQueryDto queryProductionCapacityDto);


    /**
     * 查询生产产能表列表（不分页）
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表列表
     */
    List<ProductionCapacity> queryList(ProductionCapacityQueryDto queryProductionCapacityDto);


    /**
     * 分页查询生产产能表列表
     *
     * @param queryProductionCapacityDto 查询生产产能表dto
     * @return 生产产能表列表
     */
    PageInfo<ProductionCapacityViewDto> queryProductionCapacityPage(ProductionCapacityQueryDto queryProductionCapacityDto);

    /**
     * 修改生产产能表信息
     *
     * @param modifyDto 修改生产产能表信息
     * @return 修改生产产能表信息
     */
    Boolean updateProductionCapacity(ProductionCapacityModifyDto modifyDto);

    /**
     * 导入Excel
     *
     * @param file
     */
    void importExcel(MultipartFile file);

    /**
     * 导出Excel
     *
     * @param response
     * @param queryProductionCapacityDto
     */
    void exportExcel(HttpServletResponse response, ProductionCapacityQueryDto queryProductionCapacityDto);
}
