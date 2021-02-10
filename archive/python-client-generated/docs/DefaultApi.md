# swagger_client.DefaultApi

All URIs are relative to *https://virtserver.swaggerhub.com/I2/idMatch/1.0.0*

Method | HTTP request | Description
------------- | ------------- | -------------
[**example_get**](DefaultApi.md#example_get) | **GET** /example | Server example operation
[**ping_get**](DefaultApi.md#ping_get) | **GET** /ping | Server heartbeat operation
[**sis_get**](DefaultApi.md#sis_get) | **GET** /sis | 
[**sis_post**](DefaultApi.md#sis_post) | **POST** /sis | 
[**sis_sor_id_get**](DefaultApi.md#sis_sor_id_get) | **GET** /sis/{sorId} | 

# **example_get**
> example_get()

Server example operation

This is an example operation to show how security is applied to the call.

### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# Configure OAuth2 access token for authorization: accessCode
configuration = swagger_client.Configuration()
configuration.access_token = 'YOUR_ACCESS_TOKEN'

# create an instance of the API class
api_instance = swagger_client.DefaultApi(swagger_client.ApiClient(configuration))

try:
    # Server example operation
    api_instance.example_get()
except ApiException as e:
    print("Exception when calling DefaultApi->example_get: %s\n" % e)
```

### Parameters
This endpoint does not need any parameter.

### Return type

void (empty response body)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **ping_get**
> ping_get()

Server heartbeat operation

This operation shows how to override the global security defined above, as we want to open it up for all users.

### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# create an instance of the API class
api_instance = swagger_client.DefaultApi()

try:
    # Server heartbeat operation
    api_instance.ping_get()
except ApiException as e:
    print("Exception when calling DefaultApi->ping_get: %s\n" % e)
```

### Parameters
This endpoint does not need any parameter.

### Return type

void (empty response body)

### Authorization

No authorization required

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: Not defined

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **sis_get**
> list[Person] sis_get(limit=limit, offset=offset)



Returns a list of people

### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# Configure OAuth2 access token for authorization: accessCode
configuration = swagger_client.Configuration()
configuration.access_token = 'YOUR_ACCESS_TOKEN'

# create an instance of the API class
api_instance = swagger_client.DefaultApi(swagger_client.ApiClient(configuration))
limit = 56 # int | Limits the number of items on a page (optional)
offset = 56 # int | Specifies the page number of the artists to be displayed (optional)

try:
    api_response = api_instance.sis_get(limit=limit, offset=offset)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling DefaultApi->sis_get: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **limit** | **int**| Limits the number of items on a page | [optional] 
 **offset** | **int**| Specifies the page number of the artists to be displayed | [optional] 

### Return type

[**list[Person]**](Person.md)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **sis_post**
> sis_post(body)



Get a reference ID for an SoR person

### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# Configure OAuth2 access token for authorization: accessCode
configuration = swagger_client.Configuration()
configuration.access_token = 'YOUR_ACCESS_TOKEN'

# create an instance of the API class
api_instance = swagger_client.DefaultApi(swagger_client.ApiClient(configuration))
body = swagger_client.Person() # Person | 

try:
    api_instance.sis_post(body)
except ApiException as e:
    print("Exception when calling DefaultApi->sis_post: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **body** | [**Person**](Person.md)|  | 

### Return type

void (empty response body)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: application/json
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

# **sis_sor_id_get**
> InlineResponse200 sis_sor_id_get(sor_id)



Obtain information about an person from his or her sorId

### Example
```python
from __future__ import print_function
import time
import swagger_client
from swagger_client.rest import ApiException
from pprint import pprint

# Configure OAuth2 access token for authorization: accessCode
configuration = swagger_client.Configuration()
configuration.access_token = 'YOUR_ACCESS_TOKEN'

# create an instance of the API class
api_instance = swagger_client.DefaultApi(swagger_client.ApiClient(configuration))
sor_id = 'sor_id_example' # str | 

try:
    api_response = api_instance.sis_sor_id_get(sor_id)
    pprint(api_response)
except ApiException as e:
    print("Exception when calling DefaultApi->sis_sor_id_get: %s\n" % e)
```

### Parameters

Name | Type | Description  | Notes
------------- | ------------- | ------------- | -------------
 **sor_id** | **str**|  | 

### Return type

[**InlineResponse200**](InlineResponse200.md)

### Authorization

[accessCode](../README.md#accessCode)

### HTTP request headers

 - **Content-Type**: Not defined
 - **Accept**: application/json

[[Back to top]](#) [[Back to API list]](../README.md#documentation-for-api-endpoints) [[Back to Model list]](../README.md#documentation-for-models) [[Back to README]](../README.md)

