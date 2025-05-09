<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Список вакансий">
    <div class="card">
        <h2><@spring.message "vacancies.list.title"/></h2>

        <#if userType == "EMPLOYER">
            <a href="/web/vacancies/create" class="btn btn-primary"><@spring.message "vacancies.create.new"/></a>
        </#if>

       <form action="/web/vacancies" method="get">
           <div class="form-group">
               <label for="sort"><@spring.message "vacancies.sort.by"/></label>
               <select id="sort" name="sort" class="form-control" onchange="this.form.submit()">
                   <option value="date" <#if sort == 'date'>selected</#if>><@spring.message "vacancies.sort.date"/></option>
                   <option value="responses" <#if sort == 'responses'>selected</#if>><@spring.message "vacancies.sort.responses"/></option>
               </select>
           </div>
       </form>

        <div class="vacancy-list">
            <#list vacancies as vacancy>
                <div class="vacancy-item">
                    <div>
                        <h3>${vacancy.name}</h3>
                        <p>${vacancy.description}</p>
                        <p><@spring.message "vacancies.salary"/> ${vacancy.salary}</p>
                        <p><@spring.message "vacancies.experience.from"/>${vacancy.expFrom} <@spring.message "vacancies.experience.to"/>${vacancy.expTo}</p>
                    </div>
                    <div class="actions">
                        <#if userType == "EMPLOYER">
                            <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary"><@spring.message "general.edit"/></a>
                        <#elseif userType == "APPLICANT">
                            <a href="/web/applications/apply/${vacancy.id}" class="btn btn-sm btn-outline-primary"><@spring.message "general.apply"/></a>
                        </#if>
                    </div>
                </div>
            </#list>
        </div>
        <#if totalPages gt 1>
        <div class="pagination">
            <#if currentPage gt 1>
                <a href="?page=${currentPage - 1}" class="page-link"><@spring.message "pagination.previous"/></a>
            </#if>

            <#list 1..totalPages as p>
                <a href="?page=${p}" class="page-link ${(p == currentPage)?then('active','')}">${p}</a>
            </#list>

            <#if currentPage lt totalPages>
                <a href="?page=${currentPage + 1}" class="page-link"><@spring.message "pagination.next"/></a>
            </#if>
        </div>
        </#if>
    </div>
</@layout.layout>