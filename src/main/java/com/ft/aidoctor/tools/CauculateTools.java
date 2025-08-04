package com.ft.aidoctor.tools;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.ToolMemoryId;
import org.springframework.stereotype.Component;

@Component
public class CauculateTools {
    @Tool(name = "加法",value = "返回两个参数相加之和")
    public double sum(@ToolMemoryId int memoryId,
                      @P(value = "第一个加数") double a,
                      @P(value = "第二个加数")double b) {
        System.out.println("调用加法运算");
        return a + b;
    }
    @Tool(name = "求平方根",value = "返回给定参数的平方根")
    public double squreRoot(@ToolMemoryId int memoryId,
                            @P(value = "给定参数")double a) {
        System.out.println("调用平方根运算");
        return Math.sqrt(a);
    }
}
