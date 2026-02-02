<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/header.jsp" %>

<!-- Background -->
<div class="bg-animated">
    <div class="bg-blob blob-1"></div>
    <div class="bg-blob blob-2"></div>
    <div class="bg-blob blob-3"></div>
</div>

<div class="container" style="margin-top: 140px; padding-bottom: 60px;">
    
    <!-- Welcome Header -->
    <div class="d-flex justify-content-between align-items-center mb-5">
        <div>
            <h1 class="fw-bold text-dark">Donor Dashboard</h1>
            <p class="text-muted mb-0">Manage your food donations</p>
        </div>
        <a href="${pageContext.request.contextPath}/pages/donor/create-donation" class="btn btn-primary-custom rounded-pill px-4">
            <i class="bi bi-plus-lg me-2"></i> New Donation
        </a>
    </div>

    <!-- Stats Row -->
    <div class="row g-4 mb-5">
        <div class="col-md-4">
            <div class="card glass-strong border-0 p-4 text-center">
                <h2 class="fw-bold text-primary" id="totalDonations">-</h2>
                <p class="text-muted mb-0">Total Donations</p>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card glass-strong border-0 p-4 text-center">
                <h2 class="fw-bold text-success" id="activeDonations">-</h2>
                <p class="text-muted mb-0">Active Now</p>
            </div>
        </div>
        <div class="col-md-4">
            <div class="card glass-strong border-0 p-4 text-center">
                <h2 class="fw-bold text-info" id="mealsServed">-</h2>
                <p class="text-muted mb-0">Meals Served</p>
            </div>
        </div>
    </div>

    <!-- Donations List -->
    <h4 class="fw-bold text-dark mb-3">Your Donations</h4>
    <div id="donationsGrid" class="row g-4">
        <div class="col-12 text-center py-5">
            <div class="spinner-border text-primary" role="status"></div>
            <p class="mt-2 text-muted">Loading donations...</p>
        </div>
    </div>

</div>

<%@ include file="../common/footer.jsp" %>

<script>
    var API_BASE_2 = '${pageContext.request.contextPath}/api';

    document.addEventListener('DOMContentLoaded', function() {
        loadMyDonations();
        loadStats();
    });

    function loadMyDonations() {
        var token = localStorage.getItem('token');
        console.log("Token: ");
        if (!token) {
            window.location.href = '${pageContext.request.contextPath}/pages/login';
            return;
        }

        fetch(API_BASE_2 + '/donations/my', {
            headers: { 'Authorization': 'Bearer ' + token }
        })
        .then(function(res) {
            return res.json();
        })
        .then(function(result) {
            var grid = document.getElementById('donationsGrid');
            
            // Check if successful and has data
            if (result.success && Array.isArray(result.data) && result.data.length > 0) {
                var html = '';
                result.data.forEach(function(d) {
                    html += createCardHTML(d);
                });
                grid.innerHTML = html;
            } else {
                grid.innerHTML = '<div class="col-12 text-center py-5 text-muted">You haven\'t posted any donations yet.</div>';
            }
        })
        .catch(function(err) {
            console.error("Render Error:", err);
            document.getElementById('donationsGrid').innerHTML = '<div class="col-12 text-center text-danger">Failed to load donations.</div>';
        });
    }

    function createCardHTML(d) {
        var badgeClass = 'bg-secondary';
        if (d.status === 'AVAILABLE') badgeClass = 'bg-success';
        else if (d.status === 'CLAIMED') badgeClass = 'bg-warning text-dark';
        else if (d.status === 'PICKED_UP') badgeClass = 'bg-primary';

        // Safe HTML construction
        return [
            '<div class="col-md-6 col-lg-4">',
            '  <div class="card glass-strong border-0 h-100 shadow-sm">',
            '    <div class="card-body">',
            '      <div class="d-flex justify-content-between mb-2">',
            '        <span class="badge ' + badgeClass + '">' + d.status + '</span>',
            '        <small class="text-muted">' + (d.timeRemaining || '') + '</small>',
            '      </div>',
            '      <h5 class="card-title fw-bold">' + d.title + '</h5>',
            '      <p class="card-text text-muted small mb-3">' + (d.description || '') + '</p>',
            '      <ul class="list-unstyled small text-muted mb-3">',
            '        <li><i class="bi bi-basket me-2"></i> ' + d.quantity + ' (' + d.foodType + ')</li>',
            '        <li><i class="bi bi-people me-2"></i> Serves ' + d.servesCount + '</li>',
            '      </ul>',
            (d.status === 'AVAILABLE' ? 
                '<button onclick="cancelDonation(' + d.id + ')" class="btn btn-sm btn-outline-danger w-100 rounded-pill">Cancel Donation</button>' : 
                '<button class="btn btn-sm btn-light w-100 rounded-pill disabled">View Details</button>'),
            '    </div>',
            '  </div>',
            '</div>'
        ].join('');
    }

    function loadStats() {
        var token = localStorage.getItem('token');
        fetch(API_BASE_2 + '/statistics/my', {
            headers: { 'Authorization': 'Bearer ' + token }
        })
        .then(function(res) { return res.json(); })
        .then(function(result) {
            if (result.success) {
                document.getElementById('totalDonations').innerText = result.data.totalDonations || 0;
                document.getElementById('activeDonations').innerText = result.data.availableDonations || 0;
                document.getElementById('mealsServed').innerText = result.data.totalMealsProvided || 0;
            }
        })
        .catch(console.error);
    }

    function cancelDonation(id) {
        if (!confirm("Are you sure?")) return;
        var token = localStorage.getItem('token');
        fetch(API_BASE_2 + '/donations/' + id, {
            method: 'DELETE',
            headers: { 'Authorization': 'Bearer ' + token }
        }).then(function() {
            loadMyDonations();
            loadStats();
        });
    }
</script>