<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Produit</title>
    <style>
        .error{
            color:red;
        }
    </style>
</head>
<body>

<h2>Ajouter / Modifier un produit</h2>

<form:form method="post"
           action="${pageContext.request.contextPath}/produit"
           modelAttribute="produit">

    <form:hidden path="id"/>

    <div>
        <label>Libellé</label><br>
        <form:input path="libelle"/>
        <br>
        <form:errors path="libelle" cssClass="error"/>
    </div>

    <br>

    <div>
        <label>Prix</label><br>
        <form:input path="prix"/>
        <br>
        <form:errors path="prix" cssClass="error"/>
    </div>

    <br>

    <button type="submit">Enregistrer</button>

</form:form>

</body>
</html>