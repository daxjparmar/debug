package com.example.coastal.model;

import jakarta.validation.constraints.NotNull;

public class AlertRequest {
    @NotNull
    private Double tideHeight;
    @NotNull
    private Double waveHeight;
    @NotNull
    private Double windSpeed;
    @NotNull
    private Double rainfall;
    @NotNull
    private Double pressure;
    @NotNull
    private Double mangroveCover;
    @NotNull
    private Double seagrassDensity;
    @NotNull
    private String location;

    public Double getTideHeight() { return tideHeight; }
    public void setTideHeight(Double tideHeight) { this.tideHeight = tideHeight; }
    public Double getWaveHeight() { return waveHeight; }
    public void setWaveHeight(Double waveHeight) { this.waveHeight = waveHeight; }
    public Double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(Double windSpeed) { this.windSpeed = windSpeed; }
    public Double getRainfall() { return rainfall; }
    public void setRainfall(Double rainfall) { this.rainfall = rainfall; }
    public Double getPressure() { return pressure; }
    public void setPressure(Double pressure) { this.pressure = pressure; }
    public Double getMangroveCover() { return mangroveCover; }
    public void setMangroveCover(Double mangroveCover) { this.mangroveCover = mangroveCover; }
    public Double getSeagrassDensity() { return seagrassDensity; }
    public void setSeagrassDensity(Double seagrassDensity) { this.seagrassDensity = seagrassDensity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}
