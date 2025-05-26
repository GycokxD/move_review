<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout "Регистрация">
    <div class="card">
        <h2 class="text-center mb-4"><@spring.message "register.title"/></h2>

        <#if error??>
            <div class="alert alert-danger">${error}</div>
        </#if>
        <#if success??>
            <div class="alert alert-success">${success}</div>
        </#if>

        <#if bindingResult??>
            <div class="alert alert-danger">
                <#list bindingResult.allErrors as error>
                    <div>${error.defaultMessage}</div>
                </#list>
            </div>
        </#if>

        <form action="/web/auth/register" method="post" enctype="multipart/form-data" class="registration-form">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <div class="form-group">
                <label class="form-label"><@spring.message "register.account_type"/></label>
                <div class="radio-group">
                    <div class="form-check">
                        <input class="form-check-input" type="radio" name="accountType"
                               id="applicant" value="APPLICANT" required>
                        <label class="form-check-label" for="applicant"><@spring.message "register.applicant"/></label>
                    </div>
                    <div class="form-check">
                        <input class="form-check-input" type="radio" name="accountType"
                               id="employer" value="EMPLOYER">
                        <label class="form-check-label" for="employer"><@spring.message "register.employer"/></label>
                    </div>
                </div>
                <#if bindingResult?? && bindingResult.hasFieldErrors('accountType')>
                    <div class="invalid-feedback d-block">
                        ${bindingResult.getFieldError('accountType').defaultMessage}
                    </div>
                </#if>
            </div>

            <div class="row">
                <div class="col-md-6">
                    <div class="form-group">
                        <label for="name" class="form-label"><@spring.message "register.name"/></label>
                        <input type="text" id="name" name="name"
                               class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('name'))?then('is-invalid','')}"
                               value="${registrationDto.name!''}" required>
                        <#if bindingResult?? && bindingResult.hasFieldErrors('name')>
                            <div class="invalid-feedback">
                                ${bindingResult.getFieldError('name').defaultMessage}
                            </div>
                        </#if>
                    </div>
                </div>

                <div class="col-md-6">
                    <div class="form-group">
                        <label for="surname" class="form-label"><@spring.message "register.surname"/></label>
                        <input type="text" id="surname" name="surname"
                               class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('surname'))?then('is-invalid','')}"
                               value="${registrationDto.surname!''}" required>
                        <#if bindingResult?? && bindingResult.hasFieldErrors('surname')>
                            <div class="invalid-feedback">
                                ${bindingResult.getFieldError('surname').defaultMessage}
                            </div>
                        </#if>
                    </div>
                </div>
            </div>

            <div class="row">
                <div class="col-md-6">
                    <div class="form-group">
                        <label for="age" class="form-label"><@spring.message "register.age"/></label>
                        <input type="number" id="age" name="age" min="18" max="100"
                               class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('age'))?then('is-invalid','')}"
                               value="${registrationDto.age!''}" required>
                        <#if bindingResult?? && bindingResult.hasFieldErrors('age')>
                            <div class="invalid-feedback">
                                ${bindingResult.getFieldError('age').defaultMessage}
                            </div>
                        </#if>
                    </div>
                </div>

                <div class="col-md-6">
                    <div class="form-group">
                        <label for="phoneNumber" class="form-label"><@spring.message "register.phone"/></label>
                        <input type="tel" id="phoneNumber" name="phoneNumber"
                               class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('phoneNumber'))?then('is-invalid','')}"
                               value="${registrationDto.phoneNumber!''}"
                               placeholder="+996550123456" required>
                        <#if bindingResult?? && bindingResult.hasFieldErrors('phoneNumber')>
                            <div class="invalid-feedback">
                                ${bindingResult.getFieldError('phoneNumber').defaultMessage}
                            </div>
                        </#if>
                    </div>
                </div>
            </div>

            <div class="form-group">
                <label for="email" class="form-label"><@spring.message "register.email"/></label>
                <input type="email" id="email" name="email"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('email'))?then('is-invalid','')}"
                       value="${registrationDto.email!''}" required>
                <#if bindingResult?? && bindingResult.hasFieldErrors('email')>
                    <div class="invalid-feedback">
                        ${bindingResult.getFieldError('email').defaultMessage}
                    </div>
                </#if>
            </div>

            <div class="form-group">
                <label for="password" class="form-label"><@spring.message "register.password"/></label>
                <input type="password" id="password" name="password"
                       class="form-control ${(bindingResult?? && bindingResult.hasFieldErrors('password'))?then('is-invalid','')}"
                       required>
                <#if bindingResult?? && bindingResult.hasFieldErrors('password')>
                    <div class="invalid-feedback">
                        <#list bindingResult.getFieldErrors('password') as error>
                            ${error.defaultMessage}
                        </#list>
                    </div>
                </#if>
                <small class="form-text text-muted">
                    <@spring.message "register.passsword.validation"/>
                </small>
            </div>

            <div class="form-group mt-4">
                <button type="submit" class="btn btn-primary btn-block">
                    <@spring.message "register.submit"/>
                </button>
            </div>

            <div class="text-center mt-3">
                <span><@spring.message "register.question"/></span>
                <a href="/web/auth/login" class="link-primary"><@spring.message "register.link"/></a>
            </div>
        </form>
    </div>
</@layout.layout>