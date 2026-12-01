
package com.sitandi.service;

import java.util.List;

import com.sitandi.model.PenggunaanTnde;

public interface PenggunaanTndeService {

    List<PenggunaanTnde> getAll();

    PenggunaanTnde getById(Long id);

    PenggunaanTnde simpan(PenggunaanTnde penggunaanTnde);

    PenggunaanTnde update(Long id, PenggunaanTnde penggunaanTnde);

    void hapus(Long id);
}
