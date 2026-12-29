package br.com.valcir.product_catalog.shared.support.storage.core.port.out;

import java.time.Duration;

public interface StorageProvider {
    public String generateUrlUpload(String context,String key);
    public String getPath();
    public boolean moveTo();
    public boolean copyTo();
    public boolean removeFrom();

    public Duration getTTL();
}
