package br.com.valcir.product_catalog.shared.support.storage.infra.persistence;

import br.com.valcir.product_catalog.shared.support.storage.core.Enuns.FileStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name="files")
public class FileEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name="original_name", nullable = false)
    private String originalName;

    @Column(name="mime_type", nullable = false)
    private String mimeType;

    @Column(name="size", nullable = false)
    private long size;

    @Column(name="kind", nullable = false)
    private String kind;

    @Column(name="kind_id", nullable = false)
    private UUID kindId;

    @Column(name="file_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private FileStatus fileStatus;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    public FileEntity(){}
}
