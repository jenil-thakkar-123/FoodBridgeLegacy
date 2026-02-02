<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/header.jsp" %>

<!-- Auth Page Background (reuses blobs from main.css if you like) -->
<div class="bg-animated">
    <div class="bg-blob blob-1"></div>
    <div class="bg-blob blob-2"></div>
    <div class="bg-blob blob-3"></div>
    <div class="bg-blob blob-4"></div>
</div>

<!-- Login Page Content -->
<div class="auth-page d-flex align-items-center justify-content-center py-5">
    <div class="auth-card glass-strong">
        <!-- Brand -->
        <div class="auth-brand text-center mb-4">
            <div class="auth-logo mb-3">
                <i class="bi bi-heart-pulse-fill"></i>
            </div>
            <h1 class="auth-title">Welcome Back</h1>
            <p class="auth-subtitle">Sign in to your FoodBridge account</p>
        </div>

        <!-- Login Form -->
        <form id="loginForm">
            <div class="mb-3">
                <label class="form-label-custom">Email Address</label>
                <div class="input-with-icon">
                    <input type="email"
                           class="form-control-custom"
                           id="email"
                           placeholder="Enter your email"
                           required>
                    <i class="bi bi-envelope input-icon"></i>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label-custom">Password</label>
                <div class="input-with-icon position-relative">
                    <input type="password"
                           class="form-control-custom"
                           id="password"
                           placeholder="Enter your password"
                           required>
                    <i class="bi bi-lock input-icon"></i>
                    <button type="button"
                            class="password-toggle"
                            onclick="togglePassword()">
                        <i class="bi bi-eye" id="toggleIcon"></i>
                    </button>
                </div>
            </div>

            <div class="d-flex justify-content-between align-items-center mb-3">
                <div class="form-check-custom d-flex align-items-center gap-2">
                    <input type="checkbox" id="rememberMe">
                    <label for="rememberMe" class="text-muted mb-0">Remember me</label>
                </div>
                <a href="#" class="forgot-link">Forgot password?</a>
            </div>

            <button type="submit" class="btn-login w-100" id="loginBtn">
                <span id="btnText">Sign In</span>
                <i class="bi bi-arrow-right" id="btnIcon"></i>
            </button>
        </form>

        <div class="divider my-4 d-flex align-items-center">
            <div class="flex-grow-1 divider-line"></div>
            <span class="divider-text px-2 text-muted">or</span>
            <div class="flex-grow-1 divider-line"></div>
        </div>

        <p class="text-center text-muted">
            Don't have an account?
            <a href="${pageContext.request.contextPath}/pages/register" class="fw-semibold text-success text-decoration-none">
                Create Account
            </a>
        </p>

        <div class="text-center mt-3">
            <a href="${pageContext.request.contextPath}/pages/home"
               class="text-muted text-decoration-none">
                <i class="bi bi-arrow-left"></i> Back to Home
            </a>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>

<script>
    $(function () {
        const API_BASE = '${pageContext.request.contextPath}/api';

        function redirectToDashboard(role) {
            let url = '${pageContext.request.contextPath}/pages/home';

            if (role === 'DONOR') url = '${pageContext.request.contextPath}/pages/donor/dashboard';
            if (role === 'RECEIVER') url = '${pageContext.request.contextPath}/pages/receiver/dashboard';
            if (role === 'ADMIN') url = '${pageContext.request.contextPath}/pages/admin/dashboard';

            window.location.href = url;
        }

        $('#loginForm').on('submit', function (e) {
            e.preventDefault();

            const email = $('#email').val().trim();
            const password = $('#password').val();

            if (!email || !password) {
                alert('Please enter email and password');
                return;
            }

            $.ajax({
                url: API_BASE + '/auth/login',
                method: 'POST',
                contentType: 'application/json',
                data: JSON.stringify({ email: email, password: password }),
                success: function (resp) {
                    console.log('Login response:', resp);

                    if (!resp.success) {
                        alert(resp.message || 'Login failed');
                        return;
                    }

                    localStorage.setItem('token', resp.data.token);
                    localStorage.setItem('user', JSON.stringify(resp.data));

                    alert('Login successful. Redirecting...');
                    setTimeout(function () {
                        redirectToDashboard(resp.data.role);
                    }, 500);
                },
                error: function (xhr) {
                    console.log('XHR error:', xhr);
                    const resp = xhr.responseJSON;
                    alert(resp?.message || 'Login failed. Please try again.');
                }
            });
        });
    });
</script>