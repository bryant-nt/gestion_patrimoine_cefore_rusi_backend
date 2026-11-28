package bi.cefore.rusi.security.authentication;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Utilisateur authentifié : rôles, permissions granulaires et périmètre d'entités.
 */
public class CustomUserDetails implements UserDetails {

    private final Long id;
    private final String username;
    private final String nomComplet;
    private final Long entiteId;
    private final Long sessionId;
    private final boolean actif;
    private final Set<String> roles;
    private final Set<String> permissions;
    private final boolean toutesEntites;
    private final Set<Long> entitesAutorisees;
    private final List<GrantedAuthority> authorities;

    public CustomUserDetails(Long id, String username, String nomComplet, Long entiteId, Long sessionId, boolean actif,
                             Set<String> roles, Set<String> permissions, boolean toutesEntites, Set<Long> entitesAutorisees) {
        this.id = id;
        this.username = username;
        this.nomComplet = nomComplet;
        this.entiteId = entiteId;
        this.sessionId = sessionId;
        this.actif = actif;
        this.roles = Collections.unmodifiableSet(roles);
        this.permissions = Collections.unmodifiableSet(permissions);
        this.toutesEntites = toutesEntites;
        this.entitesAutorisees = Collections.unmodifiableSet(entitesAutorisees);
        List<GrantedAuthority> a = new ArrayList<>();
        for (String r : roles) {
            a.add(new SimpleGrantedAuthority("ROLE_" + r));
        }
        for (String p : permissions) {
            a.add(new SimpleGrantedAuthority(p));
        }
        this.authorities = Collections.unmodifiableList(a);
    }

    public boolean estSuperAdmin() {
        return roles.contains("SUPER_ADMIN");
    }

    public boolean aPermission(String code) {
        return estSuperAdmin() || permissions.contains(code);
    }

    public Long getId() {
        return id;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public Long getEntiteId() {
        return entiteId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public boolean isToutesEntites() {
        return toutesEntites || estSuperAdmin();
    }

    public Set<Long> getEntitesAutorisees() {
        return entitesAutorisees;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return actif;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return actif;
    }
}
