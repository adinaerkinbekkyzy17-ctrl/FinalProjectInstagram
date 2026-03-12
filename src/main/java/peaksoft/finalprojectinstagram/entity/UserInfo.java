package peaksoft.finalprojectinstagram.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_info")
@Getter @Setter
public class UserInfo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String biography;
    private String gender;
    private String image;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}