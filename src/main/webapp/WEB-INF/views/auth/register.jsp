<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/header.jsp" %>

<!-- Background blobs -->
<div class="bg-animated">
    <div class="bg-blob blob-1"></div>
    <div class="bg-blob blob-2"></div>
    <div class="bg-blob blob-3"></div>
    <div class="bg-blob blob-4"></div>
</div>

<div class="register-page">
    <div class="register-card glass-strong">

        <!-- Brand -->
        <div class="register-brand">
            <div class="register-logo">
                <i class="bi bi-heart-pulse-fill"></i>
            </div>
            <h1 class="register-title">Create Account</h1>
            <p class="register-subtitle">Join FoodBridge as a Donor or Receiver</p>
        </div>

        <!-- Role Selector -->
        <div class="role-selector" id="roleSelector">
            <div class="role-pill active" data-role="DONOR">
                <i class="bi bi-shop"></i>
                <span>Donor</span>
            </div>
            <div class="role-pill" data-role="RECEIVER">
                <i class="bi bi-people"></i>
                <span>Receiver (NGO)</span>
            </div>
        </div>

        <!-- Register Form -->
        <form id="registerForm">
            <input type="hidden" id="role" value="DONOR"/>

            <div class="row g-2">
                <div class="col-md-6">
                    <label class="form-label-custom">Your Name *</label>
                    <input type="text" class="form-control-custom" id="name"
                           placeholder="Full name" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label-custom">Phone *</label>
                    <input type="tel" class="form-control-custom" id="phone"
                           placeholder="10-digit number" pattern="[0-9]{10}" required>
                </div>

                <div class="col-12">
                    <label class="form-label-custom">Email *</label>
                    <input type="email" class="form-control-custom" id="email"
                           placeholder="you@example.com" required>
                </div>

                <div class="col-12">
                    <label class="form-label-custom">Password *</label>
                    <input type="password" class="form-control-custom" id="password"
                           placeholder="Minimum 6 characters" minlength="6" required>
                </div>

                <div class="col-12">
                    <label class="form-label-custom">Organization Name *</label>
                    <input type="text" class="form-control-custom" id="organizationName"
                           placeholder="Restaurant / NGO name" required>
                </div>

                <!-- Only for RECEIVER -->
                <div class="col-12" id="regNumberField" style="display:none;">
                    <label class="form-label-custom">Registration Number (NGO)</label>
                    <input type="text" class="form-control-custom" id="registrationNumber"
                           placeholder="NGO registration number">
                </div>

                <div class="col-12">
                    <label class="form-label-custom">Address *</label>
                    <textarea class="form-control-custom" id="address"
                              placeholder="Full address" required></textarea>
                </div>

                <div class="col-md-6">
                    <label class="form-label-custom">Latitude *</label>
                    <input type="number" step="any" class="form-control-custom" id="latitude"
                           placeholder="e.g., 12.9716" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label-custom">Longitude *</label>
                    <input type="number" step="any" class="form-control-custom" id="longitude"
                           placeholder="e.g., 77.5946" required>
                </div>

                <div class="col-12 mb-1">
                    <button type="button" class="btn-location" id="btnLocation">
                        <i class="bi bi-geo-alt"></i> Use my current location
                    </button>
                </div>
            </div>

            <button type="submit" class="btn-register w-100 mt-2" id="registerBtn">
                <span id="btnText">Create Account</span>
                <i class="bi bi-arrow-right" id="btnIcon"></i>
            </button>
        </form>

        <div class="mt-3 register-bottom text-center">
            Already have an account?
            <a href="${pageContext.request.contextPath}/pages/login">Sign In</a>
        </div>

        <div class="text-center mt-2">
            <a href="${pageContext.request.contextPath}/pages/home"
               class="text-muted text-decoration-none" style="font-size:0.85rem;">
                <i class="bi bi-arrow-left"></i> Back to Home
            </a>
        </div>

    </div>
</div>

