<#import "../layout.ftlh" as layout>
<@layout.layout "Создание резюме">
    <div class="card">
        <h2>Создание резюме</h2>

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
                <label for="name">Название:</label>
                <input type="text" id="name" name="name"
                       class="form-control" required
                       value="${resumeRequest.name!''}">
            </div>

            <div class="form-group">
                <label for="categoryId">Категория:</label>
                <select id="categoryId" name="categoryId"
                        class="form-control" required>
                    <option value="">Выберите категорию</option>
                    <#list categories as category>
                        <option value="${category.id}"
                            ${(resumeRequest.categoryId?? && resumeRequest.categoryId == category.id)?then('selected','')}>
                            ${category.name}
                        </option>
                    </#list>
                </select>
            </div>

            <div class="form-group">
                <label for="salary">Зарплата:</label>
                <input type="number" id="salary" name="salary"
                       class="form-control" required
                       min="0" value="${resumeRequest.salary!''}">
            </div>

            <div class="form-group">
                <label>Статус активности:</label>
                <div>
                    <label>
                        <input type="radio" name="active" value="true" required
                               ${(resumeRequest.active?? && resumeRequest.active)?then('checked','')}>
                        Активно
                    </label>
                    <label>
                        <input type="radio" name="active" value="false"
                               ${(resumeRequest.active?? && !resumeRequest.active)?then('checked','')}>
                        Неактивно
                    </label>
                </div>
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

            <button type="submit" class="btn btn-primary">Создать</button>
        </form>
    </div>
</@layout.layout>