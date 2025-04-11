<#import "../layout.ftlh" as layout>
<@layout.layout "Редактирование профиля">
    <div class="card">
        <h2>Редактирование профиля</h2>

        <form action="/api/users/${user.id}" method="post">
            <div class="form-group">
                <label for="name">Имя:</label>
                <input type="text" id="name" name="name" class="form-control" value="${user.name!}" required>
            </div>

            <div class="form-group">
                <label for="surname">Фамилия:</label>
                <input type="text" id="surname" name="surname" class="form-control" value="${user.surname!}">
            </div>

            <div class="form-group">
                <label for="age">Возраст:</label>
                <input type="number" id="age" name="age" class="form-control" value="${user.age!}">
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" class="form-control" value="${user.email!}" required>
            </div>

            <div class="form-group">
                <label for="phone">Телефон:</label>
                <input type="tel" id="phone" name="phoneNumber" class="form-control" value="${user.phoneNumber!}">
            </div>

            <div class="form-group">
                <label for="avatar">Аватар (URL):</label>
                <input type="url" id="avatar" name="avatar" class="form-control" value="${user.avatar!}">
            </div>

            <button type="submit" class="btn btn-primary">Сохранить</button>
        </form>
    </div>
</@layout.layout>