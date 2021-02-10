'use strict';

var utils = require('../utils/writer.js');
var Default = require('../service/DefaultService');

module.exports.exampleGET = function exampleGET (req, res, next) {
  Default.exampleGET()
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.pingGET = function pingGET (req, res, next) {
  Default.pingGET()
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.sisGET = function sisGET (req, res, next, limit, offset) {
  Default.sisGET(limit, offset)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.sisPOST = function sisPOST (req, res, next, body) {
  Default.sisPOST(body)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};

module.exports.sisSorIdGET = function sisSorIdGET (req, res, next, sorId) {
  Default.sisSorIdGET(sorId)
    .then(function (response) {
      utils.writeJson(res, response);
    })
    .catch(function (response) {
      utils.writeJson(res, response);
    });
};
