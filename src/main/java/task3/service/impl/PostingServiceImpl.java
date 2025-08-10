package task3.service.impl;

import task3.repository.dto.PostingCriteria;
import task3.repository.entity.Posting;
import task3.repository.PostingRepository;
import task3.repository.specification.PostingSpecification;
import task3.service.PostingService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostingServiceImpl implements PostingService {

    private final PostingRepository postingRepository;
    private final PostingSpecification postingSpecification;

    @Transactional(readOnly = true)
    public List<Posting> getPostingsByCriteria(PostingCriteria criteria) {
        return postingRepository.findAll(postingSpecification.getFilterSpecification(criteria));
    }
}