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
                            <form action="/web/vacancies/${vacancy.id}/delete" method="post">
                                <button type="submit" class="btn btn-danger">Удалить</button>
                            </form>
                        <#elseif userType == "APPLICANT">
                            <form action="/web/vacancies/${vacancy.id}/apply" method="post">
                                <button type="submit" class="btn btn-primary">Откликнуться</button>
                            </form>
                        </#if>
                    </div>
                </div>
            </#list>
        </div>
    </div>
</@layout.layout>