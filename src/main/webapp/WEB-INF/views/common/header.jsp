<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>FoodBridge</title>

    <!-- Google Fonts -->
    <link rel="preconnect" href="https://fonts.googleapis.com">
    <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800;900&display=swap" rel="stylesheet">

    <!-- Bootstrap 5 CSS -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

    <!-- AOS Animations -->
    <link rel="stylesheet"
          href="https://unpkg.com/aos@2.3.1/dist/aos.css">

    <!-- Your CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/header.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/footer.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/register.css">
    
</head>
<body>
<!-- Navbar -->
<nav class="navbar-custom glass" id="navbar">
    <div class="d-flex justify-content-between align-items-center w-100">
        <a class="navbar-brand-custom" href="${pageContext.request.contextPath}/pages/home">
            <i class="bi bi-heart-pulse-fill"></i>
            FoodBridge
        </a>

        <div class="d-none d-md-flex align-items-center">
            <a href="${pageContext.request.contextPath}/pages/home" class="nav-link-custom">Home</a>
            <a href="${pageContext.request.contextPath}/pages/about" class="nav-link-custom">About</a>
        </div>

        <div class="d-flex align-items-center gap-3" id="authNav">
            <!-- Default state: not logged in -->
            <a href="${pageContext.request.contextPath}/pages/login" class="nav-link-custom d-none d-sm-block">
                Login
            </a>
            <a href="${pageContext.request.contextPath}/pages/register" class="btn-primary-custom">
                <i class="bi bi-person-plus"></i> Get Started
            </a>
        </div>
    </div>
</nav>

<!-- Toasts (for notifications, if needed) -->
<div class="toast-container" id="toastContainer"></div>