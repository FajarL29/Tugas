package models;

/**
 * ENCAPSULATION - OOP Pillar
 * User class demonstrates encapsulation with private fields and controlled access.
 */
public class User {
    // ENCAPSULATION: All fields are private
    private int userId;
    private String name;
    private String email;
    private String profilePictureUrl;

    public User(int userId, String name, String email, String profilePictureUrl) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profilePictureUrl = profilePictureUrl;
    }

    // ENCAPSULATION: Getters and setters provide controlled access
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getProfilePictureUrl() { return profilePictureUrl; }
    public void setProfilePictureUrl(String profilePictureUrl) { this.profilePictureUrl = profilePictureUrl; }
}