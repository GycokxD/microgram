<#import "../layout.ftlh" as layout>
<@layout.layout title="Sign Up">
    <div class="card">
        <div class="logo">Microgram</div>
    </div>
    <h2 class="text-muted" style="font-size: 1.1rem; margin-bottom: 20px;">
        Sign up to see photos and videos from your friends.
    </h2>
    <form action="/register" method="POST">
        <div class="mb-3">
            <input type="email" class="form-control" name="email" placeholder="Email" required>
        </div>
        <div class="mb-3">
            <input type="text" class="form-control" name="fullName" placeholder="Full Name" required>
        </div>
        <div class="mb-3">
            <input type="text" class="form-control" name="username" placeholder="Username" required>
        </div>
        <div class="mb-3">
            <input type="password" class="form-control" name="password" placeholder="Password" required>
        </div>
        <#if error??>
            <div class="error">${error}</div>
        </#if>
        <button type="submit" class="btn btn-primary w-100">Sign Up</button>
    </form>
    <p class="text-muted mt-3">
        Have an account? <a href="/login">Log in</a>
    </p>
</@layout.layout>