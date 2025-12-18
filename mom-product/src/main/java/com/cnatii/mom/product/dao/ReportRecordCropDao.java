package com.cnatii.mom.product.dao;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropUnSyncViewDto;
import com.cnatii.mom.product.entity.ReportRecordCrop;
import com.cnatii.mom.product.vo.output.ReportYieldGetVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 Dao 接口
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Mapper
public interface ReportRecordCropDao extends BaseMapper<ReportRecordCrop> {
    /**
     * 查询报工记录未提交的信息
     *
     * @return 分组结果
     */
    @Select("SELECT tenant_id AS tenantId, " +
            "model_id AS modelId, " +
            "model_code AS modelCode, " +
            "article_no AS articleNo, " +
            "workshop_id AS workshopId, " +
            "workshop_code AS workshopCode, " +
            "workshop_name AS workshopName, " +
            "report_type AS reportType " +
            "FROM product_report_record_crop " +
            "WHERE audit_status = 2 AND del_flag = 0" +
            " GROUP BY tenant_id, model_id, model_code, article_no, workshop_id, workshop_code, workshop_name, report_type")
    List<ReportRecordCropUnSyncViewDto> queryReportRecordCropUnSync();

    List<ReportYieldGetVo> queryYieldOutPutPage(@Param(Constants.WRAPPER) Wrapper<ReportRecordCrop> queryWrapper);
}
