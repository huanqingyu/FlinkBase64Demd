
//TTODO: Base64 解码 UDF 修改报错

package com.example.flink.udf;

import org.apache.flink.table.functions.ScalarFunction;
import java.util.Base64;

public class Base64DecodeUDF extends ScalarFunction {

    /**
     * eval 方法是 ScalarFunction 的核心
     * @param base64Str 输入的 Base64 字符串
     * @return 解码后的字符串，如果出错返回 null
     */
    public String eval(String base64Str) {
        if (base64Str == null) {
            return null;
        }
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(base64Str);
            return new String(decodedBytes, "UTF-8");
        } catch (Exception e) {
            // 解码失败返回 null
            return null;
        }
    }
}