<%@ include file="../common/footer.jsp" %>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        const API_BASE = '${pageContext.request.contextPath}/api';
        const form = document.getElementById('registerForm');
        const rolePills = document.querySelectorAll('.role-pill');
        const btnLocation = document.getElementById('btnLocation');

        // ----- Helper: Show Toast -----
        function showToast(msg, type) {
            // Check if footer toast container exists, else use alert
            const container = document.getElementById('toastContainer');
            if (container) {
                const toast = document.createElement('div');
                toast.className = 'toast-custom ' + (type === 'error' ? 'error' : 'success');
                toast.innerHTML = '<i class="bi bi-info-circle-fill"></i> <span>' + msg + '</span>';
                container.appendChild(toast);
                setTimeout(() => toast.remove(), 4000);
            } else {
                alert(msg);
            }
        }

        // ----- Helper: Redirect -----
        function redirectToDashboard(role) {
            let url = '${pageContext.request.contextPath}/pages/home';
            if (role === 'DONOR') url = '${pageContext.request.contextPath}/pages/donor/dashboard';
            if (role === 'RECEIVER') url = '${pageContext.request.contextPath}/pages/receiver/dashboard';
            if (role === 'ADMIN') url = '${pageContext.request.contextPath}/pages/admin/dashboard';
            window.location.href = url;
        }

        // ----- Role Selection -----
        rolePills.forEach(pill => {
            pill.addEventListener('click', function () {
                rolePills.forEach(p => p.classList.remove('active'));
                this.classList.add('active');
                
                const role = this.getAttribute('data-role');
                document.getElementById('role').value = role;

                const regDiv = document.getElementById('regNumberField');
                if (role === 'RECEIVER') {
                    regDiv.style.display = 'block';
                } else {
                    regDiv.style.display = 'none';
                    document.getElementById('registrationNumber').value = '';
                }
            });
        });

        // ----- Location -----
        if (btnLocation) {
            btnLocation.addEventListener('click', function () {
                if (!navigator.geolocation) {
                    showToast('Geolocation not supported', 'error');
                    return;
                }
                navigator.geolocation.getCurrentPosition(
                    pos => {
                        document.getElementById('latitude').value = pos.coords.latitude.toFixed(6);
                        document.getElementById('longitude').value = pos.coords.longitude.toFixed(6);
                        showToast('Location detected', 'success');
                    },
                    () => showToast('Could not get location. Enter manually.', 'error')
                );
            });
        }

        // ----- Submit -----
        form.addEventListener('submit', async function (e) {
            e.preventDefault();

            // Collect values
            const role = document.getElementById('role').value;
            const name = document.getElementById('name').value.trim();
            const email = document.getElementById('email').value.trim();
            const password = document.getElementById('password').value;
            const phone = document.getElementById('phone').value.trim();
            const orgName = document.getElementById('organizationName').value.trim();
            const address = document.getElementById('address').value.trim();
            const latVal = document.getElementById('latitude').value;
            const lngVal = document.getElementById('longitude').value;
            const regNum = document.getElementById('registrationNumber').value.trim();

            const lat = parseFloat(latVal);
            const lng = parseFloat(lngVal);

            // Validation
            if (!name || !email || !password || !phone || !orgName || !address || isNaN(lat) || isNaN(lng)) {
                showToast('Please fill in all required fields', 'error');
                return;
            }

            // Prepare Payload
            const payload = {
                name: name,
                email: email,
                password: password,
                phone: phone,
                role: role,
                organizationName: orgName,
                address: address,
                latitude: lat,
                longitude: lng,
                registrationNumber: regNum || null
            };

            const btn = document.getElementById('registerBtn');
            btn.disabled = true;
            btn.innerHTML = 'Creating...';

            try {
                const res = await fetch(API_BASE + '/auth/register', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(payload)
                });

                const data = await res.json();

                if (!res.ok || !data.success) {
                    showToast(data.message || 'Registration failed', 'error');
                    btn.disabled = false;
                    btn.innerHTML = 'Create Account';
                    return;
                }

                // Success
                localStorage.setItem('token', data.data.token);
                localStorage.setItem('user', JSON.stringify(data.data));

                showToast('Registration successful! Redirecting...', 'success');
                setTimeout(() => redirectToDashboard(data.data.role), 1000);

            } catch (err) {
                console.error(err);
                showToast('Network error: ' + err.message, 'error');
                btn.disabled = false;
                btn.innerHTML = 'Create Account';
            }
        });
    });
</script>