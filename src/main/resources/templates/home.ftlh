<#import "layout.ftlh" as layout>
<@layout.layout title="Welcome to Microgram" active="">
    <div class="container d-flex justify-content-center align-items-center vh-100">
        <div class="card p-4 text-center">
            <h1 class="logo mb-4">Microgram</h1>
            <p class="text-muted mb-4">Share your moments with the world!</p>
            <div class="d-flex gap-3 justify-content-center">
                <a href="/auth/register" class="btn btn-primary"><i class="bi bi-person-plus"></i> Sign Up</a>
                <a href="/auth/login" class="btn btn-secondary"><i class="bi bi-box-arrow-in-right"></i> Log In</a>
            </div>
        </div>
    </div>
</@layout.layout>