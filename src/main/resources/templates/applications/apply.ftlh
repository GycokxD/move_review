<#import "/spring.ftl" as spring>
<@layout.layout "apply.title">
    <div class="card">
        <h2><@spring.message "apply.title"/></h2>
        <form action="/web/applications/apply" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <input type="hidden" name="vacancyId" value="${vacancyId}">

            <div class="form-group">
                <label><@spring.message "apply.select_resume"/></label>
                <#list resumes as resume>
                    <div class="form-check">
                        <input class="form-check-input" type="radio"
                               name="resumeId" value="${resume.id}" required>
                        <label class="form-check-label">
                            ${resume.name}
                        </label>
                    </div>
                </#list>
            </div>

            <button type="submit" class="btn btn-primary mt-3"><@spring.message "apply.submit"/></button>
            <a href="/web/vacancies" class="btn btn-secondary mt-3"><@spring.message "general.cancel"/></a>
        </form>
    </div>
</@layout.layout>