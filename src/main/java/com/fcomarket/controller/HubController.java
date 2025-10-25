package com.fcomarket.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fcomarket.dto.request.BaseRequest;
import com.fcomarket.constant.FnCodeConstant;
import com.fcomarket.dto.response.Response;
import com.fcomarket.constant.ResponseConstant.Code;
import com.fcomarket.constant.ResponseConstant.Message;
import com.fcomarket.service.interfaces.PlayerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("")
@RequiredArgsConstructor
public class HubController {

    private final PlayerService playerService;

    @PostMapping("/hub")
    public Response<Object> hub(@RequestBody BaseRequest request) {

        switch (request.getFunctionCode()) {
            case FnCodeConstant.FCOM_INT_INSERT_PLAYERS:
                return playerService.insertPlayers(request.getDataAs(new TypeReference<>() {}));
            case FnCodeConstant.FCOM_INT_ETL_PLAYERS:
                return playerService.etlPlayers(request.getDataAs(String.class));
            default:
                return Response.error(Code.BAD_REQUEST, Message.BAD_REQUEST);
        }
    }

}
