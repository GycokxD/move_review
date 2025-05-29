<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as main>
<@main.layout>
    <div class="container mt-5">
        <div class="card">
            <div class="card-header bg-primary text-white">
                <h2><@spring.message "reset.title"/></h2>
            </div>
            <div class="card-body">
                <#if error??>
                    <div class="alert alert-danger">${error}</div>
                </#if>

                <form action="/web/auth/reset_password" method="post">
                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">

                    <div class="form-group mb-3">
                        <label><@spring.message "reset.token"/></label>
                        <input type="text" name="token" class="form-control form-control-lg"
                               placeholder="Введите полученный токен" required>
                    </div>

                    <div class="form-group mb-3">
                        <label><@spring.message "reset.email"/></label>
                        <input type="email" name="email" class="form-control form-control-lg"
                               placeholder="Ваш email" required>
                    </div>

                    <div class="form-group mb-3">
                        <label><@spring.message "reset.password"/></label>
                        <input type="password" name="password" class="form-control form-control-lg"
                               placeholder="Новый пароль" required>
                    </div>

                    <button type="submit" class="btn btn-primary btn-lg w-100">
                        <@spring.message "reset.submit"/>
                    </button>
                </form>
            </div>
        </div>
    </div>
</@main.layout>