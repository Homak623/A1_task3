package task3.repository.specification;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import task3.repository.dto.PostingCriteria;
import task3.repository.entity.Posting;
import task3.repository.enums.PeriodType;

import jakarta.persistence.criteria.Predicate;

import jakarta.persistence.criteria.Expression;


@Component
public class PostingSpecification {

    public Specification<Posting> getFilterSpecification(PostingCriteria criteria) {
        return (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            Optional.ofNullable(criteria.getDate()).ifPresent(date -> {
                LocalDate startDate;
                LocalDate endDate;

                switch (Optional.ofNullable(criteria.getPeriodType()).orElse(PeriodType.DAY)) {
                    case DAY -> {
                        startDate = date;
                        endDate = date;
                    }
                    case MONTH -> {
                        startDate = date.withDayOfMonth(1);
                        endDate = date.withDayOfMonth(date.lengthOfMonth());
                    }
                    case QUARTER -> {
                        Month firstMonthOfQuarter = date.getMonth().firstMonthOfQuarter();
                        startDate = date.withMonth(firstMonthOfQuarter.getValue()).withDayOfMonth(1);
                        endDate = startDate.plusMonths(2).withDayOfMonth(startDate.plusMonths(2).lengthOfMonth());
                    }
                    case YEAR -> {
                        startDate = date.withDayOfYear(1);
                        endDate = date.withDayOfYear(date.lengthOfYear());
                    }
                    default -> throw new IllegalArgumentException("Unknown period type: " + criteria.getPeriodType());
                }

                predicates.add(builder.between(root.get("pstngDate"), startDate, endDate));
            });

            Optional.ofNullable(criteria.getAuthorizedOnly()).ifPresent(auth -> {
                Expression<Boolean> authExpr = root.get("authorizedSupply").as(Boolean.class);
                predicates.add(auth
                                       ? builder.isTrue(authExpr)
                                       : builder.isFalse(authExpr));
            });

            return Optional.of(predicates)
                    .filter(list -> !list.isEmpty())
                    .map(list -> builder.and(list.toArray(new Predicate[0])))
                    .orElseGet(builder::conjunction);
        };
    }
}
