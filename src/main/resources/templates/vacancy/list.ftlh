<#import "../layout.ftlh" as layout>
<@layout.layout "Список вакансий">
    <div class="card">
        <h2>Список вакансий</h2>

        <#if userType == "EMPLOYER">
            <a href="/web/vacancies/create" class="btn btn-primary">Создать новую вакансию</a>
        </#if>

        <div class="vacancy-list">
            <#list vacancies as vacancy>
                <div class="vacancy-item">
                    <div>
                        <h3>${vacancy.name}</h3>
                        <p>${vacancy.description}</p>
                        <p>Зарплата: ${vacancy.salary}</p>
                        <p>Опыт: от ${vacancy.expFrom} до ${vacancy.expTo} лет</p>
                    </div>
                    <div class="actions">
                        <#if userType == "EMPLOYER">
                            <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary">Редактировать</a>
                        <#elseif userType == "APPLICANT">
                            <form action="/web/vacancies/${vacancy.id}/apply" method="post">
                                <button type="submit" class="btn btn-primary">Откликнуться</button>
                            </form>
                        </#if>
                    </div>
                </div>
            </#list>
        </div>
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