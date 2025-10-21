<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>

<!DOCTYPE html>
<html>
<head>
    <title>Formulário de Veículo</title>
</head>
<body>
<html:form action="/veiculo.do?method=save" method="POST">

    <html:hidden property="id"/>

    <logic:equal name="veiculoForm" property="id" value="0">
        <h1>Cadastrar Novo Veículo</h1>
    </logic:equal>
    <logic:notEqual name="veiculoForm" property="id" value="0">
        <h1>Editar Veículo (ID: <bean:write name="veiculoForm" property="id"/>)</h1>
    </logic:notEqual>

    <table border="0">
        <tr>
            <td>Placa:</td>
            <td><html:text property="placa" size="10"/></td>
        </tr>
        <tr>
            <td>Renavam:</td>
            <td><html:text property="renavam" size="15"/></td>
        </tr>
        <tr>
            <td>Proprietário:</td>
            <td>
                <html:select property="idProprietario">
                    <html:option value="0">-- Selecione um Proprietário --</html:option>
                    <logic:present name="listaProprietarios">
                        <html:options collection="listaProprietarios"
                                      property="id"
                                      labelProperty="nome"/>
                    </logic:present>
                </html:select>
                <html:messages id="idProprietario" property="idProprietario">
                    <span style="color: red;"><bean:write name="idProprietario"/></span>
                </html:messages>
            </td>
        </tr>
        <tr>
            <td colspan="2">
                <html:submit value="Salvar"/>
                <html:button onclick="window.location.href='veiculo.do?method=list'" property="cancel" value="Cancelar"/>
            </td>
        </tr>
    </table>
</html:form>

<p><a href="veiculo.do?method=list">Voltar para a Lista</a></p>

</body>
</html>