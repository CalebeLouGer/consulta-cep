package br.com.buscacep.modelos;

public record Endereco(String logradouro, String cep, String localidade, String bairro, String complemento, String uf) {
    @Override
    public String toString() {
        return "Endereco { " +
                "\nlogradouro: " + logradouro +
                "\ncep: " + cep +
                "\nlocalidade: " + localidade +
                "\nbairro: " + bairro +
                "\ncomplemento: " + complemento +
                "\nuf: " + uf +
                " }";
    }
}
