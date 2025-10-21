package adaptacao.detran.treinamentodetrancestruts.action;

import adaptacao.detran.treinamentodetrancestruts.config.IbatisConfig;
import adaptacao.detran.treinamentodetrancestruts.dao.ProprietarioDAO;
import adaptacao.detran.treinamentodetrancestruts.dao.VeiculoDAO;
import adaptacao.detran.treinamentodetrancestruts.model.ProprietarioModel;
import adaptacao.detran.treinamentodetrancestruts.model.VeiculoModel;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class VeiculoAction extends Action {

    private final VeiculoDAO veiculoDAO = new VeiculoDAO(IbatisConfig.getSqlMapClient());
    private final ProprietarioDAO proprietarioDAO = new ProprietarioDAO(IbatisConfig.getSqlMapClient());

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request, HttpServletResponse response) throws Exception {

        VeiculoForm veiculoForm = (VeiculoForm) form;
        String action = request.getParameter("method");

        // Carrega a lista de proprietários para o dropdown (se for cadastro/edicao)
        request.setAttribute("listaProprietarios", proprietarioDAO.findAll());

        if ("form".equals(action)) {
            // NOVO: Prepara o formulário para um novo cadastro.
            return mapping.findForward("formVeiculo");

        } else if ("list".equals(action) || action == null) {
            // LISTAR TODOS
            veiculoForm.setListaVeiculos(veiculoDAO.findAll());
            return mapping.findForward("listVeiculos");

        } else if ("save".equals(action)) {
            // SALVAR NOVO VEICULO
            VeiculoModel veiculo = new VeiculoModel();

            // Note: ProprietarioModel tem 'int id', VeiculoForm usa 'int idProprietario'
            ProprietarioModel proprietario = new ProprietarioModel();
            proprietario.setId(veiculoForm.getIdProprietario());

            veiculo.setPlaca(veiculoForm.getPlaca());
            veiculo.setRenavam(veiculoForm.getRenavam());
            veiculo.setProprietario(proprietario);

            if (veiculoForm.getId() == 0L) {
                // CADASTRO
                veiculoDAO.save(veiculo);
            } else {
                // ATUALIZAÇÃO
                veiculo.setId(veiculoForm.getId());
                veiculoDAO.update(veiculo);
            }

        } else if ("edit".equals(action)) {
            // PREPARA FORMULÁRIO PARA EDIÇÃO
            Long veiculoId = Long.parseLong(request.getParameter("id"));
            VeiculoModel veiculo = veiculoDAO.findById(veiculoId);

            if (veiculo != null) {
                veiculoForm.setId(veiculo.getId());
                veiculoForm.setPlaca(veiculo.getPlaca());
                veiculoForm.setRenavam(veiculo.getRenavam());
                // Preenche o ID do proprietário para o dropdown
                if (veiculo.getProprietario() != null) {
                    veiculoForm.setIdProprietario(veiculo.getProprietario().getId());
                }

                // Redireciona para o formulário para edição
                return mapping.findForward("formVeiculo");
            }

        } else if ("delete".equals(action)) {
            // DELETAR VEICULO
            Long veiculoId = Long.parseLong(request.getParameter("id"));
            veiculoDAO.delete(veiculoId);
        }

        // Após salvar/deletar, redireciona para a lista
        return mapping.findForward("redirectToHome");
    }

}
