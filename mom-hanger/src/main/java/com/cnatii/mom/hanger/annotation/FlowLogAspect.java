package com.cnatii.mom.hanger.annotation;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.enums.hanger.ChangeType;
import com.cnatii.mom.common.enums.hanger.OperationType;
import com.cnatii.mom.hanger.vo.input.ModelProcessSortDeleteLinePostVo;
import com.cnatii.mom.hanger.vo.input.ProcessFlowToPostVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowLogGetVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowResultVo;
import com.cnatii.mom.hanger.vo.output.ProcessFlowShowGetVo;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;


/**
 * @author sxm
 * @describe 工序流操作日志切面
 * @date 2023/12/25 15:36
 **/
@Aspect
@Component
public class FlowLogAspect {

    @AfterReturning(pointcut = "@annotation(com.cnatii.mom.hanger.annotation.FlowLog)", returning = "result")
    public void show(JoinPoint joinPoint, Object result) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Object[] args = joinPoint.getArgs();
        // 获取当前方法的注解对象
        FlowLog annotation = signature.getMethod().getAnnotation(FlowLog.class);
        OperationType operationType = annotation.operationType();
        ChangeType changeType = annotation.changetype();

        // 操作前数据
        ProcessFlowToPostVo beforeVo = null;
        ModelProcessSortDeleteLinePostVo beforeDeleteVo = null;

        String paramJsonStr = JSONUtil.toJsonStr(args);
        // 操作连线 或修改顺序号
        if (OperationType.LINE.equals(operationType) || OperationType.CHANGE.equals(operationType)) {
            beforeVo = com.alibaba.fastjson.JSONObject.parseObject(paramJsonStr, ProcessFlowToPostVo.class);
        } else if (OperationType.DELETE_LINE.equals(operationType)) {
            // 删除连线
            beforeDeleteVo = com.alibaba.fastjson.JSONObject.parseObject(paramJsonStr, ModelProcessSortDeleteLinePostVo.class);
        }


        // 返回数据
        JSONObject resultJb = JSONUtil.parseObj(result);
        // 返回操作不成功则忽视
        if (0 != resultJb.getInt("code")) {
            return;
        }

