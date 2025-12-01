package org.example;

import java.util.Date;

public class PetBuilder {

    private Pet pet;

    public PetBuilder() {
        pet = new Pet();
    }

    public Pet build() {
        if (pet.getCodigo() == 0) {
            throw new IllegalArgumentException("Código inválido");
        }
        if (pet.getNome().equals("")) {
            throw new IllegalArgumentException("Nome inválido");
        }
        return pet;
    }

    public PetBuilder setCodigo(int codigo) {
        pet.setCodigo(codigo);
        return this;
    }

    public PetBuilder setNome(String nome) {
        pet.setNome(nome);
        return this;
    }

    public PetBuilder setEspecie(String especie) {
        pet.setEspecie(especie);
        return this;
    }

    public PetBuilder setRaca(String raca) {
        pet.setRaca(raca);
        return this;
    }

    public PetBuilder setDataNascimento(Date dataNascimento) {
        pet.setDataNascimento(dataNascimento);
        return this;
    }

    public PetBuilder setNomeTutor(String nomeTutor) {
        pet.setNomeTutor(nomeTutor);
        return this;
    }

    public PetBuilder setTelefoneContato(String telefoneContato) {
        pet.setTelefoneContato(telefoneContato);
        return this;
    }

    public PetBuilder setObservacoes(String observacoes) {
        pet.setObservacoes(observacoes);
        return this;
    }
}