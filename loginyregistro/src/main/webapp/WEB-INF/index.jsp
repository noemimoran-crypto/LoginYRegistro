<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://springframework.org" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login y Registro</title>
<style>.error { color: red; margin-left: 10px; }</style>
</head>
<body>
    <table style="width:100%">
        <tr>
            <!-- Sección Registro -->
            <td style="vertical-align: top; width:50%">
                <h2>Registro</h2>
                <form:form action="/procesa/registro" method="POST" modelAttribute="nuevoUsuario">
                    <p>
                        <label>Nombre de Usuario:</label>
                        <form:input path="nombreUsuario"/>
                        <form:errors path="nombreUsuario" class="error"/>
                    </p>
                    <p>
                        <label>Correo Electrónico:</label>
                        <form:input type="email" path="correo"/>
                        <form:errors path="correo" class="error"/>
                    </p>
                    <p>
                        <label>Nombre Real:</label>
                        <form:input path="nombre"/>
                        <form:errors path="nombre" class="error"/>
                    </p>
                    <p>
                        <label>Apellido:</label>
                        <form:input path="apellido"/>
                        <form:errors path="apellido" class="error"/>
                    </p>
                    <p>
                        <label>Fecha de Nacimiento:</label>
                        <form:input type="date" path="fechaDeNacimiento"/>
                        <form:errors path="fechaDeNacimiento" class="error"/>
                    </p>
                    <p>
                        <label>Contraseña:</label>
                        <form:password path="contrasena"/>
                        <form:errors path="contrasena" class="error"/>
                    </p>
                    <p>
                        <label>Confirmar Contraseña:</label>
                        <form:password path="confirmacionContrasena"/>
                        <form:errors path="confirmacionContrasena" class="error"/>
                    </p>
                    <button type="submit">Registrarse</button>
                </form:form>
            </td>
            
            <!-- Sección Login -->
            <td style="vertical-align: top; width:50%">
                <h2>Login</h2>
                <form:form action="/procesa/login" method="POST" modelAttribute="nuevoLogin">
                    <p>
                        <label>Nombre de Usuario:</label>
                        <form:input path="loginNombreUsuario"/>
                    </p>
                    <p>
                        <label>Contraseña:</label>
                        <form:password path="loginContrasena"/>
                        <form:errors path="loginContrasena" class="error"/>
                    </p>
                    <button type="submit">Ingresar</button>
                </form:form>
            </td>
        </tr>
    </table>
</body>
</html>