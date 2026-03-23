<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Владельцы - Автосервис</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow-sm">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">🚗 Автосервис</a>
        <div class="collapse navbar-collapse"><ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/services">Журнал ремонтов</a></li>
            <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/owners">Владельцы</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/vehicles">ТС</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/employees">Сотрудники</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/stats">Статистика</a></li>
        </ul></div>
    </div>
</nav>

<div class="container py-4">
    <h1 class="mb-4">Владельцы ТС</h1>
    <form class="row g-2 mb-4" method="get" action="owners">
        <div class="col-md-8 col-sm-12">
            <div class="input-group">
                <input name="q" value="${fn:escapeXml(param.q)}" class="form-control form-control-lg" placeholder="Поиск по фамилии, имени, телефону..." />
                <button type="submit" class="btn btn-primary btn-lg">Найти</button>
            </div>
        </div>
        <div class="col-md-4 col-sm-12 text-md-end">
            <a href="owner" class="btn btn-success btn-lg">+ Новый владелец</a>
        </div>
    </form>
    
    <div class="table-responsive">
        <table class="table table-striped table-bordered align-middle">
            <thead class="table-dark"><tr><th>ID</th><th>ФИО</th><th>Телефон</th><th>Действия</th></tr></thead>
            <tbody>
                <c:forEach var="owner" items="${owners}">
                    <tr>
                        <td>${owner.id}</td>
                        <td class="fw-bold">${fn:escapeXml(owner.lastName)} ${fn:escapeXml(owner.firstName)} ${fn:escapeXml(owner.middleName)}</td>
                        <td>${fn:escapeXml(owner.phone)}</td>
                        <td>
                            <a class="btn btn-sm btn-outline-primary" href="owner/${owner.id}">Изменить</a>
                            <form action="owner/${owner.id}" method="post" style="display:inline" onsubmit="return confirm('Удалить запись?');">
                                <input type="hidden" name="action" value="delete" /><input type="hidden" name="id" value="${owner.id}" />
                                <button type="submit" class="btn btn-sm btn-outline-danger">Удалить</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
    <nav><ul class="pagination">
        <c:forEach var="i" begin="1" end="${pages}">
            <li class="page-item ${i == page ? 'active' : ''}"><a class="page-link" href="owners?q=${fn:escapeXml(param.q)}&page=${i}">${i}</a></li>
        </c:forEach>
    </ul></nav>
</div>
</body>
</html>