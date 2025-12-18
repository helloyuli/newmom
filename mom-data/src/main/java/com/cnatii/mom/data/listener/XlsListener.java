package com.cnatii.mom.data.listener;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.fastjson2.JSON;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.validate.ExcelImportValid;
import com.cnatii.mom.data.vo.output.ProcessLibImportVo;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @ClassName XlsListener
 * @Description
 * @Author fyname
 * @Date 2023-12-19 19:52
 * @Version 1.0
 */
@Slf4j
public class XlsListener extends AnalysisEventListener<ProcessLibImportVo> {

    /**
     * 批处理阈值
     */
    private static final int BATCH_COUNT = 20;
    @Getter
    List<ProcessLibImportVo> list = new ArrayList<>(BATCH_COUNT);

    @Override
    public void invoke(ProcessLibImportVo processLibImportVo, AnalysisContext analysisContext) {
        log.info("数据校验:"+processLibImportVo);
        ExcelImportValid.valid(processLibImportVo);
        list.add(processLibImportVo);
        if (list.size() >= BATCH_COUNT) {
            log.info("已经解析"+list.size()+"条数据");
            list.clear();
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        if (!list.isEmpty()) {
            log.info("解析完成，共处理 {} 条数据", list.size());
        }
    }
    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        log.info("解析到一条表头数据:{}", JSON.toJSONString(headMap));
        List<String> voHead = new ArrayList<>();
        Field[] fields = ProcessLibImportVo.class.getDeclaredFields();
        for (int i = 1; i < fields.length; i++) {
            ExcelProperty myField2 = fields[i].getAnnotation(ExcelProperty.class);
            if (ObjectUtil.isNotEmpty(myField2)){
                log.info("myField2:{}",myField2.value());
                voHead.add(myField2.value()[0]);
            }
        }
        int i=0;
        for(Integer key : headMap.keySet()){
            log.info("表头数据校验："+headMap.get(key));
            if(headMap.get(key) == null ){
                throw new ServiceException("第"+(i+1)+"列表头格式不正确！");
            }
            if(i == voHead.size()){
                throw new ServiceException("上传文件表头超过模板列数，正确表头为："+voHead);
            }
            if(!headMap.get(key).equals(voHead.get(i))){
                throw new ServiceException("第"+(i+1)+"列【"+headMap.get(key)+"】附近表头模板异常!\n正确表头顺序为：\n"+voHead+ "!");
            }
            i++;
        }
    }
}