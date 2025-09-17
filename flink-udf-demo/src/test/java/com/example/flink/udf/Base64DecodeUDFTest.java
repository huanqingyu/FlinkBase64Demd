package com.example.flink.udf;

public class Base64DecodeUDFTest {
    public static void main(String[] args) {
        Base64DecodeUDF udf = new Base64DecodeUDF();
        String encoded = "SGVsbG8gRmxpbmsh"; // "Hello Flink!"
        String decoded = udf.eval(encoded);
        System.out.println(decoded); // 输出: Hello Flink!
    }
}
