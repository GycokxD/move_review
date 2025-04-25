<#import "../layout.ftlh" as layout>
<@layout.layout "Создание вакансии">
    <div class="card">
        <h2>Создание вакансии</h2>

        <#if errors??>
            <div class="alert alert-danger">
                <#list errors as error>
                    <div>${error.defaultMessage}</div>
                </#list>
            </div>
        </#if>

        <form action="/web/vacancies/create" method="post">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="form-group">
                <label for="name">Название вакансии:</label>
                <input type="text" id="name" name="name" class="form-control"
                       value="${vacancyDto.name!''}" required>
            </div>

            <div class="form-group">
                <label for="description">Описание:</label>
                <textarea id="description" name="description" class="form-control"
                          rows="4" required>${vacancyDto.description!''}</textarea>
            </div>

            <div class="form-group">
                <label for="categoryId">Категория:</label>
                <select id="categoryId" name="categoryId" class="form-control" required>
                    <option value="">Выберите категорию</option>
                    <#list categories as category>
                        <option value="${category.id}"
                            ${(vacancyDto.categoryId?? && vacancyDto.categoryId == category.id)?then('selected','')}>
                            ${category.name}
                        </option>
                    </#list>
                </select>
            </div>

            <div class="form-group">
                <label for="salary">Зарплата:</label>
                <input type="number" id="salary" name="salary"
                       class="form-control" value="${vacancyDto.salary!''}" required>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="expFrom">Опыт от (лет):</label>
                    <input type="number" id="expFrom" name="expFrom"
                           class="form-control" value="${vacancyDto.expFrom!0}" min="0" required>
                </div>
                <div class="form-group">
                    <label for="expTo">Опыт до (лет):</label>
                    <input type="number" id="expTo" name="expTo"
                           class="form-control" value="${vacancyDto.expTo!3}" min="0" required>
                </div>
            </div>

            <div class="form-group">
                <label>
                    <input type="checkbox" name="isActive" value="true"
                           ${(vacancyDto.isActive?? && vacancyDto.isActive)?then('checked','')}>
                    Активна
                </label>
            </div>

            <button type="submit" class="btn btn-primary">Создать вакансию</button>
        </form>
    </div>
</@layout.layout>