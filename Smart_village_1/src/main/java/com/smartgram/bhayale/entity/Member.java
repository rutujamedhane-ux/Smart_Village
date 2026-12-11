package com.smartgram.bhayale.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private Integer age;
    private String mobileNumber;
    private String email;
    private String address;
    private Integer wardNumber;
    private String houseNumber;

    private String familyId;
    private Integer numberOfFamilyMembers;
    private Integer numberOfWomen;
    private Integer numberOfChildren;
    private Integer numberOfSeniorCitizens;

    private String occupation;
    private boolean isFarmer;
    private String landArea;
    private String landType;
    private String soilType;
    private String irrigationType;
    private String currentCrop;

    @Enumerated(EnumType.STRING)
    private RegistrationStatus registrationStatus = RegistrationStatus.PENDING;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    public Member() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getWardNumber() { return wardNumber; }
    public void setWardNumber(Integer wardNumber) { this.wardNumber = wardNumber; }

    public String getHouseNumber() { return houseNumber; }
    public void setHouseNumber(String houseNumber) { this.houseNumber = houseNumber; }

    public String getFamilyId() { return familyId; }
    public void setFamilyId(String familyId) { this.familyId = familyId; }

    public Integer getNumberOfFamilyMembers() { return numberOfFamilyMembers; }
    public void setNumberOfFamilyMembers(Integer numberOfFamilyMembers) { this.numberOfFamilyMembers = numberOfFamilyMembers; }

    public Integer getNumberOfWomen() { return numberOfWomen; }
    public void setNumberOfWomen(Integer numberOfWomen) { this.numberOfWomen = numberOfWomen; }

    public Integer getNumberOfChildren() { return numberOfChildren; }
    public void setNumberOfChildren(Integer numberOfChildren) { this.numberOfChildren = numberOfChildren; }

    public Integer getNumberOfSeniorCitizens() { return numberOfSeniorCitizens; }
    public void setNumberOfSeniorCitizens(Integer numberOfSeniorCitizens) { this.numberOfSeniorCitizens = numberOfSeniorCitizens; }

    public String getOccupation() { return occupation; }
    public void setOccupation(String occupation) { this.occupation = occupation; }

    public boolean isFarmer() { return isFarmer; }
    public void setFarmer(boolean farmer) { isFarmer = farmer; }

    public String getLandArea() { return landArea; }
    public void setLandArea(String landArea) { this.landArea = landArea; }

    public String getLandType() { return landType; }
    public void setLandType(String landType) { this.landType = landType; }

    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }

    public String getIrrigationType() { return irrigationType; }
    public void setIrrigationType(String irrigationType) { this.irrigationType = irrigationType; }

    public String getCurrentCrop() { return currentCrop; }
    public void setCurrentCrop(String currentCrop) { this.currentCrop = currentCrop; }

    public RegistrationStatus getRegistrationStatus() { return registrationStatus; }
    public void setRegistrationStatus(RegistrationStatus registrationStatus) { this.registrationStatus = registrationStatus; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
