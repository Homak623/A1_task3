package task3.csv.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Login {
    private String application;
    private String appAccountName;
    private boolean isActive;
    private String jobTitle;
    private String department;
}