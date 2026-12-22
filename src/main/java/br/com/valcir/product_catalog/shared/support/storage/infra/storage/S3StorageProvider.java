package br.com.valcir.product_catalog.shared.support.storage.infra.storage;

import br.com.valcir.product_catalog.shared.support.storage.core.StorageProvider;

public class S3StorageProvider implements StorageProvider {
    @Override
    public boolean copyTo() {
        return false;
    }

    @Override
    public boolean moveTo() {
        return false;
    }

    @Override
    public boolean removeFrom() {
        return false;
    }

    @Override
    public String generateUrlUpload() {
        return "";
    }

    @Override
    public String getPath() {
        return "";
    }
}
