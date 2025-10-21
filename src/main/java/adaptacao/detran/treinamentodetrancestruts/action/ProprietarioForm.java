package adaptacao.detran.treinamentodetrancestruts.action;

import adaptacao.detran.treinamentodetrancestruts.model.ProprietarioModel;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

public class ProprietarioForm extends ActionForm {

    private Long id;
    private String cpf_cnpj;
    private String nome;
    private String endereco;

    private List<ProprietarioModel> listaProprietarios;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCpf_cnpj() {
        return cpf_cnpj;
    }

    public void setCpf_cnpj(String cpf_cnpj) {
        this.cpf_cnpj = cpf_cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<ProprietarioModel> getListaProprietarios() {
        return listaProprietarios;
    }

    public void setListaProprietarios(List<ProprietarioModel> listaProprietarios) {
        this.listaProprietarios = listaProprietarios;
    }

    // Método para resetar o form
    @Override
    public void reset(ActionMapping mapping, HttpServletRequest request) {
        this.id = 0L;
        this.cpf_cnpj = null;
        this.nome = null;
        this.endereco = null;
        this.listaProprietarios = null;
    }

}
