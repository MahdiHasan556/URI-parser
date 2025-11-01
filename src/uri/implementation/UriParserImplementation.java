package uri.implementation;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import uri.Host;
import uri.Uri;
import uri.UriParser;

/**
 * Regex-based implementation of UriParser that parses URIs according to the grammar
 * specified in the Uri interface.
 */
public class UriParserImplementation implements UriParser {

private final String uriString;

// Basic character class patterns
private static final String ALPHA = "[A-Za-z]";
private static final String DIGIT = "[0-9]";
private static final String HEXDIGIT = "[0-9A-Fa-f]";

// scheme = ALPHA *( ALPHA / DIGIT )
private static final Pattern SCHEME_PATTERN = Pattern.compile("^" + ALPHA + "[A-Za-z0-9]*$");

// pct-encoded = "%" HEXDIGIT HEXDIGIT
private static final String PCT_ENCODED = "%" + HEXDIGIT + "{2}";

// unreserved = ALPHA / DIGIT / "."
private static final String UNRESERVED = "[A-Za-z0-9.]";

// pchar = unreserved / pct-encoded
private static final String PCHAR = "(?:" + UNRESERVED + "|" + PCT_ENCODED + ")";

// userinfo = *( pchar / ":" )
private static final Pattern USERINFO_PATTERN = Pattern.compile("^(?:" + PCHAR + "|:)*$");

// reg-name = *pchar
private static final Pattern REG_NAME_PATTERN = Pattern.compile("^" + PCHAR + "*$");

// path = *( "/" *pchar )
private static final Pattern PATH_PATTERN = Pattern.compile("^(?:/" + PCHAR + "*)*$");

// query = *( pchar / "&" / "=" )
private static final Pattern QUERY_PATTERN = Pattern.compile("^(?:" + PCHAR + "|[&=])*$");

// IPv4 pattern for basic format check
private static final Pattern IPV4_BASIC_PATTERN = Pattern.compile("^[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}$");

/**
* Constructor for UriParserImplementation
*
* @param uri The URI string to be parsed
*/
public UriParserImplementation(String uri) {
this.uriString = uri;
}

@Override
public Uri parse() {
if (uriString == null || uriString.isEmpty()) {
return null;
}

try {
return parseUriManually();
} catch (Exception e) {
return null;
}
}

private Uri parseUriManually() {
// URI = scheme ":" hierarchical [ "?" query ]
// hierarchical = "//" authority path
// authority = [ userinfo "@" ] host

String remaining = uriString;

// 1. Extract scheme
int colonIndex = remaining.indexOf(':');
if (colonIndex <= 0) {
return null; // No scheme found or scheme is empty
}

String scheme = remaining.substring(0, colonIndex);
if (!isValidScheme(scheme)) {
return null;
}

remaining = remaining.substring(colonIndex + 1);

// 2. Check for "//"
if (!remaining.startsWith("//")) {
return null;
}

remaining = remaining.substring(2);

// 3. Extract query if present
String query = null;
int queryIndex = remaining.indexOf('?');
if (queryIndex >= 0) {
query = remaining.substring(queryIndex + 1);
if (!isValidQuery(query)) {
return null;
}
remaining = remaining.substring(0, queryIndex);
}

// 4. Extract path
String path = "";
int pathIndex = remaining.indexOf('/');
if (pathIndex >= 0) {
path = remaining.substring(pathIndex);
remaining = remaining.substring(0, pathIndex);
}

if (!isValidPath(path)) {
return null;
}

// 5. Parse authority (remaining string)
String userInfo = null;
String hostString = remaining;

int atIndex = remaining.lastIndexOf('@'); // Use lastIndexOf in case @ appears in userinfo
if (atIndex >= 0) {
userInfo = remaining.substring(0, atIndex);
if (!isValidUserInfo(userInfo)) {
return null;
}
hostString = remaining.substring(atIndex + 1);
}

// 6. Parse host
Host host = parseHost(hostString);
if (host == null) {
return null;
}

return new UriImplementation(scheme, userInfo, host, path, query);
}

private boolean isValidScheme(String scheme) {
return scheme != null && SCHEME_PATTERN.matcher(scheme).matches();
}

private boolean isValidUserInfo(String userInfo) {
return userInfo == null || USERINFO_PATTERN.matcher(userInfo).matches();
}

private boolean isValidPath(String path) {
return path == null || path.isEmpty() || PATH_PATTERN.matcher(path).matches();
}

private boolean isValidQuery(String query) {
return query == null || QUERY_PATTERN.matcher(query).matches();
}

private Host parseHost(String hostString) {
if (hostString == null) {
hostString = "";
}

// host = IPv4address / reg-name
// IPv4address has precedence over reg-name

// Try IPv4 address first
if (isValidIPv4Address(hostString)) {
return new IPv4AddressImplementation(hostString);
}

// Try reg-name
if (isValidRegName(hostString)) {
return new HostImplementation(hostString);
}

return null;
}

private boolean isValidIPv4Address(String ip) {
if (ip == null || !IPV4_BASIC_PATTERN.matcher(ip).matches()) {
return false;
}

// Additional validation: each octet must be <= 255
String[] octets = ip.split("\\.");
if (octets.length != 4) {
return false;
}

for (String octet : octets) {
try {
int value = Integer.parseInt(octet);
if (value < 0 || value > 255) {
return false;
}
} catch (NumberFormatException e) {
return false;
}
}

return true;
}

private boolean isValidRegName(String regName) {
return regName != null && REG_NAME_PATTERN.matcher(regName).matches();
}
}