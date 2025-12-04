package com.service.titan.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Component
public class GeoCodingUtil {

    @Value("${mapbox.access.token}")
    private String mapBoxApi;

    public double[] getLatLng(String address) {
        try {
            String encodedAddress = URLEncoder.encode(address, StandardCharsets.UTF_8);
            String url = "https://api.mapbox.com/geocoding/v5/mapbox.places/" + encodedAddress + ".json?access_token=" + mapBoxApi;

            RestTemplate rest = new RestTemplate();
            Map<String, Object> response = rest.getForObject(url, Map.class);

            if (response == null) return null;

            List features = (List) response.get("features");
            if (features == null || features.isEmpty()) {
                return null;
            }

            Map first = (Map) features.get(0);
            List center = (List) first.get("center");

            double lng = ((Number) center.get(0)).doubleValue();
            double lat = ((Number) center.get(1)).doubleValue();

            return new double[]{lat, lng};

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}