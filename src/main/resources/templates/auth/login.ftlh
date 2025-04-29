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
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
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

            <button type="submit" class="btn btn-primary">Войти</button>

            <div class="mt-3">
                <p>Ещё нет аккаунта? <a href="/web/auth/register">Зарегистрироваться</a></p>
            </div>
        </form>
        <a href="/web/auth/forgot_password">Забыли пароль?</a>
    </div>
</@layout.layout>