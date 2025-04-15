<#import "../layout.ftlh" as layout>
<@layout.layout "Редактирование профиля">
    <div class="card">
        <h2>Редактирование профиля</h2>

        <#if error??>
            <div class="alert alert-danger">${error}</div>
        </#if>
        <#if success??>
            <div class="alert alert-success">${success}</div>
        </#if>

        <form action="/web/user/edit" method="post" enctype="multipart/form-data">
            <div class="form-group">
                            <label>Аватар профиля:</label>
                            <#if user.avatar??>
                                <div class="current-avatar">
                                    <img src="/avatars/${user.avatar}"
                                         alt="Текущий аватар"
                                         style="max-width: 200px; display: block; margin: 10px 0;">
                                </div>
                            </#if>
                            <input type="file" name="avatarFile" accept="image/png, image/jpeg">
                            <small class="form-text text-muted">
                                Максимальный размер файла: 5MB. Допустимые форматы: JPEG, PNG
                            </small>
                        </div>

            <div class="form-group">
                <label for="name">Имя:</label>
                <input type="text" id="name" name="name"
                       value="${user.name!''}" required>
            </div>

            <div class="form-group">
                <label for="surname">Фамилия:</label>
                <input type="text" id="surname" name="surname"
                       value="${user.surname!''}">
            </div>

            <div class="form-group">
                <label for="age">Возраст:</label>
                <input type="text" id="age" name="age"
                       value="${user.age!''}">
            </div>

            <div class="form-group">
                <label for="phoneNumber">Номер телефона:</label>
                <input type="text" id="phoneNumber" name="phoneNumber"
                       value="${user.phoneNumber!''}">
            </div>

            <button type="submit" class="btn btn-primary">Сохранить</button>
        </form>
    </div>
</@layout.layout>