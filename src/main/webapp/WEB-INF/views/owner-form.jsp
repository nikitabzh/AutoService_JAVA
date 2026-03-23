<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Форма владельца</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow-sm">
    <div class="container-fluid"><a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">🚗 Автосервис</a></div>
</nav>

<div class="container py-4">
    <div class="card shadow col-md-6 mx-auto border-0">
        <div class="card-body p-4">
            <h2 class="mb-4">${owner != null && owner.id > 0 ? 'Редактирование владельца' : 'Новый владелец'}</h2>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger fw-bold" role="alert">⚠️ ${errorMessage}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/owner${owner != null && owner.id > 0 ? '/' += owner.id : ''}">
                <input type="hidden" name="id" value="${owner != null ? owner.id : ''}" />
                <input type="hidden" name="action" value="save" />
                <div class="mb-3">
                    <label class="form-label fw-bold">Фамилия</label>
                    <input class="form-control" required name="lastName" value="${owner != null ? fn:escapeXml(owner.lastName) : ''}" />
                </div>
                <div class="mb-3">
                    <label class="form-label fw-bold">Имя</label>
                    <input class="form-control" required name="firstName" value="${owner != null ? fn:escapeXml(owner.firstName) : ''}" />
                </div>
                <div class="mb-3">
                    <label class="form-label fw-bold">Отчество</label>
                    <input class="form-control" name="middleName" value="${owner != null ? fn:escapeXml(owner.middleName) : ''}" />
                </div>
                <div class="mb-4">
                    <label class="form-label fw-bold">Телефон</label>
                    <input class="form-control" required name="phone" value="${owner != null ? fn:escapeXml(owner.phone) : ''}" />
                </div>
                <div class="d-flex justify-content-between">
                    <a href="${pageContext.request.contextPath}/owners" class="btn btn-secondary">Отмена</a>
                    <button class="btn btn-primary px-4" type="submit">Сохранить</button>
                </div>
            </form>
        </div>
    </div>
</div>
</body>
</html>