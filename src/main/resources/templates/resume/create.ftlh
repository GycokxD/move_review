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

        <form action="/web/resumes/create" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="form-group">
                <label for="name"><@spring.message "resume.name"/></label>
                <input type="text" id="name" name="name"
                       class="form-control" required
                       value="${resumeRequest.name!''}">
            </div>

            <div class="form-group">
                <label for="categoryId"><@spring.message "resume.category"/></label>
                <select id="categoryId" name="categoryId"
                        class="form-control" required>
                    <option value=""><@spring.message "resume.category.choice"/></option>
                    <#list categories as category>
                        <option value="${category.id}"
                            ${(resumeRequest.categoryId?? && resumeRequest.categoryId == category.id)?then('selected','')}>
                            ${category.name}
                        </option>
                    </#list>
                </select>
            </div>

            <div class="form-group">
                <label for="salary"><@spring.message "resume.salary"/></label>
                <input type="number" id="salary" name="salary"
                       class="form-control" required
                       min="0" value="${resumeRequest.salary!''}">
            </div>

            <div class="form-group">
                <label><@spring.message "resume.status"/></label>
                <div>
                    <label>
                        <input type="radio" name="active" value="true" required
                               ${(resumeRequest.active?? && resumeRequest.active)?then('checked','')}>
                        <@spring.message "resume.active"/>
                    </label>
                    <label>
                        <input type="radio" name="active" value="false"
                               ${(resumeRequest.active?? && !resumeRequest.active)?then('checked','')}>
                        <@spring.message "resume.inactive"/>
                    </label>
                </div>
            </div>

            <h3><@spring.message "resume.education"/></h3>
            <div class="form-group">
                <input type="text" name="education[0].institution"
                       class="form-control" placeholder="<@spring.message "resume.education.institution"/>"
                       value="${(resumeRequest.education[0].institution)!''}">
            </div>

            <h3><@spring.message "resume.workExperience"/></h3>
            <div class="form-group">
                <input type="text" name="workExperience[0].companyName"
                       class="form-control" placeholder="<@spring.message "resume.workExperience.companyName"/>"
                       value="${(resumeRequest.workExperience[0].companyName)!''}">
            </div>
            <div class="form-group">
                <input type="number" name="workExperience[0].years"
                       class="form-control" placeholder="<@spring.message "resume.workExperience.years"/>"
                       min="0" required
                       value="${(resumeRequest.workExperience[0].years)!''}">
            </div>
            <div class="form-group">
                <input type="text" name="workExperience[0].position"
                      class="form-control" placeholder="<@spring.message "resume.workExperience.position"/>"
                      required value="${(resumeRequest.workExperience[0].position)!''}">
            </div>

            <button type="submit" class="btn btn-primary"><@spring.message "resume.create.button"/><@spring.message "general.save"/></button>
        </form>
    </div>
</@layout.layout>