package com.exploring.demo.models.compositKey;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class AuthoritiesId implements Serializable {
    private Long userId;
    private String authority;

    @Override
    public int hashCode() {
        return Objects.hash(userId, authority);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof AuthoritiesId)) return false;

        AuthoritiesId that = (AuthoritiesId) obj;
        return Objects.equals(userId, that.userId) && Objects.equals(authority, that.authority);
    }
}
