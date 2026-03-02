/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ph.motorph.model.auth;

import java.util.Set;

public class Role {
    private final String name;
    private final Set<String> permissions; // e.g. "CAN_PROCESS_PAYROLL"

    public Role(String name, Set<String> permissions) {
        this.name = name;
        this.permissions = Set.copyOf(permissions);
    }

    public String getName() { return name; }
    public Set<String> getPermissions() { return permissions; }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }
}
