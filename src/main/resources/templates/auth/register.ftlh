<#import "../layout.ftlh" as layout>
<@layout.layout "Регистрация">
    <div class="card">
        <h2>Регистрация</h2>

        <#if success??>
            <div class="alert alert-success">${success}</div>
        </#if>

        <#if bindingResult?? && bindingResult.hasErrors()>
            <div class="alert alert-danger">
                <#list bindingResult.allErrors as error>
                    <div>${error.defaultMessage}</div>
                </#list>
            </div>
        </#if>

        <form action="/web/auth/register" method="post">
            <div class="form-group">
                <label>Тип аккаунта:</label>
                <div class="radio-group">
                    <div class="radio-option">
                        <input type="radio" id="applicant" name="accountType" value="APPLICANT"
                               <#if (registrationDto.accountType!'APPLICANT') == 'APPLICANT'>checked</#if> required>
                        <label for="applicant">Соискатель</label>
                    </div>
                    <div class="radio-option">
                        <input type="radio" id="employer" name="accountType" value="EMPLOYER"
                               <#if (registrationDto.accountType!'') == 'EMPLOYER'>checked</#if>>
                        <label for="employer">Работодатель</label>
                    </div>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="name">Имя:</label>
                    <input type="text" id="name" name="name"
                           value="${registrationDto.name!''}"
                           class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('name'))?then('is-invalid', '')}">
                </div>

                <div class="form-group">
                    <label for="surname">Фамилия:</label>
                    <input type="text" id="surname" name="surname"
                           value="${registrationDto.surname!''}"
                           class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('surname'))?then('is-invalid', '')}">
                </div>
            </div>

            <div class="form-group">
                <label for="age">Возраст:</label>
                <input type="number" id="age" name="age"
                       value="${registrationDto.age!''}"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('age'))?then('is-invalid', '')}">
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email"
                       value="${registrationDto.email!''}"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('email'))?then('is-invalid', '')}">
            </div>

            <div class="form-group">
                <label for="password">Пароль:</label>
                <input type="password" id="password" name="password"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('password'))?then('is-invalid', '')}">
            </div>

            <div class="form-group">
                <label for="phoneNumber">Телефон:</label>
                <input type="tel" id="phoneNumber" name="phoneNumber"
                       value="${registrationDto.phoneNumber!''}"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('phoneNumber'))?then('is-invalid', '')}">
            </div>

            <button type="submit" class="btn btn-primary">Зарегистрироваться</button>

            <div class="mt-3">
                <p>Уже есть аккаунт? <a href="/web/auth/login">Войти</a></p>
            </div>
        </form>
    </div>
</@layout.layout>