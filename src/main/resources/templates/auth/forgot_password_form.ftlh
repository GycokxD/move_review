<#import "../layout.ftlh" as main>
<@main.layout>
    <h2>Forgot Password</h2>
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
                                <p>We will be sending a reset password link to your email.</p>
                            </div>
                            <div>
                                <p>
                                    <input type="email" name="email" class="form-control" placeholder="Enter your e-mail" required autofocus/>
                                </p>
                                <p class="text-center">
                                    <input type="submit" value="Send" class="btn btn-primary" />
                                </p>
                            </div>
                        </div>
                    </form>
        </div>
</@main.layout>