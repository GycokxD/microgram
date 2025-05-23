<#import "../layout.ftlh" as layout>
<@layout.layout title="Profile">
    <style>
        .profile-img {
            width: 150px;
            height: 150px;
            object-fit: cover;
            border-radius: 50%;
            border: 2px solid #0d6efd;
        }
        .gallery-img {
            width: 100%;
            aspect-ratio: 1 / 1;
            object-fit: cover;
            cursor: pointer;
        }
    </style>
    <#if error??>
        <div id="errorAlert" class="alert alert-danger alert-custom" role="alert" style="position: fixed; top: 20px; right: 20px; z-index: 1050;">
            <strong>${error}</strong>
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </#if>
    <div class="container py-5">
        <div class="row align-items-center">
            <div class="col-md-4 text-center mb-4 mb-md-0">
                <#if user.avatarUrl??>
                    <img src="/images/${user.avatarUrl}" class="profile-img" alt="Аватар">
                    <#else>
                        <img src="/static/images/gender-neutral-user--v2.png" class="profile-img" alt="Аватар">
                </#if>
                <#if isOwnProfile?? && isOwnProfile>
                    <div>
                        <button class="btn btn-outline-secondary btn-sm mt-3" data-bs-toggle="modal"
                                data-bs-target="#avatarModal">
                            Изменить аватар
                        </button>
                    </div>
                </#if>
            </div>
            <div class="col-md-4">
                <h2 class="fw-bold">${user.username}</h2>
                <div class="d-flex gap-4 my-3">
                    <div><strong>${postCount}</strong> публикации</div>
                    <a href="/profile/${user.username}/followers" class="text-decoration-none text-dark">
                        <strong>${followerCount}</strong> подписчики
                    </a>
                    <a href="/profile/${user.username}/following" class="text-decoration-none text-dark">
                        <strong>${followingCount}</strong> подписки
                    </a>
                </div>
                <div>
                    <p class="mb-0 fw-semibold">${user.fullName}</p>
                    <p>${user.bio!""}</p>
                </div>
            </div>
            <div class="col-md-4">
                <#if isOwnProfile && isOwnProfile>
                    <button class="btn btn-primary mb-4" data-bs-toggle="modal" data-bs-target="#newPostModal">
                        Добавить публикацию
                    </button>
                    <#else>
                        <#if isFollowing?? && isFollowing>
                            <form action="/profile/unfollow/${user.username}" method="post">
                                <#if _csrf??>
                                    <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                                           value="${(_csrf.token)!'csrf-token'}"/>
                                </#if>
                                <button class="btn btn-secondary mb-4" type="submit">
                                    Отписаться
                                </button>
                            </form>
                            <#else>
                                <form action="/profile/follow/${user.username}" method="post">
                                    <#if _csrf??>
                                        <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                                               value="${(_csrf.token)!'csrf-token'}"/>
                                    </#if>
                                    <button class="btn btn-primary mb-4" type="submit">
                                        Подписаться
                                    </button>
                                </form>
                        </#if>

                </#if>
            </div>

        </div>

        <hr class="my-5">
        <div class="row g-2">
            <#list posts as post>
                <div class="col-4">
                    <img src="/images/${post.imageUrl}" class="gallery-img" alt="post" data-bs-toggle="modal"
                         data-bs-target="#postModal" data-img="/images/${post.imageUrl}"
                         data-caption="${post.caption!""}" data-post-id="${post.id}" data-like-count="${post.likeCount}" data-isLiked="${post.liked?string("true", "false")}">
                </div>
            </#list>

        </div>
    </div>

    <div class="modal fade" id="postModal" tabindex="-1" aria-labelledby="postModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered modal-lg">
            <div class="modal-content">
                <div class="modal-body p-0 d-flex flex-column flex-md-row">
                    <div class="col-md-6">
                        <img id="modalImage" src="" class="w-100 h-100" style="object-fit: cover;"
                             alt="Просмотр изображения">
                    </div>
                    <div class="col-md-6 p-3 d-flex flex-column" style="max-height: 90vh; overflow-y: auto;">
                        <p class="fw-bold" id="modalCaption">Описание: </p>
                        <div class="d-flex align-items-center mb-3">
                            <form action="" id="likeForm" method="post">
                                <#if _csrf??>
                                    <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                                           value="${(_csrf.token)!'csrf-token'}"/>
                                </#if>
                                <button class="btn btn-outline-danger me-2" id="likeButton" type="submit">❤️</button>
                            </form>
                            <span id="likeCount">0 лайков</span>
                        </div>
                        <div class="mb-3" id="commentList" style="max-height: 200px; overflow-y: auto;">
                        </div>

                        <form id="commentForm" class="mt-auto" action="/comment" method="post">
                            <#if _csrf??>
                                <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                                       value="${(_csrf.token)!'csrf-token'}"/>
                            </#if>
                            <div class="input-group">
                                <input type="hidden" value="" id="comment-post-id" name="postId">
                                <input type="text" class="form-control" id="commentInput" name="content"
                                       placeholder="Добавьте комментарий..." required>
                                <button class="btn btn-primary" type="submit">Отправить</button>
                            </div>
                        </form>
                        <#if isOwnProfile?? && isOwnProfile>
                            <form action="" method="post" id="deleteForm">
                                <#if _csrf??>
                                    <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                                           value="${(_csrf.token)!'csrf-token'}"/>
                                </#if>
                                <button type="submit" class="btn btn-danger mt-3">Удалить пост</button>
                            </form>
                        </#if>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <div class="modal fade" id="newPostModal" tabindex="-1" aria-labelledby="newPostModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <form id="newPostForm" enctype="multipart/form-data" method="post" action="/posts">
                    <#if _csrf??>
                        <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                               value="${(_csrf.token)!'csrf-token'}"/>
                    </#if>
                    <div class="modal-header">
                        <h5 class="modal-title" id="newPostModalLabel">Добавить новую публикацию</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Закрыть"></button>
                    </div>
                    <div class="modal-body">
                        <label for="postImage" class="form-label">Выберите изображение</label>
                        <input class="form-control mb-3" type="file" accept="image/*" id="postImage" name="file"
                               required>

                        <label for="postDescription" class="form-label">Описание</label>
                        <textarea class="form-control" id="postDescription" name="caption" rows="3"
                                  placeholder="Введите описание..."></textarea>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Отмена</button>
                        <button type="submit" class="btn btn-primary">Добавить</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    <div class="modal fade" id="avatarModal" tabindex="-1" aria-labelledby="avatarModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <form id="avatarForm" action="/images" method="post" enctype="multipart/form-data">
                    <#if _csrf??>
                        <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                               value="${(_csrf.token)!'csrf-token'}"/>
                    </#if>
                    <div class="modal-header">
                        <h5 class="modal-title" id="avatarModalLabel">Обновить аватар</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Закрыть"></button>
                    </div>
                    <div class="modal-body">
                        <input class="form-control" type="file" accept="image/*" id="avatarInput" required name="file">
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Отмена</button>
                        <button type="submit" class="btn btn-primary">Сохранить</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    <script src="/static/scripts/profile.js"></script>
    <#if error??>
        <script>
            window.onload = function () {
                const alert = document.getElementById('errorAlert');
                alert.classList.add('show');
                setTimeout(function () {
                    alert.remove()
                }, 5000);
            };
        </script>
    </#if>
</@layout.layout>