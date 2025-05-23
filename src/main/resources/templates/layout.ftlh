<#macro layout title="" active="">
    <!DOCTYPE html>
    <html lang="en">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>${title} - Microgram</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">
        <style>
            :root {
                --primary-color: #0095f6;
                --secondary-color: #dbdbdb;
                --text-color: #262626;
                --muted-color: #8e8e8e;
                --bg-color: #fafafa;
            }
            body {
                background-color: var(--bg-color);
                font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
                color: var(--text-color);
                margin: 0;
                min-height: 100vh;
            }
            .navbar {
                background-color: #fff;
                border-bottom: 1px solid var(--secondary-color);
                padding: 10px 20px;
            }
            .navbar-brand {
                font-weight: 700;
                font-size: 1.5rem;
                color: var(--text-color);
            }
            .nav-link {
                color: var(--text-color);
                font-weight: 500;
                transition: color 0.2s ease;
            }
            .nav-link:hover, .nav-link.active {
                color: var(--primary-color);
            }
            .btn-primary {
                background-color: var(--primary-color);
                border: none;
                border-radius: 8px;
                font-weight: 600;
                transition: background-color 0.2s ease, transform 0.1s ease;
            }
            .btn-primary:hover {
                background-color: #0080d4;
                transform: scale(1.02);
            }
            .btn-outline-danger, .btn-outline-primary {
                border-radius: 8px;
                font-weight: 500;
                transition: all 0.2s ease;
            }
            .card {
                border: 1px solid var(--secondary-color);
                border-radius: 12px;
                background-color: #fff;
                box-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
                overflow: hidden;
                transition: transform 0.2s ease;
            }
            .card:hover {
                transform: translateY(-2px);
            }
            .form-control {
                border: 1px solid var(--secondary-color);
                border-radius: 8px;
                background-color: #fff;
                padding: 10px;
                transition: border-color 0.2s ease;
            }
            .form-control:focus {
                border-color: var(--primary-color);
                box-shadow: 0 0 0 3px rgba(0, 149, 246, 0.1);
            }
            .alert-custom {
                border-radius: 8px;
                padding: 15px;
                max-width: 400px;
                animation: slideIn 0.3s ease;
            }
            @keyframes slideIn {
                from { transform: translateX(100%); opacity: 0; }
                to { transform: translateX(0); opacity: 1; }
            }
            .container {
                max-width: 900px;
                padding: 20px;
            }
            h1, h2, h3 {
                font-weight: 600;
                color: var(--text-color);
            }
            .text-muted a {
                color: var(--primary-color);
                text-decoration: none;
                font-weight: 500;
            }
            .text-muted a:hover {
                text-decoration: underline;
            }
            @media (max-width: 576px) {
                .container { padding: 15px; }
                .card { max-width: 100%; }
                .navbar-nav { flex-direction: column; }
            }
        </style>
    </head>
    <body>
    <#assign known = SPRING_SECURITY_CONTEXT?? >
    <nav class="navbar navbar-expand-lg">
        <div class="container-fluid">
            <a class="navbar-brand" href="/"><i class="bi bi-camera"></i> Microgram</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto">
                    <li class="nav-item">
                        <a class="nav-link ${(active == "profile")?string("active", "")}" href="/profile"><i class="bi bi-person"></i> Profile</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link ${(active == "feed")?string("active", "")}" href="/profile/feed"><i class="bi bi-collection"></i> Feed</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link ${(active == "search")?string("active", "")}" href="/search"><i class="bi bi-search"></i> Search</a>
                    </li>
                </ul>
                <#if known>
                    <form action="/logout" method="post" class="d-flex">
                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                        <button class="btn btn-outline-danger" type="submit"><i class="bi bi-box-arrow-right"></i> Logout</button>
                    </form>
                    <#else>
                        <a href="/auth/login" class="btn btn-primary">Login</a>
                </#if>

            </div>
        </div>
    </nav>
    <div class="container mt-4">
        <#nested>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
    </html>
</#macro>