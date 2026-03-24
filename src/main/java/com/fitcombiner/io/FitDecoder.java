package com.fitcombiner.io;

import com.garmin.fit.*;
import com.fitcombiner.model.FitFile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;



public class FitDecoder {

    /**
     * Decode a FIT file and returns the parsed model.
     *
     * @param filePath path to the FIT file
     * @return parsed FitFile
     * @throws IOException if the file cannot be read
     */
    public FitFile decode(String filePath) throws IOException{
        validateFilepath(filePath);

        FitFile fitFile = new FitFile();
        Decode decode = new Decode();
        MesgBroadcaster broadcaster = createBroadcaster(decode, fitFile);

        checkIntegrity(filePath, decode);
        readFitFile(filePath, decode, broadcaster);

        System.out.println("Decoded FIT file " + filePath + ".");

        return fitFile;
    }

    private void validateFilepath(String filePath){
        if (filePath == null || filePath.isBlank()) {
            throw new IllegalArgumentException("Please enter a valid filepath");
        }
    }

    private void checkIntegrity(String filePath, Decode decode) {
        try (InputStream in = new FileInputStream(filePath)) {
            if (!decode.checkFileIntegrity(in)) {
                System.err.println("FIT file integrity failed. Trying to continue...");
            }
        } catch (IOException e) {
            System.err.println("Exception Checking File Integrity: " + e.getMessage());
            System.err.println("Trying to continue...");
        }
    }

    private void readFitFile(String filePath, Decode decode, MesgBroadcaster broadcaster) throws IOException{
        try (InputStream in = new FileInputStream(filePath)) {
            try {
                decode.read(in, broadcaster, broadcaster);
            } catch (FitRuntimeException e) {
                if (decode.getInvalidFileDataSize()) {
                    decode.nextFile();
                    decode.read(in, broadcaster, broadcaster);
                } else {
                    System.err.println("Exception decoding file: " + e.getMessage());
                }
            }
        }
    }

    private MesgBroadcaster createBroadcaster(Decode decode, FitFile fitFile) {
        MesgBroadcaster broadcaster = new MesgBroadcaster(decode);
        FitListener listener = new FitListener(fitFile);

        broadcaster.addListener((FileIdMesgListener) listener);
        broadcaster.addListener((RecordMesgListener) listener);
        broadcaster.addListener((SessionMesgListener) listener);

        return broadcaster;
    }

}