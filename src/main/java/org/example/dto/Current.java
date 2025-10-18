package org.example.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Current {
    @SerializedName("last_updated_epoch")
    private Double lastUpdatedEpoch;
    @SerializedName("last_updated")
    private String lastUpdated;
    @SerializedName("temp_c")
    private Double tempC;
    @SerializedName("temp_f")
    private Double tempF;
    @SerializedName("is_day")
    private Integer isDay;

    private Condition condition;

    private String text;

    private String icon;

    private Integer code;
    @SerializedName("wind_mph")
    private Double windMph;
    @SerializedName("wind_kph")
    private Double windKph;
    @SerializedName("wind_degree")
    private Double windDegree;
    @SerializedName("wind_dir")
    private String windDir;
    @SerializedName("pressure_mb")
    private Double pressureMb;
    @SerializedName("pressure_in")
    private Double pressureIn;
    @SerializedName("precip_mm")
    private Double precipMm;
    @SerializedName("precip_in")
    private Double precipIn;

    private Double humidity;

    private Double cloud;
    @SerializedName("feelslike_c")
    private Double feelslikeC;
    @SerializedName("feelslike_f")
    private Double feelslikeF;
    @SerializedName("vis_km;")
    private Double visKm;
    @SerializedName("visMiles")
    private Double vis_miles;

    private Double uv;
    @SerializedName("gust_mph")
    private Double gustMph;
    @SerializedName("gust_kph")
    private Double gustKph;
    @SerializedName("air_quality")
    private AirQuality airQuality;
}
