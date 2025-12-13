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
 * @create 2025/12/11 22:57
 */
@Slf4j
@Component
public class RootNode extends AbstractStrategySupport {
    @Autowired
    private SwitchRoot switchRoot;
    @Override
    protected String doApply(String requestParameter, DefaultStrategyFactory.DynamicContext dynamicContext) throws Exception {
        log.info("【根节点】规则决策树 userId:{}", requestParameter);
        return router(requestParameter, dynamicContext);
    }

    @Override
    public StrategyHandler<String, DefaultStrategyFactory.DynamicContext, String> get(String requestParameter, DefaultStrategyFactory.DynamicContext dynamicContext) throws Exception {
        return switchRoot;
    }
}
