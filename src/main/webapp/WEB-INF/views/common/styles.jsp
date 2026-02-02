<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- Google Fonts -->
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700;800;900&display=swap" rel="stylesheet">

<!-- Bootstrap 5 CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Bootstrap Icons -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<!-- AOS Animation Library -->
<link href="https://unpkg.com/aos@2.3.1/dist/aos.css" rel="stylesheet">

<style>
    :root {
        --primary: #22c55e;
        --primary-dark: #16a34a;
        --primary-light: #86efac;
        --secondary: #f97316;
        --secondary-dark: #ea580c;
        --accent: #8b5cf6;
        --dark: #1e293b;
        --light: #f8fafc;
        --white: #ffffff;
        --gray-100: #f1f5f9;
        --gray-200: #e2e8f0;
        --gray-300: #cbd5e1;
        --gray-400: #94a3b8;
        --gray-500: #64748b;
        --gray-600: #475569;
        --success: #22c55e;
        --warning: #f59e0b;
        --danger: #ef4444;
        --info: #3b82f6;
    }
    
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }
    
    body {
        font-family: 'Inter', -apple-system, BlinkMacSystemFont, 'Segoe UI', sans-serif;
        background: linear-gradient(135deg, #f0fdf4 0%, #ecfdf5 25%, #f0fdfa 50%, #ecfeff 75%, #f0f9ff 100%);
        color: var(--dark);
        -webkit-font-smoothing: antialiased;
        min-height: 100vh;
    }
    
    /* ============ ANIMATED BACKGROUND ============ */
    .bg-animated {
        position: fixed;
        top: 0;
        left: 0;
        right: 0;
        bottom: 0;
        z-index: -1;
        overflow: hidden;
        pointer-events: none;
    }
    
    .bg-blob {
        position: absolute;
        border-radius: 50%;
        filter: blur(80px);
        opacity: 0.5;
        animation: blobFloat 25s ease-in-out infinite;
    }
    
    .blob-1 {
        width: 500px;
        height: 500px;
        background: linear-gradient(135deg, #bbf7d0, #86efac);
        top: -150px;
        left: -100px;
    }
    
    .blob-2 {
        width: 400px;
        height: 400px;
        background: linear-gradient(135deg, #fed7aa, #fdba74);
        bottom: -100px;
        right: -100px;
        animation-delay: -10s;
    }
    
    .blob-3 {
        width: 300px;
        height: 300px;
        background: linear-gradient(135deg, #ddd6fe, #c4b5fd);
        top: 50%;
        right: 10%;
        animation-delay: -5s;
    }
    
    .blob-4 {
        width: 350px;
        height: 350px;
        background: linear-gradient(135deg, #a5f3fc, #67e8f9);
        top: 60%;
        left: -100px;
        animation-delay: -15s;
    }
    
    @keyframes blobFloat {
        0%, 100% { transform: translate(0, 0) scale(1) rotate(0deg); }
        25% { transform: translate(30px, -30px) scale(1.05) rotate(3deg); }
        50% { transform: translate(-20px, 20px) scale(0.95) rotate(-3deg); }
        75% { transform: translate(20px, 30px) scale(1.02) rotate(2deg); }
    }
    
    /* ============ GLASS EFFECTS ============ */
    .glass {
        background: rgba(255, 255, 255, 0.7);
        backdrop-filter: blur(20px);
        -webkit-backdrop-filter: blur(20px);
        border: 1px solid rgba(255, 255, 255, 0.8);
        box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
    }
    
    .glass-strong {
        background: rgba(255, 255, 255, 0.85);
        backdrop-filter: blur(30px);
        -webkit-backdrop-filter: blur(30px);
        border: 1px solid rgba(255, 255, 255, 0.9);
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.1);
    }
    
    .glass-card {
        background: rgba(255, 255, 255, 0.8);
        backdrop-filter: blur(30px);
        -webkit-backdrop-filter: blur(30px);
        border: 1px solid rgba(255, 255, 255, 0.9);
        border-radius: 24px;
        box-shadow: 0 25px 80px rgba(0, 0, 0, 0.08);
    }
    
    /* ============ NAVBAR ============ */
    .navbar-custom {
        position: fixed;
        top: 20px;
        left: 50%;
        transform: translateX(-50%);
        width: calc(100% - 40px);
        max-width: 1200px;
        z-index: 1000;
        padding: 15px 30px;
        border-radius: 100px;
        transition: all 0.4s cubic-bezier(0.4, 0, 0.2, 1);
    }
    
    .navbar-custom.scrolled {
        top: 10px;
        padding: 12px 25px;
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.15);
    }
    
    .navbar-brand-custom {
        font-weight: 800;
        font-size: 1.5rem;
        color: var(--primary-dark) !important;
        display: flex;
        align-items: center;
        gap: 10px;
        text-decoration: none;
    }
    
    .navbar-brand-custom i {
        font-size: 1.8rem;
        color: var(--primary);
    }
    
    .nav-link-custom {
        color: var(--dark) !important;
        font-weight: 500;
        padding: 10px 20px !important;
        border-radius: 50px;
        transition: all 0.3s ease;
        margin: 0 5px;
        text-decoration: none;
    }
    
    .nav-link-custom:hover {
        background: rgba(34, 197, 94, 0.1);
        color: var(--primary-dark) !important;
    }
    
    .nav-link-custom.active {
        background: rgba(34, 197, 94, 0.15);
        color: var(--primary-dark) !important;
    }
    
    /* ============ BUTTONS ============ */
    .btn-primary-custom {
        background: linear-gradient(135deg, var(--primary), var(--primary-dark));
        border: none;
        color: white;
        padding: 12px 28px;
        border-radius: 50px;
        font-weight: 600;
        transition: all 0.3s ease;
        box-shadow: 0 4px 20px rgba(34, 197, 94, 0.4);
        text-decoration: none;
        display: inline-flex;
        align-items: center;
        gap: 8px;
    }
    
    .btn-primary-custom:hover {
        transform: translateY(-2px);
        box-shadow: 0 8px 30px rgba(34, 197, 94, 0.5);
        color: white;
    }
    
    .btn-outline-custom {
        background: transparent;
        border: 2px solid var(--primary);
        color: var(--primary-dark);
        padding: 10px 25px;
        border-radius: 50px;
        font-weight: 600;
        transition: all 0.3s ease;
        text-decoration: none;
        display: inline-flex;
        align-items: center;
        gap: 8px;
    }
    
    .btn-outline-custom:hover {
        background: var(--primary);
        color: white;
        transform: translateY(-2px);
    }
    
    .btn-glass {
        background: rgba(255, 255, 255, 0.2);
        border: 1px solid rgba(255, 255, 255, 0.3);
        color: var(--dark);
        padding: 10px 25px;
        border-radius: 50px;
        font-weight: 600;
        backdrop-filter: blur(10px);
        transition: all 0.3s ease;
        text-decoration: none;
        display: inline-flex;
        align-items: center;
        gap: 8px;
    }
    
    .btn-glass:hover {
        background: rgba(255, 255, 255, 0.4);
        color: var(--dark);
        transform: translateY(-2px);
    }
    
    /* ============ FORM ELEMENTS ============ */
    .form-label-custom {
        font-weight: 600;
        color: var(--dark);
        margin-bottom: 10px;
        font-size: 0.95rem;
    }
    
    .form-control-custom {
        width: 100%;
        padding: 16px 20px;
        border: 2px solid var(--gray-200);
        border-radius: 16px;
        font-size: 1rem;
        background: rgba(255, 255, 255, 0.8);
        transition: all 0.3s ease;
        color: var(--dark);
    }
    
    .form-control-custom:focus {
        outline: none;
        border-color: var(--primary);
        background: white;
        box-shadow: 0 0 0 4px rgba(34, 197, 94, 0.15);
    }
    
    .form-control-custom::placeholder {
        color: var(--gray-400);
    }
    
    .input-with-icon {
        position: relative;
    }
    
    .input-with-icon .input-icon {
        position: absolute;
        left: 18px;
        top: 50%;
        transform: translateY(-50%);
        color: var(--gray-400);
        font-size: 1.2rem;
        transition: color 0.3s ease;
    }
    
    .input-with-icon .form-control-custom {
        padding-left: 55px;
    }
    
    .input-with-icon .form-control-custom:focus + .input-icon {
        color: var(--primary);
    }
    
    /* ============ CARDS ============ */
    .stat-card {
        border-radius: 24px;
        padding: 30px;
        text-align: center;
        transition: all 0.4s ease;
    }
    
    .stat-card:hover {
        transform: translateY(-10px);
        box-shadow: 0 30px 80px rgba(0, 0, 0, 0.12);
    }
    
    .stat-icon {
        width: 70px;
        height: 70px;
        border-radius: 20px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.8rem;
        color: white;
        margin: 0 auto 20px;
    }
    
    .stat-icon-green { background: linear-gradient(135deg, #22c55e, #16a34a); box-shadow: 0 10px 30px rgba(34, 197, 94, 0.3); }
    .stat-icon-orange { background: linear-gradient(135deg, #f97316, #ea580c); box-shadow: 0 10px 30px rgba(249, 115, 22, 0.3); }
    .stat-icon-blue { background: linear-gradient(135deg, #3b82f6, #2563eb); box-shadow: 0 10px 30px rgba(59, 130, 246, 0.3); }
    .stat-icon-purple { background: linear-gradient(135deg, #8b5cf6, #7c3aed); box-shadow: 0 10px 30px rgba(139, 92, 246, 0.3); }
    
    .stat-number {
        font-size: 2.5rem;
        font-weight: 800;
        color: var(--dark);
        margin-bottom: 5px;
    }
    
    .stat-label {
        font-size: 0.95rem;
        color: var(--gray-500);
        font-weight: 500;
    }
    
    /* ============ SECTION HEADERS ============ */
    .section-badge {
        display: inline-flex;
        align-items: center;
        gap: 8px;
        padding: 8px 20px;
        border-radius: 100px;
        font-size: 0.9rem;
        font-weight: 600;
        color: var(--primary-dark);
        background: rgba(34, 197, 94, 0.12);
        border: 1px solid rgba(34, 197, 94, 0.25);
        margin-bottom: 20px;
    }
    
    .section-title {
        font-size: 2.5rem;
        font-weight: 800;
        color: var(--dark);
        margin-bottom: 15px;
    }
    
    .section-subtitle {
        font-size: 1.1rem;
        color: var(--gray-500);
        max-width: 550px;
        margin: 0 auto;
    }
    
    /* ============ FOOTER ============ */
    .footer-custom {
        padding: 60px 0 30px;
        border-top: 1px solid rgba(0, 0, 0, 0.08);
        margin-top: 80px;
    }
    
    .footer-brand {
        font-size: 1.5rem;
        font-weight: 800;
        color: var(--primary-dark);
        display: flex;
        align-items: center;
        gap: 10px;
        margin-bottom: 15px;
    }
    
    .footer-brand i {
        color: var(--primary);
    }
    
    .footer-text {
        color: var(--gray-500);
        max-width: 300px;
        line-height: 1.7;
    }
    
    .footer-title {
        font-weight: 700;
        color: var(--dark);
        margin-bottom: 20px;
        font-size: 1rem;
    }
    
    .footer-links {
        list-style: none;
        padding: 0;
        margin: 0;
    }
    
    .footer-links li {
        margin-bottom: 12px;
    }
    
    .footer-links a {
        color: var(--gray-500);
        text-decoration: none;
        transition: color 0.3s ease;
    }
    
    .footer-links a:hover {
        color: var(--primary);
    }
    
    .social-links {
        display: flex;
        gap: 10px;
        margin-top: 20px;
    }
    
    .social-link {
        width: 42px;
        height: 42px;
        border-radius: 12px;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 1.1rem;
        color: var(--dark);
        background: rgba(0, 0, 0, 0.05);
        transition: all 0.3s ease;
        text-decoration: none;
    }
    
    .social-link:hover {
        background: var(--primary);
        color: white;
        transform: translateY(-3px);
    }
    
    .footer-bottom {
        margin-top: 40px;
        padding-top: 20px;
        border-top: 1px solid rgba(0, 0, 0, 0.08);
        text-align: center;
        color: var(--gray-400);
        font-size: 0.9rem;
    }
    
    /* ============ TOAST NOTIFICATIONS ============ */
    .toast-container {
        position: fixed;
        top: 30px;
        right: 30px;
        z-index: 9999;
    }
    
    .toast-custom {
        background: white;
        border-radius: 16px;
        padding: 16px 24px;
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.15);
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 10px;
        animation: toastSlideIn 0.3s ease;
        max-width: 350px;
    }
    
    .toast-custom.success { border-left: 4px solid var(--success); }
    .toast-custom.error { border-left: 4px solid var(--danger); }
    .toast-custom.warning { border-left: 4px solid var(--warning); }
    .toast-custom.info { border-left: 4px solid var(--info); }
    
    .toast-custom i { font-size: 1.4rem; }
    .toast-custom.success i { color: var(--success); }
    .toast-custom.error i { color: var(--danger); }
    .toast-custom.warning i { color: var(--warning); }
    .toast-custom.info i { color: var(--info); }
    
    @keyframes toastSlideIn {
        from { opacity: 0; transform: translateX(50px); }
        to { opacity: 1; transform: translateX(0); }
    }
    
    /* ============ LOADING SPINNER ============ */
    .spinner {
        width: 20px;
        height: 20px;
        border: 3px solid rgba(255, 255, 255, 0.3);
        border-top-color: white;
        border-radius: 50%;
        animation: spin 0.8s linear infinite;
    }
    
    .spinner-dark {
        border: 3px solid rgba(0, 0, 0, 0.1);
        border-top-color: var(--primary);
    }
    
    @keyframes spin {
        to { transform: rotate(360deg); }
    }
    
    /* ============ STATUS BADGES ============ */
    .status-badge {
        display: inline-flex;
        align-items: center;
        padding: 6px 14px;
        border-radius: 50px;
        font-size: 0.8rem;
        font-weight: 600;
    }
    
    .status-available { background: rgba(34, 197, 94, 0.15); color: #16a34a; }
    .status-claimed { background: rgba(249, 115, 22, 0.15); color: #ea580c; }
    .status-picked_up { background: rgba(59, 130, 246, 0.15); color: #2563eb; }
    .status-expired { background: rgba(107, 114, 128, 0.15); color: #4b5563; }
    .status-cancelled { background: rgba(239, 68, 68, 0.15); color: #dc2626; }
    .status-pending { background: rgba(245, 158, 11, 0.15); color: #d97706; }
    .status-verified { background: rgba(34, 197, 94, 0.15); color: #16a34a; }
    
    /* ============ UTILITIES ============ */
    .text-gradient {
        background: linear-gradient(135deg, var(--primary), var(--primary-dark));
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
        background-clip: text;
    }
    
    .text-gradient-orange {
        background: linear-gradient(135deg, var(--secondary), var(--secondary-dark));
        -webkit-background-clip: text;
        -webkit-text-fill-color: transparent;
        background-clip: text;
    }
    
    /* ============ RESPONSIVE ============ */
    @media (max-width: 768px) {
        .navbar-custom {
            width: calc(100% - 20px);
            padding: 12px 20px;
            top: 10px;
        }
        
        .section-title {
            font-size: 1.8rem;
        }
        
        .stat-number {
            font-size: 2rem;
        }
    }
</style>