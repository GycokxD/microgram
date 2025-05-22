<#import "../layout.ftlh" as layout>
<@layout.layout title="Log In" active="">
    <div class="d-flex justify-content-center align-items-center vh-100">
        <div class="card p-4">
            <div class="logo mb-4">Microgram</div>
            <form action="/auth/login" method="POST">
                <#if _csrf??>
                    <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}" value="${(_csrf.token)!'csrf-token'}"/>
                </#if>
                <#if error??>
                    <div id="errorAlert" class="alert alert-danger alert-custom" role="alert">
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
            <p class="text-muted mt-3 text-center">
                Don't have an account? <a href="/auth/register">Sign up</a>
            </p>
        </div>
    </div>
    <#if error??>
        <script>
            window.onload = function () {
                const alert = document.getElementById('errorAlert');
                alert.classList.add('show');
                setTimeout(() => alert.classList.remove('show'), 5000);
            };
        </script>
    </#if>
</@layout.layout>