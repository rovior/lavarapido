package com.lavarapido.model.enums;

public enum ECategoria {
    PEQUENO("Pequeno"),
    MEDIO("Médio"),
    GRANDE("Grande"),
    MOTO("Moto"),
    PADRAO("Padrão");

    private String nome;

    ECategoria(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }

}


/* detalhe ao fazer a requisição no postman

{
    "descricao": "Fiat Uno",
    "marcaId": 1,
    "categoria": 2,
    "motor": {
        "cilindrada": "1.0",
        "tipoCombustivel": "GASOLINA"
    }
}


perceba que em categoria eu coloquei 2, isso é possivel. tendo que
o programa vai entender que é na posição e não um id, logo nesse caso
a categoria iria ser Grande, assim como pode colocar diretamente
o nome "GRANDE" e assim seria atribuido da mesma forma

*
 */