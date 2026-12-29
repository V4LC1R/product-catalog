package br.com.valcir.product_catalog.shared.support.storage.core.model;

import br.com.valcir.product_catalog.product.core.domain.exceptions.ProductException;
import br.com.valcir.product_catalog.product.core.domain.models.Product;
import br.com.valcir.product_catalog.shared.support.storage.core.Enuns.FileStatus;

import java.util.UUID;

public class File {
    private UUID id;
    private String originalName;
    private String mimeType;
    private Long size;
    private String kind;
    private UUID kindId;
    private FileStatus fileStatus;

    public File(
            UUID id,
            String originalName,
            String mimeType,
            Long size,
            String kind,
            UUID kindId,
            FileStatus fileStatus
    ){
        this.id = id;
        this.originalName=originalName;
        this.mimeType=mimeType;
        this.size=size;
        this.kind=kind;
        this.kindId=kindId;
        this.fileStatus=fileStatus;
    }

    public static File create(
            String originalName,
            String mimeType,
            Long size,
            String kind,
            UUID kindId
    ) {
        return new File(
              null,
                originalName,
                mimeType,
                size,
                kind,
                kindId,
                FileStatus.TEMP
        );
    }

    public static File restore(
            UUID id,
            String originalName,
            String mimeType,
            Long size,
            String kind,
            UUID kindId,
            FileStatus fileStatus
    ){
        return new File(id,originalName, mimeType, size, kind, kindId, fileStatus);
    }

    public UUID getId(){ return id;}
    public String getOriginalName(){return originalName;}
    public String getMimeType(){return mimeType;}
    public Long getSize(){return size;}
    public UUID getKindId(){ return kindId;}
    public String getKind(){return kind;}
    public FileStatus getFileStatus(){return fileStatus;}
}
