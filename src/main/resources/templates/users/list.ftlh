<#import "../layout.ftlh" as layout>
<@layout.layout title="${title}" active="">
    <div class="container">
        <div class="d-flex align-items-center mb-4">
            <a href="${backUrl}" class="btn btn-link me-2"><i class="bi bi-arrow-left"></i></a>
            <h3>${title}</h3>
        </div>

        <div class="row row-cols-1 row-cols-md-2 g-4">
            <#list users as user>
                <div class="col">
                    <div class="card h-100">
                        <div class="card-body d-flex align-items-center">
                            <img src="${user.avatarUrl!'/static/images/default-avatar.png'}"
                                 class="rounded-circle me-3"
                                 style="width: 50px; height: 50px; object-fit: cover;">
                            <div>
                                <h5 class="mb-0">${user.username}</h5>
                                <p class="text-muted mb-0">${user.fullName!''}</p>
                            </div>
                        </div>
                        <div class="card-footer bg-white">
                            <a href="/profile/${user.username}" class="btn btn-outline-primary w-100">
                                View Profile
                            </a>
                        </div>
                    </div>
                </div>
            </#list>
        </div>
    </div>
</@layout.layout>