/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Business.Organization;

import Business.Role.Role;
import Business.Role.LogisticsRole;
import java.util.ArrayList;

public class LogisticsOrganization extends Organization {
    private String location;
    private String contactInfo;
    private String missionStatement;
    

    public LogisticsOrganization(String name, String location, String contactInfo, String missionStatement) {
        super(name, Type.Logistics);
        this.location = location;
        this.contactInfo = contactInfo;
        this.missionStatement = missionStatement;
    }

    @Override
    public ArrayList<Role> getSupportedRole() {
        ArrayList<Role> roles = new ArrayList<>();
        roles.add(new LogisticsRole());
        return roles;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public String getMissionStatement() {
        return missionStatement;
    }

    public void setMissionStatement(String missionStatement) {
        this.missionStatement = missionStatement;
    }
    
    
}



