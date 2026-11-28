package com.zidio.service.impl;

import com.zidio.dto.request.SiteRequest;
import com.zidio.dto.response.NotificationResponse;
import com.zidio.entity.Customer;
import com.zidio.entity.Site;
import com.zidio.exception.CustomerNotFoundException;
import com.zidio.exception.SiteNotFoundException;
import com.zidio.repository.CustomerRepository;
import com.zidio.repository.SiteRepository;
import com.zidio.service.SiteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class SiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final CustomerRepository customerRepository;

    @Override
    public Site createSite(SiteRequest request) {

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with Id : " + request.getCustomerId()));

        Site site = new Site();

        site.setSiteName(request.getSiteName());
        site.setAddress(request.getAddress());
        site.setCity(request.getCity());
        site.setState(request.getState());
        site.setPostalCode(request.getPostalCode());
        site.setCountry(request.getCountry());
        site.setPhone(request.getPhone());

        site.setCustomer(customer);

        OffsetDateTime now = OffsetDateTime.now();

        site.setCreatedAt(now);
        site.setUpdatedAt(now);

        return siteRepository.save(site);
    }

    @Override
    public Site updateSite(Long id, SiteRequest request) {

        Site existingSite = siteRepository.findById(id)
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with Id : " + id));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not Found with Id : " + request.getCustomerId()));

        existingSite.setSiteName(request.getSiteName());
        existingSite.setAddress(request.getAddress());
        existingSite.setCity(request.getCity());
        existingSite.setState(request.getState());
        existingSite.setPostalCode(request.getPostalCode());
        existingSite.setCountry(request.getCountry());
        existingSite.setPhone(request.getPhone());

        existingSite.setCustomer(customer);

        existingSite.setUpdatedAt(OffsetDateTime.now());

        return siteRepository.save(existingSite);
    }

    @Override
    @Transactional(readOnly = true)
    public Site getSiteById(Long id) {

        return siteRepository.findById(id)
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with Id : " + id));
    }


    @Override
    @Transactional(readOnly = true)
    public List<Site> getAllSites() {

        return siteRepository.findAll();
    }

    // GET SITES BY CUSTOMER
    @Override
    @Transactional(readOnly = true)
    public List<Site> getSitesByCustomerId(Long customerId) {

        customerRepository.findById(customerId)
                .orElseThrow(() ->new CustomerNotFoundException("Customer Not Found with Id : " + customerId));

        return siteRepository.findByCustomerId(customerId);
    }
//        @Override
//        @Transactional(readOnly = true)
//        public List<Site> getSitesByCustomerId(Long customerId) {
//            log.info("START getSitesByCustomerId(), customerId={}", customerId);
//            log.info("Checking whether customer exists, customerId={}", customerId);
//
//            customerRepository.findById(customerId)
//                    .orElseThrow(() -> {
//                        log.error("Customer not found, customerId={}",customerId);
//                        return new CustomerNotFoundException("Customer Not Found with Id : " + customerId);
//                    });
//
//            log.info("Customer validation successful, customerId={}", customerId);
//            // 2. Fetch sites
//            log.info("Fetching sites from database, customerId={}", customerId);
//
//            List<Site> sites = siteRepository.findByCustomerId(customerId);
//
//            log.info("Sites fetched successfully, customerId={}, totalSites={}", customerId, sites.size());
//            // 3. Stream processing
//            List<Site> filteredSites = sites
//                    .stream()
//                    .peek(site ->
//                            log.info("STREAM INPUT -> siteId={}, siteName={}", site.getId(), site.getSiteName()))
//
//                    .filter(site -> {
//                        String siteName = site.getSiteName();
//                        boolean matched = "Noida".equalsIgnoreCase(siteName);
//
//                        log.info("FILTER -> siteId={}, siteName={}, expectedName=Noida, matched={}", site.getId(), siteName, matched);
//                        return matched;
//                    })
//
//                    .peek(site ->
//                            log.info("STREAM OUTPUT -> siteId={}, siteName={} PASSED FILTER", site.getId(), site.getSiteName()))
//                    .toList();
//
//            // 4. Final result
//            log.info("Stream processing completed, customerId={}, matchedSites={}", customerId, filteredSites.size());
//            log.info("Final filtered sites={}", filteredSites);
//
//            log.info("END getSitesByCustomerId(), customerId={}", customerId);
//            return filteredSites;
//        }
//

    @Override
    public Site deleteSite(Long id) {

        Site existingSite = siteRepository.findById(id)
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with Id : " + id));

        siteRepository.delete(existingSite);

        return existingSite;
    }
}