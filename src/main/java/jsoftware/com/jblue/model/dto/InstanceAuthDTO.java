/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsoftware.com.jblue.model.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import jsoftware.com.jutil.db.JDBMapObject;

/**
 *
 * @author juanp
 */
public class InstanceAuthDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String uuid;
    private int committee_id;
    private int office_id;
    private int colony_id;
    private int municipality_id;
    private int state_id;
    private String office_sys_name;
    private String master_user;
    private String password_user;
    private int owner_id;
    private String owner_name;
    private int employee_default;
    private String name_employee_default;
    private String db_user;
    private int employee_id;
    private int last_employee_update;
    private int status;
    private LocalDateTime date_update;
    private LocalDateTime date_register;
    private LocalDateTime date_end;

    public InstanceAuthDTO() {
        this.id = -1;
        this.uuid = null;
        this.committee_id = -1;
        this.office_id = -1;
        this.colony_id = -1;
        this.municipality_id = -1;
        this.state_id = -1;
        this.office_sys_name = null;
        this.master_user = null;
        this.password_user = null;
        this.owner_id = -1;
        this.owner_name = null;
        this.employee_default = -1;
        this.name_employee_default = null;
        this.db_user = null;
        this.employee_id = -1;
        this.last_employee_update = -1;
        this.status = -1;
        this.date_update = null;
        this.date_register = null;
        this.date_end = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public int getCommittee_id() {
        return committee_id;
    }

    public void setCommittee_id(int committee_id) {
        this.committee_id = committee_id;
    }

    public int getOffice_id() {
        return office_id;
    }

    public void setOffice_id(int office_id) {
        this.office_id = office_id;
    }

    public int getColony_id() {
        return colony_id;
    }

    public void setColony_id(int colony_id) {
        this.colony_id = colony_id;
    }

    public int getMunicipality_id() {
        return municipality_id;
    }

    public void setMunicipality_id(int municipality_id) {
        this.municipality_id = municipality_id;
    }

    public int getState_id() {
        return state_id;
    }

    public void setState_id(int state_id) {
        this.state_id = state_id;
    }

    public String getOffice_sys_name() {
        return office_sys_name;
    }

    public void setOffice_sys_name(String office_sys_name) {
        this.office_sys_name = office_sys_name;
    }

    public String getMaster_user() {
        return master_user;
    }

    public void setMaster_user(String master_user) {
        this.master_user = master_user;
    }

    public String getPassword_user() {
        return password_user;
    }

    public void setPassword_user(String password_user) {
        this.password_user = password_user;
    }

    public int getOwner_id() {
        return owner_id;
    }

    public void setOwner_id(int owner_id) {
        this.owner_id = owner_id;
    }

    public String getOwner_name() {
        return owner_name;
    }

    public void setOwner_name(String owner_name) {
        this.owner_name = owner_name;
    }

    public int getEmployee_default() {
        return employee_default;
    }

    public void setEmployee_default(int employee_default) {
        this.employee_default = employee_default;
    }

    public String getName_employee_default() {
        return name_employee_default;
    }

    public void setName_employee_default(String name_employee_default) {
        this.name_employee_default = name_employee_default;
    }

    public String getDb_user() {
        return db_user;
    }

    public void setDb_user(String db_user) {
        this.db_user = db_user;
    }

    public int getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }

    public int getLast_employee_update() {
        return last_employee_update;
    }

    public void setLast_employee_update(int last_employee_update) {
        this.last_employee_update = last_employee_update;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getDate_update() {
        return date_update;
    }

    public void setDate_update(LocalDateTime date_update) {
        this.date_update = date_update;
    }

    public LocalDateTime getDate_register() {
        return date_register;
    }

    public void setDate_register(LocalDateTime date_register) {
        this.date_register = date_register;
    }

    public LocalDateTime getDate_end() {
        return date_end;
    }

    public void setDate_end(LocalDateTime date_end) {
        this.date_end = date_end;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 47 * hash + this.id;
        hash = 47 * hash + Objects.hashCode(this.uuid);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final InstanceAuthDTO other = (InstanceAuthDTO) obj;
        if (this.id != other.id) {
            return false;
        }
        return Objects.equals(this.uuid, other.uuid);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("InstanceAuthDTO{");
        sb.append("id=").append(id);
        sb.append(", uuid=").append(uuid);
        sb.append(", committee_id=").append(committee_id);
        sb.append(", office_id=").append(office_id);
        sb.append(", colony_id=").append(colony_id);
        sb.append(", municipality_id=").append(municipality_id);
        sb.append(", state_id=").append(state_id);
        sb.append(", office_sys_name=").append(office_sys_name);
        sb.append(", master_user=").append(master_user);
        sb.append(", password_user=").append(password_user);
        sb.append(", owner_id=").append(owner_id);
        sb.append(", owner_name=").append(owner_name);
        sb.append(", employee_default=").append(employee_default);
        sb.append(", name_employee_default=").append(name_employee_default);
        sb.append(", db_user=").append(db_user);
        sb.append(", employee_id=").append(employee_id);
        sb.append(", last_employee_update=").append(last_employee_update);
        sb.append(", status=").append(status);
        sb.append(", date_update=").append(date_update);
        sb.append(", date_register=").append(date_register);
        sb.append(", date_end=").append(date_end);
        sb.append('}');
        return sb.toString();
    }

}
