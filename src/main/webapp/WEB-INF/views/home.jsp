<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="common/header.jsp" %>

<!-- Animated Background -->
<div class="bg-animated">
    <div class="bg-blob blob-1"></div>
    <div class="bg-blob blob-2"></div>
    <div class="bg-blob blob-3"></div>
    <div class="bg-blob blob-4"></div>
</div>

<!-- Hero Section -->
<section class="hero">
    <!-- Floating mini cards -->
    <div class="floating-card floating-card-1 glass d-none d-lg-block" data-aos="fade-right" data-aos-delay="500">
        <div class="d-flex align-items-center gap-3">
            <div class="floating-icon icon-green">
                <i class="bi bi-box-seam"></i>
            </div>
            <div>
                <div class="fw-bold text-dark">New Donation</div>
                <small class="text-muted">Just now</small>
            </div>
        </div>
    </div>

    <div class="floating-card floating-card-2 glass d-none d-lg-block" data-aos="fade-left" data-aos-delay="700">
        <div class="d-flex align-items-center gap-3">
            <div class="floating-icon icon-orange">
                <i class="bi bi-check-circle"></i>
            </div>
            <div>
                <div class="fw-bold text-dark">Pickup Complete</div>
                <small class="text-muted">2 mins ago</small>
            </div>
        </div>
    </div>

    <div class="floating-card floating-card-3 glass d-none d-lg-block" data-aos="fade-right" data-aos-delay="900">
        <div class="d-flex align-items-center gap-3">
            <div class="floating-icon icon-purple">
                <i class="bi bi-people"></i>
            </div>
            <div>
                <div class="fw-bold text-dark">50 Meals Served</div>
                <small class="text-muted">Today</small>
            </div>
        </div>
    </div>

    <!-- Main hero content -->
    <div class="hero-content" data-aos="fade-up" data-aos-duration="1000">
        <div class="hero-badge">
            <i class="bi bi-stars"></i>
            CSR Initiative for Zero Food Waste
        </div>

        <h1 class="hero-title">
            Bridge the Gap Between
            <br>
            <span class="highlight">Surplus</span> and <span class="highlight-orange">Need</span>
        </h1>

        <p class="hero-subtitle">
            Connecting restaurants with surplus food to NGOs and shelters who need it most.
            Together, we reduce waste and fight hunger in our communities.
        </p>

        <div class="hero-buttons">
            <a href="${pageContext.request.contextPath}/pages/register"
               class="btn-hero btn-hero-primary">
                <i class="bi bi-rocket-takeoff"></i>
                Start Donating
            </a>
            <a href="${pageContext.request.contextPath}/pages/about"
               class="btn-hero btn-hero-secondary">
                <i class="bi bi-play-circle"></i>
                Learn More
            </a>
        </div>
    </div>
</section>

<!-- Stats Section -->
<section class="stats-section">
    <div class="container">
        <div class="section-header text-center" data-aos="fade-up">
            <div class="section-badge">
                <i class="bi bi-graph-up-arrow"></i>
                Our Impact
            </div>
            <h2 class="section-title">Making a Real Difference</h2>
            <p class="section-subtitle">
                See the impact we're creating together in reducing food waste and feeding communities.
            </p>
        </div>

        <div class="stats-grid">
            <div class="stat-card glass-strong" data-aos="fade-up" data-aos-delay="0">
                <div class="stat-icon stat-icon-green">
                    <i class="bi bi-shop"></i>
                </div>
                <div class="stat-number" id="statDonors">0</div>
                <div class="stat-label">Registered Donors</div>
            </div>

            <div class="stat-card glass-strong" data-aos="fade-up" data-aos-delay="100">
                <div class="stat-icon stat-icon-orange">
                    <i class="bi bi-people"></i>
                </div>
                <div class="stat-number" id="statReceivers">0</div>
                <div class="stat-label">NGOs & Shelters</div>
            </div>

            <div class="stat-card glass-strong" data-aos="fade-up" data-aos-delay="200">
                <div class="stat-icon stat-icon-blue">
                    <i class="bi bi-box-seam"></i>
                </div>
                <div class="stat-number" id="statDonations">0</div>
                <div class="stat-label">Total Donations</div>
            </div>

            <div class="stat-card glass-strong" data-aos="fade-up" data-aos-delay="300">
                <div class="stat-icon stat-icon-purple">
                    <i class="bi bi-emoji-smile"></i>
                </div>
                <div class="stat-number" id="statMeals">0</div>
                <div class="stat-label">Meals Served</div>
            </div>
        </div>
    </div>
</section>

<!-- How It Works -->
<section class="how-section">
    <div class="container">
        <div class="section-header text-center" data-aos="fade-up">
            <div class="section-badge">
                <i class="bi bi-lightbulb"></i>
                Simple Process
            </div>
            <h2 class="section-title">How It Works</h2>
            <p class="section-subtitle">
                Three simple steps to make a difference in someone's life today.
            </p>
        </div>

        <div class="steps-grid">
            <div class="step-card step-1 glass-strong" data-aos="fade-up" data-aos-delay="0">
                <div class="step-number">1</div>
                <h3 class="step-title">Donor Posts Food</h3>
                <p class="step-desc">
                    Restaurant or hotel posts surplus food with details like quantity,
                    expiry time, and pickup location.
                </p>
            </div>

            <div class="step-card step-2 glass-strong" data-aos="fade-up" data-aos-delay="150">
                <div class="step-number">2</div>
                <h3 class="step-title">NGO Claims Food</h3>
                <p class="step-desc">
                    Nearby NGOs get notified and can claim the donation.
                    They receive an OTP for secure verification.
                </p>
            </div>

            <div class="step-card step-3 glass-strong" data-aos="fade-up" data-aos-delay="300">
                <div class="step-number">3</div>
                <h3 class="step-title">Verified Pickup</h3>
                <p class="step-desc">
                    NGO shows OTP to donor during pickup.
                    Food reaches those in need safely and securely.
                </p>
            </div>
        </div>
    </div>
</section>

<!-- CTA Section -->
<section class="cta-section">
    <div class="container">
        <div class="cta-card" data-aos="fade-up">
            <h2 class="cta-title">Ready to Make a Difference?</h2>
            <p class="cta-subtitle">
                Join our community of donors and receivers. Start your journey today.
            </p>
            <a href="${pageContext.request.contextPath}/pages/register" class="btn-cta">
                <i class="bi bi-arrow-right-circle me-2"></i>
                Get Started Free
            </a>
        </div>
    </div>
</section>

<%@ include file="common/footer.jsp" %>