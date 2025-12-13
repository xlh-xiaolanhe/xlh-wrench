package com.xiaolanhe.wrench.design.framework.link.model2;

import java.util.HashMap;
import java.util.Map;

/**
 * @author xiaolanhe
 * @description: 链路动态上下文
 * @create 2025/12/13 17:53
 */
public class DynamicContext {
    /**
     * 节点放行标识
     */
    private boolean proceed;

    /**
     * 跳过当前节点
     */
    private boolean jump;

    public DynamicContext() {
        this.proceed = true;
        this.jump = false;
    }

    private final Map<String, Object> dataObjects = new HashMap<>();

    public <T> void setValue(String key, T value) {
        dataObjects.put(key, value);
    }

    public <T> T getValue(String key) {
        return (T) dataObjects.get(key);
    }

    public boolean isProceed() {
        return proceed;
    }

    public void setProceed(boolean proceed) {
        this.proceed = proceed;
    }

    public boolean isJump() {
        return jump;
    }

    public void setJump(boolean jump) {
        this.jump = jump;
    }
}
