package com.sitandi.service;

import com.sitandi.dto.InfografisSuratDto;

public interface InfografisService {

    InfografisSuratDto ambilInfografisSurat(String tndeToken, int tahun);
}