package DOARC.mvc.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "doadores")
public class Doador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "doa_id")
    private Long id;

    @Column(name = "doa_nome")
    private String nome;

    @Column(name = "doa_telefone")
    private String telefone;

    @Column(name = "doa_email")
    private String email;

    @Column(name = "doa_cep")
    private String cep;

    @Column(name = "doa_uf")
    private String uf;

    @Column(name = "doa_cidade")
    private String cidade;

    @Column(name = "doa_bairro")
    private String bairro;

    @Column(name = "doa_rua")
    private String rua;

    @Column(name = "doa_cpf")
    private String cpf;

    @Column(name = "doa_datanasc")
    private String dataNasc;

    @Column(name = "doa_sexo")
    private String sexo;

    @Column(name = "doa_site")
    private String site;


    public Doador(Long id, String nome, String telefone, String email, String cep, String uf, String cidade, String bairro, String rua, String cpf, String dataNasc, String sexo, String site) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.cep = cep;
        this.uf = uf;
        this.cidade = cidade;
        this.bairro = bairro;
        this.rua = rua;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
        this.sexo = sexo;
        this.site = site;
    }

    public Doador() {
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getDataNasc() {
        return dataNasc;
    }

    public void setDataNasc(String dataNasc) {
        this.dataNasc = dataNasc;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getSite() {
        return site;
    }

    public void setSite(String site) {
        this.site = site;
    }

}