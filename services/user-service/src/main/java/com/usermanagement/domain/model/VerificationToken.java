package com.usermanagement.domain.model;

import jakarta.persistence.*;

import java.util.Date;


@Entity
public class VerificationToken {

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  private String token;

  private Date expirationDate;


  @OneToOne
  @JoinColumn(name = "userId")
  private User user;

  public VerificationToken() {
  }

  public VerificationToken(Long id, String token, Date expirationDate, User user) {
    this.id = id;
    this.token = token;
    this.expirationDate = expirationDate;
    this.user = user;
  }

  public VerificationToken(String token, User user) {
    this.token = token;
    this.user = user;
    this.expirationDate = calculateExpirationTime();

  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getToken() {
    return token;
  }

  public void setToken(String token) {
    this.token = token;
  }

  public Date getExpirationDate() {
    return expirationDate;
  }

  public void setExpirationDate(Date expirationDate) {
    this.expirationDate = expirationDate;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public static Date calculateExpirationTime() {
    long expirationTimeInMinutes = 10;
    long expirationTimeInMilliseconds = expirationTimeInMinutes * 60 * 1000;
    return new Date(System.currentTimeMillis() + expirationTimeInMilliseconds);
  }
}

