<#import "../layout.ftlh" as layout>
<@layout.layout "Отклик на вакансию">
    <div class="card">
        <h2>Отклик на вакансию</h2>
        <form action="/web/applications/apply" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <input type="hidden" name="vacancyId" value="${vacancyId}">

            <div class="form-group">
                <label>Выберите ваше резюме:</label>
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

            <button type="submit" class="btn btn-primary mt-3">Отправить отклик</button>
            <a href="/web/vacancies" class="btn btn-secondary mt-3">Отмена</a>
        </form>
    </div>
</@layout.layout>