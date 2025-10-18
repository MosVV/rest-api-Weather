package org.example.dto;

import com.google.gson.annotations.SerializedName;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AirQuality {

    private Double co;

    private Double no2;

    private Double o3;

    private Integer so2;

    private Double pm2_5;

    private Integer pm10;
    @SerializedName("us-epa-index")
    private Double usEpaIndex;
    @SerializedName("gb-defra-index")
    private Double gbDefraIndex;
}
