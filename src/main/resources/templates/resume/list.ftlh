<#import "../layout.ftlh" as layout>
<@layout.layout "Список резюме">
    <div class="card">
        <h2>Список резюме</h2>

        <#if userType == "APPLICANT">
            <a href="/web/resumes/create" class="btn btn-primary">Создать новое резюме</a>
        </#if>

        <#if resumes?? && resumes?size gt 0>
            <div class="resume-list">
                <#list resumes as resume>
                    <div class="resume-item">
                        <div>
                            <h3>${resume.name}</h3>
                            <p>Зарплата: ${resume.salary}</p>
                            <p>Статус: <#if resume.active>Активно<#else>Неактивно</#if></p>
                        </div>
                        <div class="actions">
                            <#if userType == "APPLICANT">
                                <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary">Редактировать</a>
                                <form action="/web/resumes/${resume.id}/delete" method="post">
                                    <button type="submit" class="btn btn-danger">Удалить</button>
                                </form>
                            <#elseif userType == "EMPLOYER">
                                <form action="/web/resumes/${resume.id}/invite" method="post">
                                    <button type="submit" class="btn btn-primary">Пригласить</button>
                                </form>
                            </#if>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <p>Резюме не найдены</p>
        </#if>
    </div>
</@layout.layout>