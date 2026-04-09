package com.yupi.springbootinit.model.enums;

import org.apache.commons.lang3.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 判题信息消息枚举
 *

 */
public enum JudgeInfoMessageEnum {

    Accepted("成功", "Accepted"),
    WRONG_ANSWER("答案错误", "wrong answer"),
    COMPILE_ERROR("Compile error", "编译错误"),
    MEMORY_LIMIT_EXCEEDED("MEMORY_LIMIT_EXCEEDED", "MEMORY_LIMIT_EXCEEDED"),
    TIME_LIMIT_EXCEEDED("TIME_LIMIT_EXCEEDED功", "TIME_LIMIT_EXCEEDED"),
    PRESENTATION("Presentation error", "Presentation error"),
    WAITING("WAITING", "WAITING"),
    OUTPUT_LIMIT_EXCEEDED("OUTPUT_LIMIT_EXCEEDED", "OUTPUT_LIMIT_EXCEEDED"),
    DANGEROUS_OPERATION("DANGEROUS_OPERATION", "DANGEROUS_OPERATION"),
    RUNTIME_ERROR("RUNTIME_ERROR", "RUNTIME_ERROR"),
    SYSTEM_ERROR("SYSTEM_ERROR", "SYSTEM_ERROR");



    private final String text;

    private final String value;

    JudgeInfoMessageEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 获取值列表
     *
     * @return
     */
    public static List<String> getValues() {
        return Arrays.stream(values()).map(item -> item.value).collect(Collectors.toList());
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value
     * @return
     */
    public static JudgeInfoMessageEnum getEnumByValue(String value) {
        if (ObjectUtils.isEmpty(value)) {
            return null;
        }
        for (JudgeInfoMessageEnum anEnum : JudgeInfoMessageEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }

    public String getValue() {
        return value;
    }

    public String getText() {
        return text;
    }
}
