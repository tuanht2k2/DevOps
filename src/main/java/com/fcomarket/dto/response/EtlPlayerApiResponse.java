package com.fcomarket.dto.response;

import com.fcomarket.entity.Player;
import lombok.Data;

import java.util.List;

@Data
public class EtlPlayerApiResponse {
    private List<Player> db;
}
