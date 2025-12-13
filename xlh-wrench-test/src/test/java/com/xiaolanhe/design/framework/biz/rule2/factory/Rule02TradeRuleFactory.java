package com.xiaolanhe.design.framework.biz.rule2.factory;

import com.xiaolanhe.design.framework.biz.rule2.logic.RuleLogic201;
import com.xiaolanhe.design.framework.biz.rule2.logic.RuleLogic202;
import com.xiaolanhe.design.framework.biz.rule2.logic.RuleLogic203;
import com.xiaolanhe.design.framework.biz.rule2.logic.XxxResponse;
import com.xiaolanhe.wrench.design.framework.link.model2.LinkArmory;
import com.xiaolanhe.wrench.design.framework.link.model2.chain.BusinessLinkedList;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

/**
 * @author xiaolanhe
 * @description:
 * @create 2025/12/13 18:08
 */
@Service
public class Rule02TradeRuleFactory {
    @Bean("demo01")
    public BusinessLinkedList<String, DynamicContext, XxxResponse> demo01(RuleLogic201 ruleLogic201,
                                                                          RuleLogic202 ruleLogic202,
                                                                          RuleLogic203 ruleLogic203) {

        LinkArmory<String, DynamicContext, XxxResponse> linkArmory = new LinkArmory<>("demo01", ruleLogic201, ruleLogic202, ruleLogic203);

        return linkArmory.getLogicLink();
    }

    @Bean("demo02")
    public BusinessLinkedList<String, DynamicContext, XxxResponse> demo02(RuleLogic202 ruleLogic202, RuleLogic203 ruleLogic203) {

        LinkArmory<String, DynamicContext, XxxResponse> linkArmory = new LinkArmory<>("demo02", ruleLogic202, ruleLogic203);

        return linkArmory.getLogicLink();
    }

    @EqualsAndHashCode(callSuper = true)
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class DynamicContext extends com.xiaolanhe.wrench.design.framework.link.model2.DynamicContext  {
        private String age;
    }
}
