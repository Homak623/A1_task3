package task3.controller;

import task3.repository.dto.PostingCriteria;
import task3.repository.entity.Posting;
import task3.service.PostingService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class PostingController{

    private final PostingService postingService;

    @GetMapping("/by-period")
    public List<Posting> getPostingsByPeriod(PostingCriteria criteria) {
        return postingService.getPostingsByCriteria(criteria);
    }
}