package com.fcomarket.service.interfaces;

import com.fcomarket.dto.response.Response;
import com.fcomarket.entity.Player;

import java.util.List;

public interface PlayerService {

    Response<Object> insertPlayers(List<Player> players);
    Response<Object> etlPlayers(String season);

}
