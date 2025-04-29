<#macro layout title="" active="">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
    <title>${title}</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <header class="header">
        <div class="container header-content">
            <div class="logo">JobPortal</div>
            <nav class="nav">
                <a href="/" class="${(active == 'home')?then('active','')}">Главная</a>
                <#if userType?? && userType != "APPLICANT">
                     <a href="/web/resumes" class="${(active == 'resumes')?then('active','')}">Резюме</a>
                </#if>
                <a href="/web/vacancies" class="${(active == 'vacancies')?then('active','')}">Вакансии</a>
                <a href="/web/user/profile" class="${(active == 'profile')?then('active','')}">Профиль</a>
            </nav>
        </div>
    </header>

    <main class="container">
        <#nested>
    </main>
</body>
</html>
</#macro>