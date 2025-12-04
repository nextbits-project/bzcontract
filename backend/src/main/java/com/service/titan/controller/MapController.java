package com.service.titan.controller;

import com.service.titan.dto.Response.MapMarkerResponse;
import com.service.titan.dto.Response.ResponseDto;
import com.service.titan.repository.ServiceAccessor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("map")
public class MapController {

    @GetMapping("/map-data")
    public ResponseDto<List<MapMarkerResponse>> getMapData() {
        return ServiceAccessor.getJobDetailService().getMapData();
    }
}