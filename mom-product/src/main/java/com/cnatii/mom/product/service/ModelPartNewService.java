package com.cnatii.mom.product.service;


import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.add.ModelPartAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelPartModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelPartQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelPartViewDto;
import com.cnatii.mom.product.vo.input.CropModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPartPutVo;
import com.cnatii.mom.product.vo.input.ModelPutVo;
import com.cnatii.mom.product.vo.output.ModelGetNew;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部位表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelPartNewService {

    /**
     * 查询款式裁片列表
     * @param queryModelDto
     * @return
     */
    PageInfo<ModelGetNew> queryPartPage(ModelQueryDto queryModelDto);

    /**
     * 确认裁片状态
     * @param modelPutVo
     * @return
     */
    Boolean confirmPartStatus(ModelPutVo modelPutVo);

    /**
     * 添加裁片
     * @param addDto
     * @return
     */
    Boolean taInsertPartModel(ModelPartAddDto addDto);

    /**
     * 删除裁片
     * @param id
     * @return
     */
    Boolean taDelete(String id);

    /**
     * 已有款式复制查询裁片列表
     * @param modelPartQueryDto
     * @return
     */
    PageInfo<JSONObject> queryPartArticlePage(ModelPartQueryDto modelPartQueryDto);

    /**
     * 款式裁片复制
     * @param copyVo
     */
    void copyArticleNoPart(ModelPartPutVo copyVo);
}
