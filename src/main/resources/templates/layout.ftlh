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
              integrity="sha384-EVSTQN3/azprG1Anm3QDgpJLIm9Nao0Yz1ztcQTwFspd3yD65VohhpuuCOmLASjC"
              crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js"
                integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM"
                crossorigin="anonymous"></script>
        <script src="../static/scripts/main.js"></script>
        <title>${title}</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/animate.css@4.1.1/animate.min.css" rel="stylesheet">
        <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="/css/styles.css">
    </head>
    <body>
    <header class="header shadow-sm">
        <div class="container header-content">
            <div class="logo fw-bold text-primary">
                <a href="/" class="text-decoration-none text-primary">JobPortal</a>
            </div>
            <nav class="nav">
                <a href="/" class="nav-link ${(active == 'home')?then('active','')} animate__animated animate__fadeIn">
                    <@spring.message "layout.nav.main"/>
                </a>
                <#if userType?? && userType != "APPLICANT">
                    <a href="/web/resumes" class="nav-link ${(active == 'resumes')?then('active','')} animate__animated animate__fadeIn">
                        <@spring.message "layout.nav.resumes"/>
                    </a>
                </#if>
                <a href="/web/vacancies" class="nav-link ${(active == 'vacancies')?then('active','')} animate__animated animate__fadeIn">
                    <@spring.message "layout.nav.vacancies"/>
                </a>
                <a href="/web/user/profile" class="nav-link ${(active == 'profile')?then('active','')} animate__animated animate__fadeIn">
                    <@spring.message "layout.nav.profile"/>
                </a>
            </nav>
            <div class="dropdown animate__animated animate__fadeIn animate__delay-1s">
                <button class="btn btn-outline-primary dropdown-toggle" type="button" id="dropdownMenuButton1"
                        data-bs-toggle="dropdown" aria-expanded="false">
                    <i class="bi bi-globe me-1"></i> <@spring.message "layout.nav.lang.exchange"/>
                </button>
                <ul class="dropdown-menu z-3" aria-labelledby="dropdownMenuButton1">
                    <li><a class="dropdown-item" href="?lang=en"><@spring.message "layout.nav.lang_en"/></a></li>
                    <li><a class="dropdown-item" href="?lang=ru"><@spring.message "layout.nav.lang_ru"/></a></li>
                </ul>
            </div>
        </div>
    </header>

    <main class="container py-5">
        <#nested spring>
    </main>
    </body>
    </html>
</#macro>