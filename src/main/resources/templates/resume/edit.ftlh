<#import "../layout.ftlh" as layout>
<@layout.layout "Редактирование резюме">
    <div class="card">
        <h2>Редактирование резюме</h2>

        <#if errors??>
            <div class="alert alert-danger">
                <#list errors as error>
                    <div>${error.defaultMessage}</div>
                </#list>
            </div>
        </#if>

        <form action="/web/resumes/${resume.id}/edit" method="post">
            <input type="hidden" name="_method" value="PUT">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

            <div class="form-group">
                <label for="name">Название:</label>
                <input type="text" id="name" name="name"
                       class="form-control" value="${resume.name!''}" required>
            </div>

            <div class="form-group">
                <label for="categoryId">Категория:</label>
                <select id="categoryId" name="categoryId" class="form-control" required>
                    <#list categories as category>
                        <option value="${category.id}"
                            ${(resume.categoryId == category.id)?then('selected','')}>
                            ${category.name}
                        </option>
                    </#list>
                </select>
            </div>

            <div class="form-group">
                <label for="salary">Зарплата:</label>
                <input type="number" id="salary" name="salary"
                       class="form-control" value="${resume.salary!''}" required>
            </div>

            <h3>Образование</h3>
                        <div class="form-group">
                            <input type="text" name="education[0].institution"
                                   class="form-control" placeholder="Учебное заведение"
                                   required value="${(resumeRequest.education[0].institution)!''}">
                        </div>

                        <h3>Опыт работы</h3>
                        <div class="form-group">
                            <input type="text" name="workExperience[0].companyName"
                                   class="form-control" placeholder="Компания"
                                   required value="${(resumeRequest.workExperience[0].companyName)!''}">
                        </div>
                        <div class="form-group">
                            <input type="number" name="workExperience[0].years"
                                   class="form-control" placeholder="Лет опыта"
                                   min="0" required
                                   value="${(resumeRequest.workExperience[0].years)!''}">
                        </div>
                        <div class="form-group">
                            <input type="text" name="workExperience[0].position"
                                  class="form-control" placeholder="Должность"
                                  required value="${(resumeRequest.workExperience[0].position)!''}">
                        </div>

            <div class="form-group">
                <label>Статус:</label>
                <div>
                    <label>
                        <input type="checkbox" name="active" value="true" ${resume.active?then('checked','')}> Активно
                    </label>
                    <label>
                        <input type="radio" name="active" value="false"
                               ${(!resume.active)?then('checked','')}> Неактивно
                    </label>
                </div>
            </div>

            <button type="submit" class="btn btn-primary">Сохранить</button>
            <a href="/web/resumes" class="btn btn-secondary">Отмена</a>
        </form>
    </div>
</@layout.layout>