<#import "../layout.ftlh" as layout>
<@layout.layout "Вход в систему">
    <div class="card">
        <h2>Вход в систему</h2>

        <form action="/auth/login" method="post">
            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" class="form-control" required>
            </div>

            <div class="form-group">
                <label for="password">Пароль:</label>
                <input type="password" id="password" name="password" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary">Войти</button>
            <a href="/auth/register" class="btn">Регистрация</a>
        </form>
    </div>
</@layout.layout>