package com.acme.center.platform.profiles.interfaces.acl;

/**
 * ACL facade that exposes Profiles bounded context capabilities to other contexts.
 */
public interface ProfilesContextFacade {
    Long createProfile(String firstName, String lastName, String email, String street, String number, String city, String postalCode, String country);

    Long fetchProfileIdByEmail(String email);
}
