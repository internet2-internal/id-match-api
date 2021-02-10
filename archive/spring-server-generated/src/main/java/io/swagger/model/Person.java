package io.swagger.model;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.model.PersonAddress;
import io.swagger.model.PersonEmailAddress;
import io.swagger.model.PersonIdentifier;
import io.swagger.model.PersonNames;
import io.swagger.model.PersonTelephoneNumber;
import java.util.ArrayList;
import java.util.List;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.*;

/**
 * Person
 */
@Validated
@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2020-09-18T00:44:36.737Z[GMT]")


public class Person   {
  @JsonProperty("sorId")
  private Integer sorId = null;

  @JsonProperty("dateOfBirth")
  private String dateOfBirth = null;

  @JsonProperty("names")
  @Valid
  private List<PersonNames> names = null;

  @JsonProperty("address")
  @Valid
  private List<PersonAddress> address = null;

  @JsonProperty("emailAddress")
  @Valid
  private List<PersonEmailAddress> emailAddress = null;

  @JsonProperty("identifier")
  @Valid
  private List<PersonIdentifier> identifier = null;

  @JsonProperty("primaryAffiliation")
  private String primaryAffiliation = null;

  @JsonProperty("gender")
  private String gender = null;

  @JsonProperty("telephoneNumber")
  @Valid
  private List<PersonTelephoneNumber> telephoneNumber = null;

  public Person sorId(Integer sorId) {
    this.sorId = sorId;
    return this;
  }

  /**
   * Get sorId
   * @return sorId
  **/
  @ApiModelProperty(required = true, value = "")
      @NotNull

    public Integer getSorId() {
    return sorId;
  }

  public void setSorId(Integer sorId) {
    this.sorId = sorId;
  }

  public Person dateOfBirth(String dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
    return this;
  }

  /**
   * Get dateOfBirth
   * @return dateOfBirth
  **/
  @ApiModelProperty(value = "")
  
    public String getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(String dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  public Person names(List<PersonNames> names) {
    this.names = names;
    return this;
  }

  public Person addNamesItem(PersonNames namesItem) {
    if (this.names == null) {
      this.names = new ArrayList<PersonNames>();
    }
    this.names.add(namesItem);
    return this;
  }

  /**
   * Get names
   * @return names
  **/
  @ApiModelProperty(value = "")
      @Valid
    public List<PersonNames> getNames() {
    return names;
  }

  public void setNames(List<PersonNames> names) {
    this.names = names;
  }

  public Person address(List<PersonAddress> address) {
    this.address = address;
    return this;
  }

  public Person addAddressItem(PersonAddress addressItem) {
    if (this.address == null) {
      this.address = new ArrayList<PersonAddress>();
    }
    this.address.add(addressItem);
    return this;
  }

  /**
   * Get address
   * @return address
  **/
  @ApiModelProperty(value = "")
      @Valid
    public List<PersonAddress> getAddress() {
    return address;
  }

  public void setAddress(List<PersonAddress> address) {
    this.address = address;
  }

  public Person emailAddress(List<PersonEmailAddress> emailAddress) {
    this.emailAddress = emailAddress;
    return this;
  }

  public Person addEmailAddressItem(PersonEmailAddress emailAddressItem) {
    if (this.emailAddress == null) {
      this.emailAddress = new ArrayList<PersonEmailAddress>();
    }
    this.emailAddress.add(emailAddressItem);
    return this;
  }

  /**
   * Get emailAddress
   * @return emailAddress
  **/
  @ApiModelProperty(value = "")
      @Valid
    public List<PersonEmailAddress> getEmailAddress() {
    return emailAddress;
  }

  public void setEmailAddress(List<PersonEmailAddress> emailAddress) {
    this.emailAddress = emailAddress;
  }

  public Person identifier(List<PersonIdentifier> identifier) {
    this.identifier = identifier;
    return this;
  }

  public Person addIdentifierItem(PersonIdentifier identifierItem) {
    if (this.identifier == null) {
      this.identifier = new ArrayList<PersonIdentifier>();
    }
    this.identifier.add(identifierItem);
    return this;
  }

  /**
   * Get identifier
   * @return identifier
  **/
  @ApiModelProperty(value = "")
      @Valid
    public List<PersonIdentifier> getIdentifier() {
    return identifier;
  }

  public void setIdentifier(List<PersonIdentifier> identifier) {
    this.identifier = identifier;
  }

  public Person primaryAffiliation(String primaryAffiliation) {
    this.primaryAffiliation = primaryAffiliation;
    return this;
  }

  /**
   * Get primaryAffiliation
   * @return primaryAffiliation
  **/
  @ApiModelProperty(value = "")
  
    public String getPrimaryAffiliation() {
    return primaryAffiliation;
  }

  public void setPrimaryAffiliation(String primaryAffiliation) {
    this.primaryAffiliation = primaryAffiliation;
  }

  public Person gender(String gender) {
    this.gender = gender;
    return this;
  }

  /**
   * Get gender
   * @return gender
  **/
  @ApiModelProperty(value = "")
  
    public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public Person telephoneNumber(List<PersonTelephoneNumber> telephoneNumber) {
    this.telephoneNumber = telephoneNumber;
    return this;
  }

  public Person addTelephoneNumberItem(PersonTelephoneNumber telephoneNumberItem) {
    if (this.telephoneNumber == null) {
      this.telephoneNumber = new ArrayList<PersonTelephoneNumber>();
    }
    this.telephoneNumber.add(telephoneNumberItem);
    return this;
  }

  /**
   * Get telephoneNumber
   * @return telephoneNumber
  **/
  @ApiModelProperty(value = "")
      @Valid
    public List<PersonTelephoneNumber> getTelephoneNumber() {
    return telephoneNumber;
  }

  public void setTelephoneNumber(List<PersonTelephoneNumber> telephoneNumber) {
    this.telephoneNumber = telephoneNumber;
  }


  @Override
  public boolean equals(java.lang.Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Person person = (Person) o;
    return Objects.equals(this.sorId, person.sorId) &&
        Objects.equals(this.dateOfBirth, person.dateOfBirth) &&
        Objects.equals(this.names, person.names) &&
        Objects.equals(this.address, person.address) &&
        Objects.equals(this.emailAddress, person.emailAddress) &&
        Objects.equals(this.identifier, person.identifier) &&
        Objects.equals(this.primaryAffiliation, person.primaryAffiliation) &&
        Objects.equals(this.gender, person.gender) &&
        Objects.equals(this.telephoneNumber, person.telephoneNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sorId, dateOfBirth, names, address, emailAddress, identifier, primaryAffiliation, gender, telephoneNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Person {\n");
    
    sb.append("    sorId: ").append(toIndentedString(sorId)).append("\n");
    sb.append("    dateOfBirth: ").append(toIndentedString(dateOfBirth)).append("\n");
    sb.append("    names: ").append(toIndentedString(names)).append("\n");
    sb.append("    address: ").append(toIndentedString(address)).append("\n");
    sb.append("    emailAddress: ").append(toIndentedString(emailAddress)).append("\n");
    sb.append("    identifier: ").append(toIndentedString(identifier)).append("\n");
    sb.append("    primaryAffiliation: ").append(toIndentedString(primaryAffiliation)).append("\n");
    sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
    sb.append("    telephoneNumber: ").append(toIndentedString(telephoneNumber)).append("\n");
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
