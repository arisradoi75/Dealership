package com.exemple.companie.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cars")
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nr_Inmatriculare")
    private String nrInmatriculare;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String model;

    private String culoare;

    @Column(name = "an_fabricatie")
    private int anFabricatie;

    @Column(name = "tip_combustibil")
    private String tipCombustibil;

    private int putere;

    private double pret;

    private boolean isRented = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "car_type" , nullable = false)
    private CarType carType;

    public Car(Long id, String nrInmatriculare, String marca, String model, String culoare, int anFabricatie, String tipCombustibil, int putere, double pret ,  CarType carType , boolean isRented) {
        this.id = id;
        this.nrInmatriculare = nrInmatriculare;
        this.marca = marca;
        this.model = model;
        this.culoare = culoare;
        this.anFabricatie = anFabricatie;
        this.tipCombustibil = tipCombustibil;
        this.putere = putere;
        this.pret = pret;
        this.carType = carType;
        this.isRented = isRented;
    }

    public Car() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNrInmatriculare() {
        return nrInmatriculare;
    }

    public void setNrInmatriculare(String nrInmatriculare) {
        this.nrInmatriculare = nrInmatriculare;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getCuloare() {
        return culoare;
    }

    public void setCuloare(String culoare) {
        this.culoare = culoare;
    }

    public int getAnFabricatie() {
        return anFabricatie;
    }

    public void setAnFabricatie(int anFabricatie) {
        this.anFabricatie = anFabricatie;
    }

    public String getTipCombustibil() {
        return tipCombustibil;
    }

    public void setTipCombustibil(String tipCombustibil) {
        this.tipCombustibil = tipCombustibil;
    }

    public int getPutere() {
        return putere;
    }

    public void setPutere(int putere) {
        this.putere = putere;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }

    public boolean isRented() {
        return isRented;
    }

    public void setRented(boolean rented) {
        isRented = rented;
    }
}
