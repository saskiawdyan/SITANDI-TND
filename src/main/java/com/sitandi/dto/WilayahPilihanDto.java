
package com.sitandi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class WilayahPilihanDto {

    private Long id;
    private String nama;
    private String tipe;
    private Long parentId;
}
