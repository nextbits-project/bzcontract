package com.service.titan.dto.Response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MapMarkerResponse {
    private Long jobId;

    private String customerName;
    private String customerAddress;
    private Double customerLat;
    private Double customerLng;

    private String serviceManName;
    private String serviceManAddress;
    private Double serviceManLat;
    private Double serviceManLng;
}
