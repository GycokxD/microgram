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
    <div class="container py-5">
        <!-- Профиль -->
        <div class="row align-items-center">
            <div class="col-md-4 text-center mb-4 mb-md-0">
                <#if user.avatarUrl??>
                    <img src="/images/${user.avatarUrl}" class="profile-img" alt="Аватар">
                    <#else>
                        <img src="/static/images/gender-neutral-user--v2.png" class="profile-img" alt="Аватар">
                </#if>
                <div>
                    <button class="btn btn-outline-secondary btn-sm mt-3" data-bs-toggle="modal"
                            data-bs-target="#avatarModal">
                        Изменить аватар
                    </button>
                </div>
            </div>
            <div class="col-md-8">
                <h2 class="fw-bold">${user.username}</h2>
                <div class="d-flex gap-4 my-3">
                    <div><strong>54</strong> публикации</div>
                    <div><strong>834</strong> подписчики</div>
                    <div><strong>162</strong> подписки</div>
                </div>
                <div>
                    <p class="mb-0 fw-semibold">${user.fullName}</p>
                    <p>${user.bio!""}</p>
                </div>
            </div>
        </div>

        <hr class="my-5">

        <!-- Галерея -->
        <div class="row g-2">
            <div class="col-4">
                <img src="prikolnaya-avatarka-dlya-patsanov.jpg" class="gallery-img" alt="Пост 1" data-bs-toggle="modal"
                     data-bs-target="#postModal" data-img="prikolnaya-avatarka-dlya-patsanov.jpg"
                     data-caption="Описание публикации 1">
            </div>
            <div class="col-4">
                <img src="prikolnaya-avatarka-dlya-patsanov.jpg" class="gallery-img" alt="Пост 2" data-bs-toggle="modal"
                     data-bs-target="#postModal" data-img="prikolnaya-avatarka-dlya-patsanov.jpg"
                     data-caption="Описание публикации 2">
            </div>
            <div class="col-4">
                <img src="prikolnaya-avatarka-dlya-patsanov.jpg" class="gallery-img" alt="Пост 3" data-bs-toggle="modal"
                     data-bs-target="#postModal" data-img="prikolnaya-avatarka-dlya-patsanov.jpg"
                     data-caption="Описание публикации 3">
            </div>
        </div>
    </div>

    <div class="modal fade" id="postModal" tabindex="-1" aria-labelledby="postModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered modal-lg">
            <div class="modal-content">
                <div class="modal-body p-0 d-flex flex-column flex-md-row">
                    <div class="col-md-8">
                        <img id="modalImage" src="" class="w-100 h-100" style="object-fit: cover;"
                             alt="Просмотр изображения">
                    </div>
                    <div class="col-md-4 p-3">
                        <p id="modalCaption" class="mb-0">Здесь будет описание публикации</p>
                    </div>
                </div>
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
    <script>
        const modal = document.getElementById('postModal');
        const modalImage = document.getElementById('modalImage');
        const modalCaption = document.getElementById('modalCaption');

        modal.addEventListener('show.bs.modal', event => {
            const trigger = event.relatedTarget;
            const imgSrc = trigger.getAttribute('data-img');
            const caption = trigger.getAttribute('data-caption');
            modalImage.src = imgSrc;
            modalCaption.textContent = caption;
        });
    </script>
</@layout.layout>