<#import "../layout.ftlh" as layout>
<@layout.layout title="Feed" active="feed">
    <div class="container">
        <h2 class="mb-4"><i class="bi bi-collection"></i> Your Feed</h2>
        <#if posts?? && posts?size gt 0>
            <#list posts as post>
                <div class="card mb-4 animate__animated animate__fadeIn">
                    <div class="card-header d-flex align-items-center">
                        <img src="${(post.userAvatarUrl)!'/images/default-avatar.png'}" alt="Avatar" class="rounded-circle me-2" style="width: 32px; height: 32px;">
                        <a href="/profile/${post.userUsername}" class="text-decoration-none">${post.userFullName!post.userUsername}</a>
                    </div>
                    <img src="${post.imageUrl}" class="card-img-top" alt="Post">
                    <div class="card-body">
                        <p class="card-text">${(post.caption)!'No caption'}</p>
                        <p class="card-text">
                            <small class="text-muted">${post.createdAt?datetime}</small>
                        </p>
                        <p class="card-text">
                            <strong><i class="bi bi-heart-fill"></i> ${post.likeCount} Likes</strong>
                            <#if post.isLikedByCurrentUser>
                        <form action="/post/unlike/${post.id}" method="post" class="d-inline">
                            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                            <button type="submit" class="btn btn-sm btn-outline-danger"><i class="bi bi-heart-fill"></i> Unlike</button>
                        </form>
                        <#else>
                            <form action="/post/like/${post.id}" method="post" class="d-inline">
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-sm btn-outline-primary"><i class="bi bi-heart"></i> Like</button>
                            </form>
                        </#if>
                        </p>
                        <h6><i class="bi bi-chat"></i> Comments</h6>
                        <#if post.comments?? && post.comments?size gt 0>
                            <ul class="list-group list-group-flush">
                                <#list post.comments as comment>
                                    <li class="list-group-item">
                                        <strong>${comment.userUsername}</strong>: ${comment.content}
                                        <small class="text-muted">${comment.createdAt?datetime}</small>
                                        <#if comment.isOwnComment>
                                            <form action="/comment/delete/${comment.id}" method="post" class="d-inline">
                                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                                <button type="submit" class="btn btn-sm btn-danger"><i class="bi bi-trash"></i></button>
                                            </form>
                                        </#if>
                                    </li>
                                </#list>
                            </ul>
                        <#else>
                            <p class="text-muted">No comments yet.</p>
                        </#if>
                        <form action="/comment/create/${post.id}" method="post" class="mt-3">
                            <div class="input-group">
                                <input type="text" name="content" class="form-control" placeholder="Add a comment..." required>
                                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                                <button type="submit" class="btn btn-primary"><i class="bi bi-send"></i></button>
                            </div>
                        </form>
                    </div>
                </div>
            </#list>
        <#else>
            <div class="card text-center p-4">
                <p class="text-muted">Your feed is empty. Follow users to see their posts!</p>
                <a href="/search" class="btn btn-primary">Find Friends</a>
            </div>
        </#if>
    </div>
    <style>
        .card-img-top {
            object-fit: cover;
            height: 400px;
        }
        .list-group-item {
            border: none;
            padding: 8px 0;
        }
    </style>
</@layout.layout>