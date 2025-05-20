document.addEventListener('DOMContentLoaded', () => {
    let educationIndex = 1;
    let workExperienceIndex = 1;

    document.getElementById('addEducation').addEventListener('click', () => {
        const container = document.getElementById('educationContainer');
        const newEntry = document.createElement('div');
        newEntry.className = 'education-entry form-group';
        newEntry.innerHTML = `
            <label>${messages.educationInstitution}</label>
            <input type="text" name="education[${educationIndex}].institution" class="form-control"
                   placeholder="${messages.educationInstitution}">
            <label>${messages.educationProgram}</label>
            <input type="text" name="education[${educationIndex}].program" class="form-control"
                   placeholder="${messages.educationProgram}">
            <label>${messages.educationDegree}</label>
            <input type="text" name="education[${educationIndex}].degree" class="form-control"
                   placeholder="${messages.educationDegree}">
            <label>${messages.educationStartDate}</label>
            <input type="date" name="education[${educationIndex}].startDate" class="form-control">
            <label>${messages.educationEndDate}</label>
            <input type="date" name="education[${educationIndex}].endDate" class="form-control">
            <button type="button" class="btn btn-danger remove-education mt-2">${messages.generalRemove}</button>
        `;
        container.appendChild(newEntry);
        educationIndex++;

        newEntry.querySelector('.remove-education').addEventListener('click', () => {
            container.removeChild(newEntry);
        });
    });

    document.getElementById('addWorkExperience').addEventListener('click', () => {
        const container = document.getElementById('workExperienceContainer');
        const newEntry = document.createElement('div');
        newEntry.className = 'work-experience-entry form-group';
        newEntry.innerHTML = `
            <label>${messages.workExperienceCompanyName}</label>
            <input type="text" name="workExperience[${workExperienceIndex}].companyName" class="form-control"
                   placeholder="${messages.workExperienceCompanyName}">
            <label>${messages.workExperiencePosition}</label>
            <input type="text" name="workExperience[${workExperienceIndex}].position" class="form-control"
                   placeholder="${messages.workExperiencePosition}">
            <label>${messages.workExperienceYears}</label>
            <input type="number" name="workExperience[${workExperienceIndex}].years" class="form-control"
                   placeholder="${messages.workExperienceYears}" min="0">
            <label>${messages.workExperienceResponsibilities}</label>
            <textarea name="workExperience[${workExperienceIndex}].responsibilities" class="form-control"
                      placeholder="${messages.workExperienceResponsibilities}"></textarea>
            <button type="button" class="btn btn-danger remove-work-experience mt-2">${messages.generalRemove}</button>
        `;
        container.appendChild(newEntry);
        workExperienceIndex++;

        newEntry.querySelector('.remove-work-experience').addEventListener('click', () => {
            container.removeChild(newEntry);
        });
    });

    document.querySelectorAll('.remove-education').forEach(button => {
        button.addEventListener('click', () => {
            button.closest('.education-entry').remove();
        });
    });

    document.querySelectorAll('.remove-work-experience').forEach(button => {
        button.addEventListener('click', () => {
            button.closest('.work-experience-entry').remove();
        });
    });
});