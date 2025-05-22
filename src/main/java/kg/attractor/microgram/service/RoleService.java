package kg.attractor.microgram.service;

import kg.attractor.microgram.models.Role;

public interface RoleService {
    Role findRoleByName(String name);
}
