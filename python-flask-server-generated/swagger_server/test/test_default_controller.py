# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.inline_response200 import InlineResponse200  # noqa: E501
from swagger_server.models.inline_response400 import InlineResponse400  # noqa: E501
from swagger_server.models.person import Person  # noqa: E501
from swagger_server.test import BaseTestCase


class TestDefaultController(BaseTestCase):
    """DefaultController integration test stubs"""

    def test_example_get(self):
        """Test case for example_get

        Server example operation
        """
        response = self.client.open(
            '/I2/idMatch/1.0.0/example',
            method='GET')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_ping_get(self):
        """Test case for ping_get

        Server heartbeat operation
        """
        response = self.client.open(
            '/I2/idMatch/1.0.0/ping',
            method='GET')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_sis_get(self):
        """Test case for sis_get

        
        """
        query_string = [('limit', 56),
                        ('offset', 56)]
        response = self.client.open(
            '/I2/idMatch/1.0.0/sis',
            method='GET',
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_sis_post(self):
        """Test case for sis_post

        
        """
        body = Person()
        response = self.client.open(
            '/I2/idMatch/1.0.0/sis',
            method='POST',
            data=json.dumps(body),
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_sis_sor_id_get(self):
        """Test case for sis_sor_id_get

        
        """
        response = self.client.open(
            '/I2/idMatch/1.0.0/sis/{sorId}'.format(sor_id='sor_id_example'),
            method='GET')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
