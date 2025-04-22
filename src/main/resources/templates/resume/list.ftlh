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
        <#if totalPages gt 1>
        <div class="pagination">
            <#if currentPage gt 1>
                <a href="?page=${currentPage - 1}" class="page-link">Предыдущая</a>
            </#if>

            <#list 1..totalPages as p>
                <a href="?page=${p}" class="page-link ${(p == currentPage)?then('active','')}">${p}</a>
            </#list>

            <#if currentPage lt totalPages>
                <a href="?page=${currentPage + 1}" class="page-link">Следующая</a>
            </#if>
        </div>
        </#if>
    </div>
</@layout.layout>