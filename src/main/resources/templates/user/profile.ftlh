<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Личный кабинет" "profile">
    <div class="card shadow-lg border-0 animate__animated animate__fadeIn">
        <div class="card-body p-5">
            <h2 class="display-5 fw-bold text-primary mb-4">
                <@spring.message "profile.title"/>
                <span class="badge bg-primary">
                    <#if userType == "APPLICANT"><@spring.message "user.type.applicant"/><#else><@spring.message "user.type.employer"/></#if>
                </span>
            </h2>

            <div class="user-info text-center mb-5 animate__animated animate__fadeInUp">
                <#if user.avatar??>
                    <img src="/images/avatars/${user.avatar}" alt="<@spring.message "profile.avatar.alt"/>"
                         class="rounded-circle shadow-sm mb-3" style="width: 150px; height: 150px; object-fit: cover;">
                <#else>
                    <div class="avatar-placeholder rounded-circle shadow-sm mb-3">
                        <i class="bi bi-person-fill display-4 text-muted"></i>
                    </div>
                </#if>
                <h3 class="h4 fw-bold text-primary">${user.name!""} ${user.surname!""}</h3>
                <#if user.age??>
                    <p class="text-muted"><strong><@spring.message "profile.age"/>:</strong> ${user.age}</p>
                </#if>
                <p class="text-muted"><strong><@spring.message "profile.email"/>:</strong> ${user.email!""}</p>
                <p class="text-muted"><strong><@spring.message "profile.phone"/>:</strong> ${user.phoneNumber!""}</p>
                <a href="/web/user/edit" class="btn btn-primary btn-lg mt-3 shadow-sm">
                    <i class="bi bi-pencil me-2"></i> <@spring.message "profile.edit.button"/>
                </a>
            </div>

            <#if userType == "APPLICANT">
                <div class="actions mb-4">
                    <a href="/web/resumes/create" class="btn btn-primary btn-lg shadow-sm animate__animated animate__fadeInUp">
                        <i class="bi bi-plus-circle me-2"></i> <@spring.message "resumes.create.new"/>
                    </a>
                </div>

                <h3 class="h4 fw-bold text-primary mb-3"><@spring.message "resumes.my"/></h3>
                <#if resumes?? && resumes?size gt 0>
                    <div class="resume-list">
                        <#list resumes as resume>
                            <div class="resume-item shadow-sm p-4 mb-3 rounded animate__animated animate__fadeInUp">
                                <div class="row align-items-center">
                                    <div class="col-md-8">
                                        <h4 class="h5 fw-bold text-primary">${resume.name!""}</h4>
                                        <p class="mb-1"><strong><@spring.message "resume.salary"/>:</strong> ${resume.salary!""}</p>
                                        <p>
                                            <strong><@spring.message "resume.status"/>:</strong>
                                            <span class="badge bg-${resume.active?then('success','danger')}">
                                                <#if resume.active><@spring.message "resume.active"/><#else><@spring.message "resume.inactive"/></#if>
                                            </span>
                                        </p>
                                    </div>
                                    <div class="col-md-4 text-end actions">
                                        <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary btn-sm shadow-sm">
                                            <i class="bi bi-pencil me-2"></i> <@spring.message "general.correct"/>
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </#list>
                    </div>
                <#else>
                    <p class="text-muted lead animate__animated animate__fadeInUp"><@spring.message "resumes.none.my"/></p>
                </#if>
            <#else>
                <div class="actions mb-4">
                    <a href="/web/vacancies/create" class="btn btn-primary btn-lg shadow-sm animate__animated animate__fadeInUp">
                        <i class="bi bi-plus-circle me-2"></i> <@spring.message "vacancies.create.new"/>
                    </a>
                </div>

                <h3 class="h4 fw-bold text-primary mb-3"><@spring.message "vacancies.my"/></h3>
                <#if vacancies?? && vacancies?size gt 0>
                    <div class="vacancy-list">
                        <#list vacancies as vacancy>
                            <div class="vacancy-item shadow-sm p-4 mb-3 rounded animate__animated animate__fadeInUp">
                                <div class="row align-items-center">
                                    <div class="col-md-8">
                                        <h4 class="h5 fw-bold text-primary">${vacancy.name!""}</h4>
                                        <p class="text-muted">${vacancy.description!""}</p>
                                        <p class="mb-1"><strong><@spring.message "vacancies.salary"/>:</strong> ${vacancy.salary!""}</p>
                                        <p><strong><@spring.message "vacancies.experience.from"/>:</strong> ${vacancy.expFrom!""} <strong><@spring.message "vacancies.experience.to"/>:</strong> ${vacancy.expTo!""}</p>
                                    </div>
                                    <div class="col-md-4 text-end actions">
                                        <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary btn-sm shadow-sm">
                                            <i class="bi bi-pencil me-2"></i> <@spring.message "general.correct"/>
                                        </a>
                                    </div>
                                </div>
                            </div>
                        </#list>
                    </div>
                <#else>
                    <p class="text-muted lead animate__animated animate__fadeInUp"><@spring.message "vacancies.none.my"/></p>
                </#if>
            </#if>
        </div>
    </div>
</@layout.layout>