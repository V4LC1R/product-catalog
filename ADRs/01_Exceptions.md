## Descisao arquitetural de Execeptions 
- **Dominio** : Execeptions puras e extendidas dos rescursos basicos da lang
- **Application** : Execeptions derivadas de ApplicationExeceptions, destinadas a compor respostas coesas com o contexto usando Status Code e Message
- **Persistence e Infra**: So implementarao Execessoes qdo necessario, caso contrario exetenderá execesoes bases vinda do dominio