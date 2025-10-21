<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://struts.apache.org/tags-bean" prefix="bean" %>
<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>
<%@ taglib uri="http://struts.apache.org/tags-logic" prefix="logic" %>

<!DOCTYPE html>
<html>
<head>
    <title>Formulário de Proprietário</title>
</head>
<body>
<html:form action="/proprietario.do?method=save" method="POST">

    <html:hidden property="id"/>

    <logic:equal name="proprietarioForm" property="id" value="0">
        <h1>Cadastrar Novo Proprietário</h1>
    </logic:equal>
    <logic:notEqual name="proprietarioForm" property="id" value="0">
        <h1>Editar Proprietário (ID: <bean:write name="proprietarioForm" property="id"/>)</h1>
    </logic:notEqual>

    <table border="0">
        <tr>
            <td>CPF/CNPJ:</td>
            <td><html:text property="cpf_cnpj" size="20"/></td>
        </tr>
        <tr>
            <td>Nome:</td>
            <td><html:text property="nome" size="50"/></td>
        </tr>
        <tr>
            <td>Endereço:</td>
            <td><html:text property="endereco" size="50"/></td>
        </tr>
        <tr>
            <td colspan="2">
                <html:submit value="Salvar"/>
                <html:button onclick="window.location.href='proprietario.do?method=list'" property="cancel" value="Cancelar"/>
            </td>
        </tr>
    </table>
</html:form>

<p><a href="proprietario.do?method=list">Voltar para a Lista</a></p>

</body>
</html>