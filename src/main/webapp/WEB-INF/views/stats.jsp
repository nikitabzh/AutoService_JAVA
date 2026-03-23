<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8" />
    <title>Статистика - Автосервис</title>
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
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/employees">Сотрудники</a></li>
            <li class="nav-item"><a class="nav-link active" href="${pageContext.request.contextPath}/stats">Статистика</a></li>
        </ul></div>
    </div>
</nav>

<div class="container py-4">
    <h1 class="mb-4">Статистика центра</h1>
    <div class="row gy-3">
        <div class="col-md-3"><div class="card bg-primary text-white shadow"><div class="card-body"><h5 class="card-title">Владельцы</h5><p class="card-text fs-2 fw-bold">${totalOwners}</p></div></div></div>
        <div class="col-md-3"><div class="card bg-success text-white shadow"><div class="card-body"><h5 class="card-title">ТС в базе</h5><p class="card-text fs-2 fw-bold">${totalVehicles}</p></div></div></div>
        <div class="col-md-3"><div class="card bg-warning text-dark shadow"><div class="card-body"><h5 class="card-title">Ремонты</h5><p class="card-text fs-2 fw-bold">${totalServices}</p></div></div></div>
        <div class="col-md-3"><div class="card bg-info text-dark shadow"><div class="card-body"><h5 class="card-title">Топ марка</h5><p class="card-text fs-2 fw-bold">${popularBrand}</p></div></div></div>
    </div>
</div>
</body>
</html>