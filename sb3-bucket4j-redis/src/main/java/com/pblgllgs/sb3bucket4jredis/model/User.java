package com.pblgllgs.sb3bucket4jredis.model;
/*
 *
 * @author pblgl
 * Created on 25-04-2024
 *
 */
import java.io.Serializable;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="user_rate")
public class User implements Serializable{

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @Column(name = "limit_rate")
    private int limitRate;

}
