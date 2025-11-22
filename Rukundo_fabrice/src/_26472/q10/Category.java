package _26472.q10;

import java.time.LocalDate;

public class Category extends Store {
    private String categoryName;
    private String categoryCode;

    public Category(int id, LocalDate createdDate, LocalDate updatedDate,
                    String storeName, String address, String email,
                    String categoryName, String categoryCode)
            throws ShoppingDataException {
        super(id, createdDate, updatedDate, storeName, address, email);
        if (categoryName == null || categoryName.trim().isEmpty()) throw new ShoppingDataException("Category name required");
        if (categoryCode == null || categoryCode.length() < 3) throw new ShoppingDataException("Category code ≥ 3 chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}