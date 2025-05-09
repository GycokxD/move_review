<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "login.title">
    <div class="card">
        <h2><@spring.message "login.title"/></h2>

        <#if error??>
            <div class="alert alert-danger">
                <@spring.message "login.error"/>
            </div>
        </#if>

        <form action="/auth/login" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="form-group">
                <label for="username"><@spring.message "login.email"/></label>
                <input type="email" id="username" name="username" class="form-control"
                       placeholder="<@spring.message "login.email.placeholder"/>" required>
            </div>

            <div class="form-group">
                <label for="password"><@spring.message "login.password"/></label>
                <input type="password" id="password" name="password" class="form-control"
                       placeholder="<@spring.message "login.password.placeholder"/>" required>
            </div>

            <button type="submit" class="btn btn-primary"><@spring.message "login.submit"/></button>

            <div class="mt-3">
                <p><@spring.message "login.register.prompt"/>
                    <a href="/web/auth/register"><@spring.message "login.register.link"/></a></p>
            </div>
        </form>
        <a href="/web/auth/forgot_password"><@spring.message "password.forgot.link"/></a>
    </div>
</@layout.layout>
