package com.example.web_yl241.service;


import com.example.web_yl241.Dao.RoleDao;
import com.example.web_yl241.bean.Role;

import java.util.List;

public class RoleService {
    RoleDao rd;

    public RoleService() {
        super();
        rd = new RoleDao();
    }

    // 查询所有用户类别
    public List<Role> AllRole() {
        return rd.AllRole();
    }

    public int AddRole(Role r) {
        return rd.AddRole(r);
    }

    public int DeleteRoleById(Role r) {
        return rd.DeleteRoleById(r);
    }

    public int UpdateRoleById(Role r) {
        return rd.UpdateRoleById(r);
    }
}
