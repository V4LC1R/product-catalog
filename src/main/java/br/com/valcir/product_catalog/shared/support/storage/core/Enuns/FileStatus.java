package br.com.valcir.product_catalog.shared.support.storage.core.Enuns;

public enum FileStatus {
    TEMP("Temporary", false),
    UPLOADED("Uploaded", false),
    CONFIRMED("Confirmed", true),
    REMOVED("Removed", false),
    FAILED("Failed", false);

    private final String description;
    private final boolean available;

    FileStatus(String description, boolean available) {
        this.description = description;
        this.available = available;
    }

    public String getDescription() {
        return description;
    }

    public boolean isAvailable() {
        return available;
    }
}
