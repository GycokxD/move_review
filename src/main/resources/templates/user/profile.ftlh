<#import "../layout.ftlh" as layout>
<@layout.layout "Личный кабинет">
    <div class="card">
        <h2>Личный кабинет <#if userType == "APPLICANT">Соискателя<#else>Работодателя</#if></h2>

        <div class="user-info">
            <h3>${user.name!""}</h3>
            <#if user.age??>
                <p>Возраст: ${user.age}</p>
            </#if>
            <a href="/user/edit" class="btn btn-primary">Редактировать</a>
        </div>

        <#if userType == "APPLICANT">
            <div class="actions">
                <a href="/resumes/create" class="btn btn-primary">Создать резюме</a>
                <a href="#" class="btn btn-primary">Отклики</a>
            </div>

            <h3>Мои резюме:</h3>
            <div class="resume-list">
                <#list resumes as resume>
                    <div class="resume-item">
                        <div>
                            <h4>${resume.name!""}</h4>
                            <p>Дата обновления: ${(resume.updatedTime!"Нет данных")}</p>
                        </div>
                        <div class="actions">
                            <a href="#" class="btn btn-primary">Обновить</a>
                            <a href="#" class="btn btn-primary">Ред</a>
                        </div>
                    </div>
                </#list>
            </div>
        <#else>
            <div class="actions">
                <a href="/vacancies/create" class="btn btn-primary">Создать вакансию</a>
            </div>

            <h3>Мои вакансии:</h3>
            <div class="vacancy-list">
                <#list vacancies as vacancy>
                    <div class="vacancy-item">
                        <div>
                            <h4>${vacancy.name!""}</h4>
                            <p>Дата обновления: ${(vacancy.updatedTime!"Нет данных")}</p>
                        </div>
                        <div class="actions">
                            <a href="#" class="btn btn-primary">Обновить</a>
                            <a href="#" class="btn btn-primary">Ред</a>
                        </div>
                    </div>
                </#list>
            </div>
        </#if>
    </div>
</@layout.layout>