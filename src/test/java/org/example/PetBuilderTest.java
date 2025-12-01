package org.example;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class PetBuilderTest {

    @Test
    void deveConstruirPetCorretamente() {
        Pet pet = new PetBuilder()
                .setCodigo(1)
                .setNome("Rex")
                .setEspecie("Cachorro")
                .setRaca("Labrador")
                .setDataNascimento(new Date())
                .setNomeTutor("Maria")
                .setTelefoneContato("32 99999-9999")
                .setObservacoes("Pet dócil")
                .build();

        assertEquals(1, pet.getCodigo());
        assertEquals("Rex", pet.getNome());
        assertEquals("Cachorro", pet.getEspecie());
        assertEquals("Labrador", pet.getRaca());
        assertEquals("Maria", pet.getNomeTutor());
        assertEquals("32 99999-9999", pet.getTelefoneContato());
        assertEquals("Pet dócil", pet.getObservacoes());
    }

    @Test
    void deveRetornarExcecaoParaCodigoInvalido() {
        try {
            Pet pet = new PetBuilder()
                    .setCodigo(0)
                    .setNome("Rex")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Código inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaNomeInvalido() {
        try {
            Pet pet = new PetBuilder()
                    .setCodigo(1)
                    .setNome("")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome inválido", e.getMessage());
        }
    }
}