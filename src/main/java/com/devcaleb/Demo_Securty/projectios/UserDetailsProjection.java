package com.devcaleb.Demo_Securty.projectios;

public interface UserDetailsProjection {

    String getUserName();
    String getPassword();
    Long getRole();
    String getAuthority();

}
