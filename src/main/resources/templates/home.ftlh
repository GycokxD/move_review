<#import "layout.ftlh" as layout>
<@layout.layout "Главная страница">
    <div class="card">
        <h1>Добро пожаловать на JobPortal!</h1>
        <p>Здесь вы можете найти вакансии и создать резюме.</p>
        <div class="action-buttons">
            <a href="/web/auth/login" class="btn btn-primary">Войти</a>
            <a href="/web/auth/register" class="btn btn-primary">Зарегистрироваться</a>
        </div>
    </div>
</@layout.layout>