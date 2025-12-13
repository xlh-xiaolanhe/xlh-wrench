package com.xiaolanhe.design.framework.biz.tree;

import com.xiaolanhe.design.framework.biz.tree.factory.DefaultStrategyFactory;
import com.xiaolanhe.wrench.design.framework.tree.AbstractMultiThreadStrategyRouter;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/11 9:09
 */
public abstract class AbstractStrategySupport extends AbstractMultiThreadStrategyRouter<String, DefaultStrategyFactory.DynamicContext, String> {
    @Override
    protected void multiThread(String requestParameter, DefaultStrategyFactory.DynamicContext dynamicContext) throws Exception {
        // 缺省的方法
    }
}
