<#import "../layout.ftlh" as layout>
<@layout.layout "Регистрация">
    <div class="card">
        <h2>Регистрация</h2>

        <form action="/auth/register" method="post">
            <div class="form-group">
                <label>Тип учетной записи:</label>
                <div>
                    <input type="radio" id="applicant" name="accountType" value="APPLICANT" checked>
                    <label for="applicant">Соискатель</label>

                    <input type="radio" id="employer" name="accountType" value="EMPLOYER">
                    <label for="employer">Работодатель</label>
                </div>
            </div>

            <div class="form-group">
                <label for="email">Email:</label>
                <input type="email" id="email" name="email" class="form-control" required>
            </div>

            <div class="form-group">
                <label for="password">Пароль:</label>
                <input type="password" id="password" name="password" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary">Зарегистрироваться</button>
        </form>
    </div>
</@layout.layout>