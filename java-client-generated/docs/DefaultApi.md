# DefaultApi

All URIs are relative to *https://virtserver.swaggerhub.com/I2/idMatch/1.0.0*

Method | HTTP request | Description
------------- | ------------- | -------------
[**exampleGet**](DefaultApi.md#exampleGet) | **GET** /example | Server example operation
[**pingGet**](DefaultApi.md#pingGet) | **GET** /ping | Server heartbeat operation
[**sisGet**](DefaultApi.md#sisGet) | **GET** /sis | 
[**sisPost**](DefaultApi.md#sisPost) | **POST** /sis | 
[**sisSorIdGet**](DefaultApi.md#sisSorIdGet) | **GET** /sis/{sorId} | 

<a name="exampleGet"></a>
# **exampleGet**
> exampleGet()

Server example operation

This is an example operation to show how security is applied to the call.

### Example
```java
// Import classes:
//import io.swagger.client.ApiClient;
//import io.swagger.client.ApiException;
//import io.swagger.client.Configuration;
//import io.swagger.client.auth.*;
//import io.swagger.client.api.DefaultApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure OAuth2 access token for authorization: accessCode
OAuth accessCode = (OAuth) defaultClient.getAuthentication("accessCode");
accessCode.setAccessToken("YOUR ACCESS TOKEN");

DefaultApi apiInstance = new DefaultApi();
try {
    apiInstance.exampleGet();
} catch (ApiException e) {
    System.err.println("Exception when calling DefaultApi#exampleGet");
    e.printStackTrace();
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a name="pingGet"></a>
# **pingGet**
> pingGet()

Server heartbeat operation

This operation shows how to override the global security defined above, as we want to open it up for all users.

### Example
```java
// Import classes:
//import io.swagger.client.ApiException;
//import io.swagger.client.api.DefaultApi;


DefaultApi apiInstance = new DefaultApi();
try {
    apiInstance.pingGet();
} catch (ApiException e) {
    System.err.println("Exception when calling DefaultApi#pingGet");
    e.printStackTrace();
}
```

### Parameters
This endpoint does not need any parameter.

### Return type

null (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

<a name="sisGet"></a>
# **sisGet**
> List&lt;Person&gt; sisGet(limit, offset)



Returns a list of people

### Example
```java
// Import classes:
//import io.swagger.client.ApiClient;
//import io.swagger.client.ApiException;
//import io.swagger.client.Configuration;
//import io.swagger.client.auth.*;
//import io.swagger.client.api.DefaultApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure OAuth2 access token for authorization: accessCode
OAuth accessCode = (OAuth) defaultClient.getAuthentication("accessCode");
accessCode.setAccessToken("YOUR ACCESS TOKEN");

DefaultApi apiInstance = new DefaultApi();
Integer limit = 56; // Integer | Limits the number of items on a page
Integer offset = 56; // Integer | Specifies the page number of the artists to be displayed
try {
    List<Person> result = apiInstance.sisGet(limit, offset);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DefaultApi#sisGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **limit** | **Integer**| Limits the number of items on a page | [optional]
 **offset** | **Integer**| Specifies the page number of the artists to be displayed | [optional]

### Return type

[**List&lt;Person&gt;**](Person.md)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

<a name="sisPost"></a>
# **sisPost**
> sisPost(body)



Get a reference ID for an SoR person

### Example
```java
// Import classes:
//import io.swagger.client.ApiClient;
//import io.swagger.client.ApiException;
//import io.swagger.client.Configuration;
//import io.swagger.client.auth.*;
//import io.swagger.client.api.DefaultApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure OAuth2 access token for authorization: accessCode
OAuth accessCode = (OAuth) defaultClient.getAuthentication("accessCode");
accessCode.setAccessToken("YOUR ACCESS TOKEN");

DefaultApi apiInstance = new DefaultApi();
Person body = new Person(); // Person | 
try {
    apiInstance.sisPost(body);
} catch (ApiException e) {
    System.err.println("Exception when calling DefaultApi#sisPost");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**Person**](Person.md)|  |

### Return type

null (empty response body)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

<a name="sisSorIdGet"></a>
# **sisSorIdGet**
> InlineResponse200 sisSorIdGet(sorId)



Obtain information about an person from his or her sorId

### Example
```java
// Import classes:
//import io.swagger.client.ApiClient;
//import io.swagger.client.ApiException;
//import io.swagger.client.Configuration;
//import io.swagger.client.auth.*;
//import io.swagger.client.api.DefaultApi;

ApiClient defaultClient = Configuration.getDefaultApiClient();

// Configure OAuth2 access token for authorization: accessCode
OAuth accessCode = (OAuth) defaultClient.getAuthentication("accessCode");
accessCode.setAccessToken("YOUR ACCESS TOKEN");

DefaultApi apiInstance = new DefaultApi();
String sorId = "sorId_example"; // String | 
try {
    InlineResponse200 result = apiInstance.sisSorIdGet(sorId);
    System.out.println(result);
} catch (ApiException e) {
    System.err.println("Exception when calling DefaultApi#sisSorIdGet");
    e.printStackTrace();
}
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **sorId** | **String**|  |

### Return type

[**InlineResponse200**](InlineResponse200.md)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

