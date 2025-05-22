<#import "../layout.ftlh" as layout>
<@layout.layout title="Edit Profile" active="profile">
    <div class="container">
        <div class="card p-4 mx-auto" style="max-width: 500px;">
            <h2 class="mb-4"><i class="bi bi-pencil-square"></i> Edit Profile</h2>
            <form action="/profile/edit" method="post" enctype="multipart/form-data">
                <div class="mb-3">
                    <label for="fullName" class="form-label">Full Name</label>
                    <input type="text" class="form-control" id="fullName" name="fullName" value="${(user.fullName)!''}">
                </div>
                <div class="mb-3">
                    <label for="bio" class="form-label">Bio</label>
                    <textarea class="form-control" id="bio" name="bio" rows="4">${(user.bio)!''}</textarea>
                </div>
                <div class="mb-3">
                    <label for="avatar" class="form-label">Avatar</label>
                    <input type="file" class="form-control" id="avatar" name="avatar">
                    <#if user.avatarUrl??>
                        <img src="${user.avatarUrl}" alt="Current Avatar" class="img-thumbnail mt-2" style="max-width: 100px; border-radius: 50%;">
                    </#if>
                </div>
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary"><i class="bi bi-check2"></i> Save Changes</button>
                    <a href="/profile" class="btn btn-secondary"><i class="bi bi-x"></i> Cancel</a>
                </div>
            </form>
        </div>
    </div>
</@layout.layout>