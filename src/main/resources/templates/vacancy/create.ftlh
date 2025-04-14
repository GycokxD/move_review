<#import "../layout.ftlh" as layout>
<@layout.layout "Создание вакансии">
    <div class="card">
        <h2>Создание вакансии</h2>

        <form action="/api/vacancies/add" method="post">
            <div class="form-group">
                <label for="name">Название вакансии:</label>
                <input type="text" id="name" name="name" class="form-control" placeholder="Введите название" required>
            </div>

            <div class="form-group">
                <label for="description">Описание:</label>
                <textarea id="description" name="description" class="form-control" rows="4" required></textarea>
            </div>

            <div class="form-group">
                            <label for="category">Категория:</label>
                            <select id="category" name="categoryId" class="form-control" required>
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
                <input type="number" id="salary" name="salary" class="form-control" placeholder="Введите сумму" required>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="expFrom">Опыт от (лет):</label>
                    <input type="number" id="expFrom" name="expFrom" class="form-control" min="0" value="0">
                </div>
                <div class="form-group">
                    <label for="expTo">Опыт до (лет):</label>
                    <input type="number" id="expTo" name="expTo" class="form-control" min="0" value="3">
                </div>
            </div>

            <div class="form-group">
                <label>
                    <input type="checkbox" name="isActive" checked> Активна
                </label>
            </div>

            <button type="submit" class="btn btn-primary">Создать вакансию</button>
        </form>
    </div>
</@layout.layout>