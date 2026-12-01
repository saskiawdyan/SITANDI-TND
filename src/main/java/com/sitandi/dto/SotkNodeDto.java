package com.sitandi.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class SotkNodeDto {

    private String kode;

    private String nama;

    private String tipe;

    @JsonProperty("children")
    private List<SotkNodeDto> children;
}