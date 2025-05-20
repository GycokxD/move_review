<#import "/spring.ftl" as spring>
<#import "layout.ftlh" as layout>
<@layout.layout "Главная страница">
    <div class="hero-section">
        <div class="container">
            <div class="row justify-content-center">
                <div class="col-md-8 text-center">
                    <div class="card shadow-lg border-0 hero-card">
                        <div class="card-body p-5">
                            <h1 class="display-4 fw-bold text-primary mb-3 animate__animated animate__fadeInDown">
                                <@spring.message "home.title"/>
                            </h1>
                            <p class="lead text-muted mb-4 animate__animated animate__fadeInUp">
                                <@spring.message "home.text"/>
                            </p>
                            <div class="action-buttons animate__animated animate__fadeInUp animate__delay-1s">
                                <a href="/web/auth/login" class="btn btn-primary btn-lg mx-2 shadow-sm">
                                    <@spring.message "home.login"/>
                                </a>
                                <a href="/web/auth/register" class="btn btn-outline-primary btn-lg mx-2 shadow-sm">
                                    <@spring.message "home.register"/>
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <div class="features-section py-5">
        <div class="container">
            <div class="row text-center">
                <div class="col-md-4 mb-4">
                    <div class="feature-card p-4 shadow-sm animate__animated animate__fadeInUp">
                        <i class="bi bi-search display-4 text-primary mb-3"></i>
                        <h3 class="h5 fw-bold"><@spring.message "home.feature1.title"/></h3>
                        <p class="text-muted"><@spring.message "home.feature1.text"/></p>
                    </div>
                </div>
                <div class="col-md-4 mb-4">
                    <div class="feature-card p-4 shadow-sm animate__animated animate__fadeInUp animate__delay-1s">
                        <i class="bi bi-person-check display-4 text-primary mb-3"></i>
                        <h3 class="h5 fw-bold"><@spring.message "home.feature2.title"/></h3>
                        <p class="text-muted"><@spring.message "home.feature2.text"/></p>
                    </div>
                </div>
                <div class="col-md-4 mb-4">
                    <div class="feature-card p-4 shadow-sm animate__animated animate__fadeInUp animate__delay-2s">
                        <i class="bi bi-briefcase display-4 text-primary mb-3"></i>
                        <h3 class="h5 fw-bold"><@spring.message "home.feature3.title"/></h3>
                        <p class="text-muted"><@spring.message "home.feature3.text"/></p>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/animate.css@4.1.1/animate.min.css" rel="stylesheet">
    <link href="/css/custom.css" rel="stylesheet">
</@layout.layout>