package com.cnatii.mom.wms.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.wms.dto.add.WarehouseLocationAddDto;
import com.cnatii.mom.common.wms.dto.modify.WarehouseLocationModifyDto;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * WMS仓储库位表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
public interface WarehouseLocationService {

    /**
     *   分页查询WMS仓储库位表列表
     * @param queryWarehouseLocationDto
     * @return
     */
    PageInfo<WarehouseLocationViewDto> queryWarehouseLocationPage(WarehouseLocationQueryDto queryWarehouseLocationDto);

    /**
     *  生成WMS仓储库位表
     * @param addDto
     * @return
     */
    Boolean add(WarehouseLocationAddDto addDto);


    /**
     *  导出仓库库位详情数据
     * @param queryVo2Dto
     * @param response
     */
    void export(WarehouseLocationQueryDto queryVo2Dto, HttpServletResponse response);

    /**
     *  库位信息通过excel批量导入
     * @param file
     * @return
     */
    RestResult<String> importExcel(MultipartFile file);

    /**
     * 删除库位信息
     *
     * @param id
     * @param userId
     * @return
     */
    Boolean delete(String id,String userId);

    /**
     * 批量删除库位信息
     *
     * @param idList
     * @param userId
     * @return
     */
    Boolean removeBatchByIds(List idList,String userId);

    /**
     * 修改库位信息
     * @param modifyDto
     * @return
     */
    Boolean update(WarehouseLocationModifyDto modifyDto);

    /**
     * 扫描码查询仓库
     *
     * @param queryWarehouseLocationDto 查询仓库位置dto
     * @return {@link List }<{@link WarehouseLocationViewDto }>
     * @author lifuhao
     * @date 2024/07/22 19:39:20
     */
    List<WarehouseLocationViewDto> scanCodeQueryWarehouse(WarehouseLocationQueryDto queryWarehouseLocationDto);
}
