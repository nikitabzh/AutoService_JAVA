<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Форма ремонта</title>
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
        </ul></div>
    </div>
</nav>

<div class="container py-4">
    <div class="card shadow col-md-8 mx-auto border-0">
        <div class="card-header bg-primary text-white py-3">
            <h4 class="mb-0">${service != null ? 'Редактирование ремонта' : 'Новое обращение'}</h4>
        </div>
        <div class="card-body p-4">
            <form method="post" action="${pageContext.request.contextPath}/service${service != null ? '/' += service.id : ''}">
                <input type="hidden" name="id" value="${service != null ? service.id : ''}" />
                <input type="hidden" name="action" value="save" />
                
                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">ID Транспортного средства (обязательно)</label>
                        <input class="form-control" required name="vehicleId" type="number" value="${service != null ? service.vehicleId : ''}" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">Назначить механика</label>
                        <select class="form-select" name="employeeId">
                            <option value="">-- Не назначен --</option>
                            <c:forEach var="emp" items="${employees}">
                                <option value="${emp.id}" ${service != null && service.employeeId == emp.id ? 'selected' : ''}>
                                    ${emp.lastName} ${emp.firstName} (${emp.position})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">Дата обращения</label>
                        <input class="form-control" type="date" required name="serviceDate" value="${service.serviceDate}" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label class="form-label fw-bold">Дата готовности</label>
                        <input class="form-control" type="date" name="completedDate" value="${service.completedDate}" />
                        <small class="text-muted">Оставьте пустым, если авто еще в ремонте</small>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label fw-bold">Жалоба / Причина обращения</label>
                    <textarea class="form-control" rows="3" required name="issueDescription">${service != null ? fn:escapeXml(service.issueDescription) : ''}</textarea>
                </div>
                
                <div class="mb-4">
                    <label class="form-label fw-bold">Выполненный ремонт</label>
                    <textarea class="form-control" rows="3" name="repairDescription" placeholder="Опишите, что было сделано...">${service != null ? fn:escapeXml(service.repairDescription) : ''}</textarea>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="${pageContext.request.contextPath}/services" class="btn btn-secondary btn-lg">Отмена</a>
                    <button class="btn btn-success btn-lg px-5" type="submit">💾 Сохранить</button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>