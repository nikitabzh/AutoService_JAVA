package com.autoservice.service;

import com.autoservice.dao.OwnerDao;
import com.autoservice.model.Owner;
import java.sql.SQLException;
import java.util.List;

public class OwnerService {
    private final OwnerDao ownerDao = new OwnerDao();

    // Получить список владельцев
    public List<Owner> getOwners(String query, int page, int pageSize) throws SQLException {
        return ownerDao.findOwners(query, page, pageSize);
    }

    // Высчитать общее количество страниц (бизнес-логика переехала сюда!)
    public int getPagesCount(String query, int pageSize) throws SQLException {
        int total = ownerDao.countOwners(query);
        return (int) Math.ceil((double) total / pageSize);
    }

    public Owner getOwnerById(int id) throws SQLException {
        return ownerDao.findById(id);
    }

    public void saveOwner(Owner owner) throws SQLException {
        // Здесь в будущем можно добавить проверки, например:
        // if (owner.getPhone().length() < 5) throw new IllegalArgumentException("Плохой телефон");
        ownerDao.save(owner);
    }

    public void deleteOwner(int id) throws SQLException {
        ownerDao.delete(id);
    }
}