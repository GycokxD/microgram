<#import "../layout.ftlh" as layout>
<@layout.layout title="Profile">
    <div class="container">
        <div class="row">
            <div class="col-md-4">
                <div class="card">
                    <img src="${(user.avatarUrl)!'/images/default-avatar.png'}" class="card-img-top" alt="Avatar">
                    <div class="card-body">
                        <h5 class="card-title">${user.fullName!user.username}</h5>
                        <p class="card-text">${(user.bio)!'No bio available'}</p>
                        <p class="card-text">
                            <strong>Posts:</strong> ${postCount}<br>
                            <strong>Followers:</strong> ${followerCount}<br>
                            <strong>Following:</strong> ${followingCount}
                        </p>
                        <#if isOwnProfile>
                            <a href="/profile/edit" class="btn btn-primary">Edit Profile</a>
                            <form action="/logout" method="post">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-secondary">Logout</button>
                            </form>
                        <#else>
                            <#if isFollowing>
                                <form action="/profile/unfollow/${user.username}" method="post">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn btn-warning">Unfollow</button>
                                </form>
                            <#else>
                                <form action="/profile/follow/${user.username}" method="post">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                    <button type="submit" class="btn btn-success">Follow</button>
                                </form>
                            </#if>
                        </#if>
                    </div>
                </div>
            </div>
            <div class="col-md-8">
                <h3>Posts</h3>
                <#if posts?? && posts?size gt 0>
                    <div class="row">
                        <#list posts as post>
                            <div class="col-md-4 mb-3">
                                <div class="card">
                                    <img src="${post.imageUrl}" class="card-img-top" alt="Post">
                                    <div class="card-body">
                                        <p class="card-text">${(post.caption)!'No caption'}</p>
                                        <p class="card-text">
                                            <small class="text-muted">${post.createdAt?datetime}</small>
                                        </p>
                                        <#if isOwnProfile>
                                            <form action="/post/delete/${post.id}" method="post">
                                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                                <button type="submit" class="btn btn-danger btn-sm">Delete</button>
                                            </form>
                                        </#if>
                                    </div>
                                </div>
                            </div>
                        </#list>
                    </div>
                <#else>
                    <p>No posts available.</p>
                </#if>
                <#if isOwnProfile>
                    <h3>Create a New Post</h3>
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
                        <button type="submit" class="btn btn-primary">Post</button>
                    </form>
                </#if>
            </div>
        </div>
    </div>
</@layout.layout>