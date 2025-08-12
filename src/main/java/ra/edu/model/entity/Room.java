package ra.edu.model.entity;

public class Room {
    private Integer id;
    private String roomName;
    private String roomType;
    private String status;
    private Boolean delete;
    private Double price;
    private String image;

    public Room() {
    }

    public Room(Integer id, String roomName, String roomType, String status, Boolean delete, Double price, String image) {
        this.id = id;
        this.roomName = roomName;
        this.roomType = roomType;
        this.status = status;
        this.delete = delete;
        this.price = price;
        this.image = image;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean getDelete() {
        return delete;
    }

    public void setDelete(Boolean delete) {
        this.delete = delete;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
