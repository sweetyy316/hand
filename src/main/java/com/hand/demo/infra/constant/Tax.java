package com.hand.demo.infra.constant;

import java.util.HashMap;
import java.util.Map;

public class Tax {

    // 税码和税率的映射关系
    public static final Map<String, Double> TAX_RATE_MAP = new HashMap<>();

    // 初始化一些默认的税码和税率
    static {
        TAX_RATE_MAP.put("VAT001", 0.13); // 增值税13%
        TAX_RATE_MAP.put("VAT002", 0.09); // 增值税9%
        TAX_RATE_MAP.put("VAT003", 0.06); // 增值税6%
        TAX_RATE_MAP.put("VAT004", 0.03); // 增值税3%
        TAX_RATE_MAP.put("EXEMPT", 0.0);  // 免税
    }
}
