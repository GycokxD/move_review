<#import "../layout.ftlh" as layout>
<@layout.layout "Список вакансий">
    <div class="card">
        <h2>Список вакансий</h2>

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
                        <a href="#" class="btn btn-primary">Откликнуться</a>
                    </div>
                </div>
            </#list>
        </div>
    </div>
</@layout.layout>