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

        <form id="resumeForm" action="/web/resumes/create" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

            <div class="form-group">
                <label for="name"><@spring.message "resume.name"/></label>
                <input type="text" id="name" name="name" class="form-control" required
                       value="${resumeRequest.name!''}">
            </div>

            <div class="form-group">
                <label for="categoryId"><@spring.message "resume.category"/></label>
                <select id="categoryId" name="categoryId" class="form-control" required>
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
                <input type="number" id="salary" name="salary" class="form-control" required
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
            <div id="educationContainer">
                <div class="education-entry form-group">
                    <label><@spring.message "resume.education.institution"/></label>
                    <input type="text" name="education[0].institution" class="form-control"
                           placeholder="<@spring.message "resume.education.institution"/>"
                           value="${(resumeRequest.education[0].institution)!''}">
                    <label><@spring.message "resume.education.program"/></label>
                    <input type="text" name="education[0].program" class="form-control"
                           placeholder="<@spring.message "resume.education.program"/>"
                           value="${(resumeRequest.education[0].program)!''}">
                    <label><@spring.message "resume.education.degree"/></label>
                    <input type="text" name="education[0].degree" class="form-control"
                           placeholder="<@spring.message "resume.education.degree"/>"
                           value="${(resumeRequest.education[0].degree)!''}">
                    <label><@spring.message "resume.education.startDate"/></label>
                    <input type="date" name="education[0].startDate" class="form-control"
                           value="${(resumeRequest.education[0].startDate)!''}">
                    <label><@spring.message "resume.education.endDate"/></label>
                    <input type="date" name="education[0].endDate" class="form-control"
                           value="${(resumeRequest.education[0].endDate)!''}">
                    <button type="button" class="btn btn-danger remove-education mt-2"><@spring.message "general.remove"/></button>
                </div>
            </div>
            <button type="button" id="addEducation" class="btn btn-secondary mt-2"><@spring.message "resume.education.add"/></button>

            <h3><@spring.message "resume.workExperience"/></h3>
            <div id="workExperienceContainer">
                <div class="work-experience-entry form-group">
                    <label><@spring.message "resume.workExperience.companyName"/></label>
                    <input type="text" name="workExperience[0].companyName" class="form-control"
                           placeholder="<@spring.message "resume.workExperience.companyName"/>"
                           value="${(resumeRequest.workExperience[0].companyName)!''}">
                    <label><@spring.message "resume.workExperience.position"/></label>
                    <input type="text" name="workExperience[0].position" class="form-control"
                           placeholder="<@spring.message "resume.workExperience.position"/>"
                           value="${(resumeRequest.workExperience[0].position)!''}">
                    <label><@spring.message "resume.workExperience.years"/></label>
                    <input type="number" name="workExperience[0].years" class="form-control"
                           placeholder="<@spring.message "resume.workExperience.years"/>"
                           min="0" value="${(resumeRequest.workExperience[0].years)!''}">
                    <label><@spring.message "resume.workExperience.responsibilities"/></label>
                    <textarea name="workExperience[0].responsibilities" class="form-control"
                              placeholder="<@spring.message "resume.workExperience.responsibilities"/>">${(resumeRequest.workExperience[0].responsibilities)!''}</textarea>
                    <button type="button" class="btn btn-danger remove-work-experience mt-2"><@spring.message "general.remove"/></button>
                </div>
            </div>
            <button type="button" id="addWorkExperience" class="btn btn-secondary mt-2"><@spring.message "resume.workExperience.add"/></button>
            <dl></dl>

            <button type="submit" class="btn btn-primary mt-4"><@spring.message "general.save"/></button>
        </form>
    </div>

    <script>
        const messages = {
            educationInstitution: "<@spring.message "resume.education.institution"/>",
            educationProgram: "<@spring.message "resume.education.program"/>",
            educationDegree: "<@spring.message "resume.education.degree"/>",
            educationStartDate: "<@spring.message "resume.education.startDate"/>",
            educationEndDate: "<@spring.message "resume.education.endDate"/>",
            workExperienceCompanyName: "<@spring.message "resume.workExperience.companyName"/>",
            workExperiencePosition: "<@spring.message "resume.workExperience.position"/>",
            workExperienceYears: "<@spring.message "resume.workExperience.years"/>",
            workExperienceResponsibilities: "<@spring.message "resume.workExperience.responsibilities"/>",
            generalRemove: "<@spring.message "general.remove"/>"
        };
    </script>

    <script src="/js/resumeForm.js"></script>
</@layout.layout>