<#import "/spring.ftl" as spring>
<#import "layout.ftlh" as layout>
<@layout.layout "Главная страница">
    <div class="card">
        <h1><@spring.message "home.title"/></h1>
        <p><@spring.message "home.text"/></p>
        <div class="action-buttons">
            <a href="/web/auth/login" class="btn btn-primary"><@spring.message "home.login"/></a>
            <a href="/web/auth/register" class="btn btn-primary"><@spring.message "home.register"/></a>
        </div>
    </div>
</@layout.layout>