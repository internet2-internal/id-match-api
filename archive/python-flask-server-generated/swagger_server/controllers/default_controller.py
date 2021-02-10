import connexion
import six

from swagger_server.models.inline_response200 import InlineResponse200  # noqa: E501
from swagger_server.models.inline_response400 import InlineResponse400  # noqa: E501
from swagger_server.models.person import Person  # noqa: E501
from swagger_server import util


def example_get():  # noqa: E501
    """Server example operation

    This is an example operation to show how security is applied to the call. # noqa: E501


    :rtype: None
    """
    return 'do some magic!'


def ping_get():  # noqa: E501
    """Server heartbeat operation

    This operation shows how to override the global security defined above, as we want to open it up for all users. # noqa: E501


    :rtype: None
    """
    return 'do some magic!'


def sis_get(limit=None, offset=None):  # noqa: E501
    """sis_get

    Returns a list of people # noqa: E501

    :param limit: Limits the number of items on a page
    :type limit: int
    :param offset: Specifies the page number of the artists to be displayed
    :type offset: int

    :rtype: List[Person]
    """
    return 'do some magic!'


def sis_post(body):  # noqa: E501
    """sis_post

    Get a reference ID for an SoR person # noqa: E501

    :param body: 
    :type body: dict | bytes

    :rtype: None
    """
    if connexion.request.is_json:
        body = Person.from_dict(connexion.request.get_json())  # noqa: E501
    return 'do some magic!'


def sis_sor_id_get(sor_id):  # noqa: E501
    """sis_sor_id_get

    Obtain information about an person from his or her sorId # noqa: E501

    :param sor_id: 
    :type sor_id: str

    :rtype: InlineResponse200
    """
    return 'do some magic!'
