<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Ремонты - Автосервис</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow-sm">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">🚗 Автосервис</a>
        <div class="collapse navbar-collapse"><ul class="navbar-nav me-auto">
            <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/services">Журнал ремонтов</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/owners">Владельцы</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/vehicles">ТС</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/employees">Сотрудники</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/stats">Статистика</a></li>
        </ul></div>
    </div>
</nav>

<div class="container-fluid py-4 px-4">
    <h1 class="mb-4">Журнал ремонтов</h1>
    
    <!-- ОБНОВЛЕННАЯ ФОРМА ПОИСКА С ФИЛЬТРОМ -->
    <form class="row g-3 mb-4" method="get" action="services">
        <div class="col-md-5 col-sm-12">
            <input name="q" value="${fn:escapeXml(param.q)}" class="form-control form-control-lg" placeholder="Поиск по номеру ТС или жалобе..." />
        </div>
        <div class="col-md-3 col-sm-12">
            <select name="status" class="form-select form-select-lg">
                <option value="" ${empty param.status ? 'selected' : ''}>Все статусы</option>
                <option value="processing" ${param.status == 'processing' ? 'selected' : ''}>⏳ В работе (не закончены)</option>
                <option value="completed" ${param.status == 'completed' ? 'selected' : ''}>✅ Завершены</option>
            </select>
        </div>
        <div class="col-md-2 col-sm-6">
            <button type="submit" class="btn btn-primary btn-lg w-100">Найти</button>
        </div>
        <div class="col-md-2 col-sm-6">
            <a href="service" class="btn btn-success btn-lg w-100">+ Ремонт</a>
        </div>
    </form>

    <div class="table-responsive bg-white shadow-sm rounded">
        <table class="table table-striped table-hover table-bordered mb-0 align-middle">
            <thead class="table-dark text-center">
                <tr><th>Дата</th><th>Номер ТС</th><th>Жалоба</th><th>Ремонт</th><th>Запчасти</th><th>Сотрудник</th><th>Готово</th><th>Действия</th></tr>
            </thead>
            <tbody>
                <c:forEach var="s" items="${services}">
                    <tr>
                        <td class="text-center">${s.serviceDate}</td>
                        <td class="text-center fw-bold text-primary">${fn:escapeXml(s.vehiclePlate)}</td>
                        <td>${fn:escapeXml(s.issueDescription)}</td>
                        <td>${fn:escapeXml(s.repairDescription)}</td>
                        <td><small class="text-secondary">${s.partsUsed != null ? fn:escapeXml(s.partsUsed) : 'Нет'}</small></td>
                        <td class="text-center">${s.employeeName != null ? fn:escapeXml(s.employeeName) : '<span class="badge bg-warning text-dark">Не назначен</span>'}</td>
                        <td class="text-center">
                            ${s.completedDate != null ? s.completedDate : '<span class="badge bg-danger">В работе</span>'}
                        </td>
                        <td class="text-center">
                            <a class="btn btn-sm btn-outline-primary mb-1 w-100" href="service/${s.id}">Изменить</a>
                            <form action="service/${s.id}" method="post" style="display:inline" onsubmit="return confirm('Удалить запись?');">
                                <input type="hidden" name="action" value="delete" /><input type="hidden" name="id" value="${s.id}" />
                                <button type="submit" class="btn btn-sm btn-outline-danger w-100">Удалить</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>

    <!-- ОБНОВЛЕННАЯ ПАГИНАЦИЯ С УЧЕТОМ СТАТУСА -->
    <nav class="mt-4"><ul class="pagination justify-content-center">
        <c:forEach var="i" begin="1" end="${pages}">
            <li class="page-item ${i == page ? 'active' : ''}">
                <a class="page-link" href="services?q=${fn:escapeXml(param.q)}&status=${fn:escapeXml(param.status)}&page=${i}">${i}</a>
            </li>
        </c:forEach>
    </ul></nav>
</div>
</body>
</html>