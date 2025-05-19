<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Создание резюме">
    <div class="card">
        <h2><@spring.message "resume.create.title"/></h2>
        <#if errors??>
            <div class="alert alert-danger">
                <#list errors as error>
                    <div>${error.defaultMessage}</div>
                </#list>
            </div>
        </#if>

        <#if success??>
            <div class="alert alert-success">${success}</div>
        </#if>
        <#if error??>
            <div class="alert alert-danger">${error}</div>
        </#if>

        <form action="/web/resumes/create" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

            <div class="form-group">
                <label for="name"><@spring.message "resume.name"/></label>
                <input type="text" id="name" name="name"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('name'))?then('is-invalid','')}"
                       value="${(resumeRequest.name)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('name')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('name').defaultMessage}
                    </div>
                </#if>
            </div>

            <div class="form-group">
                <label for="categoryId"><@spring.message "resume.category"/></label>
                <select id="categoryId" name="categoryId"
                        class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('categoryId'))?then('is-invalid','')}">
                    <option value=""><@spring.message "resume.category.choice"/></option>
                    <#list categories as category>
                        <option value="${category.id}"
                                ${(resumeRequest.categoryId?? && resumeRequest.categoryId == category.id)?then('selected','')}>
                            ${category.name}
                        </option>
                    </#list>
                </select>
                <#if bindingResult?? && bindingResult.hasFieldErrors('categoryId')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('categoryId').defaultMessage}
                    </div>
                </#if>
            </div>

            <div class="form-group">
                <label for="salary"><@spring.message "resume.salary"/></label>
                <input type="number" id="salary" name="salary"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('salary'))?then('is-invalid','')}"
                       min="0" value="${(resumeRequest.salary)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('salary')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('salary').defaultMessage}
                    </div>
                </#if>
            </div>

            <div class="form-group">
                <label><@spring.message "resume.status"/></label>
                <div>
                    <label>
                        <input type="radio" name="active" value="true"
                                ${(resumeRequest.active?? && resumeRequest.active)?then('checked','')}>
                        <@spring.message "resume.active"/>
                    </label>
                    <label>
                        <input type="radio" name="active" value="false"
                                ${(resumeRequest.active?? && !resumeRequest.active)?then('checked','')}>
                        <@spring.message "resume.inactive"/>
                    </label>
                </div>
                <#if bindingResult?? && bindingResult.hasFieldErrors('active')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('active').defaultMessage}
                    </div>
                </#if>
            </div>

            <h3><@spring.message "resume.education"/></h3>
            <div class="form-group">
                <label for="education[0].institution">Учреждение</label>
                <input type="text" id="education[0].institution" name="education[0].institution"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('education[0].institution'))?then('is-invalid','')}"
                       value="${(resumeRequest.education[0].institution)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('education[0].institution')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('education[0].institution').defaultMessage}
                    </div>
                </#if>
            </div>
            <#if bindingResult?? && bindingResult.hasFieldErrors('education')>
                <div class="alert alert-danger">
                    ${bindingResult.getFieldError('education').defaultMessage}
                </div>
            </#if>

            <h3><@spring.message "resume.workExperience"/></h3>
            <div class="form-group">
                <label for="workExperience[0].companyName">Компания</label>
                <input type="text" id="workExperience[0].companyName" name="workExperience[0].companyName"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].companyName'))?then('is-invalid','')}"
                       value="${(resumeRequest.workExperience[0].companyName)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].companyName')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('workExperience[0].companyName').defaultMessage}
                    </div>
                </#if>
            </div>
            <div class="form-group">
                <label for="workExperience[0].position">Должность</label>
                <input type="text" id="workExperience[0].position" name="workExperience[0].position"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].position'))?then('is-invalid','')}"
                       value="${(resumeRequest.workExperience[0].position)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].position')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('workExperience[0].position').defaultMessage}
                    </div>
                </#if>
            </div>
            <div class="form-group">
                <label for="workExperience[0].years">Годы</label>
                <input type="number" id="workExperience[0].years" name="workExperience[0].years"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].years'))?then('is-invalid','')}"
                       min="0" value="${(resumeRequest.workExperience[0].years)!''}">
                <#if bindingResult?? && bindingResult.hasFieldErrors('workExperience[0].years')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('workExperience[0].years').defaultMessage}
                    </div>
                </#if>
            </div>
            <#if bindingResult?? && bindingResult.hasFieldErrors('workExperience')>
                <div class="alert alert-danger">
                    ${bindingResult.getFieldError('workExperience').defaultMessage}
                </div>
            </#if>

            <button type="submit" class="btn btn-primary"><@spring.message "resume.create.button"/></button>
        </form>
    </div>
</@layout.layout>