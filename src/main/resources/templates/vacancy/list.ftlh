<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Список вакансий" "vacancies">
    <div class="card shadow-lg border-0 animate__animated animate__fadeIn">
        <div class="card-body p-5">
            <h2 class="display-5 fw-bold text-primary mb-4"><@spring.message "vacancies.list.title"/></h2>

            <#if userType == "EMPLOYER">
                <a href="/web/vacancies/create" class="btn btn-primary btn-lg mb-4 shadow-sm animate__animated animate__fadeInUp">
                    <i class="bi bi-plus-circle me-2"></i> <@spring.message "vacancies.create.new"/>
                </a>
            </#if>

            <form action="/web/vacancies" method="get" class="mb-4">
                <div class="row align-items-center">
                    <div class="col-md-3">
                        <label for="sort" class="form-label fw-bold"><@spring.message "vacancies.sort.by"/></label>
                    </div>
                    <div class="col-md-4">
                        <select id="sort" name="sort" class="form-select" onchange="this.form.submit()">
                            <option value="date" <#if sort == 'date'>selected</#if>><@spring.message "vacancies.sort.date"/></option>
                            <option value="responses" <#if sort == 'responses'>selected</#if>><@spring.message "vacancies.sort.responses"/></option>
                        </select>
                    </div>
                </div>
            </form>

            <div class="vacancy-list">
                <#list vacancies as vacancy>
                    <div class="vacancy-item shadow-sm p-4 mb-3 rounded animate__animated animate__fadeInUp">
                        <div class="row align-items-center">
                            <div class="col-md-8">
                                <h3 class="h4 fw-bold text-primary">${vacancy.name}</h3>
                                <p class="text-muted">${vacancy.description}</p>
                                <p class="mb-1"><strong><@spring.message "vacancies.salary"/>:</strong> ${vacancy.salary}</p>
                                <p><strong><@spring.message "vacancies.experience.from"/></strong> ${vacancy.expFrom} <strong><@spring.message "vacancies.experience.to"/></strong> ${vacancy.expTo}</p>
                            </div>
                            <div class="col-md-4 text-end actions">
                                <#if userType == "EMPLOYER">
                                    <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary btn-sm shadow-sm">
                                        <i class="bi bi-pencil me-2"></i> <@spring.message "general.edit"/>
                                    </a>
                                <#elseif userType == "APPLICANT">
                                    <a href="/web/applications/apply/${vacancy.id}" class="btn btn-outline-primary btn-sm shadow-sm">
                                        <i class="bi bi-check-circle me-2"></i> <@spring.message "general.apply"/>
                                    </a>
                                </#if>
                            </div>
                        </div>
                    </div>
                </#list>
            </div>

            <#if totalPages gt 1>
                <div class="pagination mt-4 justify-content-center">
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
    </div>
</@layout.layout>