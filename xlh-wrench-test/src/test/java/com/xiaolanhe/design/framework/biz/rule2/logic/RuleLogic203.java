package com.xiaolanhe.design.framework.biz.rule2.logic;

import com.alibaba.fastjson.JSON;
import com.xiaolanhe.design.framework.biz.rule2.factory.Rule02TradeRuleFactory;
import com.xiaolanhe.wrench.design.framework.link.model2.handler.ILogicHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/13 19:12
 */
@Slf4j
@Service
public class RuleLogic203 implements ILogicHandler<String, Rule02TradeRuleFactory.DynamicContext, XxxResponse> {

    @Override
    public XxxResponse apply(String requestParameter, Rule02TradeRuleFactory.DynamicContext dynamicContext) throws Exception {
        log.info("link model02 RuleLogic203");

        return stop(requestParameter, dynamicContext, new XxxResponse("hi xiaolanhe！"));
    }

    @Override
    public void applyAfter(String requestParameter, Rule02TradeRuleFactory.DynamicContext dynamicContext, XxxResponse result) throws Exception {
        log.info("正常结果拦截 {}", JSON.toJSONString(result));
    }

    @Override
    public void applyAfterException(String requestParameter, Rule02TradeRuleFactory.DynamicContext dynamicContext, Exception e) throws Exception {
        log.info("异常结果拦截 {}", e.getMessage());
    }

}
