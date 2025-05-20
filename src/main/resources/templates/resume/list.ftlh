<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Список резюме" "resumes">
    <div class="card shadow-lg border-0 animate__animated animate__fadeIn">
        <div class="card-body p-5">
            <h2 class="display-5 fw-bold text-primary mb-4"><@spring.message "resumes.list.title"/></h2>

            <#if userType == "APPLICANT">
                <a href="/web/resumes/create" class="btn btn-primary btn-lg mb-4 shadow-sm animate__animated animate__fadeInUp">
                    <i class="bi bi-plus-circle me-2"></i> <@spring.message "resumes.create.new"/>
                </a>
            </#if>

            <#if resumes?? && resumes?size gt 0>
                <div class="resume-list">
                    <#list resumes as resume>
                        <div class="resume-item shadow-sm p-4 mb-3 rounded animate__animated animate__fadeInUp">
                            <div class="row align-items-center">
                                <div class="col-md-8">
                                    <h3 class="h4 fw-bold text-primary">${resume.name}</h3>
                                    <p class="mb-1"><strong><@spring.message "resume.salary"/>:</strong> ${resume.salary}</p>
                                    <p>
                                        <strong><@spring.message "resume.status"/>:</strong>
                                        <span class="badge bg-${resume.active?then('success','danger')}">
                                            <#if resume.active><@spring.message "resume.active"/><#else><@spring.message "resume.inactive"/></#if>
                                        </span>
                                    </p>
                                </div>
                                <div class="col-md-4 text-end actions">
                                    <#if userType == "APPLICANT">
                                        <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary btn-sm shadow-sm">
                                            <i class="bi bi-pencil me-2"></i> <@spring.message "resume.correcting"/>
                                        </a>
                                    <#elseif userType == "EMPLOYER">
                                        <form action="/web/resumes/${resume.id}/invite" method="post">
                                            <button type="submit" class="btn btn-outline-primary btn-sm shadow-sm">
                                                <i class="bi bi-envelope me-2"></i> <@spring.message "general.invite"/>
                                            </button>
                                        </form>
                                    </#if>
                                </div>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <p class="text-muted lead animate__animated animate__fadeInUp"><@spring.message "resumes.none"/></p>
            </#if>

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