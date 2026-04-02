package br.com.cadUser;

import java.util.ArrayList;
import java.util.List;

import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;

@Named
@SessionScoped
public class Pessoa implements Serializable {

    private static final long serialVersionUID = 1L;

    // Atributo para armazenar o nome digitado no campo
    private String nome;

    // Atributo para armazenar a lista de nomes cadastrados
    private List<String> nomes = new ArrayList<>();

    // Metodo chamado ao clicar em "Cadastrar"
    public String cadastrar() {
        if (nome != null && !nome.trim().isEmpty()) {
            nomes.add(nome);
            nome = ""; // limpa o campo apos cadastrar
        }
        return null; // permanece na mesma pagina
    }

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<String> getNomes() {
        return nomes;
    }

    public void setNomes(List<String> nomes) {
        this.nomes = nomes;
    }

}