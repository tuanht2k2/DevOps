package com.fcomarket.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "PLAYERS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @Column(name = "ID", length = 20, nullable = false)
    @JsonProperty("uid")
    private String id;

    @Column(name = "NAME", length = 100)
    @JsonProperty("name")
    private String name;

    @Column(name = "POS1", length = 10)
    @JsonProperty("pos1")
    private String pos1;

    @Column(name = "POS2", length = 10)
    @JsonProperty("pos2")
    private String pos2;

    @Column(name = "POS1VAL")
    @JsonProperty("pos1val")
    private Integer pos1Val;

    @Column(name = "POS2VAL")
    @JsonProperty("pos2val")
    private Integer pos2Val;

    @Column(name = "TEAM_ID", length = 20)
    @JsonProperty("team_id")
    private String teamId;

    @Column(name = "TEAM_NAME", length = 100)
    @JsonProperty("team_name")
    private String teamName;

    @Column(name = "NATION_SQUAD_ID", length = 20)
    @JsonProperty("nation_squad_id")
    private String nationSquadId;

    @Column(name = "NATION_SQUAD_NAME", length = 100)
    @JsonProperty("nation_squad_name")
    private String nationSquadName;

    @Column(name = "LIVEPERFAMOUNT")
    @JsonProperty("liveperfamount")
    private Integer livePerfAmount;

    @Column(name = "UPDATE_STATCHANGE")
    @JsonProperty("update_statchange")
    private Integer updateStatChange;

    @Column(name = "ALL_STATCHANGE")
    @JsonProperty("all_statchange")
    private Integer allStatChange;

    @Column(name = "POS", length = 10)
    @JsonProperty("pos")
    private String pos;

    @Column(name = "YEAR", length = 10)
    @JsonProperty("year")
    private String year;

    @Column(name = "SKILL_LEVEL")
    @JsonProperty("skill_level")
    private Integer skillLevel;

    @Column(name = "PRICEKR")
    @JsonProperty("pricekr")
    private Long priceKr;

    @Column(name = "ATTRA")
    @JsonProperty("attra")
    private Integer attrA;

    @Column(name = "ATTRB")
    @JsonProperty("attrb")
    private Integer attrB;

    @Column(name = "ATTRC")
    @JsonProperty("attrc")
    private Integer attrC;

    @Column(name = "YEAR_SHORT", length = 10)
    @JsonProperty("year_short")
    private String yearShort;
}
