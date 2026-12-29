package br.com.valcir.product_catalog.shared.support.storage.core.port.out;

import br.com.valcir.product_catalog.shared.core.application.ports.BaseRepository;
import br.com.valcir.product_catalog.shared.support.storage.core.model.File;

import java.util.UUID;

public interface FileRepository extends BaseRepository<File,UUID> {
}

