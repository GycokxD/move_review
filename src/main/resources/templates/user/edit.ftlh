<#import "/spring.ftl" as spring>
<#import "../layout.ftlh" as layout>
<@layout.layout title="profile.edit.title" active="profile">
    <div class="card">
        <h2><@spring.message "profile.edit.title"/></h2>

        <#if error??>
            <div class="alert alert-danger">${error}</div>
        </#if>
        <#if success??>
            <div class="alert alert-success">${success}</div>
        </#if>

        <form action="/web/user/edit" method="post" enctype="multipart/form-data">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

            <div class="form-group">
                <label><@spring.message "profile.avatar.label"/></label>
                <#if user.avatar?? && user.avatar?has_content>
                    <div class="current-avatar">
                        <img src="/images/avatars/${user.avatar}"
                             alt="<@spring.message "profile.avatar.alt"/>"
                             style="max-width: 200px;">
                    </div>
                </#if>
                <input type="file" name="avatarFile" accept="image/png, image/jpeg">
            </div>

            <div class="form-group">
                <label for="name"><@spring.message "profile.name"/></label>
                <input type="text" id="name" name="name" value="${user.name!''}" required>
            </div>

            <div class="form-group">
                <label for="surname"><@spring.message "profile.surname"/></label>
                <input type="text" id="surname" name="surname" value="${user.surname!''}">
            </div>

            <div class="form-group">
                <label for="age"><@spring.message "profile.age"/></label>
                <input type="number" id="age" name="age" value="${user.age!''}">
            </div>

            <div class="form-group">
                <label for="phoneNumber"><@spring.message "profile.phone"/></label>
                <input type="text" id="phoneNumber" name="phoneNumber" value="${user.phoneNumber!''}">
            </div>

            <button type="submit" class="btn btn-primary">
                <@spring.message "general.save"/>
            </button>
        </form>
    </div>
</@layout.layout>