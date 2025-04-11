<#import "../layout.ftlh" as layout>
<@layout.layout "Создание резюме">
    <div class="card">
        <h2>Создание резюме</h2>

        <form action="/resumes" method="post">
            <div class="form-group">
                <label for="name">Название резюме:</label>
                <input type="text" id="name" name="name" class="form-control" placeholder="Введите название" required>
            </div>

            <div class="form-group">
                <label for="category">Категория:</label>
                <select id="category" name="categoryId" class="form-control" required>
                    <option value="">Выберите категорию</option>
                    <#list categories as category>
                        <option value="${category.id}">${category.name}</option>
                    </#list>
                </select>
            </div>

            <div class="form-group">
                <label for="salary">Ожидаемый уровень оклада:</label>
                <input type="number" id="salary" name="salary" class="form-control" placeholder="Введите оклад" required>
            </div>

            <h3>О себе:</h3>
            <div id="work-experience">
                <div class="form-group">
                    <label>Год работы:</label>
                    <input type="number" name="workExperience[0].years" class="form-control">
                </div>
                <div class="form-group">
                    <label>Название компании:</label>
                    <input type="text" name="workExperience[0].companyName" class="form-control">
                </div>
                <div class="form-group">
                    <label>Должность:</label>
                    <input type="text" name="workExperience[0].position" class="form-control">
                </div>
                <div class="form-group">
                    <label>Обязанности:</label>
                    <textarea name="workExperience[0].responsibilities" class="form-control"></textarea>
                </div>
            </div>

            <h3>Образование:</h3>
            <div id="education">
                <div class="form-group">
                    <label>Где учился:</label>
                    <input type="text" name="education[0].institution" class="form-control">
                </div>
                <div class="form-group">
                    <label>Срок обучения:</label>
                    <input type="text" name="education[0].period" class="form-control">
                </div>
            </div>

            <h3>Контакты:</h3>
            <div class="form-group">
                <label>Email:</label>
                <input type="email" name="contacts.email" class="form-control" value="${user.email!}">
            </div>
            <div class="form-group">
                <label>Телефон:</label>
                <input type="tel" name="contacts.phone" class="form-control" value="${user.phoneNumber!}">
            </div>

            <div class="form-group">
                <label>
                    <input type="checkbox" name="active" checked> Активно
                </label>
            </div>

            <button type="submit" class="btn btn-primary">Сохранить</button>
        </form>
    </div>
</@layout.layout>