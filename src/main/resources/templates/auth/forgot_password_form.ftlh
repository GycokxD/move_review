<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as main>
<@main.layout>
    <h2><@spring.message "password.forgot.title"/></h2>
    <#if error??>
        <b class="text-danger text-center">${error}</b>
    </#if>
    <#if message??>
        <b class="text-warning text-center">${message}</b>
    </#if>
    <div class="card">
        <form action="/web/auth/forgot_password" method="post">
            <#if _csrf??>
                <input type="hidden" name="${(_csrf.parameterName)!'csrf-param-name'}"
                       value="${(_csrf.token)!'csrf-token'}"/>
            </#if>
            <div class="form-group">
                <div>
                    <p><@spring.message "password.reset.message"/></p>
                </div>
                <div>
                    <p>
                        <input type="email" name="email" class="form-control"
                               placeholder="<@spring.message "password.email.placeholder"/>" required/>
                    </p>
                    <p class="text-center">
                        <input type="submit" value="<@spring.message "general.send"/>" class="btn btn-primary" />
                    </p>
                </div>
            </div>
        </form>
    </div>
</@main.layout>