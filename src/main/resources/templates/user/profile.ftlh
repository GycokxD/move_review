<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Личный кабинет">
    <div class="card">
        <h2><@spring.message "profile.title"/><#if userType == "APPLICANT"><@spring.message "user.type.applicant"/><#else><@spring.message "user.type.employer"/></#if></h2>

        <div class="user-info">
        <#if user.avatar??>
             <img src="/images/avatars/${user.avatar}"
                 alt="<@spring.message "profile.avatar.alt"/>"
                 style="width: 150px; height: 150px; border-radius: 50%;">
        </#if>
            <h3>${user.name!""} ${user.surname!""}</h3>
            <#if user.age??>
                <p><@spring.message "profile.age"/>${user.age}</p>
            </#if>
            <p><@spring.message "profile.email"/>${user.email!""}</p>
            <p><@spring.message "profile.phone"/>${user.phoneNumber!""}</p>
        </div>
            <a href="/web/user/edit" class="btn btn-primary w-30"><@spring.message "profile.edit.button"/></a>
        <dl></dl>

        <#if userType == "APPLICANT">
            <div class="actions">
                <a href="/web/resumes/create" class="btn btn-primary"><@spring.message "resumes.create.new"/></a>
            </div>

            <h3><@spring.message "resumes.my"/></h3>
            <#if resumes?? && resumes?size gt 0>
                <div class="resume-list">
                    <#list resumes as resume>
                        <div class="resume-item">
                            <div>
                                <h4>${resume.name!""}</h4>
                                <p><@spring.message "resume.salary"/>${resume.salary!""}</p>
                                <p><@spring.message "resume.status"/><#if resume.active><@spring.message "resume.active"/><#else><@spring.message "resume.inactive"/></#if></p>
                            </div>
                            <div class="actions">
                                <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary"><@spring.message "general.correct"/></a>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <p><@spring.message "resumes.none.my"/></p>
            </#if>
        <#else>
            <div class="actions">
                <a href="/web/vacancies/create" class="btn btn-primary"><@spring.message "vacancies.create.new"/></a>
            </div>

            <h3><@spring.message "vacancies.my"/></h3>
            <#if vacancies?? && vacancies?size gt 0>
                <div class="vacancy-list">
                    <#list vacancies as vacancy>
                        <div class="vacancy-item">
                            <div>
                                <h4>${vacancy.name!""}</h4>
                                <p>${vacancy.description!""}</p>
                                <p><@spring.message "vacancies.salary"/> ${vacancy.salary!""}</p>
                                <p><@spring.message "vacancies.experience.from"/>${vacancy.expFrom!""} <@spring.message "vacancies.experience.to"/> ${vacancy.expTo!""}</p>
                            </div>
                            <div class="actions">
                                <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary"><@spring.message "general.correct"/></a>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <p>У<@spring.message "vacancies.none.my"/></p>
            </#if>
        </#if>
    </div>
</@layout.layout>