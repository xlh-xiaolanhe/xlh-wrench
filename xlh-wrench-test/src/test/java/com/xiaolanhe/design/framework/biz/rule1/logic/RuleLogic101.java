package com.xiaolanhe.design.framework.biz.rule1.logic;

import com.xiaolanhe.design.framework.biz.rule1.factory.Rule01TradeRuleFactory;
import com.xiaolanhe.wrench.design.framework.link.model1.AbstractLogicLink;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/12 9:13
 */
@Slf4j
@Service
public class RuleLogic101 extends AbstractLogicLink<String, Rule01TradeRuleFactory.DynamicContext, String> {
    @Override
    public String apply(String requestParameter, Rule01TradeRuleFactory.DynamicContext dynamicContext) throws Exception {

        log.info("link model01 RuleLogic101");

        return next(requestParameter, dynamicContext);
    }
}
