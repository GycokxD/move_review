<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as main>
<@maim.layout>
    <div class="alert alert-danger">
        <h2><@spring.message "reset.title"/></h2>
        <#if error??>
            <b class="text-danger">${error}</b>
        </#if>
    </div>

    <div class="card">
                <form action="/web/auth/reset_password" method="post">
                    <#if _csrf??>
                        <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                               value="${(_csrf.token)!'csrf-token'}"/>
                    </#if>
                    <input type="hidden" name="token" value="${token!}">
                    <input type="password" name="password" class="form-control"
                           placeholder="<@spring.message "reset.password.placeholder"/>" required autofocus/>
                    <p class="text-center">
                        <button type="submit" class="btn btn-primary"><@spring.message "reset.submit"/></button>
                    </p>
                </form>
    </div>
</@maim.layout>