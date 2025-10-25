package com.fcomarket.dto.response;

import com.fcomarket.constant.ResponseConstant.Code;
import com.fcomarket.constant.ResponseConstant.Message;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response<T> {

    private String code;
    private T data;
    private String message;

    public static <T> Response<T> success() {
        return new Response<>(Code.SUCCESS, null, Message.SUCCESS);
    }

    public static <T> Response<T> success(String message) {
        return new Response<>(Code.SUCCESS, null, message);
    }

    public static <T> Response<T> success(T data) {
        return new Response<>(Code.SUCCESS, data, null);
    }

    public static <T> Response<T> error(String code, String message) {
        return new Response<>(code, null, message);
    }
}
