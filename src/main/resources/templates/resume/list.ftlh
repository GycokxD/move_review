<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Список резюме">
    <div class="card">
        <h2><@spring.message "resumes.list.title"/></h2>

        <#if userType == "APPLICANT">
            <a href="/web/resumes/create" class="btn btn-primary"><@spring.message "resumes.create.new"/></a>
        </#if>

        <#if resumes?? && resumes?size gt 0>
            <div class="resume-list">
                <#list resumes as resume>
                    <div class="resume-item">
                        <div>
                            <h3>${resume.name}</h3>
                            <p><@spring.message "resume.salary"/>${resume.salary}</p>
                            <p><@spring.message "resume.status"/><#if resume.active><@spring.message "resume.active"/><#else><@spring.message "resume.inactive"/></#if></p>
                        </div>
                        <div class="actions">
                            <#if userType == "APPLICANT">
                                <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary"><@spring.message "resume.correcting"/></a>
                            <#elseif userType == "EMPLOYER">
                                <form action="/web/resumes/${resume.id}/invite" method="post">
                                    <button type="submit" class="btn btn-primary"><@spring.message "general.invite"/></button>
                                </form>
                            </#if>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <p><@spring.message "resumes.none"/></p>
        </#if>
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