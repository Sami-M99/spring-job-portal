package com.sami.jobportal_demo.company.service.impl;

import com.sami.jobportal_demo.company.dto.CompanyDto;
import com.sami.jobportal_demo.company.entity.Company;
import com.sami.jobportal_demo.company.repository.CompanyRepository;
import com.sami.jobportal_demo.company.service.ICompanyService;
import com.sami.jobportal_demo.constants.ApplicationConstants;
import com.sami.jobportal_demo.job.dto.JobDto;
import com.sami.jobportal_demo.job.entity.Job;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements ICompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public List<CompanyDto> getAllCompanies() {
//        List<Company> companyList = companyRepository.findAll();

        /** With Custom Queries **/
//        List<Company> companyList = companyRepository.findAllWithJobsByStatus(ApplicationConstants.ACTIVE_STATUS);
        List<Company> companyList = companyRepository.fetchCompaniesWithJobsByStatus(ApplicationConstants.ACTIVE_STATUS);
//        List<Company> companyList = companyRepository.findAllWithJobsByStatusNative(ApplicationConstants.ACTIVE_STATUS);
//        List<Company> companyList = companyRepository.fetchCompaniesWithJobsByStatusNative(ApplicationConstants.ACTIVE_STATUS);

        return companyList.stream().map(this::transformCompanyToDto).collect(Collectors.toList());
    }

    private CompanyDto transformCompanyToDto(Company company) {
        List<JobDto> jobDtos = company
                .getJobs()
                .stream()
                .map(this::transformJobToDto)
                .collect(Collectors.toList());

        return new CompanyDto(
                company.getId(),
                company.getName(),
                company.getLogo(),
                company.getIndustry(),
                company.getSize(),
                company.getRating(),
                company.getLocations(),
                company.getFounded(),
                company.getDescription(),
                company.getEmployees(),
                company.getWebsite(),
                company.getCreatedAt(),
                jobDtos
        );
    }

    private JobDto transformJobToDto(Job job) {
        return new JobDto(
                job.getId(),
                job.getTitle(),
                job.getCompany().getId(),
                job.getCompany().getName(),
                job.getCompany().getLogo(),
                job.getLocation(),
                job.getWorkType(),
                job.getJobType(),
                job.getCategory(),
                job.getExperienceLevel(),
                job.getSalaryMin(),
                job.getSalaryMax(),
                job.getSalaryCurrency(),
                job.getSalaryPeriod(),
                job.getDescription(),
                job.getRequirements(),
                job.getBenefits(),
                job.getPostedDate(),
                job.getApplicationDeadline(),
                job.getApplicationsCount(),
                job.getFeatured(),
                job.getUrgent(),
                job.getRemote(),
                job.getStatus()
        );
    }

}
