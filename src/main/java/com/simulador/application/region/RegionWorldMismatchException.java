package com.simulador.application.region;

public class RegionWorldMismatchException extends RuntimeException {

    public RegionWorldMismatchException(Long regionId, Long worldId) {
        super("Region " + regionId + " does not belong to world " + worldId);
    }
}
