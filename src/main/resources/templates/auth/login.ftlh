<#import "../layout.ftlh" as layout>
<@layout.layout "Вход в систему">
    <div class="card">
        <h2>Вход в систему</h2>

        <#if error??>
            <div class="alert alert-danger">
                Неверный email или пароль
            </div>
        </#if>

        <form action="/auth/login" method="post">
            <div class="form-group">
                <label for="username">Email:</label>
                <input type="email" id="username" name="username" class="form-control"
                       placeholder="Введите ваш email" required autofocus>
            </div>

            <div class="form-group">
                <label for="password">Пароль:</label>
                <input type="password" id="password" name="password" class="form-control"
                       placeholder="Введите пароль" required>
            </div>

            <div class="form-group">
                <label>
                    <input type="checkbox" name="remember-me"> Запомнить меня
                </label>
            </div>

            <button type="submit" class="btn btn-primary">Войти</button>

            <div class="mt-3">
                <p>Ещё нет аккаунта? <a href="/web/auth/register">Зарегистрироваться</a></p>
                <p><a href="/web/auth/forgot-password">Забыли пароль?</a></p>
            </div>
        </form>
    </div>

    <style>
        .alert-danger {
            color: #721c24;
            background-color: #f8d7da;
            border-color: #f5c6cb;
            padding: 10px;
            margin-bottom: 15px;
            border-radius: 4px;
        }
        .mt-3 {
            margin-top: 15px;
        }
    </style>
</@layout.layout>