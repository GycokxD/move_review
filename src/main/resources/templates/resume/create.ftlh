<#import "../layout.ftlh" as layout>
<@layout.layout "Создание резюме">
    <div class="card">
        <h2>Создание резюме</h2>

        <form action="/web/resumes/create" method="post">
            <div class="form-group">
                <label for="name">Название:</label>
                <input type="text" id="name" name="name" required class="form-control">
            </div>

            <div class="form-group">
                            <label for="categoryId">Категория:</label>
                            <select id="categoryId" name="categoryId" class="form-control" required>
                                <#if categories?? && categories?size gt 0>
                                    <#list categories as category>
                                        <option value="${category.id}">${category.name}</option>
                                    </#list>
                                <#else>
                                    <option disabled>Нет доступных категорий</option>
                                </#if>
                            </select>
                        </div>

            <div class="form-group">
                <label for="salary">Зарплата:</label>
                <input type="number" id="salary" name="salary" required class="form-control">
            </div>

            <h3>Образование</h3>
            <div id="education-section">
                <div class="education-item">
                    <div class="form-group">
                        <label>Учебное заведение:</label>
                        <input type="text" name="education[0].institution" class="form-control" required>
                    </div>
                    <div class="form-group">
                        <label>Программа обучения:</label>
                        <input type="text" name="education[0].program" class="form-control" required>
                    </div>
                </div>
            </div>

            <h3>Опыт работы</h3>
                        <div id="work-experience-section">
                            <div class="experience-item">
                                <div class="form-group">
                                    <label>Компания:</label>
                                    <input type="text" name="workExperience[0].companyName"
                                           class="form-control" required>
                                </div>
                                <div class="form-group">
                                    <label>Должность:</label>
                                    <input type="text" name="workExperience[0].position"
                                           class="form-control" required>
                                </div>
                                <div class="form-group">
                                    <label>Лет опыта:</label>
                                    <input type="number" name="workExperience[0].years"
                                           class="form-control" min="0" required>
                                </div>
                                <div class="form-group">
                                    <label>Обязанности:</label>
                                    <textarea name="workExperience[0].responsibilities"
                                              class="form-control" required></textarea>
                                </div>
                            </div>
                        </div>

            <#if error??>
                <div class="alert alert-danger">
                    ${error}
                </div>
            </#if>

            <#if errors??>
                <div class="alert alert-danger">
                    <#list errors as error>
                        <div>${error.defaultMessage}</div>
                    </#list>
                </div>
            </#if>

            <button type="submit" class="btn btn-primary">Создать</button>
        </form>
    </div>
</@layout.layout>