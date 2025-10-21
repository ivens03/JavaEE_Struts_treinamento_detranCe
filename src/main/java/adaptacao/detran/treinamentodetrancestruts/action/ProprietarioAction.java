package adaptacao.detran.treinamentodetrancestruts.action;

import adaptacao.detran.treinamentodetrancestruts.config.IbatisConfig;
import adaptacao.detran.treinamentodetrancestruts.dao.ProprietarioDAO;
import adaptacao.detran.treinamentodetrancestruts.model.ProprietarioModel;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;

public class ProprietarioAction extends Action {

    private final ProprietarioDAO proprietarioDAO = new ProprietarioDAO(IbatisConfig.getSqlMapClient());

    @Override
    public ActionForward execute(ActionMapping mapping, ActionForm form,
                                 HttpServletRequest request, HttpServletResponse response) throws Exception {

        ProprietarioForm proprietarioForm = (ProprietarioForm) form;
        String action = request.getParameter("method");

        if ("form".equals(action)) {
            // NOVO: Prepara o formulário para um novo cadastro. O reset do ActionForm
            // já deve ser executado pelo Struts, mas vamos garantir o forward.
            return mapping.findForward("formProprietario");
        } else if ("list".equals(action) || action == null) {
            // LISTAR TODOS
            proprietarioForm.setListaProprietarios(proprietarioDAO.findAll());
            return mapping.findForward("listProprietarios");

        } else if ("save".equals(action)) {
            // SALVAR NOVO / ATUALIZAR PROPRIETÁRIO
            ProprietarioModel proprietario = new ProprietarioModel();

            // Seta os campos
            proprietario.setCpf_cnpj(proprietarioForm.getCpf_cnpj());
            proprietario.setNome(proprietarioForm.getNome());
            proprietario.setEndereco(proprietarioForm.getEndereco());

            if (proprietarioForm.getId() == 0L) {
                // CADASTRO
                proprietarioDAO.save(proprietario);
            } else {
                // ATUALIZAÇÃO
                proprietario.setId(proprietarioForm.getId());
                proprietarioDAO.update(proprietario);
            }

        } else if ("edit".equals(action)) {
            // PREPARA FORMULÁRIO PARA EDIÇÃO
            Long proprietarioId = Long.parseLong(request.getParameter("id"));
            ProprietarioModel proprietario = proprietarioDAO.findById(proprietarioId);

            if (proprietario != null) {
                // Preenche o Form para edição
                proprietarioForm.setId(proprietario.getId());
                proprietarioForm.setCpf_cnpj(proprietario.getCpf_cnpj());
                proprietarioForm.setNome(proprietario.getNome());
                proprietarioForm.setEndereco(proprietario.getEndereco());

                return mapping.findForward("formProprietario");
            }
            // Se não encontrou, volta para a lista
            return mapping.findForward("redirectToProprietarioList");

        } else if ("delete".equals(action)) {
            // DELETAR PROPRIETÁRIO
            try {
                Long proprietarioId = Long.parseLong(request.getParameter("id"));
                proprietarioDAO.delete(proprietarioId);
            } catch (SQLException e) {
                // Adicionar tratamento de erro, por exemplo, se houver veículos associados
                request.setAttribute("errorMessage", "Erro ao deletar: Verifique se existem veículos associados a este proprietário.");
                // Recarrega a lista
                proprietarioForm.setListaProprietarios(proprietarioDAO.findAll());
                return mapping.findForward("listProprietarios");
            }
        }

        // Após salvar/deletar com sucesso, redireciona para a lista
        return mapping.findForward("redirectToProprietarioList");
    }
}