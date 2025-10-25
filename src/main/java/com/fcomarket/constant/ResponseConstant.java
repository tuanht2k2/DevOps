package com.fcomarket.constant;

public class ResponseConstant {
    public static class Code {
        public static final String SUCCESS = "200";
        public static final String UNAUTHORIZED = "401";
        public static final String BAD_REQUEST = "400";
        public static final String NOT_FOUND = "404";
        public static final String SERVICE_ERROR = "500";
    }

    public static class Message {
        public static final String SUCCESS = "Thành công";
        public static final String UNAUTHORIZED = "Người dùng chưa được xác thực";
        public static final String BAD_REQUEST = "Tham số không hợp lệ";
        public static final String NOT_FOUND = "Không tìm thấy dữ liệu";
        public static final String SERVICE_ERROR = "Lỗi hệ thống";
    }
}
