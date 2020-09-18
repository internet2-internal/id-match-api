'use strict';


/**
 * Server example operation
 * This is an example operation to show how security is applied to the call.
 *
 * no response value expected for this operation
 **/
exports.exampleGET = function() {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Server heartbeat operation
 * This operation shows how to override the global security defined above, as we want to open it up for all users.
 *
 * no response value expected for this operation
 **/
exports.pingGET = function() {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Returns a list of people
 *
 * limit Integer Limits the number of items on a page (optional)
 * offset Integer Specifies the page number of the artists to be displayed (optional)
 * returns List
 **/
exports.sisGET = function(limit,offset) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = [ {
  "identifier" : [ {
    "id" : "id",
    "type" : "type"
  }, {
    "id" : "id",
    "type" : "type"
  } ],
  "emailAddress" : [ {
    "address" : "address",
    "verified" : "verified",
    "type" : "type"
  }, {
    "address" : "address",
    "verified" : "verified",
    "type" : "type"
  } ],
  "names" : [ {
    "given" : "given",
    "type" : "type",
    "family" : "family"
  }, {
    "given" : "given",
    "type" : "type",
    "family" : "family"
  } ],
  "address" : [ {
    "country" : "country",
    "streetAddress" : "streetAddress",
    "formatted" : "formatted",
    "postalCode" : "postalCode",
    "locality" : "locality",
    "verified" : "verified",
    "language" : "language",
    "region" : "region",
    "type" : "type",
    "room" : "room"
  }, {
    "country" : "country",
    "streetAddress" : "streetAddress",
    "formatted" : "formatted",
    "postalCode" : "postalCode",
    "locality" : "locality",
    "verified" : "verified",
    "language" : "language",
    "region" : "region",
    "type" : "type",
    "room" : "room"
  } ],
  "telephoneNumber" : [ {
    "number" : "number",
    "type" : "type"
  }, {
    "number" : "number",
    "type" : "type"
  } ],
  "gender" : "gender",
  "sorId" : 0,
  "dateOfBirth" : "dateOfBirth",
  "primaryAffiliation" : "primaryAffiliation"
}, {
  "identifier" : [ {
    "id" : "id",
    "type" : "type"
  }, {
    "id" : "id",
    "type" : "type"
  } ],
  "emailAddress" : [ {
    "address" : "address",
    "verified" : "verified",
    "type" : "type"
  }, {
    "address" : "address",
    "verified" : "verified",
    "type" : "type"
  } ],
  "names" : [ {
    "given" : "given",
    "type" : "type",
    "family" : "family"
  }, {
    "given" : "given",
    "type" : "type",
    "family" : "family"
  } ],
  "address" : [ {
    "country" : "country",
    "streetAddress" : "streetAddress",
    "formatted" : "formatted",
    "postalCode" : "postalCode",
    "locality" : "locality",
    "verified" : "verified",
    "language" : "language",
    "region" : "region",
    "type" : "type",
    "room" : "room"
  }, {
    "country" : "country",
    "streetAddress" : "streetAddress",
    "formatted" : "formatted",
    "postalCode" : "postalCode",
    "locality" : "locality",
    "verified" : "verified",
    "language" : "language",
    "region" : "region",
    "type" : "type",
    "room" : "room"
  } ],
  "telephoneNumber" : [ {
    "number" : "number",
    "type" : "type"
  }, {
    "number" : "number",
    "type" : "type"
  } ],
  "gender" : "gender",
  "sorId" : 0,
  "dateOfBirth" : "dateOfBirth",
  "primaryAffiliation" : "primaryAffiliation"
} ];
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}


/**
 * Get a reference ID for an SoR person
 *
 * body Person 
 * no response value expected for this operation
 **/
exports.sisPOST = function(body) {
  return new Promise(function(resolve, reject) {
    resolve();
  });
}


/**
 * Obtain information about an person from his or her sorId
 *
 * sorId String 
 * returns inline_response_200
 **/
exports.sisSorIdGET = function(sorId) {
  return new Promise(function(resolve, reject) {
    var examples = {};
    examples['application/json'] = {
  "artist_name" : "artist_name",
  "albums_recorded" : 0,
  "artist_genre" : "artist_genre"
};
    if (Object.keys(examples).length > 0) {
      resolve(examples[Object.keys(examples)[0]]);
    } else {
      resolve();
    }
  });
}

