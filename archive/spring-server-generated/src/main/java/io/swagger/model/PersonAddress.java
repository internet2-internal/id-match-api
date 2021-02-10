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
 * PersonAddress
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2020-09-18T00:44:36.737Z[GMT]")


public class PersonAddress   {
  @JsonProperty("country")
  private String country = null;

  @JsonProperty("formatted")
  private String formatted = null;

  @JsonProperty("language")
  private String language = null;

  @JsonProperty("locality")
  private String locality = null;

  @JsonProperty("postalCode")
  private String postalCode = null;

  @JsonProperty("region")
  private String region = null;

  @JsonProperty("room")
  private String room = null;

  @JsonProperty("streetAddress")
  private String streetAddress = null;

  @JsonProperty("type")
  private String type = null;

  @JsonProperty("verified")
  private String verified = null;

  public PersonAddress country(String country) {
    this.country = country;
    return this;
  }

  /**
   * Get country
   * @return country
  **/
  @ApiModelProperty(value = "")
  
    public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public PersonAddress formatted(String formatted) {
    this.formatted = formatted;
    return this;
  }

  /**
   * Get formatted
   * @return formatted
  **/
  @ApiModelProperty(value = "")
  
    public String getFormatted() {
    return formatted;
  }

  public void setFormatted(String formatted) {
    this.formatted = formatted;
  }

  public PersonAddress language(String language) {
    this.language = language;
    return this;
  }

  /**
   * Get language
   * @return language
  **/
  @ApiModelProperty(value = "")
  
    public String getLanguage() {
    return language;
  }

  public void setLanguage(String language) {
    this.language = language;
  }

  public PersonAddress locality(String locality) {
    this.locality = locality;
    return this;
  }

  /**
   * Get locality
   * @return locality
  **/
  @ApiModelProperty(value = "")
  
    public String getLocality() {
    return locality;
  }

  public void setLocality(String locality) {
    this.locality = locality;
  }

  public PersonAddress postalCode(String postalCode) {
    this.postalCode = postalCode;
    return this;
  }

  /**
   * Get postalCode
   * @return postalCode
  **/
  @ApiModelProperty(value = "")
  
    public String getPostalCode() {
    return postalCode;
  }

  public void setPostalCode(String postalCode) {
    this.postalCode = postalCode;
  }

  public PersonAddress region(String region) {
    this.region = region;
    return this;
  }

  /**
   * Get region
   * @return region
  **/
  @ApiModelProperty(value = "")
  
    public String getRegion() {
    return region;
  }

  public void setRegion(String region) {
    this.region = region;
  }

  public PersonAddress room(String room) {
    this.room = room;
    return this;
  }

  /**
   * Get room
   * @return room
  **/
  @ApiModelProperty(value = "")
  
    public String getRoom() {
    return room;
  }

  public void setRoom(String room) {
    this.room = room;
  }

  public PersonAddress streetAddress(String streetAddress) {
    this.streetAddress = streetAddress;
    return this;
  }

  /**
   * Get streetAddress
   * @return streetAddress
  **/
  @ApiModelProperty(value = "")
  
    public String getStreetAddress() {
    return streetAddress;
  }

  public void setStreetAddress(String streetAddress) {
    this.streetAddress = streetAddress;
  }

  public PersonAddress type(String type) {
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

  public PersonAddress verified(String verified) {
    this.verified = verified;
    return this;
  }

  /**
   * Get verified
   * @return verified
  **/
  @ApiModelProperty(value = "")
  
    public String getVerified() {
    return verified;
  }

  public void setVerified(String verified) {
    this.verified = verified;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PersonAddress personAddress = (PersonAddress) o;
    return Objects.equals(this.country, personAddress.country) &&
        Objects.equals(this.formatted, personAddress.formatted) &&
        Objects.equals(this.language, personAddress.language) &&
        Objects.equals(this.locality, personAddress.locality) &&
        Objects.equals(this.postalCode, personAddress.postalCode) &&
        Objects.equals(this.region, personAddress.region) &&
        Objects.equals(this.room, personAddress.room) &&
        Objects.equals(this.streetAddress, personAddress.streetAddress) &&
        Objects.equals(this.type, personAddress.type) &&
        Objects.equals(this.verified, personAddress.verified);
  }

  @Override
  public int hashCode() {
    return Objects.hash(country, formatted, language, locality, postalCode, region, room, streetAddress, type, verified);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PersonAddress {\n");
    
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    formatted: ").append(toIndentedString(formatted)).append("\n");
    sb.append("    language: ").append(toIndentedString(language)).append("\n");
    sb.append("    locality: ").append(toIndentedString(locality)).append("\n");
    sb.append("    postalCode: ").append(toIndentedString(postalCode)).append("\n");
    sb.append("    region: ").append(toIndentedString(region)).append("\n");
    sb.append("    room: ").append(toIndentedString(room)).append("\n");
    sb.append("    streetAddress: ").append(toIndentedString(streetAddress)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    verified: ").append(toIndentedString(verified)).append("\n");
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
