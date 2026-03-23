<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Автосервисный центр</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet" />
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-5 shadow-sm">
    <div class="container-fluid">
        <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/">🚗 Автосервис</a>
    </div>
</nav>

<div class="container py-4">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <h1 class="mb-4 text-center">Главное меню</h1>
            <div class="list-group shadow">
                <a class="list-group-item list-group-item-action fw-bold fs-5" href="services">🛠️ Журнал ремонтов</a>
                <a class="list-group-item list-group-item-action fs-5" href="owners">👤 Владельцы ТС</a>
                <a class="list-group-item list-group-item-action fs-5" href="vehicles">🚗 Транспортные средства</a>
                <a class="list-group-item list-group-item-action fs-5" href="employees">👨‍🔧 Сотрудники</a>
                <a class="list-group-item list-group-item-action text-primary fs-5" href="stats">📊 Статистика</a>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>