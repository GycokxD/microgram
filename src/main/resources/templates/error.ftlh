<#import "layout.ftlh" as layout>
<@layout.layout title="Error" active="">
    <div class="container d-flex justify-content-center align-items-center vh-100">
        <div class="card p-4 text-center">
            <h2 class="mb-4"><i class="bi bi-exclamation-triangle"></i> Error</h2>
            <div class="alert alert-danger">
                <h4>Error ${status}</h4>
                <p>${(errorMessage)!'An unexpected error occurred.'}</p>
            </div>
            <a href="/" class="btn btn-primary"><i class="bi bi-house"></i> Back to Home</a>
        </div>
    </div>
</@layout.layout>