<#import "../layout.ftlh" as layout>
<@layout.layout title="Search" active="search">
    <div class="container">
        <h2 class="mb-4"><i class="bi bi-search"></i> Search Users</h2>
        <form action="/search" method="get" class="mb-4">
            <div class="input-group">
                <span class="input-group-text"><i class="bi bi-search"></i></span>
                <input type="text" name="query" class="form-control" placeholder="Search by username or name" value="${(query)!''}">
                <button type="submit" class="btn btn-primary">Search</button>
            </div>
        </form>
        <#if users?? && users?size gt 0>
            <div class="row">
                <#list users as user>
                    <div class="col-md-4 mb-3">
                        <div class="card animate__animated animate__fadeIn">
                            <#if user.avatarUrl??>
                                <img src="/images/${user.avatarUrl}" class="card-img-top rounded-circle mx-auto mt-3" alt="Avatar" style="width: 100px; height: 100px; object-fit: cover;">
                                <#else>
                                    <img src="/static/images/gender-neutral-user--v2.png" class="card-img-top rounded-circle mx-auto mt-3" alt="Avatar" style="width: 100px; height: 100px; object-fit: cover;">
                            </#if>

                            <div class="card-body text-center">
                                <h5 class="card-title">${user.fullName!user.username}</h5>
                                <a href="/profile/${user.username}" class="btn btn-primary"><i class="bi bi-person"></i> View Profile</a>
                            </div>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <div class="card text-center p-4">
                <p class="text-muted">No users found.</p>
            </div>
        </#if>
    </div>
</@layout.layout>