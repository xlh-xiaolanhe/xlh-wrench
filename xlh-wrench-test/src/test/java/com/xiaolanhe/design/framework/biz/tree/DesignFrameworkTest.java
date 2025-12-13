package com.xiaolanhe.design.framework.biz.tree;

import com.xiaolanhe.design.framework.biz.tree.factory.DefaultStrategyFactory;
import com.xiaolanhe.wrench.design.framework.tree.StrategyHandler;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/11 22:54
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class DesignFrameworkTest {

    @Resource
    private DefaultStrategyFactory defaultStrategyFactory;

    @Test
    public void test() throws Exception {
        StrategyHandler<String, DefaultStrategyFactory.DynamicContext, String> strategyHandler = defaultStrategyFactory.strategyHandler();
        String result = strategyHandler.apply("xiaolanhe", new DefaultStrategyFactory.DynamicContext());

        log.info("测试结果:{}", result);
    }
}
