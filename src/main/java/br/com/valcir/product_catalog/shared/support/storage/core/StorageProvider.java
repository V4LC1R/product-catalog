package br.com.valcir.product_catalog.shared.support.storage.core;

public interface StorageProvider {
    public String generateUrlUpload();
    public String getPath();
    public boolean moveTo();
    public boolean copyTo();
    public boolean removeFrom();
}
