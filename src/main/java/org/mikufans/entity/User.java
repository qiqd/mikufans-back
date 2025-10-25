package org.mikufans.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User implements Serializable {
  @TableId(type = IdType.AUTO)
  private Integer id;
  private String name;
  private String email;
  private String password;
  private String avatar;
  private LocalDateTime createTime;
  private LocalDateTime updateTime;
}
