package com.fcomarket.dto.request;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;

@Data
public class BaseRequest {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private String functionCode;
    private Object data;

    public BaseRequest (String functionCode, Object data) {
        this.functionCode = functionCode;
        this.data = data;
    }

    public BaseRequest() {
    }

    public <T> T getDataAs(Class<T> valueType) {
        return objectMapper.convertValue(data, valueType);
    }

    public <T> T getDataAs(TypeReference<T> typeRef) {
        return objectMapper.convertValue(data, typeRef);
    }
}
