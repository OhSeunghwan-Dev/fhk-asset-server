package com.fhk.asset.service;

import com.fhk.asset.dto.AssetRegisterRequestDTO;
import com.fhk.asset.dto.AssetResponseDTO;

public interface AssetService {

    AssetResponseDTO register(AssetRegisterRequestDTO request);

    AssetResponseDTO get(Long id);

    void delete(Long id);
}
