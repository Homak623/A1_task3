package task3.service;

import java.util.List;

import task3.repository.dto.PostingCriteria;
import task3.repository.entity.Posting;

public interface PostingService {
    List<Posting> getPostingsByCriteria(PostingCriteria criteria);
}
