<#import "../layout.ftlh" as layout>
<@layout.layout "Личный кабинет">
    <div class="card">
        <h2>Личный кабинет <#if userType == "APPLICANT">Соискателя<#else>Работодателя</#if></h2>

        <div class="user-info">
        <#if user.avatar??>
             <img src="/images/avatars/${user.avatar}"
                 alt="Аватар профиля"
                 style="width: 150px; height: 150px; border-radius: 50%;">
        </#if>
            <h3>${user.name!""} ${user.surname!""}</h3>
            <#if user.age??>
                <p>Возраст: ${user.age}</p>
            </#if>
            <p>Email: ${user.email!""}</p>
            <p>Телефон: ${user.phoneNumber!""}</p>
        </div>
            <a href="/web/user/edit" class="btn btn-primary">Редактировать профиль</a>

        <#if userType == "APPLICANT">
            <div class="actions">
                <a href="/web/resumes/create" class="btn btn-primary">Создать новое резюме</a>
            </div>

            <h3>Мои резюме:</h3>
            <#if resumes?? && resumes?size gt 0>
                <div class="resume-list">
                    <#list resumes as resume>
                        <div class="resume-item">
                            <div>
                                <h4>${resume.name!""}</h4>
                                <p>Зарплата: ${resume.salary!""}</p>
                                <p>Статус: <#if resume.active>Активно<#else>Неактивно</#if></p>
                            </div>
                            <div class="actions">
                                <a href="/web/resumes/${resume.id}/edit" class="btn btn-primary">Редактировать</a>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <p>У вас пока нет созданных резюме</p>
            </#if>
        <#else>
            <div class="actions">
                <a href="/web/vacancies/create" class="btn btn-primary">Создать новую вакансию</a>
            </div>

            <h3>Мои вакансии:</h3>
            <#if vacancies?? && vacancies?size gt 0>
                <div class="vacancy-list">
                    <#list vacancies as vacancy>
                        <div class="vacancy-item">
                            <div>
                                <h4>${vacancy.name!""}</h4>
                                <p>${vacancy.description!""}</p>
                                <p>Зарплата: ${vacancy.salary!""}</p>
                                <p>Опыт: от ${vacancy.expFrom!""} до ${vacancy.expTo!""} лет</p>
                            </div>
                            <div class="actions">
                                <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary">Редактировать</a>
                            </div>
                        </div>
                    </#list>
                </div>
            <#else>
                <p>У вас пока нет созданных вакансий</p>
            </#if>
        </#if>
    </div>
</@layout.layout>