package com.fitcombiner.service;

import com.fitcombiner.io.FitDecoder;
import com.fitcombiner.io.FitEncoder;
import com.fitcombiner.model.FitFile;
import com.fitcombiner.util.FitMathUtils;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;

public class FitCombinerService {

    private final FitDecoder fitDecoder;
    private final FitEncoder fitEncoder;

    public FitCombinerService(FitDecoder fitDecoder, FitEncoder fitEncoder) {
        this.fitDecoder = fitDecoder;
        this.fitEncoder = fitEncoder;
    }

    public FitFile mergeAll(List<File> files){
        if(files == null || files.size() < 2 || files.get(0) == null)
            throw new IllegalArgumentException("At least two valid files are required!");

        String outputPath = new File(files.get(0).getParent(), "mergedActivity.fit").getAbsolutePath();

        try {
            List<FitFile> decodedFitFiles = decodeAndSort(files);

            FitFile mergedActivity = decodedFitFiles.stream()
                    .reduce(this::merge)
                    .orElseThrow(() -> new RuntimeException("No files to merge"));

            fitEncoder.encode(mergedActivity, outputPath);

            System.out.println("Merged activities successfully!");
            System.out.println("Output path: " + outputPath);

            return mergedActivity;
        }
        catch (Exception e) {
            System.err.println("Error while merging: " + e.getMessage());
            throw new RuntimeException("Error while merging FIT files: " + e.getMessage());
        }
    }

    private List<FitFile> decodeAndSort(List<File> files) {
        return files.stream()
                .map(file -> {
                    try {
                        return fitDecoder.decode(file.getAbsolutePath());
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                })
                .sorted(Comparator.comparing(FitFile::getStartTime))
                .toList();
    }

    private FitFile merge(FitFile firstFile, FitFile secondFile){
        if(firstFile == null || secondFile == null)
            throw new IllegalArgumentException("Cannot merge null FitFile.");
        if(FitMathUtils.calcDelta(firstFile, secondFile) < 0)
            throw new IllegalArgumentException("Both files are overlapping.");


        FitFile combinedFitFile = new FitFile();

        mergeFileIdMesgData(combinedFitFile,firstFile);

        mergeRecordMesgData(combinedFitFile, firstFile, secondFile);

        mergeSessionMesgData(combinedFitFile, firstFile, secondFile);

        return combinedFitFile;
    }

    private static void mergeFileIdMesgData(FitFile combinedFitFile, FitFile firstFile){
        combinedFitFile.setFileType(firstFile.getFileType());
        combinedFitFile.setManufacturer(firstFile.getManufacturer());
        combinedFitFile.setProduct(firstFile.getProduct());
        combinedFitFile.setSerialNumber(firstFile.getSerialNumber());
    }

    private static void mergeRecordMesgData(FitFile combinedFitFile, FitFile firstFile, FitFile secondFile){
        combinedFitFile.addAllTimeStampValues(firstFile.getTimeStamps());
        combinedFitFile.addAllTimeStampValues(secondFile.getTimeStamps());

        combinedFitFile.addAllHeartRateValues(firstFile.getHeartRate());
        combinedFitFile.addAllHeartRateValues(secondFile.getHeartRate());

        combinedFitFile.addAllCadenceValues(firstFile.getCadence());
        combinedFitFile.addAllCadenceValues(secondFile.getCadence());

        combinedFitFile.addAllDistanceValues(firstFile.getDistance());
        combinedFitFile.addAllDistanceValues(secondFile.getDistance());

        combinedFitFile.addAllSpeedValues(firstFile.getSpeed());
        combinedFitFile.addAllSpeedValues(secondFile.getSpeed());

        combinedFitFile.addAllLatPositionValues(firstFile.getLatPosition());
        combinedFitFile.addAllLatPositionValues(secondFile.getLatPosition());

        combinedFitFile.addAllLongPositionValues(firstFile.getLongPosition());
        combinedFitFile.addAllLongPositionValues(secondFile.getLongPosition());
    }

    private static void mergeSessionMesgData(FitFile combinedFitFile, FitFile firstFile, FitFile secondFile){
        combinedFitFile.setStartTime(firstFile.getStartTime());

        Float duration = firstFile.getDuration() + secondFile.getDuration();
        combinedFitFile.setDuration(duration);

        Float distance = firstFile.getAbsDistance() + secondFile.getAbsDistance();
        combinedFitFile.setAbsDistance(distance);

        Short avgHeartRate = FitMathUtils.calcAvgHeartRate(firstFile, secondFile);
        combinedFitFile.setAvgHeartRate(avgHeartRate);

        Float avgSpeed = FitMathUtils.calcAvgSpeed(firstFile, secondFile);
        combinedFitFile.setAvgSpeed(avgSpeed);
    }
}
