window.addEventListener('load', () => {
    const form = document.getElementById('vacancyFilterForm');
    const resetButton = document.getElementById('resetFilter');
    const vacancyList = document.getElementById('vacancyList');

    function saveFilter() {
        const formData = new FormData(form);
        const filter = {
            sort: formData.get('sort') || 'date',
            categoryId: formData.get('categoryId') || '',
            salary: formData.get('salary') || '',
            expFrom: formData.get('expFrom') || '',
            expTo: formData.get('expTo') || ''
        };
        localStorage.setItem('vacancyFilter', JSON.stringify(filter));
    }

    function loadFilter() {
        const filter = JSON.parse(localStorage.getItem('vacancyFilter'));
        if (filter) {
            form.querySelector('#sort').value = filter.sort || 'date';
            form.querySelector('#categoryId').value = filter.categoryId || '';
            form.querySelector('#salary').value = filter.salary || '';
            form.querySelector('#expFrom').value = filter.expFrom || '';
            form.querySelector('#expTo').value = filter.expTo || '';
            applyFilter();
        }
    }

    function applyFilter() {
        const formData = new FormData(form);
        const params = new URLSearchParams({
            page: new URLSearchParams(window.location.search).get('page') || '1',
            sort: formData.get('sort') || 'date',
            categoryId: formData.get('categoryId') || '',
            salary: formData.get('salary') || '',
            expFrom: formData.get('expFrom') || '',
            expTo: formData.get('expTo') || ''
        });

        fetch(`/api/vacancies/filter?${params.toString()}`, {
            headers: {
                'X-CSRF-TOKEN': document.querySelector('meta[name="_csrf"]').content
            }
        })
            .then(response => response.json())
            .then(data => {
                updateVacancyList(data);
            })
            .catch(error => console.error('Error fetching vacancies:', error));
    }

    function updateVacancyList(vacancies) {
        vacancyList.innerHTML = '';
        vacancies.forEach(vacancy => {
            const vacancyItem = document.createElement('div');
            vacancyItem.className = 'vacancy-item shadow-sm p-4 mb-3 rounded animate__animated animate__fadeInUp';
            vacancyItem.innerHTML = `
                <div class="row align-items-center">
                    <div class="col-md-8">
                        <h3 class="h4 fw-bold text-primary">${vacancy.name}</h3>
                        <p class="text-muted">${vacancy.description}</p>
                        <p class="mb-1"><strong><@spring.message "vacancies.salary"/>:</strong> ${vacancy.salary}</p>
                        <p><strong><@spring.message "vacancies.experience.from"/>:</strong> ${vacancy.expFrom} <strong><@spring.message "vacancies.experience.to"/>:</strong> ${vacancy.expTo}</p>
                    </div>
                    <div class="col-md-4 text-end actions">
                        ${userType === 'EMPLOYER' ? `
                            <a href="/web/vacancies/${vacancy.id}/edit" class="btn btn-primary btn-sm shadow-sm">
                                <i class="bi bi-pencil me-2"></i> <@spring.message "general.edit"/>
                            </a>
                        ` : userType === 'APPLICANT' ? `
                            <a href="/web/applications/apply/${vacancy.id}" class="btn btn-outline-primary btn-sm shadow-sm">
                                <i class="bi bi-check-circle me-2"></i> <@spring.message "general.apply"/>
                            </a>
                        ` : ''}
                    </div>
                </div>
            `;
            vacancyList.appendChild(vacancyItem);
        });
    }

    form.addEventListener('submit', (e) => {
        e.preventDefault();
        saveFilter();
        applyFilter();
    });

    resetButton.addEventListener('click', () => {
        localStorage.removeItem('vacancyFilter');
        form.reset();
        form.querySelector('#sort').value = 'date';
        applyFilter();
    });

    loadFilter();
});