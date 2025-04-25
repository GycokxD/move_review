<#import "../layout.ftlh" as layout>
<@layout.layout "Список вакансий">
    <div class="card">
        <h2>Список вакансий</h2>

        <#if userType == "EMPLOYER">
            <a href="/web/vacancies/create" class="btn btn-primary">Создать новую вакансию</a>
        </#if>

       <form action="/web/vacancies" method="get">
           <div class="form-group">
               <label for="sort">Сортировка по:</label>
               <select id="sort" name="sort" class="form-control" onchange="this.form.submit()">
                   <option value="date" <#if sort == 'date'>selected</#if>>Дате публикации</option>
                   <option value="responses" <#if sort == 'responses'>selected</#if>>Количество откликов</option>
               </select>
           </div>
       </form>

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
                            <a href="/web/applications/apply/${vacancy.id}" class="btn btn-sm btn-outline-primary">Откликнуться</a>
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