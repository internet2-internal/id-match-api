package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * PersonNames
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2020-09-18T00:44:36.737Z[GMT]")


public class PersonNames   {
  @JsonProperty("type")
  private String type = null;

  @JsonProperty("given")
  private String given = null;

  @JsonProperty("family")
  private String family = null;

  public PersonNames type(String type) {
    this.type = type;
    return this;
  }

  /**
   * Get type
   * @return type
  **/
  @ApiModelProperty(value = "")
  
    public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  public PersonNames given(String given) {
    this.given = given;
    return this;
  }

  /**
   * Get given
   * @return given
  **/
  @ApiModelProperty(value = "")
  
    public String getGiven() {
    return given;
  }

  public void setGiven(String given) {
    this.given = given;
  }

  public PersonNames family(String family) {
    this.family = family;
    return this;
  }

  /**
   * Get family
   * @return family
  **/
  @ApiModelProperty(value = "")
  
    public String getFamily() {
    return family;
  }

  public void setFamily(String family) {
    this.family = family;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PersonNames personNames = (PersonNames) o;
    return Objects.equals(this.type, personNames.type) &&
        Objects.equals(this.given, personNames.given) &&
        Objects.equals(this.family, personNames.family);
  }

  @Override
  public int hashCode() {
    return Objects.hash(type, given, family);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PersonNames {\n");
    
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    given: ").append(toIndentedString(given)).append("\n");
    sb.append("    family: ").append(toIndentedString(family)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(java.lang.Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}
