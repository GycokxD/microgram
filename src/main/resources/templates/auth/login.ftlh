<#import "../layout.ftlh" as layout>
<@layout.layout title="Log In">
    <div class="card">
        <div class="logo">Microgram</div>
    </div>
    <form action="/login" method="POST">
        <div class="mb-3">
            <input type="text" class="form-control" name="usernameOrEmail" placeholder="Username or Email" required>
        </div>
        <div class="mb-3">
            <input type="password" class="form-control" name="password" placeholder="Password" required>
        </div>
        <#if error??>
            <div class="error">${error}</div>
        </#if>
        <button type="submit" class="btn btn-primary w-100">Log In</button>
    </form>
    <p class="text-muted mt-3">
        Don't have an account? <a href="/register">Sign up</a>
    </p>
</@layout.layout>