package uri.tests;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

import uri.Host;
import uri.IPv4Address;
import uri.UriParserFactory;
import uri.UriParser;
import uri.Uri;



/**
 * This class provides a very simple example of how to write tests for this project.
 * You can implement your own tests within this class or any other class within this package.
 * Tests in other packages will not be run and considered for completion of the project.
 */
public class SimpleTests {

    /**
     * Helper function to determine if the given host is an instance of {@link IPv4Address}.
     *
     * @param host the host
     * @return {@code true} if the host is an instance of {@link IPv4Address}
     */
    public boolean isIPv4Address(Host host) {
        return host instanceof IPv4Address;
    }

    /**
     * Helper function to retrieve the byte array representation of a given host which must be an instance of
     * {@link IPv4Address}.
     *
     * @param host the host
     * @return the byte array representation of the IPv4 address
     */
    public byte[] getIPv4Octets(Host host) {
        if (!isIPv4Address(host))
            throw new IllegalArgumentException("host must be an IPv4 address");
        return ((IPv4Address) host).getOctets();
    }
    
	@Test 
	public void testscheme() {
    UriParser parser = UriParserFactory.create("http://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
    assertNotNull("parsing failed: kill yourself", uri);
    assertEquals(uri.getScheme(), "http");
}
	
	@Test 
	public void testscheme1() {
	UriParser parser = UriParserFactory.create("h://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
    assertNotNull("parsing failed: kill yourself", uri);
    assertEquals(uri.getScheme(), "h");
	assertNotNull("scheme should not be null", uri.getScheme());
	}
	@Test 
	public void testscheme2() {
	UriParser parser = UriParserFactory.create("a1://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNotNull("parsing failed: kill yourself", uri);
	assertEquals(uri.getScheme(), "a1");  
	}
	@Test 
	public void testscheme3() {
	UriParser parser = UriParserFactory.create("1://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri);
	}
	@Test 
	public void testscheme4() {
	UriParser parser = UriParserFactory.create("$$://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri);
	}
	@Test 
	public void testscheme5() {
	UriParser parser = UriParserFactory.create("1a://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); 
	}
	@Test 
	public void testscheme6() {
	UriParser parser = UriParserFactory.create("1a//example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); 
	}
	@Test 
	public void testscheme45() {
	UriParser parser = UriParserFactory.create("1a:example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); 
	}
	@Test 
	public void testscheme8() {
	UriParser parser = UriParserFactory.create("");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); 
	}
	@Test 
	public void testse() {
	//host testing up ahead 
	UriParser parser = UriParserFactory.create("a1://example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNotNull("parsing failed: kill yourself", uri);
	assertEquals(uri.getHost().toString(), "example.com");
	}
	@Test 
	public void testscheme10() {
	UriParser parser = UriParserFactory.create("1a:");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); 
	}
	@Test 
	public void testscheme12() {
	UriParser parser = UriParserFactory.create("h://192.0.2.126");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNotNull("parsing failed: kill yourself", uri);
	assertEquals(uri.getHost().toString(),"192.0.2.126");
	assertTrue(isIPv4Address(uri.getHost()));
	}
	@Test 
	public void testscheme13() {
	UriParser parser = UriParserFactory.create("h://192.0.2126");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri);//wrong
	}
	@Test 
	public void testscheme14() {
	UriParser parser = UriParserFactory.create("h://19202126");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNull(uri); // wrong
	}
	// user info testing up ahead
	@Test 
	public void testscheme15() {
	UriParser parser = UriParserFactory.create("https://alice:secret@secure.example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNotNull(uri); 
	}
	@Test 
	public void testscheme243() {
	UriParser parser = UriParserFactory.create("https://alice:secret@secure.example.com");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertEquals(uri.getUserInfo(), "alice:secret");
	}
	@Test 
	public void testscheme467231() {
   // query testing up ahead 
	UriParser parser = UriParserFactory.create("https://alice:secret@secure.example.com/dashboard?darkmode");
	assertNotNull(parser);
	Uri uri = parser.parse();
	assertNotNull(uri); 

	}
	

}