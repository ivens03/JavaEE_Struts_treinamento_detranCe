<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Veículos</title>
</head>
<body>
<h1>Lista de Veículos e Proprietários</h1>

<p><a href="veiculo.do?method=form">Cadastrar Novo Veículo</a></p>

<table border="1" style="width:100%">
    <thead>
    <tr>
        <th>ID</th>
        <th>Placa</th>
        <th>Renavam</th>
        <th>Proprietário (ID)</th>
        <th>Nome do Proprietário</th>
        <th>Ações</th>
    </tr>
    </thead>
    <tbody>
    <logic:present name="veiculoForm" property="listaVeiculos">
        <logic:iterate id="veiculo" name="veiculoForm" property="listaVeiculos">
            <tr>
                <td><bean:write name="veiculo" property="id"/></td>
                <td><bean:write name="veiculo" property="placa"/></td>
                <td><bean:write name="veiculo" property="renavam"/></td>
                <td><bean:write name="veiculo" property="proprietario.id"/></td>
                <td><bean:write name="veiculo" property="proprietario.nome"/></td>
                <td>
                    <html:link page="/veiculo.do" paramId="id" paramName="veiculo" paramProperty="id">
                        <html:param name="method" value="edit"/>
                        Editar
                    </html:link>
                    |
                    <html:link page="/veiculo.do" paramId="id" paramName="veiculo" paramProperty="id" onclick="return confirm('Tem certeza que deseja deletar este veículo?');">
                        <html:param name="method" value="delete"/>
                        Deletar
                    </html:link>
                </td>
            </tr>
        </logic:iterate>
    </logic:present>
    <logic:notPresent name="veiculoForm" property="listaVeiculos">
        <tr><td colspan="6">Nenhum veículo encontrado.</td></tr>
    </logic:notPresent>
    </tbody>
</table>

<p><a href="index.jsp">Voltar para a Home</a></p>

</body>
</html>