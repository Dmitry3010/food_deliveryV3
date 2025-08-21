package demo.dto;

public class CategoryIdDto {

    private int categoryId;

    public CategoryIdDto(int categoryId) {
        this.categoryId = categoryId;
    }

    public CategoryIdDto() {
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }
}
