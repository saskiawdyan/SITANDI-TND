
package com.sitandi.dto;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganisasiSotkNodeDto {

    private String id;
    private String nama;
    private String tipe;

    // ID bidang database SITANDI, bukan kode dari API SOTK.
    private Long bidangId;

    @Builder.Default
    private List<OrganisasiSotkNodeDto> children = new ArrayList<>();
}
