package br.com.valcir.product_catalog.shared.support.storage.core.validation;

import br.com.valcir.product_catalog.shared.support.storage.core.Enuns.MediaType;
import br.com.valcir.product_catalog.shared.support.storage.core.dto.CreateUploadUrlCommand;

import java.util.List;
import java.util.Map;

public abstract class AbstractContextMediaValidation {

    protected Map<MediaType, Map<String,MediaValidationParams>> config;

    public abstract Map<MediaType, Map<String,MediaValidationParams>> configure();

    protected AbstractContextMediaValidation(){
        this.config = configure();
    }

    public void validate(CreateUploadUrlCommand command){

        if(config.isEmpty()){
            throw new RuntimeException("Media Config is Empty!");
        }

        if(!config.containsKey(command.mediaType())){
            throw new RuntimeException("Media type not found!");
        }

        if(!config.get(command.mediaType()).containsKey(command.mimeType())){
            throw new RuntimeException("Mime type not found!");
        }

        MediaValidationParams fileConfig = config.get(command.mediaType()).get(command.mimeType());

        if(command.size() > fileConfig.maxSize()){
            throw new RuntimeException("Size file exceeds permitted limit!");
        }
    }


    public void validate(List<CreateUploadUrlCommand> urlCommandList){
        urlCommandList.forEach(this::validate);
    }
}
