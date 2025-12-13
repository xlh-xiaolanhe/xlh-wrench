package com.xiaolanhe.design.framework.biz.tree.node;

import com.xiaolanhe.design.framework.biz.tree.AbstractStrategySupport;
import com.xiaolanhe.design.framework.biz.tree.factory.DefaultStrategyFactory;
import com.xiaolanhe.wrench.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/11 22:58
 */
@Slf4j
@Component
public class SwitchRoot extends AbstractStrategySupport {
    @Autowired
    private AccountNode accountNode;
    @Override
    protected String doApply(String requestParameter, DefaultStrategyFactory.DynamicContext dynamicContext) throws Exception {
        log.info("【开关节点】规则决策树 userId:{}", requestParameter);
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<String, DefaultStrategyFactory.DynamicContext, String> get(String requestParameter, DefaultStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return accountNode;
    }
}
