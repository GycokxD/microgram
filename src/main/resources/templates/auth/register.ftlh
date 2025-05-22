<#import "../layout.ftlh" as layout>
<#import "/spring.ftl" as spring>
<@layout.layout title="Sign Up">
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
    <h2 class="text-muted" style="font-size: 1.1rem; margin-bottom: 20px;">
        Sign up to see photos and videos from your friends.
    </h2>
    <form action="/auth/register" method="POST">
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
            <label for="email" class="form-label">Email Address</label>
            <@spring.formInput "userDto.email" 'id = "email" class = "form-control" required'/>
            <@spring.showErrors "<br>" "error text-danger"/>
<#--            <input type="email" class="form-control" name="email" placeholder="Email" required>-->
        </div>
        <div class="mb-3">
            <label for="fullName" class="form-label">Full name</label>
            <@spring.formInput "userDto.fullName" 'id = "fullName" class = "form-control" required'/>
            <@spring.showErrors "<br>" "error text-danger"/>
<#--            <input type="text" class="form-control" name="fullName" placeholder="Full Name" required>-->
        </div>
        <div class="mb-3">
            <label for="username" class="form-label">Username</label>
            <@spring.formInput "userDto.username" 'id = "username" class = "form-control" required'/>
            <@spring.showErrors "<br>" "error text-danger"/>
<#--            <input type="text" class="form-control" name="username" placeholder="Username" required>-->
        </div>
        <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <@spring.formInput "userDto.password" 'id = "password" class = "form-control" required'/>
            <@spring.showErrors "<br>" "error text-danger"/>
        </div>
<#--        <#if error??>-->
<#--            <div class="error">${error}</div>-->
<#--        </#if>-->
        <button type="submit" class="btn btn-primary w-100">Sign Up</button>
    </form>
    <p class="text-muted mt-3">
        Have an account? <a href="/auth/login">Log in</a>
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