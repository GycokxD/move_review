<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as main>
<@main.layout>
    <div class="container mt-5">
        <div class="card">
            <div class="card-header bg-primary text-white">
                <h2><@spring.message "reset.token.title"/></h2>
            </div>
            <div class="card-body">
                <div class="alert alert-info">
                    <h4><@spring.message "reset.token.message"/></h4>
                    <div class="token-display bg-light p-3 my-3 text-center">
                        <h1 class="text-monospace">${generatedToken}</h1>
                    </div>
                </div>

                <form action="/web/auth/reset_password" method="get">
                    <input type="hidden" name="email" value="${email}">
                    <button type="submit" class="btn btn-success btn-lg">
                        <@spring.message "reset.token.continue"/>
                    </button>
                </form>
            </div>
        </div>
    </div>
</@main.layout>