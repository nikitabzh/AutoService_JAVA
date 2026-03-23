<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Сотрудники - Автосервис</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow-sm">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">🚗 Автосервис</a>
        <div class="collapse navbar-collapse"><ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/services">Журнал ремонтов</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/owners">Владельцы</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/vehicles">ТС</a></li>
            <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/employees">Сотрудники</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/stats">Статистика</a></li>
        </ul></div>
    </div>
</nav>

<div class="container py-4">
    <h1 class="mb-4">Сотрудники сервиса</h1>
    <div class="table-responsive bg-white shadow-sm rounded">
        <table class="table table-striped table-bordered mb-0 align-middle">
            <thead class="table-dark text-center"><tr><th>ID</th><th>ФИО</th><th>Должность</th><th>Опыт</th><th>Телефон</th><th>Оклад</th></tr></thead>
            <tbody>
                <c:forEach var="emp" items="${employees}">
                    <tr class="text-center">
                        <td>${emp.id}</td>
                        <td class="text-start fw-bold">${fn:escapeXml(emp.lastName)} ${fn:escapeXml(emp.firstName)}</td>
                        <td>${fn:escapeXml(emp.position)}</td>
                        <td>${emp.workExperienceYears} лет</td>
                        <td>${fn:escapeXml(emp.phone)}</td>
                        <td class="text-success fw-bold">${emp.salary} ₽</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>