package adaptacao.detran.treinamentodetrancestruts.action;

import adaptacao.detran.treinamentodetrancestruts.model.ProprietarioModel;
import adaptacao.detran.treinamentodetrancestruts.model.VeiculoModel;
import org.apache.struts.action.ActionForm;

public class VeiculoForm extends ActionForm {

    // Campos do Veiculo
    private Long id;
    private String placa;
    private String renavam;

    // Campos do Proprietario (Para simplicidade, usaremos apenas o ID do Proprietario existente)
    // Para criar um Proprietário, o usuário deverá ir para o Form do Proprietário primeiro.
    private Long idProprietario;

    // Lista de Veiculos para a exibição na tabela (view)
    private java.util.List<VeiculoModel> listaVeiculos;

    // Objeto Proprietario para uso futuro (opcionalmente)
    private ProprietarioModel proprietarioModel;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getRenavam() {
        return renavam;
    }

    public void setRenavam(String renavam) {
        this.renavam = renavam;
    }

    public Long getIdProprietario() {
        return idProprietario;
    }

    public void setIdProprietario(Long idProprietario) {
        this.idProprietario = idProprietario;
    }

    public java.util.List<VeiculoModel> getListaVeiculos() {
        return listaVeiculos;
    }

    public void setListaVeiculos(java.util.List<VeiculoModel> listaVeiculos) {
        this.listaVeiculos = listaVeiculos;
    }

    public ProprietarioModel getProprietarioModel() {
        return proprietarioModel;
    }

    public void setProprietarioModel(ProprietarioModel proprietarioModel) {
        this.proprietarioModel = proprietarioModel;
    }

    // Método para resetar o form
    @Override
    public void reset(org.apache.struts.action.ActionMapping mapping, javax.servlet.http.HttpServletRequest request) {
        this.id = 0L;
        this.placa = null;
        this.renavam = null;
        this.idProprietario = 0L;
        this.proprietarioModel = null;
    }

}
