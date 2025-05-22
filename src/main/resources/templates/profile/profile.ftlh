<#import "../layout.ftlh" as layout>
<@layout.layout title="Profile" active="profile">
    <div class="container">
        <div class="card mb-4">
            <div class="row g-0">
                <div class="col-md-4 text-center p-4">
                    <img src="${(user.avatarUrl)!'/images/default-avatar.png'}" class="rounded-circle mb-3" alt="Avatar" style="width: 150px; height: 150px; object-fit: cover;">
                    <h5 class="card-title">${user.fullName!user.username}</h5>
                    <p class="card-text text-muted">${(user.bio)!'No bio available'}</p>
                    <div class="d-flex justify-content-center gap-3 mb-3">
                        <div><strong>${postCount}</strong> Posts</div>
                        <div><strong>${followerCount}</strong> Followers</div>
                        <div><strong>${followingCount}</strong> Following</div>
                    </div>
                    <#if isOwnProfile>
                        <a href="/profile/edit" class="btn btn-primary"><i class="bi bi-pencil"></i> Edit Profile</a>
                        <form action="/logout" method="post" class="d-inline">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                            <button type="submit" class="btn btn-secondary"><i class="bi bi-box-arrow-right"></i> Logout</button>
                        </form>
                    <#else>
                        <#if isFollowing>
                            <form action="/profile/unfollow/${user.username}" method="post">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-warning"><i class="bi bi-person-dash"></i> Unfollow</button>
                            </form>
                        <#else>
                            <form action="/profile/follow/${user.username}" method="post">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-success"><i class="bi bi-person-plus"></i> Follow</button>
                            </form>
                        </#if>
                    </#if>
                </div>
                <div class="col-md-8 p-4">
                    <h3>Posts</h3>
                    <#if posts?? && posts?size gt 0>
                        <div class="row">
                            <#list posts as post>
                                <div class="col-md-4 mb-3">
                                    <div class="card">
                                        <img src="${post.imageUrl}" class="card-img-top" alt="Post" style="height: 200px; object-fit: cover;">
                                        <div class="card-body">
                                            <p class="card-text">${(post.caption)!'No caption'}</p>
                                            <p class="card-text">
                                                <small class="text-muted">${post.createdAt?datetime}</small>
                                            </p>
                                            <#if isOwnProfile>
                                                <form action="/post/delete/${post.id}" method="post">
                                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                                    <button type="submit" class="btn btn-danger btn-sm"><i class="bi bi-trash"></i> Delete</button>
                                                </form>
                                            </#if>
                                        </div>
                                    </div>
                                </div>
                            </#list>
                        </div>
                    <#else>
                        <p class="text-muted">No posts available.</p>
                    </#if>
                    <#if isOwnProfile>
                        <h3 class="mt-4">Create a New Post</h3>
                        <div class="card p-4">
                            <form action="/post/create" method="post" enctype="multipart/form-data">
                                <div class="mb-3">
                                    <label for="file" class="form-label">Image</label>
                                    <input type="file" class="form-control" id="file" name="file" required>
                                </div>
                                <div class="mb-3">
                                    <label for="caption" class="form-label">Caption</label>
                                    <textarea class="form-control" id="caption" name="caption" rows="3"></textarea>
                                </div>
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-primary"><i class="bi bi-upload"></i> Post</button>
                            </form>
                        </div>
                    </#if>
                </div>
            </div>
        </div>
    </div>
</@layout.layout>