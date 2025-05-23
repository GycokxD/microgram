<#import "../layout.ftlh" as layout>
<@layout.layout title="Search Users" active="search">
    <div class="container">
        <h2 class="mb-4"><i class="bi bi-search"></i> Search Users</h2>
        <form action="/search" method="get" class="mb-4">
            <div class="input-group">
                <input type="text" name="query" class="form-control" placeholder="Search by name, username, or email" value="${(query!'')}" required>
                <button type="submit" class="btn btn-primary"><i class="bi bi-search"></i> Search</button>
            </div>
        </form>
        <#if users?? && users?size gt 0>
            <p class="text-muted mb-3">Found ${users?size} user(s)</p>
            <div class="row">
                <#list users as user>
                    <div class="col-md-4 mb-3">
                        <a href="/profile/${user.username}" class="text-decoration-none username-link">
                        <div class="card search-card animate__animated animate__fadeIn">
                            <div class="card-body d-flex align-items-center">
                                <img src="${(user.avatarUrl)!'/static/images/gender-neutral-user--v2.png'}" alt="Avatar" class="rounded-circle me-3" style="width: 48px; height: 48px;">
                                <div>
                                        <strong>${user.username}</strong>
                                    <p class="mb-0 text-muted">${(user.fullName)!'No name'}</p>
                                </div>
                            </div>
                        </div>
                            </a>
                    </div>
                </#list>
            </div>
        <#elseif query?? && query?length gt 0>
            <div class="card text-center p-4">
                <p class="text-muted">No users found for "${query}". Try a different search term.</p>
            </div>
        <#else>
            <div class="card text-center p-4">
                <p class="text-muted">Enter a name, username, or email to search for users.</p>
            </div>
        </#if>
    </div>
    <style>
        .card.search-card {
            border: none;
            box-shadow: 0 2px 4px rgba(0,0,0,0.1);
            transition: transform 0.2s;
        }
        .card.search-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 4px 8px rgba(0,0,0,0.2);
        }
        .username-link {
            color: #007bff;
        }
        .username-link:hover {
            color: #0056b3;
            text-decoration: underline;
        }
    </style>
</@layout.layout>