package org.example.projectbarber.repository;

import org.example.projectbarber.model.Scheduling;

public interface ISchedulingDAO {

    void crateScheduling(Scheduling scheduling);

    Integer getIdByEmail(String email);

}
