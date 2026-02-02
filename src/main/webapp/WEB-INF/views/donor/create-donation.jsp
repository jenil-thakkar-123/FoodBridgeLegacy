<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../common/header.jsp" %>

<!-- Background -->
<div class="bg-animated">
    <div class="bg-blob blob-1"></div>
    <div class="bg-blob blob-2"></div>
</div>

<div class="container" style="margin-top: 150px; padding-bottom: 60px;">
    <div class="row justify-content-center">
        <div class="col-lg-8">
            <div class="card glass-strong border-0 p-4 shadow-lg">
                <h2 class="fw-bold text-dark mb-4">Post New Donation</h2>

                <form id="donationForm" onsubmit="handleDonationSubmit(event)">
                    <!-- Food Details -->
                    <h5 class="text-primary fw-bold mb-3">Food Details</h5>
                    <div class="row g-3 mb-4">
                        <div class="col-12">
                            <label class="form-label fw-bold">Title *</label>
                            <input type="text" class="form-control rounded-3" id="title" required value="Test Food">
                        </div>
                        <div class="col-12">
                            <label class="form-label fw-bold">Description</label>
                            <textarea class="form-control rounded-3" id="description" rows="2">Test Description</textarea>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Food Type *</label>
                            <select class="form-select rounded-3" id="foodType">
                                <option value="Veg">Veg</option>
                                <option value="Non-Veg">Non-Veg</option>
                                <option value="Both">Both</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Quantity *</label>
                            <input type="text" class="form-control rounded-3" id="quantity" required value="10 kg">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Serves (People) *</label>
                            <input type="number" class="form-control rounded-3" id="servesCount" value="10" required>
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Expires In (Hours) *</label>
                            <input type="number" class="form-control rounded-3" id="expiryHours" value="4" required>
                        </div>
                    </div>

                    <!-- Pickup Details -->
                    <h5 class="text-primary fw-bold mb-3">Pickup Details</h5>
                    <div class="row g-3 mb-4">
                        <div class="col-12">
                            <label class="form-label fw-bold">Pickup Address *</label>
                            <input type="text" class="form-control rounded-3" id="pickupAddress" required value="Test Address">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Latitude *</label>
                            <input type="number" step="any" class="form-control rounded-3" id="latitude" required value="12.9716">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Longitude *</label>
                            <input type="number" step="any" class="form-control rounded-3" id="longitude" required value="77.5946">
                        </div>
                        <div class="col-12">
                            <label class="form-label fw-bold">Pickup Instructions</label>
                            <input type="text" class="form-control rounded-3" id="pickupInstructions" value="Call me">
                        </div>
                    </div>

                    <!-- Contact -->
                    <div class="row g-3 mb-4">
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Contact Person</label>
                            <input type="text" class="form-control rounded-3" id="contactPerson" value="Manager">
                        </div>
                        <div class="col-md-6">
                            <label class="form-label fw-bold">Contact Phone</label>
                            <input type="text" class="form-control rounded-3" id="contactPhone" value="9999999999">
                        </div>
                    </div>

                    <button type="submit" class="btn btn-primary-custom w-100 py-3 rounded-pill fs-5" id="submitBtn">
                        Post Donation
                    </button>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="../common/footer.jsp" %>

<script>
    // Explicit global function to ensure it's callable
    async function handleDonationSubmit(event) {
        event.preventDefault(); // Stop form from reloading page
        
        // 1. Debug Alert
        console.log("Submit clicked"); 
        
        const btn = document.getElementById('submitBtn');
        btn.disabled = true;
        btn.innerText = "Processing...";

        // 2. Gather Data
        const token = localStorage.getItem('token');
        if (!token) {
            alert("No login token found! Please login again.");
            window.location.href = '${pageContext.request.contextPath}/pages/login';
            return;
        }

        const data = {
            title: document.getElementById('title').value,
            description: document.getElementById('description').value,
            foodType: document.getElementById('foodType').value,
            quantity: document.getElementById('quantity').value,
            servesCount: parseInt(document.getElementById('servesCount').value),
            expiryHours: parseInt(document.getElementById('expiryHours').value),
            pickupAddress: document.getElementById('pickupAddress').value,
            latitude: parseFloat(document.getElementById('latitude').value),
            longitude: parseFloat(document.getElementById('longitude').value),
            pickupInstructions: document.getElementById('pickupInstructions').value,
            contactPerson: document.getElementById('contactPerson').value,
            contactPhone: document.getElementById('contactPhone').value
        };

        console.log("Sending Payload:", data);

        try {
            // 3. Send Request
            const response = await fetch('${pageContext.request.contextPath}/api/donations', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': 'Bearer ' + token
                },
                body: JSON.stringify(data)
            });

            console.log("Response Status:", response.status);
            
            const result = await response.json();
            console.log("Response Body:", result);

            if (response.ok && result.success) {
                alert("Donation Created Successfully!");
                window.location.href = '${pageContext.request.contextPath}/pages/donor/dashboard';
            } else {
                alert("Error: " + (result.message || "Unknown error"));
                btn.disabled = false;
                btn.innerText = "Post Donation";
            }

        } catch (error) {
            console.error("Network Error:", error);
            alert("Network Error: " + error.message);
            btn.disabled = false;
            btn.innerText = "Post Donation";
        }
    }
</script>