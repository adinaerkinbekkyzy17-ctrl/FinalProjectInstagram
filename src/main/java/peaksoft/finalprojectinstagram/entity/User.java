package peaksoft.finalprojectinstagram.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import peaksoft.finalprojectinstagram.enams.Role;

import java.util.List;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    @Pattern(regexp = "^\\+996\\d{9}$", message = "Номер должен начинаться с +996")
    private String phoneNumber;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private UserInfo userInfo;

    // МЫНА УШУ ЖЕРДИ ОҢДО
    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Follower follower;

    @OneToMany(mappedBy = "user")
    private List<Post> posts;

    @Enumerated(EnumType.STRING)
    private Role role;

    public List<User> getSubscribersList() {
        return this.follower != null ? this.follower.getSubscribers() : null;
    }

    public List<User> getSubscriptionsList() {
        return this.follower != null ? this.follower.getSubscriptions() : null;
    }
}