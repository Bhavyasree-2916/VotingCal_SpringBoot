package org.example.votingcal.service;

import org.example.votingcal.entity.VEntity;
import org.example.votingcal.repo.VRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VService {

    @Autowired
    private VRepo repo;

    public VEntity storeData(VEntity v)
    {
        if(v.getAge() >= 18)
        {
            v.setEligible(true);
        }
        return repo.save(v);
    }

    public List<VEntity> getByEle(boolean isEligible)
    {
        return repo.findByIsEligible(isEligible);
    }

}
