<#import "spring.ftl" as spring>
<#macro layout title="" active="">
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/css/bootstrap.min.css" rel="stylesheet"
          ~              integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
          ~              crossorigin="anonymous">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
                     ~                integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
                     ~                crossorigin="anonymous"></script>
    <script src="../static/scripts/main.js"></script>
    <title>${title}</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <header class="header">
        <div class="container header-content">
            <div class="logo">JobPortal</div>
            <nav class="nav">
                <a href="/" class="${(active == 'home')?then('active','')}"><@spring.message "layout.nav.main"/></a>
                <#if userType?? && userType != "APPLICANT">
                     <a href="/web/resumes" class="${(active == 'resumes')?then('active','')}"><@spring.message "layout.nav.resumes"/></a>
                </#if>
                <a href="/web/vacancies" class="${(active == 'vacancies')?then('active','')}"><@spring.message "layout.nav.vacancies"/></a>
                <a href="/web/user/profile" class="${(active == 'profile')?then('active','')}"><@spring.message "layout.nav.profile"/></a>
            </nav>
            <div class="dropdown">
                <button class="btn btn-secondary dropdown-toggle" type="button" id="dropdownMenuButton1"
                        data-bs-toggle="dropdown" aria-expanded="false">
                    <@spring.message "layout.nav.lang.exchange"/>
                </button>
                <ul class="dropdown-menu z-3" aria-labelledby="dropdownMenuButton1">
                    <li><a class="dropdown-item" href="?lang=en"><@spring.message "layout.nav.lang_en"/></a>
                    </li>
                    <li><a class="dropdown-item" href="?lang=ru"><@spring.message "layout.nav.lang_ru"/></a>
                    </li>
                </ul>
            </div>
        </div>
    </header>

    <main class="container">
        <#nested spring>
    </main>
</body>
</html>
</#macro>