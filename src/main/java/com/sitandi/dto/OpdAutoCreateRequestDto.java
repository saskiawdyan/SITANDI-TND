
package com.sitandi.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OpdAutoCreateRequestDto {

    private String namaOpd;

    // Opsional. Diisi apabila wilayah tidak terdeteksi otomatis
    private Long wilayahId;
}
