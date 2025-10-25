package org.mikufans.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class History implements Serializable {
  private String id;
  private Integer userId;
  private String subId;
  private Boolean isLove = false;
  private String videoUrl;
  private String name;
  private String nameCn;
  private String cover;
  private String episodeId;
  private Integer episodeIndex;
  private Long position;
  private Long time;
}
