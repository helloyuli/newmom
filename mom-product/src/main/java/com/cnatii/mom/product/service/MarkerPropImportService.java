package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 唛架导入
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropImportService {


    /**
     * ET 唛架批量导入接口
     * @param file
     * @param batchId
     * @param styleId
     */
    void etImportMarker(MultipartFile file, String batchId, String styleId,String articleNo);

    /**
     * ET  校验唛架导入
     * @param file
     * @param batchId
     * @param styleId
     * @return
     */
    List<String> checkImportMarker(MultipartFile file, String batchId, String styleId,String articleNo);

    /**
     * ET  唛架批量导入更新接口
     * @param file
     * @param batchId
     * @param styleId
     */
    void importUpdateMarker(MultipartFile file, String batchId, String styleId,String articleNo);

    /**
     * ET  唛架更新（针对非A）
     * @param file
     * @param batchId
     * @param styleId
     */
    void importReplaceMarker(MultipartFile file, String batchId, String styleId,String articleNo);

    /**
     * 唛架推送信息
     * @param content
     * @param roleList
     * @param topic
     */
    void pushMessage(String content, List<String> roleList, String topic, List<String> creatorList,List<Integer> channelList);

}
