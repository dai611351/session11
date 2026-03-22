package BaiTap5.service;

import BaiTap5.model.Doctor;
import BaiTap5.repository.DoctorRepository;

import java.util.List;

public class DoctorService {
    private DoctorRepository repo = new DoctorRepository();

    public void showAll() throws Exception {
        List<Doctor> list = repo.findAll();
        for (Doctor d : list) {
            System.out.println(d.getId() + " - " + d.getName() + " - " + d.getSpecialty());
        }
    }

    public void addDoctor(Doctor doctor) throws Exception {
        repo.insert(doctor);
        System.out.println("Thêm thành công!");
    }

    public void statistic() throws Exception {
        repo.countBySpecialty();
    }
}