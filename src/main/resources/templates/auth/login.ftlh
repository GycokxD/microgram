<#import "../layout.ftlh" as layout>
<@layout.layout title="Log In">
    <style>
        body {
            display: flex;
            justify-content: center;
            align-items: center;
        }

    </style>
    <div class="card">
        <div class="logo">Microgram</div>
    </div>
    <form action="/auth/login" method="POST">
        <#if _csrf??>
            <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                   value="${(_csrf.token)!'csrf-token'}"/>
        </#if>
        <#if error??>
            <div id="errorAlert" class="alert alert-danger alert-custom" role="alert" style="position: fixed; top: 20px; right: 20px; z-index: 1050;">
                <strong>${error}</strong>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        </#if>
        <div class="mb-3">
            <input type="text" class="form-control" name="username" placeholder="Username or Email" required>
        </div>
        <div class="mb-3">
            <input type="password" class="form-control" name="password" placeholder="Password" required>
        </div>
        <button type="submit" class="btn btn-primary w-100">Log In</button>
    </form>
    <p class="text-muted mt-3">
        Don't have an account? <a href="/auth/register">Sign up</a>
    </p>
    <#if error??>
        <script>
            window.onload = function () {
                const alert = document.getElementById('errorAlert');
                alert.classList.add('show');
                setTimeout(function () {
                    alert.classList.remove('show');
                }, 5000);
            };
        </script>
    </#if>
</@layout.layout>