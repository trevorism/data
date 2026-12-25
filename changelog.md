## 1.6.2

Forward a downstream data service's refusal (4xx) to the caller with its status and message, instead of answering
500. A request for a protected kind now gets the datastore's 403. Downstream failures and lost connections still
answer 500.

## 1.6.1

Type-check the classes that call Apache HttpClient 5 at compile time, so an upgrade that removes or renames a method there
fails the build instead of failing at runtime. No runtime change.

## 1.6.0

Use micronaut-utility-beans 3.0.3 (micronaut-security-utils 4.1.0): a request whose token arrives while a cold instance
is still loading the published key set waits for it instead of being rejected with 401. Start from a JDK AOT cache
trained at deploy time and compile with C1 only, so a cold instance is ready in about half the time without a burst of
compilation memory.

## 1.5.0

Use micronaut-utility-beans 3.0.2 and secure-http-utils 3.4.0: an app token is fetched once per process, shared by
concurrent callers, and refreshed a minute before it expires, so the acceptance suite mints one token per run instead of
one per scenario.

## 1.4.0

Upgrade to Micronaut platform 5.2.11 and Gradle 9.9.4, and run controllers on virtual threads
(`thread-selection: AUTO`), so a slow downstream call no longer holds up other requests on the instance. Libraries
aligned with the platform: micronaut-utility-beans 3.0.1. Upgraded gson 2.15.0.

## 1.3.0

Trust only auth's published key set for access tokens (micronaut-utility-beans 3.0.0): tokens signed with the former
shared HS512 key are refused, and the key set loads at startup and refreshes in the background, so requests never fetch
keys themselves.

## 1.2.0

Verify access tokens with the shared `TokenVerifier` (micronaut-utility-beans 2.3.0): RS256 tokens signed by a key in
auth's published key set are accepted alongside legacy HS512 tokens, which still need `signingKey`.

Upgrade gradle-acceptance-plugin to 3.0.2.

## 1.1.1

Add the list data API to the lookup interface.

## 1.1.0

Adding bucket to the data lookups

## 1.0.0

Fix issue with data queries, and update dependencies. Also improve security model.

## 0.9.0

Upgraded dependencies, resolving a problem with trace monitoring failing.

## 0.8.0

Upgrade to Micronaut 5.0.0, Java 25, Gradle 9.x wrapper, and latest platform dependencies.

## 0.7.0

Update dependencies and support data locator for memory and bigquery. 
Update object controller with an optional query parameter to operate on different data sources.

## 0.6.0

Call bigquery API for bigquery datasets.

## 0.5.1

Add test and deploy events.

## 0.5.0

Update micronaut and other dependencies

## 0.4.0

Update datastore API URL and use latest dependencies, which log correlation id and 
inject the user credentials into each datastore request.

## 0.3.0

Move to micronaut, java 17

## 0.2.1

Improve filtering by datetime to allow both local and zoned date times. Improved error handling.

## 0.2.0

Migrate to github actions

## 0.1.0

Initial release with single datastore operations implemented in memory