        String body = resultJb.getStr("body");
        ProcessFlowResultVo afterVo = JSONUtil.toBean(body, ProcessFlowResultVo.class);
        // 组装日志
        assembleLogData(beforeVo, beforeDeleteVo, afterVo, changeType, operationType);
        ProcessFlowLogGetVo logGetVo = afterVo.getFlowLogGetVo();
        RestResult restResult = (RestResult) result;
        if (restResult.getBody() instanceof ProcessFlowResultVo) {
            ProcessFlowResultVo vo = (ProcessFlowResultVo) restResult.getBody();
            vo.setFlowLogGetVo(logGetVo);
        }
    }


    /**
     * @describe 组建变更数据
     * @author sxm
     * @date 2023/12/25 17:59
     **/
    private void assembleLogData(ProcessFlowToPostVo beforeVo, ModelProcessSortDeleteLinePostVo beforeDeleteVo, ProcessFlowResultVo afterVo, ChangeType changeType, OperationType operationType) {
        initLogData(beforeVo, beforeDeleteVo, afterVo, changeType, operationType);
    }

    private void initLogData(ProcessFlowToPostVo beforeVo, ModelProcessSortDeleteLinePostVo beforeDeleteVo, ProcessFlowResultVo afterVo, ChangeType changeType, OperationType operationType) {
        ProcessFlowLogGetVo logGetVo = null;
        if (OperationType.LINE.equals(operationType) || OperationType.CHANGE.equals(operationType)) {
            logGetVo = beforeVo.getFlowLogGetVo();
        } else if (OperationType.DELETE_LINE.equals(operationType)) {
            logGetVo = beforeDeleteVo.getFlowLogGetVo();
        }
        if (logGetVo == null) {
            logGetVo = new ProcessFlowLogGetVo();
            logGetVo.setChangeType(changeType.getCode().byteValue());
            if (OperationType.LINE.equals(operationType)) {
                logGetVo.setModelId(beforeVo.getBeginPointVo().getModelId());
                logGetVo.setArticleNo(beforeVo.getBeginPointVo().getArticleNo());
            } else if (OperationType.CHANGE.equals(operationType)) {
                logGetVo.setModelId(beforeVo.getChangePointVo().getModelId());
                logGetVo.setArticleNo(beforeVo.getChangePointVo().getArticleNo());
            } else if (OperationType.DELETE_LINE.equals(operationType)) {
                logGetVo.setModelId(beforeDeleteVo.getLineConnectPointList().get(0).getModelId());
                logGetVo.setArticleNo(beforeDeleteVo.getLineConnectPointList().get(0).getArticleNo());
            }
        }
        afterVo.setFlowLogGetVo(logGetVo);
        /** 连线 */
        if (OperationType.LINE.equals(operationType)) {
            // 获取修改前数据
            ProcessFlowGetVo beginPointVo = beforeVo.getBeginPointVo();
            ProcessFlowGetVo endPointVo = beforeVo.getEndPointVo();
            logGetVo.setChangeField(initChangeStr(",", logGetVo.getChangeField(), beginPointVo.getProcessName(), endPointVo.getProcessName()));
            logGetVo.setChangeBefore(initChangeStr(",排序值:", logGetVo.getChangeBefore(), String.valueOf(beginPointVo.getSortNum()), String.valueOf(endPointVo.getSortNum())));
            // 修改后的数据
            initAfter(logGetVo, afterVo.getProcessFlowShowGetVoList(), beginPointVo.getProcessId(), endPointVo.getProcessId());
        } else if (OperationType.CHANGE.equals(operationType)) {
            /** 修改顺序号 */
            ProcessFlowGetVo changePointVo = beforeVo.getChangePointVo();
            // 获取修改前数据 (修改顺序号的旧数据再allLineList中, changePointVo是新的顺序号)
            List<ProcessFlowShowGetVo> allLineList = beforeVo.getAllLineList();
            // 获取相同部件下的工序
//            ProcessFlowShowGetVo processFlowShowGetVo = allLineList.stream().filter(item -> StrUtil.equals(item.getComponentVo().getComponentId(), changePointVo.getComponentId())).findFirst().get();
            ProcessFlowShowGetVo processFlowShowGetVo = allLineList.stream().filter(item -> StrUtil.equals(item.getComponentVo().getComponentId(), changePointVo.getComponentId())).findFirst().orElse(null);
            if (processFlowShowGetVo != null){
                ProcessFlowGetVo processFlowGetVo = processFlowShowGetVo.getProcessLibList().stream().filter(item -> item.getId().equals(changePointVo.getId())).findFirst().orElse(null);
                if (processFlowGetVo != null){
                    logGetVo.setChangeField(initChangeStr(",", logGetVo.getChangeField(), processFlowGetVo.getProcessName()));
                    logGetVo.setChangeBefore(initChangeStr(",排序值:", logGetVo.getChangeBefore(), String.valueOf(processFlowGetVo.getSortNum())));
                }
            }

            // 修改后的数据
            initAfter(logGetVo, afterVo.getProcessFlowShowGetVoList(), changePointVo.getProcessId());
        } else if (OperationType.DELETE_LINE.equals(operationType)) {
            /** 删除连线 */
            List<ProcessFlowGetVo> lineConnectPointList = beforeDeleteVo.getLineConnectPointList();
            ProcessFlowGetVo one = lineConnectPointList.get(0);
            ProcessFlowGetVo two = lineConnectPointList.get(1);
            // 获取修改前数据
            logGetVo.setChangeField(initChangeStr(",", logGetVo.getChangeField(), one.getProcessName(), two.getProcessName()));
            logGetVo.setChangeBefore(initChangeStr(",排序值:", logGetVo.getChangeBefore(), String.valueOf(one.getSortNum()), String.valueOf(two.getSortNum())));
            // 修改后的数据
            initAfter(logGetVo, afterVo.getProcessFlowShowGetVoList(), one.getProcessId(), two.getProcessId());
        }
    }

    private void initAfter(ProcessFlowLogGetVo logDto, List<ProcessFlowShowGetVo> afterVoList, String... processIds) {
        List<ProcessFlowGetVo> afterProcessFlowVoList = afterVoList.stream().flatMap(item -> item.getProcessLibList().stream()).toList();
        for (int i = 0; i < processIds.length; i++) {
            String processId = processIds[i];
            afterProcessFlowVoList.stream().filter(item -> processId.equals(item.getProcessId())).findFirst().ifPresent(beginProcessFlowGetVo -> logDto.setChangeAfter(initChangeStr(",排序值:", logDto.getChangeAfter(), String.valueOf(beginProcessFlowGetVo.getSortNum()))));
        }
    }


    private String initChangeStr(String prefixStr, String oldFieldStr, String... needAppendFieldStr) {
        if (StrUtil.isBlank(oldFieldStr)) {
            return prefixStr + StrUtil.join(prefixStr, needAppendFieldStr);
        } else {
            return oldFieldStr + prefixStr + StrUtil.join(prefixStr, needAppendFieldStr);
        }

    }


}

