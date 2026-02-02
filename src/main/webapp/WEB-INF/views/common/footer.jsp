<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!-- Footer -->
<footer class="footer-custom">
    <div class="container">
        <div class="row">
            <!-- Brand / About -->
            <div class="col-lg-4 mb-4 mb-lg-0">
                <div class="footer-brand">
                    <i class="bi bi-heart-pulse-fill"></i>
                    FoodBridge
                </div>
                <p class="footer-text">
                    Connecting surplus food with those in need.
                    Together, we can reduce food waste and fight hunger in our communities.
                </p>
                <div class="social-links">
                    <a href="#" class="social-link"><i class="bi bi-twitter"></i></a>
                    <a href="#" class="social-link"><i class="bi bi-facebook"></i></a>
                    <a href="#" class="social-link"><i class="bi bi-instagram"></i></a>
                    <a href="#" class="social-link"><i class="bi bi-linkedin"></i></a>
                </div>
            </div>

            <!-- Quick Links -->
            <div class="col-lg-2 col-md-4 col-6 mb-4 mb-md-0">
                <h5 class="footer-title">Quick Links</h5>
                <ul class="footer-links">
                    <li><a href="${pageContext.request.contextPath}/pages/home">Home</a></li>
                    <li><a href="${pageContext.request.contextPath}/pages/about">About Us</a></li>
                    <li><a href="${pageContext.request.contextPath}/pages/register">Register</a></li>
                    <li><a href="${pageContext.request.contextPath}/pages/login">Login</a></li>
                </ul>
            </div>

            <!-- For Donors -->
            <div class="col-lg-2 col-md-4 col-6 mb-4 mb-md-0">
                <h5 class="footer-title">For Donors</h5>
                <ul class="footer-links">
                    <li><a href="#">How to Donate</a></li>
                    <li><a href="#">Guidelines</a></li>
                    <li><a href="#">Food Safety</a></li>
                    <li><a href="#">FAQ</a></li>
                </ul>
            </div>

            <!-- For Receivers -->
            <div class="col-lg-2 col-md-4 col-6">
                <h5 class="footer-title">For Receivers</h5>
                <ul class="footer-links">
                    <li><a href="#">How to Receive</a></li>
                    <li><a href="#">Register NGO</a></li>
                    <li><a href="#">Verification</a></li>
                    <li><a href="#">Support</a></li>
                </ul>
            </div>

            <!-- Contact -->
            <div class="col-lg-2 col-md-4 col-6">
                <h5 class="footer-title">Contact</h5>
                <ul class="footer-links">
                    <li><i class="bi bi-envelope me-2"></i>support@foodbridge.com</li>
                    <li><i class="bi bi-phone me-2"></i>+91 98765 43210</li>
                    <li><i class="bi bi-geo-alt me-2"></i>Bangalore, India</li>
                </ul>
            </div>
        </div>

        <div class="footer-bottom">
            &copy; 2024 FoodBridge. All rights reserved. | A CSR Initiative
        </div>
    </div>
</footer>

<!-- JS LIBS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://unpkg.com/aos@2.3.1/dist/aos.js"></script>

<script>
    // Base URLs
    const CONTEXT_PATH = '${pageContext.request.contextPath}';
    const API_BASE = CONTEXT_PATH + '/api';

    // Initialize AOS and navbar + stats
    $(document).ready(function () {
        AOS.init({
            once: true,
            duration: 800,
            easing: 'ease-out-cubic'
        });

        updateNavbar();

        // Only load statistics on home page
        if (window.location.pathname.includes('/pages/home')) {
            loadStatistics();
        }
    });

    // Navbar scroll effect
    window.addEventListener('scroll', function () {
        const navbar = document.getElementById('navbar');
        if (window.scrollY > 50) {
            navbar.classList.add('scrolled');
        } else {
            navbar.classList.remove('scrolled');
        }
    });

    function updateNavbar() {
        const token = localStorage.getItem('token');
        const user = localStorage.getItem('user');

        if (token && user) {
            const userData = JSON.parse(user);
            let dashboardUrl = CONTEXT_PATH + '/pages/home';

            if (userData.role === 'DONOR') {
                dashboardUrl = CONTEXT_PATH + '/pages/donor/dashboard';
            } else if (userData.role === 'RECEIVER') {
                dashboardUrl = CONTEXT_PATH + '/pages/receiver/dashboard';
            } else if (userData.role === 'ADMIN') {
                dashboardUrl = CONTEXT_PATH + '/pages/admin/dashboard';
            }

            $('#authNav').html(
                '<a href="' + dashboardUrl + '" class="nav-link-custom">' +
                    '<i class="bi bi-speedometer2 me-1"></i> Dashboard' +
                '</a>' +
                '<a href="#" onclick="logout()" class="btn-primary-custom">' +
                    '<i class="bi bi-box-arrow-right me-1"></i> Logout' +
                '</a>'
            );
        }
    }

    function logout() {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        window.location.href = CONTEXT_PATH + '/pages/login';
    }

    // Load public statistics for home page
    function loadStatistics() {
        $.ajax({
            url: API_BASE + '/statistics/public',
            method: 'GET',
            success: function (response) {
                if (response.success) {
                    animateNumber('statDonors', response.data.totalDonors || 0);
                    animateNumber('statReceivers', response.data.totalReceivers || 0);
                    animateNumber('statDonations', response.data.totalDonations || 0);
                    animateNumber('statMeals', response.data.totalMealsServed || 0);
                }
            },
            error: function () {
                $('#statDonors').text('0');
                $('#statReceivers').text('0');
                $('#statDonations').text('0');
                $('#statMeals').text('0');
            }
        });
    }

    // Animate numbers
    function animateNumber(id, target) {
        let current = 0;
        const element = document.getElementById(id);
        const duration = 2000;
        const steps = 60;
        const increment = target / steps;
        let step = 0;

        const timer = setInterval(function () {
            step++;
            current = Math.min(Math.round(increment * step), target);
            element.textContent = current.toLocaleString();

            if (step >= steps) {
                clearInterval(timer);
                element.textContent = target.toLocaleString();
            }
        }, duration / steps);
    }
</script>

</body>
</html>