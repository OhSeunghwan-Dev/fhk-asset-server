package com.fhk.asset.controller;

import com.fhk.asset.dto.AssetRegisterRequestDTO;
import com.fhk.asset.dto.AssetResponseDTO;
import com.fhk.asset.service.AssetService;
import com.fhk.common.api.ApiResponse;
import com.fhk.common.api.ApiWrapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;

    @PostMapping
    public ResponseEntity<ApiWrapper<AssetResponseDTO>> register(@Valid @RequestBody AssetRegisterRequestDTO request) {
        AssetResponseDTO response = assetService.register(request);
        return ApiResponse.created(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiWrapper<AssetResponseDTO>> get(@PathVariable Long id) {
        return ApiResponse.ok(assetService.get(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiWrapper<?>> delete(@PathVariable Long id) {
        assetService.delete(id);
        return ApiResponse.noContent();
    }
}
