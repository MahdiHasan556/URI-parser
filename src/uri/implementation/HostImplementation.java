package uri.implementation;

import uri.Host;

/**
 * Implementation of the Host interface for regular host names (reg-name).
 */
public class HostImplementation implements Host {

private final String hostString;

/**
* Constructor for HostImplementation
*
* @param host The host string
*/
public HostImplementation(String host) {
this.hostString = host;
}

@Override
public String toString() {
return hostString;
}
}