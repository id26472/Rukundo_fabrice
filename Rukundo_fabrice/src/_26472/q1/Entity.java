package _26472.q1;

import java.time.LocalDate;

public class Entity {
    private int id;
    private LocalDate createDate;
    private LocalDate updateDate;

    public Entity(int id, LocalDate createDate, LocalDate updateDate) throws HospitalDataException {
        if (id <= 0) {
            throw new HospitalDataException("ID must be greater than 0");
        } else if (createDate != null && updateDate != null) {
            this.id = id;
            this.createDate = createDate;
            this.updateDate = updateDate;
        } else {
            throw new HospitalDataException("Dates must not be null");
        }
    }

    public int getId() {
        return this.id;
    }

    public LocalDate getCreateDate() {
        return this.createDate;
    }

    public LocalDate getUpdateDate() {
        return this.updateDate;
    }
}

