package uri.implementation;

import uri.Host;
import uri.Uri;

/**
 * Implementation of the Uri interface.
 */
public class UriImplementation implements Uri {

private final String scheme;
private final String userInfo;
private final Host host;
private final String path;
private final String query;

/**
* Constructor for UriImplementation
*
* @param scheme   The scheme part of the URI
* @param userInfo The user info part of the URI (can be null)
* @param host     The host part of the URI
* @param path     The path part of the URI
* @param query    The query part of the URI (can be null)
*/
public UriImplementation(String scheme, String userInfo, Host host, String path, String query) {
this.scheme = scheme;
this.userInfo = userInfo;
this.host = host;
this.path = path;
this.query = query;
}

@Override
public String getScheme() {
return scheme;
}

@Override
public String getQuery() {
return query;
}

@Override
public String getUserInfo() {
return userInfo;
}

@Override
public Host getHost() {
return host;
}

@Override
public String getPath() {
return path;
}
}
