<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Proprietários</title>
</head>
<body>
<h1>Lista de Proprietários</h1>

<logic:present name="errorMessage">
    <p style="color: red;"><bean:write name="errorMessage"/></p>
</logic:present>

<p><a href="proprietario.do?method=form">Cadastrar Novo Proprietário</a></p>

<table border="1" style="width:100%">
    <thead>
    <tr>
        <th>ID</th>
        <th>CPF/CNPJ</th>
        <th>Nome</th>
        <th>Endereço</th>
        <th>Ações</th>
    </tr>
    </thead>
    <tbody>
    <logic:present name="proprietarioForm" property="listaProprietarios">
        <logic:iterate id="proprietario" name="proprietarioForm" property="listaProprietarios">
            <tr>
                <td><bean:write name="proprietario" property="id"/></td>
                <td><bean:write name="proprietario" property="cpf_cnpj"/></td>
                <td><bean:write name="proprietario" property="nome"/></td>
                <td><bean:write name="proprietario" property="endereco"/></td>
                <td>
                    <html:link page="/proprietario.do" paramId="id" paramName="proprietario" paramProperty="id">
                        <html:param name="method" value="edit"/>
                        Editar
                    </html:link>
                    |
                    <html:link page="/proprietario.do" paramId="id" paramName="proprietario" paramProperty="id" onclick="return confirm('Tem certeza que deseja deletar este proprietário? Se houver veículos associados, a deleção falhará.');">
                        <html:param name="method" value="delete"/>
                        Deletar
                    </html:link>
                </td>
            </tr>
        </logic:iterate>
    </logic:present>
    <logic:notPresent name="proprietarioForm" property="listaProprietarios">
        <tr><td colspan="5">Nenhum proprietário encontrado.</td></tr>
    </logic:notPresent>
    </tbody>
</table>

<p><a href="index.jsp">Voltar para a Home</a></p>

</body>
</html>