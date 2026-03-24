package com.fitcombiner.model;

import com.garmin.fit.DateTime;
import com.garmin.fit.File;

import java.util.ArrayList;
import java.util.List;

public class FitFile {

    public FitFile(){
        timeStamps = new ArrayList<>();
        heartRate = new ArrayList<>();
        cadence = new ArrayList<>();
        distance = new ArrayList<>();
        speed = new ArrayList<>();
        latPosition = new ArrayList<>();
        longPosition = new ArrayList<>();
    }

    //get Data from FileIdMesgListener
    private File fileType;
    private Integer manufacturer;
    private Integer product;
    private Long serialNumber;

    //get Data from RecordMesgListener
    private List<DateTime> timeStamps;
    private List<Short> heartRate;
    private List<Short> cadence;
    private List<Float> distance;
    private List<Float> speed;
    private List<Integer> latPosition;
    private List<Integer> longPosition;

    //get Data from SessionMesgListener
    private DateTime startTime;
    private Float duration; //in seconds
    private Float absDistance; //in meter
    private Short avgHeartRate; //in bpm
    private Float avgSpeed; // m/s

    public void addAllTimeStampValues(List<DateTime> list){
        timeStamps.addAll(list);
    }
    public void addAllHeartRateValues(List<Short> list){
        heartRate.addAll(list);
    }
    public void addAllCadenceValues(List<Short> list){
        cadence.addAll(list);
    }
    public void addAllDistanceValues(List<Float> list){
        distance.addAll(list);
    }
    public void addAllSpeedValues(List<Float> list){
        speed.addAll(list);
    }

    public void addAllLatPositionValues(List<Integer> list){
        latPosition.addAll(list);
    }

    public void addAllLongPositionValues(List<Integer> list){
        longPosition.addAll(list);
    }

    @Override
    public String toString() {
        return "FitFile{" +
                "fileType=" + fileType +
                ", manufacturer=" + manufacturer +
                ", product=" + product +
                ", serialNumber=" + serialNumber +
                ", heartRate=" + heartRate +
                ", cadence=" + cadence +
                ", distance=" + distance +
                ", speed=" + speed +
                ", latPosition=" + latPosition +
                ", longPosition=" + longPosition +
                ", startTime=" + startTime +
                ", duration=" + duration +
                ", absDistance=" + absDistance +
                ", avgHeartRate=" + avgHeartRate +
                ", avgSpeed=" + avgSpeed +
                '}';
    }

    public File getFileType() {
        return fileType;
    }

    public void setFileType(File fileType) {
        this.fileType = fileType;
    }

    public Integer getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(Integer manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Integer getProduct() {
        return product;
    }

    public void setProduct(Integer product) {
        this.product = product;
    }

    public Long getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(Long serialNumber) {
        this.serialNumber = serialNumber;
    }

    public List<DateTime> getTimeStamps() {
        return timeStamps;
    }

    public List<Short> getHeartRate() {
        return heartRate;
    }

    public List<Short> getCadence() {
        return cadence;
    }

    public List<Float> getDistance() {
        return distance;
    }

    public List<Float> getSpeed() {
        return speed;
    }

    public List<Integer> getLatPosition() {
        return latPosition;
    }

    public List<Integer> getLongPosition() {
        return longPosition;
    }

    public DateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(DateTime startTime) {
        this.startTime = startTime;
    }

    public Float getDuration() {
        return duration;
    }

    public void setDuration(Float duration) {
        this.duration = duration;
    }

    public Float getAbsDistance() {
        return absDistance;
    }

    public void setAbsDistance(Float absDistance) {
        this.absDistance = absDistance;
    }

    public Short getAvgHeartRate() {
        return avgHeartRate;
    }

    public void setAvgHeartRate(Short avgHeartRate) {
        this.avgHeartRate = avgHeartRate;
    }

    public Float getAvgSpeed() {
        return avgSpeed;
    }

    public void setAvgSpeed(Float avgSpeed) {
        this.avgSpeed = avgSpeed;
    }
}
