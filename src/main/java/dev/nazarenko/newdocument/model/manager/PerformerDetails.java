package dev.nazarenko.newdocument.model.manager;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;

public class PerformerDetails implements UserDetails {

    private final Performer performer;

    public PerformerDetails(Performer performer) {
        this.performer = performer;
    }

    @Override
    public String getUsername() {
        return performer.getEmail();
    }

    @Override
    public String getPassword() {
        return performer.getPassword();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Arrays.stream(performer.getRoles().split(",")).map(SimpleGrantedAuthority::new)
                .toList();
    }
}
