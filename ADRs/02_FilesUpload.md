## Descisao arquitetural de Estrategia de Upload

A estratégia que vou abordar e algo mais simples, no lugar de ter um módulo responsável pela gestão de uploads, 
concentrando todas as regras, aqui cada modulo declaradamente diz quais serao suas espicificacoes,
delimitando mime, quantidade e tamanho

- **Dominio** : Vai ter apenas a model de Files, basica para poder ser uma entidade presente nas transacoes
- **Shared.Core.Application**: Sera encarregado de ter todas as interfaces, DTOs e abstracoes basicas para validacao e cosntrucao das ordens de upload
- **Application** : UseCase que vai utilizar todas as interfaces comuns da estrutura compartilhada de Storage
- **Persistence e Infra**: Vai implementar todo processo de validacao de acordo com os parametros passados