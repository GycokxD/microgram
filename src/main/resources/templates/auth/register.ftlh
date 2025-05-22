<#import "../layout.ftlh" as layout>
<#import "/spring.ftl" as spring>
<@layout.layout title="Sign Up" active="">
    <div class="d-flex justify-content-center align-items-center vh-100">
        <div class="card p-4">
            <div class="logo mb-4">Microgram</div>
            <h2 class="text-muted text-center" style="font-size: 1.1rem; margin-bottom: 20px;">
                Sign up to see photos and videos from your friends.
            </h2>
            <form action="/auth/register" method="POST">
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
                    <label for="email" class="form-label">Email Address</label>
                    <@spring.formInput "userDto.email" 'id="email" class="form-control" placeholder="Email" required'/>
                    <@spring.showErrors "<br>" "error text-danger"/>
                </div>
                <div class="mb-3">
                    <label for="fullName" class="form-label">Full Name</label>
                    <@spring.formInput "userDto.fullName" 'id="fullName" class="form-control" placeholder="Full Name" required'/>
                    <@spring.showErrors "<br>" "error text-danger"/>
                </div>
                <div class="mb-3">
                    <label for="username" class="form-label">Username</label>
                    <@spring.formInput "userDto.username" 'id="username" class="form-control" placeholder="Username" required'/>
                    <@spring.showErrors "<br>" "error text-danger"/>
                </div>
                <div class="mb-3">
                    <label for="password" class="form-label">Password</label>
                    <@spring.formInput "userDto.password" 'id="password" class="form-control" placeholder="Password" type="password" required'/>
                    <@spring.showErrors "<br>" "error text-danger"/>
                </div>
                <button type="submit" class="btn btn-primary w-100">Sign Up</button>
            </form>
            <p class="text-muted mt-3 text-center">
                Have an account? <a href="/auth/login">Log in</a>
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