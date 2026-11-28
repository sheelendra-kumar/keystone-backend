package com.zidio.service;

import com.zidio.dto.request.SiteRequest;
import com.zidio.entity.Site;

import java.util.List;

public interface SiteService {

    Site createSite(SiteRequest request);

    Site updateSite(Long id, SiteRequest request);

    Site getSiteById(Long id);

    List<Site> getAllSites();

    List<Site> getSitesByCustomerId(Long customerId);

    Site deleteSite(Long id);
}