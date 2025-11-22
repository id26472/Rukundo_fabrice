package _26472.q8;

import java.time.LocalDate;

public class Section extends Library {
    private String sectionName;
    private String sectionCode;

    public Section(int id, LocalDate createdDate, LocalDate updatedDate,
                   String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode)
            throws LibraryDataException {
        super(id, createdDate, updatedDate, libraryName, location, phoneNumber);
        if (sectionName == null || sectionName.trim().isEmpty()) throw new LibraryDataException("Section name required");
        if (sectionCode == null || sectionCode.length() < 3) throw new LibraryDataException("Section code must be ≥ 3 chars");
        this.sectionName = sectionName;
        this.sectionCode = sectionCode;
    }

    public String getSectionName() { return sectionName; }
    public String getSectionCode() { return sectionCode; }
}