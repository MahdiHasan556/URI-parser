package uri.implementation;

import uri.IPv4Address;

/**
 * Implementation of the IPv4Address interface.
 */
public class IPv4AddressImplementation extends HostImplementation implements IPv4Address {

private final byte[] octets;
private final String normalizedString;

/**
* Constructor for IPv4AddressImplementation
*
* @param host The IPv4 address string (e.g., "192.168.1.1" or "192.168.001.001")
*/
public IPv4AddressImplementation(String host) {
super(host);
this.octets = parseOctets(host);
this.normalizedString = buildNormalizedString();
}

/**
* Parse the IPv4 address string into byte octets
*
* @param ipString The IP address string
* @return Array of 4 bytes representing the IP octets
*/
private byte[] parseOctets(String ipString) {
String[] parts = ipString.split("\\.");
byte[] result = new byte[4];

for (int i = 0; i < 4; i++) {
int value = Integer.parseInt(parts[i]);
result[i] = (byte) value; // Cast to byte (handles values > 127 correctly)
}

return result;
}

/**
* Build the normalized string representation without leading zeros
*
* @return Normalized IPv4 string (e.g., "192.168.1.1")
*/
private String buildNormalizedString() {
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 4; i++) {
if (i > 0) {
sb.append('.');
}
// Convert byte to unsigned int (handle values > 127)
int unsignedValue = octets[i] & 0xFF;
sb.append(unsignedValue);
}
return sb.toString();
}

@Override
public byte[] getOctets() {
// Return a copy to prevent external modification
return octets.clone();
}

@Override
public String toString() {
return normalizedString;
}
}
