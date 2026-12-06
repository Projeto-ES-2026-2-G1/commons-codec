import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest29 {

    public static boolean debug = false;

    @Test
    public void test14501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14501");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray2 = null;
        byte[] byteArray3 = base64_1.decode(byteArray2);
        boolean boolean4 = base64_1.isStrictDecoding();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str8 = quotedPrintableCodec6.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        byte[] byteArray12 = quotedPrintableCodec6.encode(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12);
        boolean boolean15 = base64_1.isInAlphabet(byteArray12, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray24 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder18.setDecodeTable(byteArray24);
        byte[] byteArray26 = quotedPrintableCodec17.encode(byteArray24);
        java.lang.String str27 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray26);
        long long28 = base64_1.getEncodedLength(byteArray26);
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray31 = null;
        byte[] byteArray32 = base64_30.decode(byteArray31);
        boolean boolean33 = base64_30.isStrictDecoding();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str37 = quotedPrintableCodec35.decode("");
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray39);
        byte[] byteArray41 = quotedPrintableCodec35.encode(byteArray40);
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray41);
        boolean boolean44 = base64_30.isInAlphabet(byteArray41, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec46 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder47 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray53 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder54 = builder47.setDecodeTable(byteArray53);
        byte[] byteArray55 = quotedPrintableCodec46.encode(byteArray53);
        java.lang.String str56 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray55);
        long long57 = base64_30.getEncodedLength(byteArray55);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec59 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str61 = quotedPrintableCodec59.decode("");
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray63);
        byte[] byteArray65 = quotedPrintableCodec59.encode(byteArray64);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray65);
        byte[] byteArray67 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray66);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray66);
        boolean boolean70 = base64_30.isInAlphabet(byteArray66, false);
        byte[] byteArray72 = base64_30.decode("SA==");
        byte[] byteArray73 = base64_1.decode(byteArray72);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray77 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray72, 1, (int) (byte) 1, false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: null");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "643d30313d3030643d3031" + "'", str27, "643d30313d3030643d3031");
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 16L + "'", long28 == 16L);
        org.junit.Assert.assertNull(byteArray32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "643d30313d3030643d3031" + "'", str56, "643d30313d3030643d3031");
        org.junit.Assert.assertTrue("'" + long57 + "' != '" + 16L + "'", long57 == 16L);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "" + "'", str61, "");
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 72 });
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
    }

    @Test
    public void test14502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14502");
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setLineLength(76);
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32(0, byteArray6, false, (byte) 0);
        byte[] byteArray10 = null;
        java.lang.String str11 = base32_9.encodeAsString(byteArray10);
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray16);
        byte[] byteArray20 = base32_9.encode(byteArray19);
        java.math.BigInteger bigInteger21 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray19);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger21);
        char[] charArray24 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray22, false);
        boolean boolean25 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray22);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray22);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder4.setLineSeparator(byteArray26);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray26);
        boolean boolean29 = org.apache.commons.codec.binary.Base64.isBase64(byteArray26);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32(35, byteArray26, true);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(charArray24);
        org.junit.Assert.assertArrayEquals(charArray24, new char[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test14503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14503");
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy4 = base32_3.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy5 = base32_3.getCodecPolicy();
        byte[] byteArray7 = base32_3.decode("Z200");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray7);
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) 'a', byteArray7);
        org.apache.commons.codec.binary.Base32.Builder builder10 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder10.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_13 = builder12.get();
        org.apache.commons.codec.binary.Base32 base32_15 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = base32_15.getCodecPolicy();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex19 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder21 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray27 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder21.setDecodeTable(byteArray27);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27, false);
        java.lang.String str31 = base64_20.encodeAsString(byteArray27);
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray27);
        byte[] byteArray33 = hex19.encode(byteArray27);
        byte[] byteArray34 = quotedPrintableCodec18.encode(byteArray33);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec36 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder37 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray43 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder44 = builder37.setDecodeTable(byteArray43);
        byte[] byteArray45 = quotedPrintableCodec36.encode(byteArray43);
        byte[] byteArray46 = quotedPrintableCodec18.encode(byteArray43);
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray43);
        java.lang.String str48 = base32_15.encodeAsString(byteArray47);
        java.lang.String str49 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray47);
        java.math.BigInteger bigInteger50 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray47);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray47, false, false);
        java.lang.String str54 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray47);
        java.lang.String str55 = base32_13.encodeToString(byteArray47);
        byte[] byteArray56 = base64_9.encode(byteArray47);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec60 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str62 = quotedPrintableCodec60.decode("");
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray65 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray64);
        byte[] byteArray66 = quotedPrintableCodec60.encode(byteArray65);
        byte[] byteArray67 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray66);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray67);
        byte[] byteArray69 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray67);
        byte[] byteArray70 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray67);
        byte[] byteArray71 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray70);
        boolean boolean72 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray70);
        byte[] byteArray75 = null;
        org.apache.commons.codec.binary.Base32 base32_78 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray75, false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy79 = base32_78.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_80 = new org.apache.commons.codec.binary.Base64(35, byteArray70, false, codecPolicy79);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_81 = new org.apache.commons.codec.binary.Base64(0, byteArray47, true, codecPolicy79);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [ZAEAZAE=??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + codecPolicy4 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy4.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy5 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy5.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) -50 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 122, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(base32_13);
        org.junit.Assert.assertTrue("'" + codecPolicy16 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy16.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "6401006401" + "'", str30, "6401006401");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "ZAEAZAE=" + "'", str31, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str48, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "5a4145415a41453d0d0a" + "'", str49, "5a4145415a41453d0d0a");
        org.junit.Assert.assertNotNull(bigInteger50);
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 87, (byte) 107, (byte) 70, (byte) 70, (byte) 81, (byte) 86, (byte) 112, (byte) 66, (byte) 82, (byte) 84, (byte) 48, (byte) 78, (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "WkFFQVpBRT0NCg==" + "'", str54, "WkFFQVpBRT0NCg==");
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str55, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 87, (byte) 107, (byte) 70, (byte) 70, (byte) 81, (byte) 86, (byte) 112, (byte) 66, (byte) 82, (byte) 84, (byte) 48, (byte) 78, (byte) 67, (byte) 103, (byte) 61, (byte) 61, (byte) -50 });
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "" + "'", str62, "");
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + codecPolicy79 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy79.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test14504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14504");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex(charset1);
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str7 = quotedPrintableCodec5.decode("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray9);
        byte[] byteArray11 = quotedPrintableCodec5.encode(byteArray10);
        byte[] byteArray12 = uRLCodec3.encode(byteArray11);
        java.lang.String str13 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray11);
        byte[] byteArray15 = hex2.decode(byteArray14);
        java.nio.charset.Charset charset16 = hex2.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset16, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec20 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset16, true);
        java.lang.String str22 = quotedPrintableCodec20.decode("irESFbJZTwm0kqCo");
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(charset16);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "irESFbJZTwm0kqCo" + "'", str22, "irESFbJZTwm0kqCo");
    }

    @Test
    public void test14505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14505");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray1);
        java.lang.String str3 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray1);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray1);
        boolean boolean5 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray1);
        boolean boolean6 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray1);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray1);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test14506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14506");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat12 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setDecodeTableFormat(decodeTableFormat12);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder9.setPadding((byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex18 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder20 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray26 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder20.setDecodeTable(byteArray26);
        java.lang.String str29 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray26, false);
        java.lang.String str30 = base64_19.encodeAsString(byteArray26);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray26);
        byte[] byteArray32 = hex18.encode(byteArray26);
        byte[] byteArray33 = quotedPrintableCodec17.encode(byteArray32);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder36 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray42 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder36.setDecodeTable(byteArray42);
        byte[] byteArray44 = quotedPrintableCodec35.encode(byteArray42);
        byte[] byteArray45 = quotedPrintableCodec17.encode(byteArray42);
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic46 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean49 = colognePhonetic46.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean52 = colognePhonetic46.isEncodeEqual("64ff0064", "NjQwMTAwNjQwMQ==");
        java.lang.String str54 = colognePhonetic46.colognePhonetic("643d30313d3030643d3031");
        java.lang.String str56 = colognePhonetic46.colognePhonetic("P311");
        java.lang.String str58 = colognePhonetic46.encode("");
        java.lang.Object obj59 = quotedPrintableCodec17.encode((java.lang.Object) str58);
        java.util.BitSet bitSet60 = null;
        byte[] byteArray62 = null;
        org.apache.commons.codec.binary.Base32 base32_65 = new org.apache.commons.codec.binary.Base32(0, byteArray62, false, (byte) 0);
        byte[] byteArray66 = null;
        java.lang.String str67 = base32_65.encodeAsString(byteArray66);
        byte[] byteArray72 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray72);
        byte[] byteArray74 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray72);
        byte[] byteArray75 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray72);
        byte[] byteArray76 = base32_65.encode(byteArray75);
        java.math.BigInteger bigInteger77 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray75);
        boolean boolean78 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray75);
        boolean boolean79 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray75);
        byte[] byteArray80 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet60, byteArray75);
        byte[] byteArray81 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray80);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray80);
        byte[] byteArray83 = quotedPrintableCodec17.decode(byteArray80);
        org.apache.commons.codec.binary.Base64.Builder builder84 = builder9.setDecodeTable(byteArray80);
        org.apache.commons.codec.binary.Base64.Builder builder86 = builder9.setLineLength((int) (short) -1);
        byte[] byteArray87 = null;
        org.apache.commons.codec.binary.Base64.Builder builder88 = builder9.setLineSeparator(byteArray87);
        org.apache.commons.codec.binary.Base64.Builder builder90 = builder88.setUrlSafe(false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertTrue("'" + decodeTableFormat12 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat12.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "6401006401" + "'", str29, "6401006401");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "ZAEAZAE=" + "'", str30, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "2" + "'", str54, "2");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "1" + "'", str56, "1");
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "" + "'", str58, "");
        org.junit.Assert.assertEquals("'" + obj59 + "' != '" + "" + "'", obj59, "");
        org.junit.Assert.assertNull(str67);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + true + "'", boolean78 == true);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 100, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder84);
        org.junit.Assert.assertNotNull(builder86);
        org.junit.Assert.assertNotNull(builder88);
        org.junit.Assert.assertNotNull(builder90);
    }

    @Test
    public void test14507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14507");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32(0, byteArray2, false, (byte) -1);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 44, (byte) -110, (byte) 3, (byte) 65, (byte) 2, (byte) -74, (byte) 32, (byte) 77, (byte) -61, (byte) -36, (byte) 61, (byte) -61, (byte) -36, (byte) 61, (byte) -61, (byte) -36, (byte) 61, (byte) -61, (byte) -36, (byte) 61, (byte) -61, (byte) -36, (byte) 61, (byte) -61, (byte) -36 });
    }

    @Test
    public void test14508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14508");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("hi!");
        java.lang.String str15 = uRLCodec0.decode("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.Object obj16 = null;
        java.lang.Object obj17 = uRLCodec0.encode(obj16);
        java.lang.String str19 = uRLCodec0.encode("SS");
        byte[] byteArray20 = null;
        byte[] byteArray21 = uRLCodec0.decode(byteArray20);
        java.lang.String str22 = uRLCodec0.getDefaultCharset();
        java.lang.String str23 = uRLCodec0.getDefaultCharset();
        java.lang.String str24 = uRLCodec0.getEncoding();
        java.lang.String str26 = uRLCodec0.encode("WlA4QVpB");
        org.apache.commons.codec.binary.Hex hex27 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset28 = hex27.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec30 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset28, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec31 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset28);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec33 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str35 = quotedPrintableCodec33.decode("");
        java.lang.String str36 = quotedPrintableCodec33.getDefaultCharset();
        org.apache.commons.codec.binary.Base32 base32_37 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec39 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str41 = quotedPrintableCodec39.decode("");
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray43);
        byte[] byteArray45 = quotedPrintableCodec39.encode(byteArray44);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray45);
        byte[] byteArray49 = base32_37.encode(byteArray45, 1, (int) (short) 10);
        org.apache.commons.codec.binary.Base32 base32_51 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy52 = base32_51.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy53 = base32_51.getCodecPolicy();
        byte[] byteArray55 = base32_51.decode("6401006401");
        java.util.BitSet bitSet56 = null;
        byte[] byteArray61 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        byte[] byteArray63 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet56, byteArray61);
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        java.lang.String str65 = base32_51.encodeAsString(byteArray64);
        byte[] byteArray67 = base32_51.decode("LJIDQQK2IE======");
        byte[] byteArray68 = base32_37.decode(byteArray67);
        java.lang.String str69 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray67);
        boolean boolean70 = org.apache.commons.codec.binary.Base64.isBase64(byteArray67);
        byte[] byteArray71 = quotedPrintableCodec33.decode(byteArray67);
        byte[] byteArray72 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray71);
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray71);
        byte[] byteArray74 = quotedPrintableCodec31.encode(byteArray73);
        byte[] byteArray75 = uRLCodec0.decode(byteArray73);
        java.lang.String str77 = uRLCodec0.encode("ES");
        java.lang.String str79 = uRLCodec0.decode("");
        org.apache.commons.codec.binary.Base64 base64_81 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray84 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean85 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray84);
        org.apache.commons.codec.binary.Base64 base64_86 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray84);
        char[] charArray88 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray84, false);
        java.lang.String str89 = base64_81.encodeToString(byteArray84);
        byte[] byteArray92 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray84, true, false);
        byte[] byteArray93 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray92);
        byte[] byteArray96 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray92, true, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj97 = uRLCodec0.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Boolean cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi%21" + "'", str13, "hi%21");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "NjQwMTAwNjQwMQ=3D=3D" + "'", str15, "NjQwMTAwNjQwMQ=3D=3D");
        org.junit.Assert.assertNull(obj17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "SS" + "'", str19, "SS");
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "UTF-8" + "'", str22, "UTF-8");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "UTF-8" + "'", str23, "UTF-8");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "UTF-8" + "'", str24, "UTF-8");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "WlA4QVpB" + "'", str26, "WlA4QVpB");
        org.junit.Assert.assertNotNull(charset28);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "UTF-8" + "'", str36, "UTF-8");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy52 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy52.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy53 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy53.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "LJIDQQK2IE======" + "'", str65, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "WlA4QVpB" + "'", str69, "WlA4QVpB");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 100, (byte) 61, (byte) 70, (byte) 70, (byte) 61, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "ES" + "'", str77, "ES");
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "" + "'", str79, "");
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + true + "'", boolean85 == true);
        org.junit.Assert.assertNotNull(charArray88);
        org.junit.Assert.assertArrayEquals(charArray88, new char[] {});
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "" + "'", str89, "");
        org.junit.Assert.assertNotNull(byteArray92);
        org.junit.Assert.assertArrayEquals(byteArray92, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray93);
        org.junit.Assert.assertArrayEquals(byteArray93, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray96);
        org.junit.Assert.assertArrayEquals(byteArray96, new byte[] {});
    }

    @Test
    public void test14509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14509");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray5);
        byte[] byteArray7 = quotedPrintableCodec1.encode(byteArray6);
        java.nio.charset.Charset charset8 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex9 = new org.apache.commons.codec.binary.Hex(charset8);
        java.lang.String str10 = hex9.getCharsetName();
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray13);
        char[] charArray17 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray13, false);
        org.apache.commons.codec.language.Soundex soundex18 = new org.apache.commons.codec.language.Soundex(charArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17);
        java.util.BitSet bitSet20 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder23 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder23.setDecodeTable(byteArray29);
        byte[] byteArray31 = quotedPrintableCodec22.encode(byteArray29);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray29);
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray32);
        int int36 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17, byteArray32, 0);
        byte[] byteArray37 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17);
        byte[] byteArray38 = hex9.encode(byteArray37);
        java.nio.charset.Charset charset39 = hex9.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec41 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec43 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str45 = quotedPrintableCodec43.decode("");
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray47);
        byte[] byteArray49 = quotedPrintableCodec43.encode(byteArray48);
        byte[] byteArray50 = uRLCodec41.encode(byteArray49);
        java.lang.String str51 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray49);
        byte[] byteArray54 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray49, false, false);
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray54, false);
        byte[] byteArray57 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray54);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean63 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray62);
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray62);
        org.apache.commons.codec.binary.Base32 base32_68 = new org.apache.commons.codec.binary.Base32((int) (short) 100);
        org.apache.commons.codec.CodecPolicy codecPolicy69 = base32_68.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_70 = new org.apache.commons.codec.binary.Base32(4, byteArray64, false, (byte) 0, codecPolicy69);
        org.apache.commons.codec.binary.Base32 base32_71 = new org.apache.commons.codec.binary.Base32((int) (byte) 10, byteArray57, false, (byte) -1, codecPolicy69);
        java.lang.String str73 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray57, true);
        byte[] byteArray74 = hex9.decode(byteArray57);
        java.nio.ByteBuffer byteBuffer75 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray76 = hex9.decode(byteBuffer75);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(charset8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "UTF-8" + "'", str10, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 37, (byte) 48, (byte) 49, (byte) 37, (byte) 48, (byte) 48, (byte) 100, (byte) 37, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 119, (byte) 77, (byte) 116, (byte) -47, (byte) -35, (byte) 53 });
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(charset39);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "" + "'", str51, "");
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy69 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy69.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "" + "'", str73, "");
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] {});
    }

    @Test
    public void test14510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14510");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(64);
        byte[] byteArray2 = null;
        byte[] byteArray3 = base32_1.encode(byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy4 = base32_1.getCodecPolicy();
        boolean boolean6 = base32_1.isInAlphabet((byte) 0);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str10 = quotedPrintableCodec8.decode("");
        byte[] byteArray11 = null;
        byte[] byteArray12 = quotedPrintableCodec8.encode(byteArray11);
        java.nio.charset.Charset charset14 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex15 = new org.apache.commons.codec.binary.Hex(charset14);
        java.nio.charset.Charset charset16 = hex15.getCharset();
        java.lang.String str17 = quotedPrintableCodec8.decode("SPS", charset16);
        org.apache.commons.codec.binary.Hex hex19 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset20 = hex19.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset20, false);
        java.lang.String str23 = quotedPrintableCodec8.encode("SPS", charset20);
        java.nio.charset.Charset charset24 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec26 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset24, false);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_28.getCodecPolicy();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec31 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_33 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder34 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray40 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder41 = builder34.setDecodeTable(byteArray40);
        java.lang.String str43 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray40, false);
        java.lang.String str44 = base64_33.encodeAsString(byteArray40);
        byte[] byteArray45 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray40);
        byte[] byteArray46 = hex32.encode(byteArray40);
        byte[] byteArray47 = quotedPrintableCodec31.encode(byteArray46);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec49 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder50 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray56 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder57 = builder50.setDecodeTable(byteArray56);
        byte[] byteArray58 = quotedPrintableCodec49.encode(byteArray56);
        byte[] byteArray59 = quotedPrintableCodec31.encode(byteArray56);
        byte[] byteArray60 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray56);
        java.lang.String str61 = base32_28.encodeAsString(byteArray60);
        byte[] byteArray62 = quotedPrintableCodec26.encode(byteArray60);
        byte[] byteArray63 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray60);
        byte[] byteArray64 = quotedPrintableCodec8.encode(byteArray60);
        byte[] byteArray65 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray60);
        java.lang.String str66 = base32_1.encodeAsString(byteArray60);
        org.apache.commons.codec.net.URLCodec uRLCodec67 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec69 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str71 = quotedPrintableCodec69.decode("");
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray74 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray73);
        byte[] byteArray75 = quotedPrintableCodec69.encode(byteArray74);
        byte[] byteArray76 = uRLCodec67.encode(byteArray75);
        java.lang.String str77 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray75);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray75, false, false);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray80, false);
        char[] charArray86 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray82, (int) (byte) 10, 0, true);
        byte[] byteArray87 = org.apache.commons.codec.binary.Hex.decodeHex(charArray86);
        byte[] byteArray88 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray87);
        byte[] byteArray89 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray88);
        java.lang.String str90 = base32_1.encodeToString(byteArray88);
        org.junit.Assert.assertNull(byteArray3);
        org.junit.Assert.assertTrue("'" + codecPolicy4 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy4.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(byteArray12);
        org.junit.Assert.assertNotNull(charset14);
        org.junit.Assert.assertNotNull(charset16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "SPS" + "'", str17, "SPS");
        org.junit.Assert.assertNotNull(charset20);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "SPS" + "'", str23, "SPS");
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "6401006401" + "'", str43, "6401006401");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "ZAEAZAE=" + "'", str44, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str61, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "LJAUKQK2IFCT2DIK\r\n" + "'", str66, "LJAUKQK2IFCT2DIK\r\n");
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] {});
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "" + "'", str77, "");
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] {});
        org.junit.Assert.assertNotNull(charArray86);
        org.junit.Assert.assertArrayEquals(charArray86, new char[] {});
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray88);
        org.junit.Assert.assertArrayEquals(byteArray88, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray89);
        org.junit.Assert.assertArrayEquals(byteArray89, new byte[] {});
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "" + "'", str90, "");
    }

    @Test
    public void test14511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14511");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("F310");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 23, (byte) 125, (byte) 116 });
    }

    @Test
    public void test14512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14512");
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        org.apache.commons.codec.binary.Base64 base64_9 = builder8.get();
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) (short) -1, byteArray12, false, (byte) -1, codecPolicy16);
        boolean boolean19 = base64_9.isInAlphabet(byteArray12, true);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray12);
        boolean boolean21 = org.apache.commons.codec.binary.Base64.isBase64(byteArray12);
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64(0, byteArray12);
        boolean boolean24 = base64_22.isInAlphabet("dQ%3D%3D%0D%0A");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base64_9);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test14513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14513");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        java.lang.String str41 = hex0.toString();
        java.nio.charset.Charset charset42 = hex0.getCharset();
        java.lang.String str43 = hex0.toString();
        org.apache.commons.codec.binary.Hex hex44 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str45 = hex44.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec46 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec48 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str50 = quotedPrintableCodec48.decode("");
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray52);
        byte[] byteArray54 = quotedPrintableCodec48.encode(byteArray53);
        byte[] byteArray55 = uRLCodec46.encode(byteArray54);
        org.apache.commons.codec.binary.Base32.Builder builder56 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder58 = builder56.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder60 = builder58.setHexEncodeTable(false);
        java.util.BitSet bitSet61 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec63 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex64 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_65 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder66 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray72 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder73 = builder66.setDecodeTable(byteArray72);
        java.lang.String str75 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray72, false);
        java.lang.String str76 = base64_65.encodeAsString(byteArray72);
        byte[] byteArray77 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray72);
        byte[] byteArray78 = hex64.encode(byteArray72);
        byte[] byteArray79 = quotedPrintableCodec63.encode(byteArray78);
        byte[] byteArray80 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet61, byteArray79);
        org.apache.commons.codec.binary.Base32.Builder builder81 = builder60.setDecodeTable(byteArray80);
        byte[] byteArray82 = uRLCodec46.encode(byteArray80);
        byte[] byteArray83 = hex44.decode(byteArray80);
        java.nio.charset.Charset charset84 = hex44.getCharset();
        java.lang.String str85 = hex44.toString();
        byte[] byteArray87 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray88 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray87);
        java.lang.String str89 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray88);
        byte[] byteArray90 = hex44.encode(byteArray88);
        java.lang.String str91 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray88);
        byte[] byteArray92 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray88);
        byte[] byteArray93 = hex0.encode(byteArray88);
        byte[] byteArray94 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray88);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertNotNull(charset42);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] {});
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder73);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "6401006401" + "'", str75, "6401006401");
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "ZAEAZAE=" + "'", str76, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset84);
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray88);
        org.junit.Assert.assertArrayEquals(byteArray88, new byte[] {});
        org.junit.Assert.assertEquals("'" + str89 + "' != '" + "" + "'", str89, "");
        org.junit.Assert.assertNotNull(byteArray90);
        org.junit.Assert.assertArrayEquals(byteArray90, new byte[] {});
        org.junit.Assert.assertEquals("'" + str91 + "' != '" + "" + "'", str91, "");
        org.junit.Assert.assertNotNull(byteArray92);
        org.junit.Assert.assertArrayEquals(byteArray92, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray93);
        org.junit.Assert.assertArrayEquals(byteArray93, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray94);
        org.junit.Assert.assertArrayEquals(byteArray94, new byte[] {});
    }

    @Test
    public void test14514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14514");
        byte[] byteArray4 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray4);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray4);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray4);
        byte[] byteArray8 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray4);
        java.math.BigInteger bigInteger9 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, 0, (int) '4', false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: null");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(bigInteger9);
    }

    @Test
    public void test14515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14515");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex10 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder12 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder12.setDecodeTable(byteArray18);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray18, false);
        java.lang.String str22 = base64_11.encodeAsString(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        byte[] byteArray24 = hex10.encode(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder9.setLineSeparator(byteArray18);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodeTableFormat(decodeTableFormat26);
        byte[] byteArray28 = null;
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setEncodeTable(byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setLineLength((int) '4');
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setPadding((byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_34 = builder31.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [d??d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "6401006401" + "'", str21, "6401006401");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "ZAEAZAE=" + "'", str22, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
    }

    @Test
    public void test14516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14516");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean3 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray2);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((int) (short) 100);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base32_8.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_10 = new org.apache.commons.codec.binary.Base32(4, byteArray4, false, (byte) 0, codecPolicy9);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = base32_10.getCodecPolicy();
        byte[] byteArray13 = null;
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(64, byteArray13);
        byte[] byteArray16 = base32_14.decode("36343031303036343031");
        long long17 = base32_10.getEncodedLength(byteArray16);
        java.lang.String str18 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray16);
        org.apache.commons.codec.net.URLCodec uRLCodec23 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray26 = uRLCodec23.decode(byteArray25);
        boolean boolean27 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray26);
        char[] charArray29 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray26, false);
        char[] charArray30 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray26);
        byte[] byteArray31 = org.apache.commons.codec.binary.Hex.decodeHex(charArray30);
        org.apache.commons.codec.language.Soundex soundex32 = new org.apache.commons.codec.language.Soundex(charArray30);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray16, 52, (int) (short) 0, true, charArray30, (int) (short) 0);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy11 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy11.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -33, (byte) -73, (byte) -51, (byte) -17, (byte) 123, (byte) -33, (byte) -73, (byte) -51 });
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 16L + "'", long17 == 16L);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "37fN73vft80" + "'", str18, "37fN73vft80");
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] {});
        org.junit.Assert.assertNotNull(charArray30);
        org.junit.Assert.assertArrayEquals(charArray30, new char[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
    }

    @Test
    public void test14517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14517");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodeTableFormat(decodeTableFormat14);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder13.setDecodingPolicy(codecPolicy16);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder17.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setLineLength(2);
        org.apache.commons.codec.CodecPolicy codecPolicy24 = null;
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setDecodingPolicy(codecPolicy24);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodingPolicy(codecPolicy26);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec29 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str31 = quotedPrintableCodec29.decode("");
        java.lang.String str32 = quotedPrintableCodec29.getDefaultCharset();
        java.lang.String str33 = quotedPrintableCodec29.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex35 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset36 = hex35.getCharset();
        java.lang.String str37 = quotedPrintableCodec29.decode("", charset36);
        java.lang.String str39 = quotedPrintableCodec29.encode("8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str44 = quotedPrintableCodec42.decode("");
        byte[] byteArray45 = null;
        byte[] byteArray46 = quotedPrintableCodec42.encode(byteArray45);
        java.nio.charset.Charset charset48 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex49 = new org.apache.commons.codec.binary.Hex(charset48);
        java.nio.charset.Charset charset50 = hex49.getCharset();
        java.lang.String str51 = quotedPrintableCodec42.decode("SPS", charset50);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec54 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str56 = quotedPrintableCodec54.decode("");
        java.lang.String str57 = quotedPrintableCodec54.getDefaultCharset();
        java.nio.charset.Charset charset58 = quotedPrintableCodec54.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec60 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset58, true);
        java.lang.String str61 = quotedPrintableCodec42.decode("hi!", charset58);
        org.apache.commons.codec.binary.Hex hex62 = new org.apache.commons.codec.binary.Hex(charset58);
        java.nio.charset.Charset charset63 = hex62.getCharset();
        java.lang.String str64 = quotedPrintableCodec29.encode("LJAUKQK2IFCT2DIK", charset63);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("L232");
        byte[] byteArray67 = quotedPrintableCodec29.decode(byteArray66);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray66);
        org.apache.commons.codec.binary.Base64.Builder builder69 = builder27.setDecodeTable(byteArray66);
        org.apache.commons.codec.binary.Base64.Builder builder71 = builder27.setPadding((byte) 0);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "UTF-8" + "'", str32, "UTF-8");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertNotNull(charset36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "8" + "'", str39, "8");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "" + "'", str44, "");
        org.junit.Assert.assertNull(byteArray46);
        org.junit.Assert.assertNotNull(charset48);
        org.junit.Assert.assertNotNull(charset50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "SPS" + "'", str51, "SPS");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "UTF-8" + "'", str57, "UTF-8");
        org.junit.Assert.assertNotNull(charset58);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "hi!" + "'", str61, "hi!");
        org.junit.Assert.assertNotNull(charset63);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str64, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 47, (byte) 109, (byte) -10 });
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 47, (byte) 109, (byte) -10 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 76, (byte) 50, (byte) 51, (byte) 50 });
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder71);
    }

    @Test
    public void test14518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14518");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("S500", false);
    }

    @Test
    public void test14519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14519");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("PTKL");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x50 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14520");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex(charset1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        org.apache.commons.codec.binary.Hex hex5 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset6 = hex5.getCharset();
        java.nio.charset.Charset charset7 = hex5.getCharset();
        java.lang.String str8 = quotedPrintableCodec3.decode("B983GGAQ84=3D=3D=3D=3D=3D=3D", charset7);
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNotNull(charset6);
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "B983GGAQ84======" + "'", str8, "B983GGAQ84======");
    }

    @Test
    public void test14521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14521");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setPadding((byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec9 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str11 = quotedPrintableCodec9.decode("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray13);
        byte[] byteArray15 = quotedPrintableCodec9.encode(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, false, false, (int) (short) 0);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder4.setDecodeTable(byteArray21);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder4.setHexEncodeTable(false);
        java.util.BitSet bitSet25 = null;
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet25, byteArray30);
        boolean boolean33 = org.apache.commons.codec.binary.Base64.isBase64(byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder24.setLineSeparator(byteArray34);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder24.setHexDecodeTable(true);
        org.apache.commons.codec.CodecPolicy codecPolicy38 = null;
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder37.setDecodingPolicy(codecPolicy38);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
    }

    @Test
    public void test14522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14522");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        int int3 = soundex0.difference("6401006401", "6401006401");
        java.lang.String str5 = soundex0.soundex("");
        int int6 = soundex0.getMaxLength();
        java.lang.String str8 = soundex0.encode("PTBEPTBB");
        int int9 = soundex0.getMaxLength();
        int int12 = soundex0.difference("", "F253");
        soundex0.setMaxLength(0);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "P311" + "'", str8, "P311");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test14523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14523");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("JKMS");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray1, false);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 36, (byte) -93, (byte) 18 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 74, (byte) 75, (byte) 77, (byte) 83 });
    }

    @Test
    public void test14524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14524");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray36);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61 });
    }

    @Test
    public void test14525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14525");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("MKQ=");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test14526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14526");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        java.lang.String str41 = hex0.toString();
        java.nio.charset.Charset charset42 = hex0.getCharset();
        java.nio.charset.Charset charset43 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec45 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset43, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec47 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset43, true);
        java.lang.String str48 = quotedPrintableCodec47.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str51 = quotedPrintableCodec47.decode("15228c", "648=");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 648=");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertNotNull(charset42);
        org.junit.Assert.assertNotNull(charset43);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "UTF-8" + "'", str48, "UTF-8");
    }

    @Test
    public void test14527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14527");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec3.encode(byteArray8);
        java.nio.charset.Charset charset10 = quotedPrintableCodec3.getCharset();
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32 base32_15 = new org.apache.commons.codec.binary.Base32(0, byteArray12, false, (byte) 0);
        byte[] byteArray16 = null;
        java.lang.String str17 = base32_15.encodeAsString(byteArray16);
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray22);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray22);
        byte[] byteArray26 = base32_15.encode(byteArray25);
        java.math.BigInteger bigInteger27 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray29 = quotedPrintableCodec3.decode(byteArray25);
        byte[] byteArray30 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray25);
        byte[] byteArray31 = hex0.encode(byteArray30);
        java.lang.String str32 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30);
        java.math.BigInteger bigInteger33 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger33);
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(charset10);
        org.junit.Assert.assertNull(str17);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger27);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 55, (byte) 53 });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "75" + "'", str32, "75");
        org.junit.Assert.assertNotNull(bigInteger33);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
    }

    @Test
    public void test14528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14528");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("15228c", false);
    }

    @Test
    public void test14529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14529");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder10 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder10.setDecodeTable(byteArray16);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        java.lang.String str20 = base64_9.encodeAsString(byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        byte[] byteArray22 = hex8.encode(byteArray16);
        byte[] byteArray23 = quotedPrintableCodec7.encode(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder4.setDecodeTable(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder25.setDecodingPolicy(codecPolicy29);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder30.setPadding((byte) 100);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str36 = quotedPrintableCodec34.decode("");
        byte[] byteArray37 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray38 = quotedPrintableCodec34.decode(byteArray37);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray38, false);
        java.lang.String str41 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray40);
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray40);
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder32.setLineSeparator(byteArray40);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder43.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder43.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder47.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder47.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder53 = builder47.setLineLength(2);
        org.apache.commons.codec.binary.Base32.Builder builder55 = builder47.setHexEncodeTable(false);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "6401006401" + "'", str19, "6401006401");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "ZAEAZAE=" + "'", str20, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(builder55);
    }

    @Test
    public void test14530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14530");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = uRLCodec0.encode(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray8);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray10, true);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray13);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test14531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14531");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean4 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray3);
        char[] charArray7 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3, false);
        org.apache.commons.codec.language.Soundex soundex8 = new org.apache.commons.codec.language.Soundex(charArray7);
        byte[] byteArray9 = org.apache.commons.codec.binary.Hex.decodeHex(charArray7);
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray11, true);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNull(byteArray14);
    }

    @Test
    public void test14532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14532");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("ZCVGRiUwMGQ=");
        int int2 = soundex1.getMaxLength();
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("N");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = soundex1.encode((java.lang.Object) byteArray4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test14533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14533");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("R");
    }

    @Test
    public void test14534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14534");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("6721");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test14535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14535");
        org.apache.commons.codec.binary.Base32 base32_0 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        byte[] byteArray12 = base32_0.encode(byteArray8, 1, (int) (short) 10);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = base32_14.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy16 = base32_14.getCodecPolicy();
        byte[] byteArray18 = base32_14.decode("6401006401");
        java.util.BitSet bitSet19 = null;
        byte[] byteArray24 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray24);
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet19, byteArray24);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray24);
        java.lang.String str28 = base32_14.encodeAsString(byteArray27);
        byte[] byteArray30 = base32_14.decode("LJIDQQK2IE======");
        byte[] byteArray31 = base32_0.decode(byteArray30);
        java.lang.String str32 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30);
        boolean boolean33 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray30);
        boolean boolean35 = org.apache.commons.codec.binary.Base64.isBase64(byteArray30);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray30);
        boolean boolean37 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray36);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy15 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy15.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy16 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy16.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "LJIDQQK2IE======" + "'", str28, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "5a5038415a41" + "'", str32, "5a5038415a41");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 87, (byte) 108, (byte) 65, (byte) 52, (byte) 81, (byte) 86, (byte) 112, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test14536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14536");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str15 = uRLCodec0.decode("TTT");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = uRLCodec0.decode("", "zg");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: zg");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D" + "'", str13, "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "TTT" + "'", str15, "TTT");
    }

    @Test
    public void test14537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14537");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray5 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray5);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray5);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray5);
        char[] charArray11 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray5, false);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '6', '4', 'F', 'F', '0', '0', '6', '4' });
    }

    @Test
    public void test14538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14538");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_2 = new org.apache.commons.codec.binary.Base64((-1), byteArray1);
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder5 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder5.setDecodeTable(byteArray11);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray11, false);
        java.lang.String str15 = base64_4.encodeAsString(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray11);
        byte[] byteArray17 = hex3.encode(byteArray11);
        java.lang.String str18 = hex3.getCharsetName();
        java.nio.charset.Charset charset19 = hex3.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec21 = new org.apache.commons.codec.net.URLCodec("02");
        org.apache.commons.codec.binary.Base32.Builder builder22 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray23 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder22.setDecodeTable(byteArray23);
        java.lang.String str25 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray23);
        java.math.BigInteger bigInteger26 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray23);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger26);
        byte[] byteArray28 = uRLCodec21.decode(byteArray27);
        byte[] byteArray29 = hex3.decode(byteArray27);
        byte[] byteArray31 = null;
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32(0, byteArray31, false, (byte) 0);
        byte[] byteArray35 = null;
        java.lang.String str36 = base32_34.encodeAsString(byteArray35);
        org.apache.commons.codec.binary.Base32 base32_38 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy39 = base32_38.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy40 = base32_38.getCodecPolicy();
        byte[] byteArray42 = base32_38.decode("Z200");
        boolean boolean44 = base32_34.isInAlphabet(byteArray42, true);
        java.lang.String str45 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray42);
        byte[] byteArray46 = hex3.encode(byteArray42);
        byte[] byteArray47 = base64_2.encode(byteArray46);
        boolean boolean48 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray47);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "6401006401" + "'", str14, "6401006401");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "ZAEAZAE=" + "'", str15, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "UTF-8" + "'", str18, "UTF-8");
        org.junit.Assert.assertNotNull(charset19);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "DQo=" + "'", str25, "DQo=");
        org.junit.Assert.assertNotNull(bigInteger26);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNull(str36);
        org.junit.Assert.assertTrue("'" + codecPolicy39 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy39.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy40 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy40.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) -50 });
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "zg" + "'", str45, "zg");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 99, (byte) 101 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 89, (byte) 50, (byte) 85, (byte) 61 });
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test14539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14539");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset0);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.junit.Assert.assertNotNull(charset0);
    }

    @Test
    public void test14540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14540");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str1 = uRLCodec0.getDefaultCharset();
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec0.decode(obj2);
        java.lang.String str4 = uRLCodec0.getDefaultCharset();
        java.lang.String str5 = uRLCodec0.getEncoding();
        java.lang.String str6 = uRLCodec0.getDefaultCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = uRLCodec0.decode(obj7);
        java.lang.String str9 = uRLCodec0.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "UTF-8" + "'", str1, "UTF-8");
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "UTF-8" + "'", str9, "UTF-8");
    }

    @Test
    public void test14541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14541");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray1, true, (byte) 0);
    }

    @Test
    public void test14542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14542");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(0);
        byte[] byteArray7 = new byte[] { (byte) -1, (byte) 10, (byte) 100, (byte) 1, (byte) -1 };
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray7);
        byte[] byteArray9 = base64_1.encode(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) -1, (byte) 10, (byte) 100, (byte) 1, (byte) -1 });
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 47, (byte) 119, (byte) 112, (byte) 107, (byte) 65, (byte) 102, (byte) 56, (byte) 61 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "ff0a6401ff" + "'", str10, "ff0a6401ff");
    }

    @Test
    public void test14543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14543");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec1.encode(byteArray8);
        java.lang.String str11 = quotedPrintableCodec1.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec14 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str16 = quotedPrintableCodec14.decode("");
        byte[] byteArray17 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray18 = quotedPrintableCodec14.decode(byteArray17);
        java.lang.String str20 = quotedPrintableCodec14.decode("64ff0064");
        java.nio.charset.Charset charset21 = quotedPrintableCodec14.getCharset();
        java.lang.String str22 = quotedPrintableCodec1.decode("8", charset21);
        org.apache.commons.codec.binary.Hex hex23 = new org.apache.commons.codec.binary.Hex(charset21);
        java.nio.charset.Charset charset24 = hex23.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec25 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset24);
        java.nio.charset.Charset charset26 = quotedPrintableCodec25.getCharset();
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "UTF-8" + "'", str11, "UTF-8");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "64ff0064" + "'", str20, "64ff0064");
        org.junit.Assert.assertNotNull(charset21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "8" + "'", str22, "8");
        org.junit.Assert.assertNotNull(charset24);
        org.junit.Assert.assertNotNull(charset26);
    }

    @Test
    public void test14544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14544");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec3.encode(byteArray8);
        byte[] byteArray10 = uRLCodec1.encode(byteArray9);
        org.apache.commons.codec.binary.Base32.Builder builder11 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setHexEncodeTable(false);
        java.util.BitSet bitSet16 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex19 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder21 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray27 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder21.setDecodeTable(byteArray27);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27, false);
        java.lang.String str31 = base64_20.encodeAsString(byteArray27);
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray27);
        byte[] byteArray33 = hex19.encode(byteArray27);
        byte[] byteArray34 = quotedPrintableCodec18.encode(byteArray33);
        byte[] byteArray35 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet16, byteArray34);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder15.setDecodeTable(byteArray35);
        byte[] byteArray37 = uRLCodec1.encode(byteArray35);
        java.lang.String str39 = uRLCodec1.decode("643d30313d3030643d3031");
        java.util.BitSet bitSet40 = null;
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet40, byteArray42);
        boolean boolean44 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray42);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray42, false, true, 0);
        java.lang.String str49 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray48);
        byte[] byteArray50 = uRLCodec1.encode(byteArray48);
        org.apache.commons.codec.binary.Base32 base32_52 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy53 = base32_52.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy54 = base32_52.getCodecPolicy();
        boolean boolean56 = base32_52.isInAlphabet("64ff0064");
        byte[] byteArray61 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        long long63 = base32_52.getEncodedLength(byteArray62);
        byte[] byteArray64 = uRLCodec1.decode(byteArray62);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_65 = new org.apache.commons.codec.binary.Base64(32, byteArray62);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [ZP8AZA]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "6401006401" + "'", str30, "6401006401");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "ZAEAZAE=" + "'", str31, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "643d30313d3030643d3031" + "'", str39, "643d30313d3030643d3031");
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "" + "'", str49, "");
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy53 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy53.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy54 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy54.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long63 + "' != '" + 16L + "'", long63 == 16L);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
    }

    @Test
    public void test14545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14545");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str3 = hex2.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str8 = quotedPrintableCodec6.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        byte[] byteArray12 = quotedPrintableCodec6.encode(byteArray11);
        byte[] byteArray13 = uRLCodec4.encode(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder14 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder16.setHexEncodeTable(false);
        java.util.BitSet bitSet19 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec21 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex22 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder24 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder24.setDecodeTable(byteArray30);
        java.lang.String str33 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30, false);
        java.lang.String str34 = base64_23.encodeAsString(byteArray30);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray30);
        byte[] byteArray36 = hex22.encode(byteArray30);
        byte[] byteArray37 = quotedPrintableCodec21.encode(byteArray36);
        byte[] byteArray38 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet19, byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder18.setDecodeTable(byteArray38);
        byte[] byteArray40 = uRLCodec4.encode(byteArray38);
        byte[] byteArray41 = hex2.decode(byteArray38);
        java.nio.charset.Charset charset42 = hex2.getCharset();
        java.lang.String str43 = hex2.toString();
        byte[] byteArray45 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray46 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray45);
        java.lang.String str47 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray46);
        byte[] byteArray48 = hex2.encode(byteArray46);
        java.lang.String str49 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray46);
        java.lang.String str50 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray46);
        byte[] byteArray52 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray46, false);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray46);
        org.apache.commons.codec.binary.Base64 base64_57 = new org.apache.commons.codec.binary.Base64(false);
        org.apache.commons.codec.CodecPolicy codecPolicy58 = base64_57.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_59 = new org.apache.commons.codec.binary.Base32((int) (short) -1, byteArray46, true, (byte) 0, codecPolicy58);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "6401006401" + "'", str33, "6401006401");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "ZAEAZAE=" + "'", str34, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset42);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "" + "'", str49, "");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy58 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy58.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test14546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14546");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setLineLength((int) (short) 1);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder13.setLineLength(64);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setPadding((byte) 1);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
    }

    @Test
    public void test14547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14547");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str4 = quotedPrintableCodec2.decode("ZP8AZA");
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str6 = uRLCodec5.getDefaultCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = uRLCodec5.decode(obj7);
        org.apache.commons.codec.binary.Base32 base32_10 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str14 = quotedPrintableCodec12.decode("");
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray16);
        byte[] byteArray18 = quotedPrintableCodec12.encode(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray18);
        byte[] byteArray22 = base32_10.encode(byteArray18, 1, (int) (short) 10);
        java.lang.String str23 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray18);
        org.apache.commons.codec.binary.Base32 base32_24 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray18);
        byte[] byteArray25 = uRLCodec5.decode(byteArray18);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray18);
        java.lang.String str28 = quotedPrintableCodec2.decode("");
        java.nio.charset.Charset charset30 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str31 = quotedPrintableCodec2.decode("GY2GMZRQGA3DI\000\000\000", charset30);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ZP8AZA" + "'", str4, "ZP8AZA");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
    }

    @Test
    public void test14548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14548");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str6 = metaphone0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str8 = metaphone0.encode("TTT");
        int int9 = metaphone0.getMaxCodeLen();
        java.lang.String str11 = metaphone0.encode("");
        java.lang.String str13 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str15 = metaphone0.metaphone("5431");
        metaphone0.setMaxCodeLen(4);
        java.lang.String str19 = metaphone0.metaphone("PTKL");
        java.lang.String str21 = metaphone0.encode("");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "LJTK" + "'", str6, "LJTK");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "T" + "'", str8, "T");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "TTT" + "'", str13, "TTT");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "PTKL" + "'", str19, "PTKL");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
    }

    @Test
    public void test14549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14549");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("SPS", "");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D", "8");
        java.lang.String str11 = colognePhonetic0.colognePhonetic("8");
        java.lang.String str13 = colognePhonetic0.encode("L");
        java.lang.String str15 = colognePhonetic0.colognePhonetic("");
        boolean boolean18 = colognePhonetic0.isEncodeEqual("01230120022455012623010202", "ZP8AZA==");
        java.lang.String str20 = colognePhonetic0.colognePhonetic("LJIDQQK2IE=3D3D=3D3D=3D3D=3D3D=3D3D=3D3D");
        java.lang.String str22 = colognePhonetic0.colognePhonetic("\ufffd");
        java.lang.String str24 = colognePhonetic0.colognePhonetic("Q000");
        java.lang.String str26 = colognePhonetic0.colognePhonetic("");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "5" + "'", str13, "5");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "5242" + "'", str20, "5242");
// flaky "1) test14549(RegressionTest29)":         org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0" + "'", str22, "0");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "4" + "'", str24, "4");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
    }

    @Test
    public void test14550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14550");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = quotedPrintableCodec1.decode(byteArray4);
        java.lang.String str7 = quotedPrintableCodec1.decode("64ff0064");
        java.lang.String str9 = quotedPrintableCodec1.decode("");
        java.nio.charset.Charset charset10 = quotedPrintableCodec1.getCharset();
        byte[] byteArray11 = null;
        byte[] byteArray12 = quotedPrintableCodec1.encode(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = quotedPrintableCodec1.encode("", "PTBEPTBB");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: PTBEPTBB");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "64ff0064" + "'", str7, "64ff0064");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(charset10);
        org.junit.Assert.assertNull(byteArray12);
    }

    @Test
    public void test14551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14551");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("9z0=3D3D");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        org.junit.Assert.assertNull(obj3);
    }

    @Test
    public void test14552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14552");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        byte[] byteArray12 = uRLCodec1.decode(byteArray8);
        java.lang.String str15 = uRLCodec1.encode("UTF-8", "UTF-8");
        byte[] byteArray16 = null;
        byte[] byteArray17 = uRLCodec1.decode(byteArray16);
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy20 = base32_19.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy21 = base32_19.getCodecPolicy();
        byte[] byteArray23 = base32_19.decode("6401006401");
        java.util.BitSet bitSet24 = null;
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray29);
        byte[] byteArray31 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet24, byteArray29);
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray29);
        java.lang.String str33 = base32_19.encodeAsString(byteArray32);
        byte[] byteArray35 = base32_19.decode("LJIDQQK2IE======");
        boolean boolean37 = base32_19.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        byte[] byteArray39 = base32_19.decode("hi!");
        byte[] byteArray40 = uRLCodec1.encode(byteArray39);
        java.util.BitSet bitSet41 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec43 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str45 = quotedPrintableCodec43.decode("");
        byte[] byteArray46 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray47 = quotedPrintableCodec43.decode(byteArray46);
        byte[] byteArray49 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet41, byteArray46, false);
        byte[] byteArray50 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray49);
        java.lang.String str51 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray50);
        java.lang.String str53 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray50, false);
        byte[] byteArray54 = uRLCodec1.decode(byteArray50);
        org.apache.commons.codec.binary.Base32 base32_55 = new org.apache.commons.codec.binary.Base32(0, byteArray54);
        boolean boolean57 = base32_55.isInAlphabet("5A==");
        org.apache.commons.codec.binary.Base64 base64_59 = new org.apache.commons.codec.binary.Base64(false);
        org.apache.commons.codec.CodecPolicy codecPolicy60 = base64_59.getCodecPolicy();
        boolean boolean61 = base64_59.isUrlSafe();
        org.apache.commons.codec.binary.Base32 base32_63 = new org.apache.commons.codec.binary.Base32(64);
        byte[] byteArray64 = null;
        byte[] byteArray65 = base32_63.encode(byteArray64);
        boolean boolean67 = base32_63.isInAlphabet((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder68 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray74 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder75 = builder68.setDecodeTable(byteArray74);
        char[] charArray76 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray74);
        byte[] byteArray77 = base32_63.encode(byteArray74);
        boolean boolean79 = base64_59.isInAlphabet(byteArray74, true);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray74);
        long long81 = base32_55.getEncodedLength(byteArray74);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
        org.junit.Assert.assertNull(byteArray17);
        org.junit.Assert.assertTrue("'" + codecPolicy20 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy20.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy21 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy21.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "LJIDQQK2IE======" + "'", str33, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 58 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 37, (byte) 51, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "DQo=" + "'", str51, "DQo=");
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "0D0A" + "'", str53, "0D0A");
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertTrue("'" + codecPolicy60 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy60.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertNull(byteArray65);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertNotNull(charArray76);
        org.junit.Assert.assertArrayEquals(charArray76, new char[] { '6', '4', '0', '1', '0', '0', '6', '4', '0', '1' });
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] { (byte) 77, (byte) 81, (byte) 65, (byte) 81, (byte) 65, (byte) 90, (byte) 65, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 117 });
        org.junit.Assert.assertTrue("'" + long81 + "' != '" + 8L + "'", long81 == 8L);
    }

    @Test
    public void test14553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14553");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet11, byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray16);
        org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32(0, byteArray19, false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy23 = base32_22.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder7.setDecodingPolicy(codecPolicy23);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder24.setUrlSafe(true);
        java.util.BitSet bitSet27 = null;
        org.apache.commons.codec.binary.Base32.Builder builder28 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder28.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder30.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder34 = builder32.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder32.setLineLength(0);
        byte[] byteArray37 = null;
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder36.setEncodeTable(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder39 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder39.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder41.setHexEncodeTable(false);
        byte[] byteArray46 = null;
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder45.setDecodeTable(byteArray46);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder47.setLineLength(100);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder47.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base64.Builder builder52 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray58 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder59 = builder52.setDecodeTable(byteArray58);
        org.apache.commons.codec.binary.Base64.Builder builder61 = builder59.setPadding((byte) 100);
        java.util.BitSet bitSet62 = null;
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.decodeBase64("hi%21");
        byte[] byteArray65 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet62, byteArray64);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray64, false, false);
        org.apache.commons.codec.binary.Base64.Builder builder69 = builder59.setLineSeparator(byteArray68);
        byte[] byteArray71 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray68, false);
        org.apache.commons.codec.binary.Base32.Builder builder72 = builder51.setDecodeTable(byteArray71);
        org.apache.commons.codec.binary.Base32.Builder builder73 = builder36.setLineSeparator(byteArray71);
        byte[] byteArray74 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet27, byteArray71);
        boolean boolean75 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray71);
        org.apache.commons.codec.binary.Base64.Builder builder76 = builder24.setLineSeparator(byteArray71);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_77 = builder24.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [aGkyMQ==]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy23 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy23.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 104, (byte) 105, (byte) 50, (byte) 49 });
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 97, (byte) 71, (byte) 107, (byte) 121, (byte) 77, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(builder73);
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 97, (byte) 71, (byte) 107, (byte) 121, (byte) 77, (byte) 81, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 51, (byte) 68 });
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + true + "'", boolean75 == true);
        org.junit.Assert.assertNotNull(builder76);
    }

    @Test
    public void test14554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14554");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) '-');
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("36343031303036343031");
        byte[] byteArray6 = base64_1.encode(byteArray3, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base64.Builder builder7 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray13 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder14 = builder7.setDecodeTable(byteArray13);
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder14.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder16.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder16.setLineLength((int) (byte) 1);
        byte[] byteArray22 = null;
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32(0, byteArray22, false, (byte) 0);
        byte[] byteArray26 = null;
        java.lang.String str27 = base32_25.encodeAsString(byteArray26);
        byte[] byteArray32 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray32);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray32);
        byte[] byteArray36 = base32_25.encode(byteArray35);
        org.apache.commons.codec.binary.Base32 base32_38 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy39 = base32_38.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy40 = base32_38.getCodecPolicy();
        boolean boolean42 = base32_38.isInAlphabet("64ff0064");
        byte[] byteArray47 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray47);
        long long49 = base32_38.getEncodedLength(byteArray48);
        byte[] byteArray50 = base32_25.decode(byteArray48);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec53 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str55 = quotedPrintableCodec53.decode("");
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray57);
        byte[] byteArray59 = quotedPrintableCodec53.encode(byteArray58);
        byte[] byteArray60 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray59);
        org.apache.commons.codec.binary.Base32 base32_61 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray60);
        byte[] byteArray65 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray60, false, false, (int) (short) 0);
        byte[] byteArray66 = base32_25.encode(byteArray60);
        org.apache.commons.codec.binary.Base64.Builder builder67 = builder20.setLineSeparator(byteArray66);
        byte[] byteArray70 = base64_1.encode(byteArray66, (int) '4', 0);
        byte[] byteArray71 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray66);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) -33, (byte) -83, (byte) -8, (byte) -33, (byte) 77, (byte) -11, (byte) -33, (byte) 77, (byte) -12, (byte) -33, (byte) -83, (byte) -8, (byte) -33, (byte) 77, (byte) -11 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 51, (byte) 54, (byte) 51, (byte) 52, (byte) 51, (byte) 48, (byte) 51, (byte) 49, (byte) 51, (byte) 48, (byte) 51, (byte) 48, (byte) 51, (byte) 119, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNull(str27);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy39 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy39.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy40 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy40.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long49 + "' != '" + 16L + "'", long49 == 16L);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "" + "'", str55, "");
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] {});
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
    }

    @Test
    public void test14555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14555");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = uRLCodec7.decode(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray10);
        byte[] byteArray13 = quotedPrintableCodec4.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setLineSeparator(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec16 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray19 = uRLCodec16.decode(byteArray18);
        java.lang.String str20 = uRLCodec16.getEncoding();
        java.lang.String str21 = uRLCodec16.getDefaultCharset();
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray24 = null;
        byte[] byteArray25 = base64_23.decode(byteArray24);
        boolean boolean26 = base64_23.isStrictDecoding();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec28 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str30 = quotedPrintableCodec28.decode("");
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray32);
        byte[] byteArray34 = quotedPrintableCodec28.encode(byteArray33);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray34);
        boolean boolean37 = base64_23.isInAlphabet(byteArray34, false);
        byte[] byteArray38 = uRLCodec16.encode(byteArray34);
        org.apache.commons.codec.binary.Base32.Builder builder41 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_44 = builder43.get();
        org.apache.commons.codec.CodecPolicy codecPolicy45 = base32_44.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_46 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray34, false, (byte) 0, codecPolicy45);
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder14.setDecodingPolicy(codecPolicy45);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder14.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder14.setHexEncodeTable(false);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "UTF-8" + "'", str20, "UTF-8");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "UTF-8" + "'", str21, "UTF-8");
        org.junit.Assert.assertNull(byteArray25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(base32_44);
        org.junit.Assert.assertTrue("'" + codecPolicy45 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy45.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test14556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14556");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy5 = base32_4.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy6 = base32_4.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder2.setDecodingPolicy(codecPolicy6);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder2.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_10 = builder9.get();
        java.util.BitSet bitSet12 = null;
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("LJTK");
        java.math.BigInteger bigInteger15 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger15);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray18, true);
        byte[] byteArray21 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray18);
        org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray18);
        java.lang.String str23 = base32_10.encodeToString(byteArray18);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray18);
        boolean boolean25 = org.apache.commons.codec.binary.Base64.isBase64(byteArray18);
        boolean boolean26 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray18);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + codecPolicy5 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy5.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy6 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy6.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(base32_10);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 44, (byte) -108, (byte) -54 });
        org.junit.Assert.assertNotNull(bigInteger15);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNull(byteArray20);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
    }

    @Test
    public void test14557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14557");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder5 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder5.setDecodeTable(byteArray11);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray11, false);
        java.lang.String str15 = base64_4.encodeAsString(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray11);
        byte[] byteArray17 = hex3.encode(byteArray11);
        byte[] byteArray18 = quotedPrintableCodec2.encode(byteArray17);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec20 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder21 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray27 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder21.setDecodeTable(byteArray27);
        byte[] byteArray29 = quotedPrintableCodec20.encode(byteArray27);
        byte[] byteArray30 = quotedPrintableCodec2.encode(byteArray27);
        java.nio.charset.Charset charset32 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset32, false);
        java.lang.String str36 = quotedPrintableCodec34.decode("ZP8AZA");
        java.nio.charset.Charset charset38 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec40 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset38, false);
        java.lang.String str41 = quotedPrintableCodec34.encode("hi%21", charset38);
        java.lang.String str42 = quotedPrintableCodec2.encode("0", charset38);
        java.lang.String str44 = quotedPrintableCodec2.decode("hi%252521");
        java.lang.String str45 = quotedPrintableCodec2.getDefaultCharset();
        org.apache.commons.codec.binary.Base64.Builder builder46 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder48 = builder46.setLineLength(0);
        byte[] byteArray50 = null;
        org.apache.commons.codec.binary.Base32 base32_53 = new org.apache.commons.codec.binary.Base32(0, byteArray50, false, (byte) 0);
        byte[] byteArray54 = null;
        java.lang.String str55 = base32_53.encodeAsString(byteArray54);
        byte[] byteArray60 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray60);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray60);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray60);
        byte[] byteArray64 = base32_53.encode(byteArray63);
        org.apache.commons.codec.binary.Base32 base32_66 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy67 = base32_66.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy68 = base32_66.getCodecPolicy();
        boolean boolean70 = base32_66.isInAlphabet("64ff0064");
        byte[] byteArray75 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray76 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray75);
        long long77 = base32_66.getEncodedLength(byteArray76);
        byte[] byteArray78 = base32_53.decode(byteArray76);
        byte[] byteArray80 = base32_53.decode("");
        org.apache.commons.codec.binary.Base64.Builder builder81 = builder46.setLineSeparator(byteArray80);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray80);
        byte[] byteArray83 = quotedPrintableCodec2.decode(byteArray80);
        org.apache.commons.codec.binary.Base64 base64_84 = new org.apache.commons.codec.binary.Base64(0, byteArray83);
        org.apache.commons.codec.CodecPolicy codecPolicy85 = base64_84.getCodecPolicy();
        boolean boolean86 = base64_84.isStrictDecoding();
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "6401006401" + "'", str14, "6401006401");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "ZAEAZAE=" + "'", str15, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charset32);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "ZP8AZA" + "'", str36, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset38);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "hi%21" + "'", str41, "hi%21");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "0" + "'", str42, "0");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "hi%252521" + "'", str44, "hi%252521");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "UTF-8" + "'", str45, "UTF-8");
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNull(str55);
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy67 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy67.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy68 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy68.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long77 + "' != '" + 16L + "'", long77 == 16L);
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy85 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy85.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
    }

    @Test
    public void test14558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14558");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("L200");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 47, (byte) 109, (byte) 52 });
    }

    @Test
    public void test14559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14559");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.getCharsetName();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        org.apache.commons.codec.binary.Hex hex4 = new org.apache.commons.codec.binary.Hex(charset3);
        java.lang.String str5 = hex4.getCharsetName();
        java.nio.charset.Charset charset6 = hex4.getCharset();
        byte[] byteArray9 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray9);
        boolean boolean11 = base64_10.isUrlSafe();
        boolean boolean12 = base64_10.isUrlSafe();
        boolean boolean13 = base64_10.isStrictDecoding();
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray18);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray18);
        byte[] byteArray22 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray18);
        byte[] byteArray26 = base64_10.encode(byteArray23, 0, 0);
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray26, false);
        byte[] byteArray29 = hex4.encode(byteArray26);
        boolean boolean30 = org.apache.commons.codec.binary.Base64.isBase64(byteArray26);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
        org.junit.Assert.assertNotNull(charset6);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
    }

    @Test
    public void test14560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14560");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("SPS", "");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D", "8");
        java.lang.String str11 = colognePhonetic0.colognePhonetic("");
        java.lang.String str13 = colognePhonetic0.encode("02");
        java.lang.String str15 = colognePhonetic0.encode("W234");
        java.lang.String str17 = colognePhonetic0.colognePhonetic("8");
        java.lang.String str19 = colognePhonetic0.colognePhonetic("5a4145415a4145");
        java.lang.String str21 = colognePhonetic0.colognePhonetic("D230");
        boolean boolean24 = colognePhonetic0.isEncodeEqual("45XA=3D3D=3D3D=3D3D=3D3D", "");
        java.lang.String str26 = colognePhonetic0.encode("KKMT");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "3" + "'", str15, "3");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0" + "'", str19, "0");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "2" + "'", str21, "2");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "462" + "'", str26, "462");
    }

    @Test
    public void test14561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14561");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("C120");
        java.lang.String str3 = soundex1.soundex("d76d76");
        int int4 = soundex1.getMaxLength();
        java.lang.String str6 = soundex1.soundex("");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "D000" + "'", str3, "D000");
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test14562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14562");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_3 = builder0.get();
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setLineLength(0);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder7.setPadding((byte) 100);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test14563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14563");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.junit.Assert.assertNotNull(charset0);
    }

    @Test
    public void test14564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14564");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.metaphone("SPS");
        int int5 = metaphone0.getMaxCodeLen();
        java.lang.String str7 = metaphone0.metaphone("LJAUKQK2IFCT2DIK");
        java.lang.String str9 = metaphone0.encode("524");
        int int10 = metaphone0.getMaxCodeLen();
        boolean boolean13 = metaphone0.isMetaphoneEqual("W3L=", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "SPS" + "'", str4, "SPS");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "LJKK" + "'", str7, "LJKK");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test14565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14565");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        byte[] byteArray12 = uRLCodec1.decode(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray8);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13);
        org.apache.commons.codec.binary.Base32.Builder builder16 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder16.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = base32_20.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy22 = base32_20.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder18.setDecodingPolicy(codecPolicy22);
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray28);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder23.setLineSeparator(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder31.setLineLength((int) (short) 10);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder33.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder35.setLineLength((int) (byte) 0);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("1");
        org.apache.commons.codec.net.URLCodec uRLCodec44 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec46 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str48 = quotedPrintableCodec46.decode("");
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray50);
        byte[] byteArray52 = quotedPrintableCodec46.encode(byteArray51);
        byte[] byteArray53 = uRLCodec44.encode(byteArray52);
        java.lang.String str54 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray52);
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray52, false, false);
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray57, false);
        byte[] byteArray60 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray57);
        byte[] byteArray61 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray60);
        org.apache.commons.codec.binary.Base64 base64_65 = new org.apache.commons.codec.binary.Base64(false);
        org.apache.commons.codec.CodecPolicy codecPolicy66 = base64_65.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_67 = new org.apache.commons.codec.binary.Base32(0, byteArray61, true, (byte) 0, codecPolicy66);
        org.apache.commons.codec.binary.Base32 base32_68 = new org.apache.commons.codec.binary.Base32(10, byteArray40, true, (byte) 0, codecPolicy66);
        org.apache.commons.codec.binary.Base32.Builder builder69 = builder37.setDecodingPolicy(codecPolicy66);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_70 = new org.apache.commons.codec.binary.Base64((-1), byteArray13, true, codecPolicy66);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [d??d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "6401006401" + "'", str14, "6401006401");
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + codecPolicy21 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy21.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy22 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy22.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "" + "'", str54, "");
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy66 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy66.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder69);
    }

    @Test
    public void test14566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14566");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder4.setLineLength(0);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setPadding((byte) 1);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder8.setLineSeparator(byteArray11);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder8.setHexEncodeTable(true);
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setLineSeparator(byteArray15);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder16.setHexEncodeTable(true);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test14567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14567");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec0.decode("4WXDLY46GXS24NPDTXO5DXI2\r\n", "OK");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: OK");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14568");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray3);
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray4, false);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, false, 7);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
    }

    @Test
    public void test14569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14569");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset40, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec44 = new org.apache.commons.codec.net.QuotedPrintableCodec();
        java.nio.charset.Charset charset46 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        java.lang.String str47 = quotedPrintableCodec44.encode("LJIDQQK2IE======", charset46);
        java.lang.String str48 = quotedPrintableCodec42.decode("", charset46);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec50 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset46, false);
        java.nio.charset.Charset charset51 = quotedPrintableCodec50.getCharset();
        org.apache.commons.codec.binary.Hex hex53 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset54 = hex53.getCharset();
        org.apache.commons.codec.binary.Hex hex55 = new org.apache.commons.codec.binary.Hex(charset54);
        org.apache.commons.codec.net.URLCodec uRLCodec56 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec58 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str60 = quotedPrintableCodec58.decode("");
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray62);
        byte[] byteArray64 = quotedPrintableCodec58.encode(byteArray63);
        byte[] byteArray65 = uRLCodec56.encode(byteArray64);
        java.lang.String str66 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray64);
        byte[] byteArray67 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray64);
        byte[] byteArray68 = hex55.decode(byteArray67);
        java.nio.charset.Charset charset69 = hex55.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec71 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset69, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec73 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset69, true);
        java.lang.String str74 = quotedPrintableCodec50.decode("LKFP", charset69);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertNotNull(charset46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "LJIDQQK2IE=3D=3D=3D=3D=3D=3D" + "'", str47, "LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertNotNull(charset51);
        org.junit.Assert.assertNotNull(charset54);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "" + "'", str60, "");
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "" + "'", str66, "");
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(charset69);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "LKFP" + "'", str74, "LKFP");
    }

    @Test
    public void test14570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14570");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodeTableFormat(decodeTableFormat14);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder13.setDecodingPolicy(codecPolicy16);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat20 = null;
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder19.setDecodeTableFormat(decodeTableFormat20);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder19.setLineLength(0);
        org.apache.commons.codec.binary.Base64 base64_24 = builder19.get();
        java.util.BitSet bitSet25 = null;
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet25, byteArray30);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray30);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        byte[] byteArray38 = base64_24.encode(byteArray30, (int) ' ', 0);
        byte[] byteArray39 = null;
        byte[] byteArray40 = base64_24.decode(byteArray39);
        byte[] byteArray42 = base64_24.decode("M210");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(base64_24);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNull(byteArray40);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 51, (byte) 109, (byte) 116 });
    }

    @Test
    public void test14571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14571");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setLineLength((int) (short) 1);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setPadding((byte) 0);
        java.util.BitSet bitSet14 = null;
        java.util.BitSet bitSet15 = null;
        byte[] byteArray20 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray20);
        byte[] byteArray22 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet15, byteArray20);
        byte[] byteArray23 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet14, byteArray20);
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder13.setLineSeparator(byteArray23);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder13.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder27 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray33 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder27.setDecodeTable(byteArray33);
        org.apache.commons.codec.CodecPolicy codecPolicy35 = null;
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder27.setDecodingPolicy(codecPolicy35);
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder27.setPadding((byte) 100);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec40 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str42 = quotedPrintableCodec40.decode("");
        byte[] byteArray43 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray44 = quotedPrintableCodec40.decode(byteArray43);
        boolean boolean45 = org.apache.commons.codec.binary.Base64.isBase64(byteArray43);
        boolean boolean46 = org.apache.commons.codec.binary.Base64.isBase64(byteArray43);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray43, true, false);
        org.apache.commons.codec.binary.Base64.Builder builder50 = builder38.setLineSeparator(byteArray43);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat51 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder52 = builder50.setDecodeTableFormat(decodeTableFormat51);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat53 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder54 = builder52.setDecodeTableFormat(decodeTableFormat53);
        org.apache.commons.codec.binary.Base64.Builder builder55 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray61 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder62 = builder55.setDecodeTable(byteArray61);
        org.apache.commons.codec.binary.Base64 base64_63 = builder62.get();
        byte[] byteArray65 = base64_63.decode("");
        org.apache.commons.codec.CodecPolicy codecPolicy66 = base64_63.getCodecPolicy();
        boolean boolean67 = base64_63.isStrictDecoding();
        org.apache.commons.codec.CodecPolicy codecPolicy68 = base64_63.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder69 = builder54.setDecodingPolicy(codecPolicy68);
        org.apache.commons.codec.binary.Base64.Builder builder70 = builder13.setDecodingPolicy(codecPolicy68);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "" + "'", str42, "");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertTrue("'" + decodeTableFormat51 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat51.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertTrue("'" + decodeTableFormat53 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat53.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(base64_63);
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy66 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy66.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + codecPolicy68 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy68.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder70);
    }

    @Test
    public void test14572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14572");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder2.setHexEncodeTable(false);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = uRLCodec9.decode(byteArray11);
        org.apache.commons.codec.binary.Base32.Builder builder13 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder15.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_18 = builder15.get();
        java.util.BitSet bitSet19 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec21 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex22 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder24 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder24.setDecodeTable(byteArray30);
        java.lang.String str33 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30, false);
        java.lang.String str34 = base64_23.encodeAsString(byteArray30);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray30);
        byte[] byteArray36 = hex22.encode(byteArray30);
        byte[] byteArray37 = quotedPrintableCodec21.encode(byteArray36);
        byte[] byteArray38 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet19, byteArray37);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder15.setDecodeTable(byteArray37);
        byte[] byteArray41 = uRLCodec9.decode(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder42 = builder8.setLineSeparator(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder44 = builder8.setHexDecodeTable(true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec46 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str48 = quotedPrintableCodec46.decode("");
        java.util.BitSet bitSet49 = null;
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64("hi%21");
        byte[] byteArray52 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet49, byteArray51);
        byte[] byteArray53 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray52);
        byte[] byteArray54 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray52);
        byte[] byteArray55 = quotedPrintableCodec46.encode(byteArray52);
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray52);
        org.apache.commons.codec.binary.Base32.Builder builder57 = builder8.setDecodeTable(byteArray56);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(base32_18);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "6401006401" + "'", str33, "6401006401");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "ZAEAZAE=" + "'", str34, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 51, (byte) 68, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 80, (byte) 84, (byte) 103, (byte) 50, (byte) 76, (byte) 84, (byte) 49, (byte) 67, (byte) 78, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(builder57);
    }

    @Test
    public void test14573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14573");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex13 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder15 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder15.setDecodeTable(byteArray21);
        java.lang.String str24 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray21, false);
        java.lang.String str25 = base64_14.encodeAsString(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray21);
        byte[] byteArray27 = hex13.encode(byteArray21);
        byte[] byteArray28 = quotedPrintableCodec12.encode(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet10, byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder9.setLineSeparator(byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder30.setLineLength(0);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder30.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder34.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder36.setUrlSafe(false);
        java.util.BitSet bitSet39 = null;
        char[] charArray40 = new char[] {};
        org.apache.commons.codec.language.Soundex soundex41 = new org.apache.commons.codec.language.Soundex(charArray40);
        byte[] byteArray42 = org.apache.commons.codec.binary.Hex.decodeHex(charArray40);
        org.apache.commons.codec.language.Soundex soundex43 = new org.apache.commons.codec.language.Soundex(charArray40);
        org.apache.commons.codec.binary.Base32.Builder builder44 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder46 = builder44.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder48 = builder46.setHexDecodeTable(false);
        byte[] byteArray50 = null;
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray50);
        java.util.BitSet bitSet52 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec54 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex55 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_56 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder57 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray63 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder64 = builder57.setDecodeTable(byteArray63);
        java.lang.String str66 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray63, false);
        java.lang.String str67 = base64_56.encodeAsString(byteArray63);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray63);
        byte[] byteArray69 = hex55.encode(byteArray63);
        byte[] byteArray70 = quotedPrintableCodec54.encode(byteArray69);
        byte[] byteArray71 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet52, byteArray70);
        java.lang.String str72 = base64_51.encodeToString(byteArray70);
        org.apache.commons.codec.binary.Base32.Builder builder73 = builder46.setDecodeTable(byteArray70);
        byte[] byteArray74 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray70);
        int int76 = org.apache.commons.codec.binary.Hex.decodeHex(charArray40, byteArray74, (int) (short) 10);
        char[] charArray77 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray74);
        byte[] byteArray78 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet39, byteArray74);
        byte[] byteArray82 = null;
        char[] charArray86 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray82, (int) (byte) 10, 0, true);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray78, (int) (short) 100, (int) (byte) 0, true, charArray86, (int) (short) 1);
        java.math.BigInteger bigInteger89 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray78);
        byte[] byteArray90 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger89);
        org.apache.commons.codec.binary.Base64.Builder builder91 = builder36.setLineSeparator(byteArray90);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "6401006401" + "'", str24, "6401006401");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "ZAEAZAE=" + "'", str25, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(charArray40);
        org.junit.Assert.assertArrayEquals(charArray40, new char[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder64);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "6401006401" + "'", str66, "6401006401");
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "ZAEAZAE=" + "'", str67, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "NjQwMTAwNjQwMQ==" + "'", str72, "NjQwMTAwNjQwMQ==");
        org.junit.Assert.assertNotNull(builder73);
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertTrue("'" + int76 + "' != '" + 0 + "'", int76 == 0);
        org.junit.Assert.assertNotNull(charArray77);
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertNotNull(charArray86);
        org.junit.Assert.assertArrayEquals(charArray86, new char[] {});
        org.junit.Assert.assertNotNull(bigInteger89);
        org.junit.Assert.assertNotNull(byteArray90);
        org.junit.Assert.assertArrayEquals(byteArray90, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 51, (byte) 68, (byte) 51, (byte) 68, (byte) 48, (byte) 68, (byte) 48, (byte) 65, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(builder91);
    }

    @Test
    public void test14574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14574");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = uRLCodec0.encode(byteArray8);
        java.lang.String str11 = uRLCodec0.encode("WlA4QVpB");
        java.lang.String str12 = uRLCodec0.getDefaultCharset();
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32();
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(0, byteArray15, false, (byte) 0);
        byte[] byteArray19 = null;
        java.lang.String str20 = base32_18.encodeAsString(byteArray19);
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray25);
        byte[] byteArray29 = base32_18.encode(byteArray28);
        java.math.BigInteger bigInteger30 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray28);
        byte[] byteArray31 = base32_13.decode(byteArray28);
        byte[] byteArray32 = uRLCodec0.decode(byteArray28);
        java.lang.String str33 = uRLCodec0.getDefaultCharset();
        java.lang.String str34 = uRLCodec0.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "WlA4QVpB" + "'", str11, "WlA4QVpB");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF-8" + "'", str12, "UTF-8");
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger30);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 5 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 117 });
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "UTF-8" + "'", str34, "UTF-8");
    }

    @Test
    public void test14575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14575");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        java.lang.String str14 = base64_3.encodeAsString(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray10);
        byte[] byteArray16 = hex2.encode(byteArray10);
        byte[] byteArray17 = quotedPrintableCodec1.encode(byteArray16);
        java.lang.String str18 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str19 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str20 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str21 = quotedPrintableCodec1.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec24 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str26 = quotedPrintableCodec24.decode("");
        java.lang.String str27 = quotedPrintableCodec24.getDefaultCharset();
        java.nio.charset.Charset charset28 = quotedPrintableCodec24.getCharset();
        java.lang.String str29 = quotedPrintableCodec1.encode("SPS", charset28);
        java.nio.charset.Charset charset30 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base32.Builder builder31 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder31.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder31.setHexDecodeTable(false);
        byte[] byteArray36 = null;
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder35.setDecodeTable(byteArray36);
        byte[] byteArray38 = null;
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder37.setLineSeparator(byteArray38);
        org.apache.commons.codec.binary.Base64 base64_41 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder42 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray48 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder49 = builder42.setDecodeTable(byteArray48);
        java.lang.String str51 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray48, false);
        java.lang.String str52 = base64_41.encodeAsString(byteArray48);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray48);
        org.apache.commons.codec.binary.Base32 base32_55 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray53, true);
        org.apache.commons.codec.CodecPolicy codecPolicy56 = base32_55.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder57 = builder39.setDecodingPolicy(codecPolicy56);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj58 = quotedPrintableCodec1.encode((java.lang.Object) builder39);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base32$Builder cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "ZAEAZAE=" + "'", str14, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "UTF-8" + "'", str18, "UTF-8");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "UTF-8" + "'", str20, "UTF-8");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "UTF-8" + "'", str21, "UTF-8");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "UTF-8" + "'", str27, "UTF-8");
        org.junit.Assert.assertNotNull(charset28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "SPS" + "'", str29, "SPS");
        org.junit.Assert.assertNotNull(charset30);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "6401006401" + "'", str51, "6401006401");
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "ZAEAZAE=" + "'", str52, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 117 });
        org.junit.Assert.assertTrue("'" + codecPolicy56 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy56.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder57);
    }

    @Test
    public void test14576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14576");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray7);
        byte[] byteArray13 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray7);
        char[] charArray14 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray7);
        char[] charArray18 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray7, 1, 0, true);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = base32_20.getCodecPolicy();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec23 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex24 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_25 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder26 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray32 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder26.setDecodeTable(byteArray32);
        java.lang.String str35 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray32, false);
        java.lang.String str36 = base64_25.encodeAsString(byteArray32);
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray32);
        byte[] byteArray38 = hex24.encode(byteArray32);
        byte[] byteArray39 = quotedPrintableCodec23.encode(byteArray38);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec41 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder42 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray48 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder49 = builder42.setDecodeTable(byteArray48);
        byte[] byteArray50 = quotedPrintableCodec41.encode(byteArray48);
        byte[] byteArray51 = quotedPrintableCodec23.encode(byteArray48);
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray48);
        java.lang.String str53 = base32_20.encodeAsString(byteArray52);
        java.lang.String str54 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray52);
        int int56 = org.apache.commons.codec.binary.Hex.decodeHex(charArray18, byteArray52, 0);
        org.apache.commons.codec.binary.Base32.Builder builder57 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder59 = builder57.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder61 = builder59.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder63 = builder61.setPadding((byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec66 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str68 = quotedPrintableCodec66.decode("");
        byte[] byteArray70 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray71 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray70);
        byte[] byteArray72 = quotedPrintableCodec66.encode(byteArray71);
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray72);
        org.apache.commons.codec.binary.Base32 base32_74 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray73);
        byte[] byteArray78 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray73, false, false, (int) (short) 0);
        org.apache.commons.codec.binary.Base32.Builder builder79 = builder61.setDecodeTable(byteArray78);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec81 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str83 = quotedPrintableCodec81.decode("");
        byte[] byteArray85 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray86 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray85);
        byte[] byteArray87 = quotedPrintableCodec81.encode(byteArray86);
        byte[] byteArray88 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray87);
        org.apache.commons.codec.binary.Base32.Builder builder89 = builder61.setLineSeparator(byteArray87);
        boolean boolean90 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray87);
        byte[] byteArray91 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray87);
        int int93 = org.apache.commons.codec.binary.Hex.decodeHex(charArray18, byteArray87, 0);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { '6', '4', '0', '1', '0', '0', '6', '4', '0', '1' });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertArrayEquals(charArray18, new char[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy21 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy21.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "6401006401" + "'", str35, "6401006401");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "ZAEAZAE=" + "'", str36, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str53, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "5a4145415a41453d0d0a" + "'", str54, "5a4145415a41453d0d0a");
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "" + "'", str68, "");
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] {});
        org.junit.Assert.assertNotNull(builder79);
        org.junit.Assert.assertEquals("'" + str83 + "' != '" + "" + "'", str83, "");
        org.junit.Assert.assertNotNull(byteArray85);
        org.junit.Assert.assertArrayEquals(byteArray85, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray88);
        org.junit.Assert.assertArrayEquals(byteArray88, new byte[] {});
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertNotNull(byteArray91);
        org.junit.Assert.assertArrayEquals(byteArray91, new byte[] {});
        org.junit.Assert.assertTrue("'" + int93 + "' != '" + 0 + "'", int93 == 0);
    }

    @Test
    public void test14577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14577");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("F250");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 23, (byte) 110, (byte) 116 });
    }

    @Test
    public void test14578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14578");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("U310");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x55 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14579");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = uRLCodec0.encode(byteArray8);
        java.util.BitSet bitSet12 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec14 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str16 = quotedPrintableCodec14.decode("");
        byte[] byteArray17 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray18 = quotedPrintableCodec14.decode(byteArray17);
        boolean boolean19 = org.apache.commons.codec.binary.Base64.isBase64(byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet12, byteArray17);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((-1), byteArray17, true, (byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder25 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        boolean boolean32 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder25.setDecodeTable(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder33.setLineLength((int) '#');
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec37 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex38 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder40 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray46 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder40.setDecodeTable(byteArray46);
        java.lang.String str49 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray46, false);
        java.lang.String str50 = base64_39.encodeAsString(byteArray46);
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray46);
        byte[] byteArray52 = hex38.encode(byteArray46);
        byte[] byteArray53 = quotedPrintableCodec37.encode(byteArray52);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec55 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder56 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray62 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder63 = builder56.setDecodeTable(byteArray62);
        byte[] byteArray64 = quotedPrintableCodec55.encode(byteArray62);
        byte[] byteArray65 = quotedPrintableCodec37.encode(byteArray62);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray62);
        org.apache.commons.codec.binary.Base32.Builder builder67 = builder33.setLineSeparator(byteArray66);
        byte[] byteArray70 = null;
        org.apache.commons.codec.binary.Base32 base32_73 = new org.apache.commons.codec.binary.Base32(0, byteArray70, false, (byte) 0);
        byte[] byteArray74 = null;
        java.lang.String str75 = base32_73.encodeAsString(byteArray74);
        byte[] byteArray80 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray81 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray80);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray80);
        byte[] byteArray83 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray80);
        byte[] byteArray84 = base32_73.encode(byteArray83);
        java.math.BigInteger bigInteger85 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray83);
        byte[] byteArray86 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray83);
        org.apache.commons.codec.binary.Base32 base32_87 = new org.apache.commons.codec.binary.Base32(0, byteArray83);
        org.apache.commons.codec.CodecPolicy codecPolicy88 = base32_87.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder89 = builder67.setDecodingPolicy(codecPolicy88);
        org.apache.commons.codec.binary.Base64 base64_90 = new org.apache.commons.codec.binary.Base64(0, byteArray17, true, codecPolicy88);
        byte[] byteArray91 = uRLCodec0.decode(byteArray17);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "6401006401" + "'", str49, "6401006401");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "ZAEAZAE=" + "'", str50, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNull(str75);
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger85);
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] { (byte) 100, (byte) 81 });
        org.junit.Assert.assertTrue("'" + codecPolicy88 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy88.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertNotNull(byteArray91);
        org.junit.Assert.assertArrayEquals(byteArray91, new byte[] { (byte) 13, (byte) 10 });
    }

    @Test
    public void test14580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14580");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.metaphone("SPS");
        java.lang.String str6 = metaphone0.encode("");
        java.lang.String str8 = metaphone0.metaphone("ZAEAZAE=");
        metaphone0.setMaxCodeLen(0);
        boolean boolean13 = metaphone0.isMetaphoneEqual("Z000", "WlA4QVpBPT0NCg==");
        java.lang.String str15 = metaphone0.metaphone("emc%253D3D");
        metaphone0.setMaxCodeLen(97);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "SPS" + "'", str4, "SPS");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "SS" + "'", str8, "SS");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
    }

    @Test
    public void test14581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14581");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray5);
        byte[] byteArray7 = quotedPrintableCodec1.encode(byteArray6);
        java.nio.charset.Charset charset8 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex9 = new org.apache.commons.codec.binary.Hex(charset8);
        java.lang.String str10 = hex9.toString();
        java.nio.charset.Charset charset11 = hex9.getCharset();
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex(charset11);
        java.nio.ByteBuffer byteBuffer13 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray14 = hex12.encode(byteBuffer13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(charset8);
        org.junit.Assert.assertNotNull(charset11);
    }

    @Test
    public void test14582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14582");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("V2xBNFFWcEI=3D");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x56 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14583");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        java.lang.String str41 = hex0.toString();
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray43);
        java.lang.String str45 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray44);
        byte[] byteArray46 = hex0.encode(byteArray44);
        java.lang.String str47 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray44);
        java.lang.String str48 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray44);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
    }

    @Test
    public void test14584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14584");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str15 = uRLCodec0.decode("TTT");
        byte[] byteArray16 = null;
        byte[] byteArray17 = uRLCodec0.encode(byteArray16);
        java.nio.charset.Charset charset18 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex19 = new org.apache.commons.codec.binary.Hex(charset18);
        java.nio.charset.Charset charset20 = hex19.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset20, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec24 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset20, false);
        java.util.BitSet bitSet25 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec27 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder28 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder28.setDecodeTable(byteArray34);
        byte[] byteArray36 = quotedPrintableCodec27.encode(byteArray34);
        byte[] byteArray37 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet25, byteArray34);
        byte[] byteArray38 = quotedPrintableCodec24.encode(byteArray34);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray34);
        byte[] byteArray40 = uRLCodec0.encode(byteArray34);
        java.lang.String str41 = uRLCodec0.getDefaultCharset();
        java.lang.String str43 = uRLCodec0.decode("");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D" + "'", str13, "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "TTT" + "'", str15, "TTT");
        org.junit.Assert.assertNull(byteArray17);
        org.junit.Assert.assertNotNull(charset18);
        org.junit.Assert.assertNotNull(charset20);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 100, (byte) 37, (byte) 48, (byte) 49, (byte) 37, (byte) 48, (byte) 48, (byte) 100, (byte) 37, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 100, (byte) 37, (byte) 48, (byte) 49, (byte) 37, (byte) 48, (byte) 48, (byte) 100, (byte) 37, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "UTF-8" + "'", str41, "UTF-8");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "" + "'", str43, "");
    }

    @Test
    public void test14585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14585");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("64ff0064", "NjQwMTAwNjQwMQ==");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("643d30313d3030643d3031");
        java.lang.String str10 = colognePhonetic0.colognePhonetic("");
        java.lang.String str12 = colognePhonetic0.encode("hi%21");
        java.lang.String str14 = colognePhonetic0.encode("LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        boolean boolean17 = colognePhonetic0.isEncodeEqual("8", "KSKB");
        boolean boolean20 = colognePhonetic0.isEncodeEqual("F300", "ATM42D2HAPO44===");
        java.lang.String str22 = colognePhonetic0.colognePhonetic("");
        java.lang.String str24 = colognePhonetic0.colognePhonetic("DQo%3D3D");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "2" + "'", str8, "2");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "0" + "'", str12, "0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "5242" + "'", str14, "5242");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "242" + "'", str24, "242");
    }

    @Test
    public void test14586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14586");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder11.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex14 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder16 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder16.setDecodeTable(byteArray22);
        java.lang.String str25 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray22, false);
        java.lang.String str26 = base64_15.encodeAsString(byteArray22);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray22);
        byte[] byteArray28 = hex14.encode(byteArray22);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder13.setLineSeparator(byteArray22);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat30 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setDecodeTableFormat(decodeTableFormat30);
        org.apache.commons.codec.net.URLCodec uRLCodec32 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str36 = quotedPrintableCodec34.decode("");
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray38);
        byte[] byteArray40 = quotedPrintableCodec34.encode(byteArray39);
        byte[] byteArray41 = uRLCodec32.encode(byteArray40);
        org.apache.commons.codec.binary.Base32.Builder builder42 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder44 = builder42.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder46 = builder44.setHexEncodeTable(false);
        java.util.BitSet bitSet47 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec49 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex50 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder52 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray58 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder59 = builder52.setDecodeTable(byteArray58);
        java.lang.String str61 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray58, false);
        java.lang.String str62 = base64_51.encodeAsString(byteArray58);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray58);
        byte[] byteArray64 = hex50.encode(byteArray58);
        byte[] byteArray65 = quotedPrintableCodec49.encode(byteArray64);
        byte[] byteArray66 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet47, byteArray65);
        org.apache.commons.codec.binary.Base32.Builder builder67 = builder46.setDecodeTable(byteArray66);
        byte[] byteArray68 = uRLCodec32.encode(byteArray66);
        char[] charArray69 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray66);
        org.apache.commons.codec.binary.Base64.Builder builder70 = builder31.setLineSeparator(byteArray66);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat71 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder72 = builder70.setDecodeTableFormat(decodeTableFormat71);
        java.util.BitSet bitSet74 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec76 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray78 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray79 = uRLCodec76.decode(byteArray78);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray79);
        org.apache.commons.codec.binary.Base64 base64_81 = new org.apache.commons.codec.binary.Base64((int) '4', byteArray79);
        byte[] byteArray83 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet74, byteArray79, false);
        org.apache.commons.codec.binary.Base32.Builder builder86 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder88 = builder86.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_90 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy91 = base32_90.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy92 = base32_90.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder93 = builder88.setDecodingPolicy(codecPolicy92);
        org.apache.commons.codec.binary.Base32 base32_94 = new org.apache.commons.codec.binary.Base32(10, byteArray83, false, (byte) -1, codecPolicy92);
        org.apache.commons.codec.binary.Base64.Builder builder95 = builder72.setDecodingPolicy(codecPolicy92);
        org.apache.commons.codec.binary.Base32 base32_96 = new org.apache.commons.codec.binary.Base32(76, byteArray1, true, (byte) 0, codecPolicy92);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "6401006401" + "'", str25, "6401006401");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "ZAEAZAE=" + "'", str26, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertTrue("'" + decodeTableFormat30 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat30.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "6401006401" + "'", str61, "6401006401");
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "ZAEAZAE=" + "'", str62, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charArray69);
        org.junit.Assert.assertArrayEquals(charArray69, new char[] { '3', '6', '3', '4', '3', '0', '3', '1', '3', '0', '3', '0', '3', '6', '3', '4', '3', '0', '3', '1' });
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertTrue("'" + decodeTableFormat71 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat71.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] {});
        org.junit.Assert.assertNotNull(builder88);
        org.junit.Assert.assertTrue("'" + codecPolicy91 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy91.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy92 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy92.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder93);
        org.junit.Assert.assertNotNull(builder95);
    }

    @Test
    public void test14587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14587");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy2 = base32_1.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy3 = base32_1.getCodecPolicy();
        byte[] byteArray5 = base32_1.decode("Z200");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        java.lang.String str7 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray6);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64(byteArray6);
        org.junit.Assert.assertTrue("'" + codecPolicy2 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy2.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy3 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy3.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -50 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 122, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "emc9PQ" + "'", str7, "emc9PQ");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test14588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14588");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder4.setLineLength(0);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setLineLength(64);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_11 = builder10.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test14589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14589");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("632");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -21, (byte) 125 });
    }

    @Test
    public void test14590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14590");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str9 = quotedPrintableCodec7.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = quotedPrintableCodec7.decode(byteArray10);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray10, false);
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray15);
        java.lang.String str18 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray17);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test14591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14591");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        int int5 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((int) (short) -1);
        int int8 = metaphone0.getMaxCodeLen();
        java.lang.String str10 = metaphone0.encode("HU4DMLJ5II2Q====");
        java.lang.String str12 = metaphone0.metaphone("");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + (-1) + "'", int8 == (-1));
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test14592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14592");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex10 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder12 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder12.setDecodeTable(byteArray18);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray18, false);
        java.lang.String str22 = base64_11.encodeAsString(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        byte[] byteArray24 = hex10.encode(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder9.setLineSeparator(byteArray18);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder28.setDecodeTable(byteArray34);
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder35.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex38 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder40 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray46 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder40.setDecodeTable(byteArray46);
        java.lang.String str49 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray46, false);
        java.lang.String str50 = base64_39.encodeAsString(byteArray46);
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray46);
        byte[] byteArray52 = hex38.encode(byteArray46);
        org.apache.commons.codec.binary.Base64.Builder builder53 = builder37.setLineSeparator(byteArray46);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat54 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder55 = builder53.setDecodeTableFormat(decodeTableFormat54);
        org.apache.commons.codec.binary.Base64.Builder builder56 = builder25.setDecodeTableFormat(decodeTableFormat54);
        byte[] byteArray57 = null;
        org.apache.commons.codec.binary.Base64.Builder builder58 = builder56.setEncodeTable(byteArray57);
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder58.setPadding((byte) 100);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "6401006401" + "'", str21, "6401006401");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "ZAEAZAE=" + "'", str22, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "6401006401" + "'", str49, "6401006401");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "ZAEAZAE=" + "'", str50, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertTrue("'" + decodeTableFormat54 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat54.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
    }

    @Test
    public void test14593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14593");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        soundex0.setMaxLength(10);
        java.lang.String str4 = soundex0.soundex("253341");
        int int7 = soundex0.difference("ZAEAZAE=3D", "KRJ");
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 1 + "'", int7 == 1);
    }

    @Test
    public void test14594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14594");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("DK00");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 12, (byte) -83, (byte) 52 });
    }

    @Test
    public void test14595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14595");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        metaphone0.setMaxCodeLen((int) '4');
        metaphone0.setMaxCodeLen((int) '-');
        java.lang.String str6 = metaphone0.metaphone("01230120022455012623010202");
        int int7 = metaphone0.getMaxCodeLen();
        java.lang.String str9 = metaphone0.metaphone("L200");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 45 + "'", int7 == 45);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "L" + "'", str9, "L");
    }

    @Test
    public void test14596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14596");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex10 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder12 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder12.setDecodeTable(byteArray18);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray18, false);
        java.lang.String str22 = base64_11.encodeAsString(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        byte[] byteArray24 = hex10.encode(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder9.setLineSeparator(byteArray18);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy31 = base32_30.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder27.setDecodingPolicy(codecPolicy31);
        byte[] byteArray33 = null;
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder32.setEncodeTable(byteArray33);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder34.setUrlSafe(true);
        byte[] byteArray37 = null;
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder34.setEncodeTable(byteArray37);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "6401006401" + "'", str21, "6401006401");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "ZAEAZAE=" + "'", str22, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertTrue("'" + codecPolicy31 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy31.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
    }

    @Test
    public void test14597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14597");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("5a4145415a41453d0d0a");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("524");
        java.lang.String str6 = colognePhonetic0.encode("24");
        java.lang.String str8 = colognePhonetic0.encode("");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "02" + "'", str2, "02");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test14598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14598");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("JKS", true);
    }

    @Test
    public void test14599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14599");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset2, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset2, false);
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec6.decode(obj7);
        java.lang.String str10 = quotedPrintableCodec6.decode("");
        java.lang.String str12 = quotedPrintableCodec6.encode("242");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = quotedPrintableCodec6.encode("", "EK=00=00=00=00=00=00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: EK=00=00=00=00=00=00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "242" + "'", str12, "242");
    }

    @Test
    public void test14600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14600");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder14 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray20 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder14.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder23.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder9.setDecodeTableFormat(decodeTableFormat26);
        byte[] byteArray29 = null;
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder28.setEncodeTable(byteArray29);
        org.apache.commons.codec.CodecPolicy codecPolicy31 = null;
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder28.setDecodingPolicy(codecPolicy31);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder32.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64 base64_35 = builder34.get();
        byte[] byteArray36 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long37 = base64_35.getEncodedLength(byteArray36);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"array\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(base64_35);
    }

    @Test
    public void test14601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14601");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        byte[] byteArray12 = uRLCodec1.decode(byteArray8);
        java.lang.String str14 = uRLCodec1.encode("hi!");
        java.lang.String str15 = uRLCodec1.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str20 = quotedPrintableCodec18.decode("");
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray22);
        byte[] byteArray24 = quotedPrintableCodec18.encode(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray25);
        byte[] byteArray27 = uRLCodec1.encode(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray25);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, false, true, 0);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi%21" + "'", str14, "hi%21");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
    }

    @Test
    public void test14602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14602");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        boolean boolean7 = metaphone0.isMetaphoneEqual("", "SPS");
        java.lang.String str9 = metaphone0.metaphone("524");
        java.lang.String str11 = metaphone0.metaphone("NjQwMTAwNjQwMQ==");
        boolean boolean14 = metaphone0.isMetaphoneEqual("64362364364", "Z200");
        java.lang.String str16 = metaphone0.encode("7");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "NJKM" + "'", str11, "NJKM");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "7" + "'", str16, "7");
    }

    @Test
    public void test14603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14603");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset40, false);
        java.lang.String str43 = quotedPrintableCodec42.getDefaultCharset();
        java.nio.charset.Charset charset45 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec47 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset45, false);
        java.lang.String str49 = quotedPrintableCodec47.decode("ZP8AZA");
        java.lang.String str50 = quotedPrintableCodec47.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex52 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_53 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder54 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray60 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder61 = builder54.setDecodeTable(byteArray60);
        java.lang.String str63 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray60, false);
        java.lang.String str64 = base64_53.encodeAsString(byteArray60);
        byte[] byteArray65 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray60);
        byte[] byteArray66 = hex52.encode(byteArray60);
        java.lang.String str67 = hex52.getCharsetName();
        java.nio.charset.Charset charset68 = hex52.getCharset();
        java.lang.String str69 = quotedPrintableCodec47.encode("5a4145415a41453d0d0a", charset68);
        java.lang.String str70 = quotedPrintableCodec42.encode("OU======", charset68);
        java.lang.String str72 = quotedPrintableCodec42.encode("73126121212");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str75 = quotedPrintableCodec42.encode("MQAQAZAB", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "UTF-8" + "'", str43, "UTF-8");
        org.junit.Assert.assertNotNull(charset45);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "ZP8AZA" + "'", str49, "ZP8AZA");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "UTF-8" + "'", str50, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "6401006401" + "'", str63, "6401006401");
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "ZAEAZAE=" + "'", str64, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "UTF-8" + "'", str67, "UTF-8");
        org.junit.Assert.assertNotNull(charset68);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "5a4145415a41453d0d0a" + "'", str69, "5a4145415a41453d0d0a");
        org.junit.Assert.assertEquals("'" + str70 + "' != '" + "OU=3D=3D=3D=3D=3D=3D" + "'", str70, "OU=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "73126121212" + "'", str72, "73126121212");
    }

    @Test
    public void test14604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14604");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("GDLD");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: GDLD");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14605");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        int int1 = soundex0.getMaxLength();
        int int2 = soundex0.getMaxLength();
        int int5 = soundex0.difference("0", "UTF-8");
        soundex0.setMaxLength(52);
        org.junit.Assert.assertNotNull(soundex0);
// flaky "2) test14605(RegressionTest29)":         org.junit.Assert.assertTrue("'" + int1 + "' != '" + 7 + "'", int1 == 7);
// flaky "1) test14605(RegressionTest29)":         org.junit.Assert.assertTrue("'" + int2 + "' != '" + 7 + "'", int2 == 7);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test14606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14606");
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = quotedPrintableCodec4.decode(byteArray7);
        boolean boolean9 = org.apache.commons.codec.binary.Base64.isBase64(byteArray7);
        byte[] byteArray10 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet2, byteArray7);
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32((-1), byteArray7, true, (byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder15 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray20 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray20);
        boolean boolean22 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder15.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder23.setLineLength((int) '#');
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec27 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder30 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray36 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder30.setDecodeTable(byteArray36);
        java.lang.String str39 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray36, false);
        java.lang.String str40 = base64_29.encodeAsString(byteArray36);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray36);
        byte[] byteArray42 = hex28.encode(byteArray36);
        byte[] byteArray43 = quotedPrintableCodec27.encode(byteArray42);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec45 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder46 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray52 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder53 = builder46.setDecodeTable(byteArray52);
        byte[] byteArray54 = quotedPrintableCodec45.encode(byteArray52);
        byte[] byteArray55 = quotedPrintableCodec27.encode(byteArray52);
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray52);
        org.apache.commons.codec.binary.Base32.Builder builder57 = builder23.setLineSeparator(byteArray56);
        byte[] byteArray60 = null;
        org.apache.commons.codec.binary.Base32 base32_63 = new org.apache.commons.codec.binary.Base32(0, byteArray60, false, (byte) 0);
        byte[] byteArray64 = null;
        java.lang.String str65 = base32_63.encodeAsString(byteArray64);
        byte[] byteArray70 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray71 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray70);
        byte[] byteArray72 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray70);
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray70);
        byte[] byteArray74 = base32_63.encode(byteArray73);
        java.math.BigInteger bigInteger75 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray73);
        byte[] byteArray76 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray73);
        org.apache.commons.codec.binary.Base32 base32_77 = new org.apache.commons.codec.binary.Base32(0, byteArray73);
        org.apache.commons.codec.CodecPolicy codecPolicy78 = base32_77.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder79 = builder57.setDecodingPolicy(codecPolicy78);
        org.apache.commons.codec.binary.Base64 base64_80 = new org.apache.commons.codec.binary.Base64(0, byteArray7, true, codecPolicy78);
        byte[] byteArray81 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray7);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray7);
        java.lang.Class<?> wildcardClass83 = byteArray7.getClass();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "6401006401" + "'", str39, "6401006401");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "ZAEAZAE=" + "'", str40, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNull(str65);
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger75);
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) 100, (byte) 81 });
        org.junit.Assert.assertTrue("'" + codecPolicy78 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy78.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder79);
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 68, (byte) 81, (byte) 111 });
        org.junit.Assert.assertNotNull(wildcardClass83);
    }

    @Test
    public void test14607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14607");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("LJTK", "64ff0064");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "UTF-8");
        metaphone0.setMaxCodeLen(0);
        java.lang.String str10 = metaphone0.encode("");
        int int11 = metaphone0.getMaxCodeLen();
        boolean boolean14 = metaphone0.isMetaphoneEqual("PTKL", "f73d");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test14608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14608");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("E000");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 19, (byte) 77, (byte) 52 });
    }

    @Test
    public void test14609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14609");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray5);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray5);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray9, false);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder8.setDecodeTable(byteArray9);
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(0, byteArray15, false, (byte) 0);
        byte[] byteArray19 = null;
        java.lang.String str20 = base32_18.encodeAsString(byteArray19);
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray25);
        byte[] byteArray29 = base32_18.encode(byteArray28);
        java.math.BigInteger bigInteger30 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray28);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray28);
        org.apache.commons.codec.binary.Base32 base32_32 = new org.apache.commons.codec.binary.Base32(0, byteArray28);
        org.apache.commons.codec.CodecPolicy codecPolicy33 = base32_32.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder34 = builder12.setDecodingPolicy(codecPolicy33);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder34.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_37 = builder34.get();
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "0D0A" + "'", str11, "0D0A");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger30);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 81 });
        org.junit.Assert.assertTrue("'" + codecPolicy33 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy33.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(base32_37);
    }

    @Test
    public void test14610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14610");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setPadding((byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec9 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str11 = quotedPrintableCodec9.decode("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray13);
        byte[] byteArray15 = quotedPrintableCodec9.encode(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, false, false, (int) (short) 0);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder4.setDecodeTable(byteArray21);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder4.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base64.Builder builder25 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray31 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder25.setDecodeTable(byteArray31);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder32.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy37 = base32_36.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder34.setDecodingPolicy(codecPolicy37);
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder4.setDecodingPolicy(codecPolicy37);
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder39.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder39.setHexDecodeTable(false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec45 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str47 = quotedPrintableCodec45.decode("");
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray49);
        byte[] byteArray51 = quotedPrintableCodec45.encode(byteArray50);
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray51);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray52);
        char[] charArray54 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray52);
        org.apache.commons.codec.binary.Base32.Builder builder55 = builder39.setDecodeTable(byteArray52);
        org.apache.commons.codec.binary.Base32 base32_56 = builder39.get();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertTrue("'" + codecPolicy37 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy37.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(charArray54);
        org.junit.Assert.assertArrayEquals(charArray54, new char[] {});
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(base32_56);
    }

    @Test
    public void test14611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14611");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(64);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec3.encode(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray10);
        char[] charArray15 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, (int) '4', 0, false);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray11);
        boolean boolean19 = base64_1.isInAlphabet(byteArray17, false);
        byte[] byteArray21 = base64_1.decode("");
        java.lang.String str22 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray21);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
    }

    @Test
    public void test14612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14612");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        int int5 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((int) (short) -1);
        java.lang.String str9 = metaphone0.encode("");
        boolean boolean12 = metaphone0.isMetaphoneEqual("WkFFQVpBRT0NCg=3D=3D", "643d30313d3030643d3031");
        boolean boolean15 = metaphone0.isMetaphoneEqual("", "");
        java.lang.String str17 = metaphone0.encode("KNSFSLRJJY");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test14613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14613");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        java.lang.String str41 = hex0.toString();
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray43);
        java.lang.String str45 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray44);
        byte[] byteArray46 = hex0.encode(byteArray44);
        java.nio.charset.Charset charset47 = hex0.getCharset();
        java.lang.String str48 = hex0.toString();
        java.nio.charset.Charset charset49 = hex0.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec51 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str53 = uRLCodec51.decode("0D0A");
        java.lang.String str55 = uRLCodec51.decode("0D0A");
        java.lang.String str57 = uRLCodec51.encode("64362364364");
        java.util.BitSet bitSet59 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec61 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray64 = uRLCodec61.decode(byteArray63);
        byte[] byteArray65 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray64);
        org.apache.commons.codec.binary.Base64 base64_66 = new org.apache.commons.codec.binary.Base64((int) '4', byteArray64);
        byte[] byteArray68 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet59, byteArray64, false);
        org.apache.commons.codec.binary.Base32.Builder builder71 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder73 = builder71.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_75 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy76 = base32_75.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy77 = base32_75.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder78 = builder73.setDecodingPolicy(codecPolicy77);
        org.apache.commons.codec.binary.Base32 base32_79 = new org.apache.commons.codec.binary.Base32(10, byteArray68, false, (byte) -1, codecPolicy77);
        byte[] byteArray80 = uRLCodec51.decode(byteArray68);
        org.apache.commons.codec.binary.Base32 base32_81 = new org.apache.commons.codec.binary.Base32((int) (byte) 1, byteArray68);
        byte[] byteArray82 = hex0.encode(byteArray68);
        boolean boolean83 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray68);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(charset47);
        org.junit.Assert.assertNotNull(charset49);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "0D0A" + "'", str53, "0D0A");
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "0D0A" + "'", str55, "0D0A");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "64362364364" + "'", str57, "64362364364");
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(builder73);
        org.junit.Assert.assertTrue("'" + codecPolicy76 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy76.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy77 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy77.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder78);
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
    }

    @Test
    public void test14614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14614");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("4");
        java.lang.String str2 = uRLCodec1.getEncoding();
        java.lang.String str3 = uRLCodec1.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "4" + "'", str2, "4");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "4" + "'", str3, "4");
    }

    @Test
    public void test14615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14615");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("hi!");
        java.lang.String str15 = uRLCodec0.decode("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.Object obj16 = null;
        java.lang.Object obj17 = uRLCodec0.encode(obj16);
        java.lang.String str19 = uRLCodec0.encode("SS");
        byte[] byteArray20 = null;
        byte[] byteArray21 = uRLCodec0.decode(byteArray20);
        java.lang.String str22 = uRLCodec0.getDefaultCharset();
        java.lang.String str23 = uRLCodec0.getDefaultCharset();
        java.lang.String str24 = uRLCodec0.getEncoding();
        java.lang.String str26 = uRLCodec0.encode("WlA4QVpB");
        org.apache.commons.codec.binary.Hex hex27 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset28 = hex27.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec30 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset28, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec31 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset28);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec33 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str35 = quotedPrintableCodec33.decode("");
        java.lang.String str36 = quotedPrintableCodec33.getDefaultCharset();
        org.apache.commons.codec.binary.Base32 base32_37 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec39 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str41 = quotedPrintableCodec39.decode("");
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray43);
        byte[] byteArray45 = quotedPrintableCodec39.encode(byteArray44);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray45);
        byte[] byteArray49 = base32_37.encode(byteArray45, 1, (int) (short) 10);
        org.apache.commons.codec.binary.Base32 base32_51 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy52 = base32_51.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy53 = base32_51.getCodecPolicy();
        byte[] byteArray55 = base32_51.decode("6401006401");
        java.util.BitSet bitSet56 = null;
        byte[] byteArray61 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        byte[] byteArray63 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet56, byteArray61);
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        java.lang.String str65 = base32_51.encodeAsString(byteArray64);
        byte[] byteArray67 = base32_51.decode("LJIDQQK2IE======");
        byte[] byteArray68 = base32_37.decode(byteArray67);
        java.lang.String str69 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray67);
        boolean boolean70 = org.apache.commons.codec.binary.Base64.isBase64(byteArray67);
        byte[] byteArray71 = quotedPrintableCodec33.decode(byteArray67);
        byte[] byteArray72 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray71);
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray71);
        byte[] byteArray74 = quotedPrintableCodec31.encode(byteArray73);
        byte[] byteArray75 = uRLCodec0.decode(byteArray73);
        java.lang.Object obj77 = uRLCodec0.encode((java.lang.Object) "R261");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi%21" + "'", str13, "hi%21");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "NjQwMTAwNjQwMQ=3D=3D" + "'", str15, "NjQwMTAwNjQwMQ=3D=3D");
        org.junit.Assert.assertNull(obj17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "SS" + "'", str19, "SS");
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "UTF-8" + "'", str22, "UTF-8");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "UTF-8" + "'", str23, "UTF-8");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "UTF-8" + "'", str24, "UTF-8");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "WlA4QVpB" + "'", str26, "WlA4QVpB");
        org.junit.Assert.assertNotNull(charset28);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "" + "'", str35, "");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "UTF-8" + "'", str36, "UTF-8");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy52 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy52.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy53 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy53.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "LJIDQQK2IE======" + "'", str65, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "WlA4QVpB" + "'", str69, "WlA4QVpB");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] { (byte) 100, (byte) 61, (byte) 70, (byte) 70, (byte) 61, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertEquals("'" + obj77 + "' != '" + "R261" + "'", obj77, "R261");
    }

    @Test
    public void test14616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14616");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("774d74d1dd35", false);
    }

    @Test
    public void test14617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14617");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder11.setUrlSafe(true);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray17 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder13.setDecodeTable(byteArray16);
        org.apache.commons.codec.binary.Base64 base64_21 = builder13.get();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat22 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder13.setDecodeTableFormat(decodeTableFormat22);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base32_25.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy27 = base32_25.getCodecPolicy();
        boolean boolean29 = base32_25.isInAlphabet("64ff0064");
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray34);
        long long36 = base32_25.getEncodedLength(byteArray35);
        boolean boolean38 = base32_25.isInAlphabet("y8GQ");
        org.apache.commons.codec.CodecPolicy codecPolicy39 = base32_25.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder40 = builder23.setDecodingPolicy(codecPolicy39);
        org.apache.commons.codec.binary.Base32.Builder builder41 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder43.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_47 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy48 = base32_47.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy49 = base32_47.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder50 = builder45.setDecodingPolicy(codecPolicy49);
        org.apache.commons.codec.binary.Base64.Builder builder51 = builder40.setDecodingPolicy(codecPolicy49);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(base64_21);
        org.junit.Assert.assertTrue("'" + decodeTableFormat22 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat22.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy27 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy27.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long36 + "' != '" + 16L + "'", long36 == 16L);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + codecPolicy39 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy39.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertTrue("'" + codecPolicy48 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy48.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy49 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy49.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test14618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14618");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((int) (byte) 1, byteArray9, true);
        byte[] byteArray12 = null;
        java.lang.String str13 = base32_11.encodeToString(byteArray12);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNull(str13);
    }

    @Test
    public void test14619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14619");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        int int5 = metaphone0.getMaxCodeLen();
        boolean boolean8 = metaphone0.isMetaphoneEqual("LKFP", "ZP8AZA==");
        metaphone0.setMaxCodeLen(64);
        java.lang.String str12 = metaphone0.encode("UTF-");
        java.lang.String str14 = metaphone0.encode("01212");
        java.lang.String str16 = metaphone0.metaphone("ZAEAZAE%3D3D");
        java.lang.String str18 = metaphone0.encode("");
        java.lang.String str20 = metaphone0.encode("5OGTLU2OXDJQ====");
        int int21 = metaphone0.getMaxCodeLen();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF" + "'", str12, "UTF");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "SSTT" + "'", str16, "SSTT");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "KTLKSTJK" + "'", str20, "KTLKSTJK");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 64 + "'", int21 == 64);
    }

    @Test
    public void test14620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14620");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2);
        char[] charArray5 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = base32_7.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base32_7.getCodecPolicy();
        byte[] byteArray11 = base32_7.decode("6401006401");
        java.util.BitSet bitSet12 = null;
        byte[] byteArray17 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet12, byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray17);
        java.lang.String str21 = base32_7.encodeAsString(byteArray20);
        byte[] byteArray23 = base32_7.decode("LJIDQQK2IE======");
        boolean boolean25 = base32_7.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        byte[] byteArray27 = base32_7.decode("Z200");
        boolean boolean28 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray27);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27);
        // The following exception was thrown during execution in test generation
        try {
            int int32 = org.apache.commons.codec.binary.Hex.decodeHex(charArray5, byteArray27, 45);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy8 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy8.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "LJIDQQK2IE======" + "'", str21, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) -50 });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) -50 });
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "ce" + "'", str30, "ce");
    }

    @Test
    public void test14621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14621");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec1.encode(byteArray8);
        java.lang.String str11 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str13 = quotedPrintableCodec1.encode("WlA4QVpB");
        java.nio.charset.Charset charset15 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex(charset15);
        java.nio.charset.Charset charset17 = hex16.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset17, true);
        java.lang.String str20 = quotedPrintableCodec1.encode("y8GQ", charset17);
        java.nio.charset.Charset charset22 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec24 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset22, false);
        java.lang.String str26 = quotedPrintableCodec24.decode("ZP8AZA");
        java.nio.charset.Charset charset28 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec30 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset28, false);
        java.lang.String str31 = quotedPrintableCodec24.encode("hi%21", charset28);
        java.lang.String str32 = quotedPrintableCodec1.encode("SS", charset28);
        java.lang.String str33 = quotedPrintableCodec1.getDefaultCharset();
        java.util.BitSet bitSet34 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec36 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str38 = quotedPrintableCodec36.decode("");
        byte[] byteArray39 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray40 = quotedPrintableCodec36.decode(byteArray39);
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet34, byteArray39, false);
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray42);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray43, true, false);
        byte[] byteArray47 = quotedPrintableCodec1.encode(byteArray46);
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy50 = base32_49.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy51 = base32_49.getCodecPolicy();
        byte[] byteArray53 = base32_49.decode("6401006401");
        java.util.BitSet bitSet54 = null;
        byte[] byteArray59 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray60 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray59);
        byte[] byteArray61 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet54, byteArray59);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray59);
        java.lang.String str63 = base32_49.encodeAsString(byteArray62);
        byte[] byteArray65 = base32_49.decode("LJIDQQK2IE======");
        boolean boolean67 = base32_49.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        byte[] byteArray69 = base32_49.decode("hi!");
        java.util.BitSet bitSet70 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec72 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str74 = quotedPrintableCodec72.decode("");
        byte[] byteArray76 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray77 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray76);
        byte[] byteArray78 = quotedPrintableCodec72.encode(byteArray77);
        byte[] byteArray79 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray78);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray79);
        byte[] byteArray81 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray79);
        java.lang.String str82 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray79);
        byte[] byteArray83 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet70, byteArray79);
        byte[] byteArray84 = base32_49.decode(byteArray79);
        byte[] byteArray85 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray79);
        byte[] byteArray86 = quotedPrintableCodec1.decode(byteArray85);
        boolean boolean87 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray86);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "UTF-8" + "'", str11, "UTF-8");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "WlA4QVpB" + "'", str13, "WlA4QVpB");
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertNotNull(charset17);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "y8GQ" + "'", str20, "y8GQ");
        org.junit.Assert.assertNotNull(charset22);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "ZP8AZA" + "'", str26, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset28);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "hi%21" + "'", str31, "hi%21");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "SS" + "'", str32, "SS");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy50 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy50.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy51 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy51.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "LJIDQQK2IE======" + "'", str63, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 58 });
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "" + "'", str74, "");
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] {});
        org.junit.Assert.assertEquals("'" + str82 + "' != '" + "" + "'", str82, "");
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray85);
        org.junit.Assert.assertArrayEquals(byteArray85, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + true + "'", boolean87 == true);
    }

    @Test
    public void test14622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14622");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray5 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray5);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray5);
        java.lang.String str8 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray5);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9);
        char[] charArray11 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        java.lang.String str12 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray9);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray9);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "64ff0064" + "'", str8, "64ff0064");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 87, (byte) 108, (byte) 65, (byte) 52, (byte) 81, (byte) 86, (byte) 112, (byte) 66, (byte) 80, (byte) 84, (byte) 48, (byte) 78, (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '5', 'a', '5', '0', '3', '8', '4', '1', '5', 'a', '4', '1', '3', 'd', '3', 'd', '0', 'd', '0', 'a' });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "WlA4QVpBPT0NCg==" + "'", str12, "WlA4QVpBPT0NCg==");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "5a5038415a413d3d0d0a" + "'", str13, "5a5038415a413d3d0d0a");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
    }

    @Test
    public void test14623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14623");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(0, byteArray15, false, (byte) 0);
        byte[] byteArray19 = null;
        java.lang.String str20 = base32_18.encodeAsString(byteArray19);
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray25);
        byte[] byteArray29 = base32_18.encode(byteArray28);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy32 = base32_31.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy33 = base32_31.getCodecPolicy();
        boolean boolean35 = base32_31.isInAlphabet("64ff0064");
        byte[] byteArray40 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray40);
        long long42 = base32_31.getEncodedLength(byteArray41);
        byte[] byteArray43 = base32_18.decode(byteArray41);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec46 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str48 = quotedPrintableCodec46.decode("");
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray50);
        byte[] byteArray52 = quotedPrintableCodec46.encode(byteArray51);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray52);
        org.apache.commons.codec.binary.Base32 base32_54 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray53);
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray53, false, false, (int) (short) 0);
        byte[] byteArray59 = base32_18.encode(byteArray53);
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder13.setLineSeparator(byteArray59);
        byte[] byteArray61 = null;
        org.apache.commons.codec.binary.Base64.Builder builder62 = builder13.setDecodeTable(byteArray61);
        org.apache.commons.codec.binary.Base64.Builder builder64 = builder62.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder65 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray71 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder72 = builder65.setDecodeTable(byteArray71);
        org.apache.commons.codec.binary.Base64.Builder builder74 = builder72.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder76 = builder74.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder78 = builder76.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat79 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder80 = builder76.setDecodeTableFormat(decodeTableFormat79);
        org.apache.commons.codec.binary.Base64.Builder builder81 = builder62.setDecodeTableFormat(decodeTableFormat79);
        org.apache.commons.codec.binary.Base64.Builder builder83 = builder62.setLineLength((int) (short) 1);
        org.apache.commons.codec.binary.Base64 base64_84 = builder83.get();
        org.apache.commons.codec.binary.Base64.Builder builder86 = builder83.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder88 = builder83.setPadding((byte) 0);
        java.lang.Class<?> wildcardClass89 = builder83.getClass();
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNull(str20);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy32 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy32.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy33 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy33.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long42 + "' != '" + 16L + "'", long42 == 16L);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(builder64);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(builder74);
        org.junit.Assert.assertNotNull(builder76);
        org.junit.Assert.assertNotNull(builder78);
        org.junit.Assert.assertTrue("'" + decodeTableFormat79 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat79.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder80);
        org.junit.Assert.assertNotNull(builder81);
        org.junit.Assert.assertNotNull(builder83);
        org.junit.Assert.assertNotNull(base64_84);
        org.junit.Assert.assertNotNull(builder86);
        org.junit.Assert.assertNotNull(builder88);
        org.junit.Assert.assertNotNull(wildcardClass89);
    }

    @Test
    public void test14624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14624");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        int int5 = metaphone0.getMaxCodeLen();
        boolean boolean8 = metaphone0.isMetaphoneEqual("LKFP", "ZP8AZA==");
        metaphone0.setMaxCodeLen(64);
        java.lang.String str12 = metaphone0.encode("UTF-");
        int int13 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((int) ' ');
        boolean boolean18 = metaphone0.isMetaphoneEqual("068", "MQSUMRRFGAYGI\000\000\000");
        java.lang.String str20 = metaphone0.metaphone("52624");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF" + "'", str12, "UTF");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 64 + "'", int13 == 64);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
    }

    @Test
    public void test14625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14625");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setHexDecodeTable(false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str10 = quotedPrintableCodec8.decode("");
        java.lang.Object obj11 = null;
        java.lang.Object obj12 = quotedPrintableCodec8.decode(obj11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray18);
        byte[] byteArray20 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet13, byteArray18);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray18);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray18);
        byte[] byteArray23 = quotedPrintableCodec8.encode(byteArray22);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder6.setLineSeparator(byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder24.setHexDecodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder26.setLineLength((int) (byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder26.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder26.setPadding((byte) 100);
        org.apache.commons.codec.net.URLCodec uRLCodec34 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder35 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray41 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder35.setDecodeTable(byteArray41);
        java.lang.String str44 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray41, false);
        byte[] byteArray45 = uRLCodec34.decode(byteArray41);
        java.lang.String str47 = uRLCodec34.decode("");
        java.lang.String str49 = uRLCodec34.decode("6401006401");
        java.lang.String str51 = uRLCodec34.encode("");
        java.lang.String str52 = uRLCodec34.getEncoding();
        byte[] byteArray53 = null;
        byte[] byteArray54 = uRLCodec34.encode(byteArray53);
        java.lang.String str56 = uRLCodec34.encode("64513d3d0d0a");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec59 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder60 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray66 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder67 = builder60.setDecodeTable(byteArray66);
        byte[] byteArray68 = quotedPrintableCodec59.encode(byteArray66);
        byte[] byteArray69 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray68);
        org.apache.commons.codec.binary.Base32 base32_72 = new org.apache.commons.codec.binary.Base32(0, byteArray69, false, (byte) 1);
        byte[] byteArray73 = uRLCodec34.encode(byteArray69);
        char[] charArray75 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray73, false);
        org.apache.commons.codec.binary.Base64 base64_77 = new org.apache.commons.codec.binary.Base64(64, byteArray73, false);
        org.apache.commons.codec.binary.Base32.Builder builder78 = builder26.setDecodeTable(byteArray73);
        org.apache.commons.codec.CodecPolicy codecPolicy79 = null;
        org.apache.commons.codec.binary.Base32.Builder builder80 = builder78.setDecodingPolicy(codecPolicy79);
        org.apache.commons.codec.binary.Base32 base32_81 = builder80.get();
        boolean boolean83 = base32_81.isInAlphabet("LJIDQQK2IE\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNull(obj12);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "64ff0064" + "'", str21, "64ff0064");
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "6401006401" + "'", str44, "6401006401");
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "" + "'", str47, "");
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "6401006401" + "'", str49, "6401006401");
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "" + "'", str51, "");
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "UTF-8" + "'", str52, "UTF-8");
        org.junit.Assert.assertNull(byteArray54);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "64513d3d0d0a" + "'", str56, "64513d3d0d0a");
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
        org.junit.Assert.assertNotNull(charArray75);
        org.junit.Assert.assertArrayEquals(charArray75, new char[] {});
        org.junit.Assert.assertNotNull(builder78);
        org.junit.Assert.assertNotNull(builder80);
        org.junit.Assert.assertNotNull(base32_81);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
    }

    @Test
    public void test14626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14626");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str14 = uRLCodec0.encode("UTF-8", "UTF-8");
        java.lang.String str16 = uRLCodec0.decode("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.String str18 = uRLCodec0.encode("5431");
        java.lang.String str20 = uRLCodec0.decode("4WXDLY46GXS24NPDTXO5DXI2");
        org.apache.commons.codec.binary.Base32.Builder builder21 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder21.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base32_25.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy27 = base32_25.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder23.setDecodingPolicy(codecPolicy27);
        byte[] byteArray33 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray33);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray33);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder28.setLineSeparator(byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder36.setLineLength((int) (short) 10);
        org.apache.commons.codec.binary.Base32.Builder builder39 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder39.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setHexDecodeTable(false);
        byte[] byteArray45 = null;
        org.apache.commons.codec.binary.Base64 base64_46 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray45);
        java.util.BitSet bitSet47 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec49 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex50 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder52 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray58 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder59 = builder52.setDecodeTable(byteArray58);
        java.lang.String str61 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray58, false);
        java.lang.String str62 = base64_51.encodeAsString(byteArray58);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray58);
        byte[] byteArray64 = hex50.encode(byteArray58);
        byte[] byteArray65 = quotedPrintableCodec49.encode(byteArray64);
        byte[] byteArray66 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet47, byteArray65);
        java.lang.String str67 = base64_46.encodeToString(byteArray65);
        org.apache.commons.codec.binary.Base32.Builder builder68 = builder41.setDecodeTable(byteArray65);
        byte[] byteArray69 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray65);
        byte[] byteArray70 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray65);
        org.apache.commons.codec.binary.Base32.Builder builder71 = builder38.setDecodeTable(byteArray65);
        byte[] byteArray72 = uRLCodec0.encode(byteArray65);
        java.lang.String str73 = uRLCodec0.getDefaultCharset();
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "UTF-8" + "'", str14, "UTF-8");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "NjQwMTAwNjQwMQ=3D=3D" + "'", str16, "NjQwMTAwNjQwMQ=3D=3D");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "5431" + "'", str18, "5431");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "4WXDLY46GXS24NPDTXO5DXI2" + "'", str20, "4WXDLY46GXS24NPDTXO5DXI2");
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy27 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy27.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "6401006401" + "'", str61, "6401006401");
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "ZAEAZAE=" + "'", str62, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "NjQwMTAwNjQwMQ==" + "'", str67, "NjQwMTAwNjQwMQ==");
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) -21, (byte) -115, (byte) 53, (byte) -45, (byte) 78, (byte) -72, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] { (byte) -21, (byte) -115, (byte) 53, (byte) -45, (byte) 78, (byte) -72, (byte) -45 });
        org.junit.Assert.assertNotNull(builder71);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "UTF-8" + "'", str73, "UTF-8");
    }

    @Test
    public void test14627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14627");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder3.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder7.setPadding((byte) 10);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec11 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str13 = quotedPrintableCodec11.decode("");
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray15);
        byte[] byteArray17 = quotedPrintableCodec11.encode(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder7.setLineSeparator(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray18, false);
        org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray21);
        byte[] byteArray24 = base32_22.decode("");
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray24);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test14628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14628");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray15);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray35);
        java.lang.String str37 = base64_16.encodeToString(byteArray35);
        byte[] byteArray38 = uRLCodec0.decode(byteArray35);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray38);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray38);
        boolean boolean41 = org.apache.commons.codec.binary.Base64.isBase64(byteArray38);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray38, false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D" + "'", str13, "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "NjQwMTAwNjQwMQ==" + "'", str37, "NjQwMTAwNjQwMQ==");
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61 });
    }

    @Test
    public void test14629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14629");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodeTableFormat(decodeTableFormat14);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder13.setDecodingPolicy(codecPolicy16);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder17.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setLineLength(2);
        org.apache.commons.codec.CodecPolicy codecPolicy24 = null;
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setDecodingPolicy(codecPolicy24);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodingPolicy(codecPolicy26);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec29 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str31 = quotedPrintableCodec29.decode("");
        java.lang.String str32 = quotedPrintableCodec29.getDefaultCharset();
        java.lang.String str33 = quotedPrintableCodec29.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex35 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset36 = hex35.getCharset();
        java.lang.String str37 = quotedPrintableCodec29.decode("", charset36);
        java.lang.String str39 = quotedPrintableCodec29.encode("8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str44 = quotedPrintableCodec42.decode("");
        byte[] byteArray45 = null;
        byte[] byteArray46 = quotedPrintableCodec42.encode(byteArray45);
        java.nio.charset.Charset charset48 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex49 = new org.apache.commons.codec.binary.Hex(charset48);
        java.nio.charset.Charset charset50 = hex49.getCharset();
        java.lang.String str51 = quotedPrintableCodec42.decode("SPS", charset50);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec54 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str56 = quotedPrintableCodec54.decode("");
        java.lang.String str57 = quotedPrintableCodec54.getDefaultCharset();
        java.nio.charset.Charset charset58 = quotedPrintableCodec54.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec60 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset58, true);
        java.lang.String str61 = quotedPrintableCodec42.decode("hi!", charset58);
        org.apache.commons.codec.binary.Hex hex62 = new org.apache.commons.codec.binary.Hex(charset58);
        java.nio.charset.Charset charset63 = hex62.getCharset();
        java.lang.String str64 = quotedPrintableCodec29.encode("LJAUKQK2IFCT2DIK", charset63);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("L232");
        byte[] byteArray67 = quotedPrintableCodec29.decode(byteArray66);
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray66);
        org.apache.commons.codec.binary.Base64.Builder builder69 = builder27.setDecodeTable(byteArray66);
        org.apache.commons.codec.binary.Base64.Builder builder71 = builder69.setLineLength(76);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "UTF-8" + "'", str32, "UTF-8");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertNotNull(charset36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "8" + "'", str39, "8");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "" + "'", str44, "");
        org.junit.Assert.assertNull(byteArray46);
        org.junit.Assert.assertNotNull(charset48);
        org.junit.Assert.assertNotNull(charset50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "SPS" + "'", str51, "SPS");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "UTF-8" + "'", str57, "UTF-8");
        org.junit.Assert.assertNotNull(charset58);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "hi!" + "'", str61, "hi!");
        org.junit.Assert.assertNotNull(charset63);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str64, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 47, (byte) 109, (byte) -10 });
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 47, (byte) 109, (byte) -10 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 76, (byte) 50, (byte) 51, (byte) 50 });
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(builder71);
    }

    @Test
    public void test14630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14630");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        int int3 = metaphone0.getMaxCodeLen();
        java.lang.String str5 = metaphone0.encode("DQo=3D");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("ZAEAZAE=");
        java.lang.Object obj8 = metaphone0.encode((java.lang.Object) "ZAEAZAE=");
        metaphone0.setMaxCodeLen((int) (short) 100);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray12, false);
        java.util.BitSet bitSet15 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str19 = quotedPrintableCodec17.decode("");
        java.lang.Object obj20 = null;
        java.lang.Object obj21 = quotedPrintableCodec17.decode(obj20);
        java.util.BitSet bitSet22 = null;
        byte[] byteArray27 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet22, byteArray27);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray27);
        byte[] byteArray32 = quotedPrintableCodec17.encode(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet15, byteArray31);
        char[] charArray37 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray31, 3, (int) (byte) -1, false, charArray37, 76);
        java.lang.String str40 = base32_14.encodeToString(byteArray31);
        java.lang.Object obj41 = metaphone0.encode((java.lang.Object) str40);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "TKT" + "'", str5, "TKT");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + obj8 + "' != '" + "SS" + "'", obj8, "SS");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNull(obj21);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "64ff0064" + "'", str30, "64ff0064");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 37, (byte) 51, (byte) 68, (byte) 37, (byte) 51, (byte) 68, (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "LJIDQQK2IE6T2DIK" + "'", str40, "LJIDQQK2IE6T2DIK");
        org.junit.Assert.assertEquals("'" + obj41 + "' != '" + "LJTKKTTK" + "'", obj41, "LJTKKTTK");
    }

    @Test
    public void test14631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14631");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        java.lang.String str12 = base64_1.encodeAsString(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray8);
        byte[] byteArray14 = hex0.encode(byteArray8);
        java.lang.String str15 = hex0.getCharsetName();
        java.nio.charset.Charset charset16 = hex0.getCharset();
        java.lang.String str17 = hex0.getCharsetName();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec37 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder38 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray44 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder38.setDecodeTable(byteArray44);
        byte[] byteArray46 = quotedPrintableCodec37.encode(byteArray44);
        byte[] byteArray47 = quotedPrintableCodec19.encode(byteArray44);
        java.nio.charset.Charset charset49 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec51 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset49, false);
        java.lang.String str53 = quotedPrintableCodec51.decode("ZP8AZA");
        java.nio.charset.Charset charset55 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec57 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset55, false);
        java.lang.String str58 = quotedPrintableCodec51.encode("hi%21", charset55);
        java.lang.String str59 = quotedPrintableCodec19.encode("0", charset55);
        java.nio.charset.Charset charset60 = quotedPrintableCodec19.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec61 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray64 = uRLCodec61.decode(byteArray63);
        java.lang.String str65 = uRLCodec61.getEncoding();
        java.lang.String str66 = uRLCodec61.getDefaultCharset();
        org.apache.commons.codec.binary.Base64 base64_68 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray69 = null;
        byte[] byteArray70 = base64_68.decode(byteArray69);
        boolean boolean71 = base64_68.isStrictDecoding();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec73 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str75 = quotedPrintableCodec73.decode("");
        byte[] byteArray77 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray78 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray77);
        byte[] byteArray79 = quotedPrintableCodec73.encode(byteArray78);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray79);
        boolean boolean82 = base64_68.isInAlphabet(byteArray79, false);
        byte[] byteArray83 = uRLCodec61.encode(byteArray79);
        char[] charArray84 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray83);
        byte[] byteArray85 = quotedPrintableCodec19.decode(byteArray83);
        byte[] byteArray86 = hex0.decode(byteArray85);
        java.lang.String str87 = hex0.getCharsetName();
        java.nio.ByteBuffer byteBuffer88 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray89 = hex0.encode(byteBuffer88);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ZAEAZAE=" + "'", str12, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
        org.junit.Assert.assertNotNull(charset16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "UTF-8" + "'", str17, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charset49);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "ZP8AZA" + "'", str53, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset55);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "hi%21" + "'", str58, "hi%21");
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "0" + "'", str59, "0");
        org.junit.Assert.assertNotNull(charset60);
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "UTF-8" + "'", str65, "UTF-8");
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "UTF-8" + "'", str66, "UTF-8");
        org.junit.Assert.assertNull(byteArray70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "" + "'", str75, "");
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] {});
        org.junit.Assert.assertNotNull(charArray84);
        org.junit.Assert.assertArrayEquals(charArray84, new char[] {});
        org.junit.Assert.assertNotNull(byteArray85);
        org.junit.Assert.assertArrayEquals(byteArray85, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] {});
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "UTF-8" + "'", str87, "UTF-8");
    }

    @Test
    public void test14632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14632");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("LJTK");
        int int3 = metaphone0.getMaxCodeLen();
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "dQ");
        java.lang.String str8 = metaphone0.metaphone("02");
        metaphone0.setMaxCodeLen(52);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "LJTK" + "'", str2, "LJTK");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test14633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14633");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        byte[] byteArray12 = uRLCodec1.decode(byteArray8);
        java.lang.String str14 = uRLCodec1.encode("hi!");
        java.lang.String str16 = uRLCodec1.decode("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.Object obj17 = null;
        java.lang.Object obj18 = uRLCodec1.encode(obj17);
        org.apache.commons.codec.binary.Base64.Builder builder19 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder19.setDecodeTable(byteArray25);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder26.setPadding((byte) 100);
        java.util.BitSet bitSet29 = null;
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64("hi%21");
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet29, byteArray31);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31, false, false);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder26.setLineSeparator(byteArray35);
        byte[] byteArray37 = uRLCodec1.decode(byteArray35);
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray37);
        byte[] byteArray39 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray38);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray38);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "hi%21" + "'", str14, "hi%21");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "NjQwMTAwNjQwMQ=3D=3D" + "'", str16, "NjQwMTAwNjQwMQ=3D=3D");
        org.junit.Assert.assertNull(obj18);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 104, (byte) 105, (byte) 50, (byte) 49 });
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 104, (byte) 105, (byte) 50, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 104, (byte) 105, (byte) 50, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 104, (byte) 105, (byte) 50, (byte) 49 });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
    }

    @Test
    public void test14634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14634");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("23");
    }

    @Test
    public void test14635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14635");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        int int3 = metaphone0.getMaxCodeLen();
        java.lang.String str5 = metaphone0.encode("ZP8AZA==");
        int int6 = metaphone0.getMaxCodeLen();
        java.lang.String str8 = metaphone0.metaphone("UTF-8");
        java.lang.String str10 = metaphone0.metaphone("");
        java.lang.String str12 = metaphone0.encode("");
        metaphone0.setMaxCodeLen((int) 'a');
        java.lang.String str16 = metaphone0.metaphone("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.String str18 = metaphone0.encode("emc%3D3D");
        java.lang.String str20 = metaphone0.encode("ZFE9PQ0K");
        java.lang.String str22 = metaphone0.metaphone("");
        java.lang.String str24 = metaphone0.encode("irESFbJZTwm0kqCo");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "SPS" + "'", str5, "SPS");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "UTF" + "'", str8, "UTF");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "NJKMTNJKMKTT" + "'", str16, "NJKMTNJKMKTT");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "EMKTT" + "'", str18, "EMKTT");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "SFPKK" + "'", str20, "SFPKK");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "IRSFBJSTMKKK" + "'", str24, "IRSFBJSTMKKK");
    }

    @Test
    public void test14636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14636");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str2 = uRLCodec0.decode("0D0A");
        java.lang.String str4 = uRLCodec0.decode("0D0A");
        java.lang.String str6 = uRLCodec0.encode("64362364364");
        java.util.BitSet bitSet8 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec10 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = uRLCodec10.decode(byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64((int) '4', byteArray13);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray13, false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder20.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_24 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy25 = base32_24.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base32_24.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder22.setDecodingPolicy(codecPolicy26);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(10, byteArray17, false, (byte) -1, codecPolicy26);
        byte[] byteArray29 = uRLCodec0.decode(byteArray17);
        char[] charArray31 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray29, true);
        byte[] byteArray32 = org.apache.commons.codec.binary.Hex.decodeHex(charArray31);
        char[] charArray34 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray32, false);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0D0A" + "'", str2, "0D0A");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "0D0A" + "'", str4, "0D0A");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "64362364364" + "'", str6, "64362364364");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertTrue("'" + codecPolicy25 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy25.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(charArray34);
        org.junit.Assert.assertArrayEquals(charArray34, new char[] {});
    }

    @Test
    public void test14637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14637");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str15 = uRLCodec0.decode("TTT");
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("hi!");
        byte[] byteArray18 = uRLCodec0.encode(byteArray17);
        java.lang.Object obj19 = null;
        java.lang.Object obj20 = uRLCodec0.decode(obj19);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D" + "'", str13, "LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "TTT" + "'", str15, "TTT");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) -122 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 37, (byte) 56, (byte) 54 });
        org.junit.Assert.assertNull(obj20);
    }

    @Test
    public void test14638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14638");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder11.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder13.setLineLength(0);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder20 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray26 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder20.setDecodeTable(byteArray26);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex30 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder32 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray38 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder39 = builder32.setDecodeTable(byteArray38);
        java.lang.String str41 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray38, false);
        java.lang.String str42 = base64_31.encodeAsString(byteArray38);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray38);
        byte[] byteArray44 = hex30.encode(byteArray38);
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder29.setLineSeparator(byteArray38);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat46 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder45.setDecodeTableFormat(decodeTableFormat46);
        org.apache.commons.codec.binary.Base64.Builder builder48 = builder17.setDecodeTableFormat(decodeTableFormat46);
        org.apache.commons.codec.binary.Base64.Builder builder50 = builder17.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder52 = builder17.setLineLength((int) (short) 10);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "6401006401" + "'", str41, "6401006401");
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "ZAEAZAE=" + "'", str42, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertTrue("'" + decodeTableFormat46 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat46.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
    }

    @Test
    public void test14639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14639");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        java.lang.String str5 = quotedPrintableCodec2.getDefaultCharset();
        java.lang.String str6 = quotedPrintableCodec2.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset9 = hex8.getCharset();
        java.lang.String str10 = quotedPrintableCodec2.decode("", charset9);
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder13 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray19 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder13.setDecodeTable(byteArray19);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray19, false);
        java.lang.String str23 = base64_12.encodeAsString(byteArray19);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray19);
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray24, true);
        byte[] byteArray28 = base32_26.decode("6401006401");
        byte[] byteArray29 = quotedPrintableCodec2.encode(byteArray28);
        byte[] byteArray31 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray29, true);
        boolean boolean32 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray31);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "6401006401" + "'", str22, "6401006401");
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "ZAEAZAE=" + "'", str23, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 49, (byte) 0, (byte) 16, (byte) 0, (byte) -60, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 49, (byte) 48, (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 67, (byte) 52, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test14640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14640");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("Eg=\n");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: Eg=?");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14641");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("T", true);
        soundex2.setMaxLength(52);
    }

    @Test
    public void test14642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14642");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = quotedPrintableCodec1.decode(obj4);
        java.lang.String str6 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str7 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str9 = quotedPrintableCodec1.encode("ZFE9PQ");
        java.nio.charset.Charset charset11 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex(charset11);
        java.nio.charset.Charset charset13 = hex12.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec15 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset13, true);
        java.lang.String str17 = quotedPrintableCodec15.decode("hi!");
        java.lang.String str19 = quotedPrintableCodec15.encode("MKS");
        java.nio.charset.Charset charset20 = quotedPrintableCodec15.getCharset();
        java.nio.charset.Charset charset21 = quotedPrintableCodec15.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset21);
        org.apache.commons.codec.binary.Hex hex23 = new org.apache.commons.codec.binary.Hex(charset21);
        java.lang.String str24 = quotedPrintableCodec1.decode("DQo=3D3D", charset21);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "ZFE9PQ" + "'", str9, "ZFE9PQ");
        org.junit.Assert.assertNotNull(charset11);
        org.junit.Assert.assertNotNull(charset13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "hi!" + "'", str17, "hi!");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "MKS" + "'", str19, "MKS");
        org.junit.Assert.assertNotNull(charset20);
        org.junit.Assert.assertNotNull(charset21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "DQo=3D" + "'", str24, "DQo=3D");
    }

    @Test
    public void test14643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14643");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder0.setUrlSafe(true);
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder0.setEncodeTable(byteArray10);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test14644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14644");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.encode("hi!");
        java.lang.String str14 = uRLCodec0.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str19 = quotedPrintableCodec17.decode("");
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray21);
        byte[] byteArray23 = quotedPrintableCodec17.encode(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray24);
        byte[] byteArray26 = uRLCodec0.encode(byteArray24);
        java.lang.String str28 = uRLCodec0.encode("818");
        java.lang.String str29 = uRLCodec0.getEncoding();
        java.util.BitSet bitSet30 = null;
        java.util.BitSet bitSet31 = null;
        byte[] byteArray33 = null;
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32(0, byteArray33, false, (byte) 0);
        byte[] byteArray37 = null;
        java.lang.String str38 = base32_36.encodeAsString(byteArray37);
        byte[] byteArray43 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray43);
        byte[] byteArray45 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray43);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray43);
        byte[] byteArray47 = base32_36.encode(byteArray46);
        java.math.BigInteger bigInteger48 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray46);
        boolean boolean49 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray46);
        boolean boolean50 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray46);
        byte[] byteArray51 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet31, byteArray46);
        byte[] byteArray52 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet30, byteArray46);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray46);
        byte[] byteArray54 = uRLCodec0.encode(byteArray46);
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray54, true, true);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi%21" + "'", str13, "hi%21");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "UTF-8" + "'", str14, "UTF-8");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "818" + "'", str28, "818");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "UTF-8" + "'", str29, "UTF-8");
        org.junit.Assert.assertNull(str38);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + true + "'", boolean49 == true);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 100, (byte) 81, (byte) 13, (byte) 10 });
    }

    @Test
    public void test14645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14645");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = null;
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder0.setDecodingPolicy(codecPolicy8);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec13 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str15 = quotedPrintableCodec13.decode("");
        byte[] byteArray16 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray17 = quotedPrintableCodec13.decode(byteArray16);
        boolean boolean18 = org.apache.commons.codec.binary.Base64.isBase64(byteArray16);
        boolean boolean19 = org.apache.commons.codec.binary.Base64.isBase64(byteArray16);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, true, false);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder11.setLineSeparator(byteArray16);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat24 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setDecodeTableFormat(decodeTableFormat24);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder27.setLineLength((int) (byte) -1);
        org.apache.commons.codec.CodecPolicy codecPolicy32 = null;
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setDecodingPolicy(codecPolicy32);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder31.setLineLength(45);
        org.apache.commons.codec.binary.Base64.Builder builder38 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray44 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder38.setDecodeTable(byteArray44);
        java.lang.String str47 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray44, false);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray44);
        java.lang.String str49 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray44);
        java.util.BitSet bitSet53 = null;
        byte[] byteArray58 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray58);
        byte[] byteArray60 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet53, byteArray58);
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray58);
        org.apache.commons.codec.binary.Base32 base32_64 = new org.apache.commons.codec.binary.Base32(0, byteArray61, false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy65 = base32_64.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_66 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray44, true, (byte) 1, codecPolicy65);
        org.apache.commons.codec.binary.Base32 base32_68 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray44, true);
        boolean boolean69 = base32_68.isStrictDecoding();
        org.apache.commons.codec.binary.Base32 base32_71 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy72 = base32_71.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy73 = base32_71.getCodecPolicy();
        byte[] byteArray75 = base32_71.decode("6401006401");
        java.util.BitSet bitSet76 = null;
        byte[] byteArray81 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray81);
        byte[] byteArray83 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet76, byteArray81);
        byte[] byteArray84 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray81);
        java.lang.String str85 = base32_71.encodeAsString(byteArray84);
        byte[] byteArray87 = base32_71.decode("LJIDQQK2IE======");
        java.math.BigInteger bigInteger88 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray87);
        byte[] byteArray89 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger88);
        long long90 = base32_68.getEncodedLength(byteArray89);
        org.apache.commons.codec.binary.Base64.Builder builder91 = builder35.setLineSeparator(byteArray89);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertTrue("'" + decodeTableFormat24 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat24.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "6401006401" + "'", str47, "6401006401");
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "6401006401" + "'", str49, "6401006401");
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy65 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy65.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + codecPolicy72 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy72.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy73 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy73.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str85 + "' != '" + "LJIDQQK2IE======" + "'", str85, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(bigInteger88);
        org.junit.Assert.assertNotNull(byteArray89);
        org.junit.Assert.assertArrayEquals(byteArray89, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61 });
        org.junit.Assert.assertTrue("'" + long90 + "' != '" + 16L + "'", long90 == 16L);
        org.junit.Assert.assertNotNull(builder91);
    }

    @Test
    public void test14646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14646");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        metaphone0.setMaxCodeLen((int) '4');
        boolean boolean5 = metaphone0.isMetaphoneEqual("hi%21", "hi!");
        boolean boolean8 = metaphone0.isMetaphoneEqual("02", "643d30313d3030643d3031");
        java.lang.String str10 = metaphone0.encode("HU4DMLJ5II2Q=3D=3D=3D=3D");
        java.lang.String str12 = metaphone0.metaphone("");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "HTMLJKTTTT" + "'", str10, "HTMLJKTTTT");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test14647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14647");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        soundex0.setMaxLength(10);
        java.lang.String str4 = soundex0.encode("LJKK");
        int int5 = soundex0.getMaxLength();
        java.lang.String str7 = soundex0.encode("FD=D");
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "L200" + "'", str4, "L200");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 10 + "'", int5 == 10);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "F300" + "'", str7, "F300");
    }

    @Test
    public void test14648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14648");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str2 = uRLCodec0.decode("SPS");
        byte[] byteArray3 = null;
        byte[] byteArray4 = uRLCodec0.decode(byteArray3);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder6 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray12 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder6.setDecodeTable(byteArray12);
        java.lang.String str15 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray12, false);
        byte[] byteArray16 = uRLCodec5.decode(byteArray12);
        java.lang.String str19 = uRLCodec5.encode("UTF-8", "UTF-8");
        byte[] byteArray20 = null;
        byte[] byteArray21 = uRLCodec5.decode(byteArray20);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy24 = base32_23.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy25 = base32_23.getCodecPolicy();
        byte[] byteArray27 = base32_23.decode("6401006401");
        java.util.BitSet bitSet28 = null;
        byte[] byteArray33 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray33);
        byte[] byteArray35 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet28, byteArray33);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray33);
        java.lang.String str37 = base32_23.encodeAsString(byteArray36);
        byte[] byteArray39 = base32_23.decode("LJIDQQK2IE======");
        boolean boolean41 = base32_23.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        byte[] byteArray43 = base32_23.decode("hi!");
        byte[] byteArray44 = uRLCodec5.encode(byteArray43);
        byte[] byteArray45 = uRLCodec0.decode(byteArray43);
        java.lang.Object obj46 = null;
        java.lang.Object obj47 = uRLCodec0.decode(obj46);
        java.lang.String str48 = uRLCodec0.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertNull(byteArray4);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "6401006401" + "'", str15, "6401006401");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertTrue("'" + codecPolicy24 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy24.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy25 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy25.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "LJIDQQK2IE======" + "'", str37, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 58 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 37, (byte) 51, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 58 });
        org.junit.Assert.assertNull(obj47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "UTF-8" + "'", str48, "UTF-8");
    }

    @Test
    public void test14649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14649");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        java.lang.String str5 = metaphone0.encode("643d30313d3030643d3031");
        boolean boolean8 = metaphone0.isMetaphoneEqual("W3L=", "JTBEJTBB");
        java.lang.String str10 = metaphone0.metaphone("GY2GMZRQGA3DI\000\000\000");
        metaphone0.setMaxCodeLen(52);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "TTT" + "'", str5, "TTT");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "JKMS" + "'", str10, "JKMS");
    }

    @Test
    public void test14650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14650");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec3.encode(byteArray8);
        byte[] byteArray10 = uRLCodec1.encode(byteArray9);
        java.lang.String str12 = uRLCodec1.encode("ZAEAZAE=");
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean16 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray15);
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray15);
        char[] charArray19 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray15, false);
        byte[] byteArray20 = org.apache.commons.codec.binary.Hex.decodeHex(charArray19);
        byte[] byteArray21 = org.apache.commons.codec.binary.Hex.decodeHex(charArray19);
        byte[] byteArray22 = uRLCodec1.encode(byteArray21);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray22, false, (byte) 0);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray22, true);
        java.math.BigInteger bigInteger28 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray27);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ZAEAZAE%3D" + "'", str12, "ZAEAZAE%3D");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger28);
    }

    @Test
    public void test14651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14651");
        char[] charArray2 = new char[] { 'a', ' ' };
        org.apache.commons.codec.language.Soundex soundex3 = new org.apache.commons.codec.language.Soundex(charArray2);
        org.apache.commons.codec.language.Soundex soundex4 = new org.apache.commons.codec.language.Soundex(charArray2);
        org.apache.commons.codec.language.Soundex soundex5 = new org.apache.commons.codec.language.Soundex(charArray2);
        org.apache.commons.codec.language.Soundex soundex6 = new org.apache.commons.codec.language.Soundex(charArray2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = soundex6.soundex("T000");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: T (index=19)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] { 'a', ' ' });
    }

    @Test
    public void test14652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14652");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet1 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean5 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray4);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        byte[] byteArray9 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray10);
        byte[] byteArray13 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray12);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test14653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14653");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder14 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray20 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder14.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder23.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder9.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder9.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder9.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder9.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder34.setLineLength((-1));
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder34.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder40 = builder34.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder40.setLineLength((int) (short) 1);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(builder42);
    }

    @Test
    public void test14654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14654");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((-1));
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray11);
        byte[] byteArray13 = base32_2.encode(byteArray11);
        org.apache.commons.codec.binary.Base32 base32_15 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = base32_15.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy17 = base32_15.getCodecPolicy();
        byte[] byteArray19 = base32_15.decode("6401006401");
        java.util.BitSet bitSet20 = null;
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        java.lang.String str29 = base32_15.encodeAsString(byteArray28);
        byte[] byteArray31 = base32_15.decode("LJIDQQK2IE======");
        boolean boolean33 = base32_15.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.apache.commons.codec.net.URLCodec uRLCodec34 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec36 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str38 = quotedPrintableCodec36.decode("");
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray40);
        byte[] byteArray42 = quotedPrintableCodec36.encode(byteArray41);
        byte[] byteArray43 = uRLCodec34.encode(byteArray42);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray42);
        byte[] byteArray45 = base32_15.decode(byteArray44);
        byte[] byteArray48 = base32_2.encode(byteArray45, 76, 0);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray48);
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray49);
        org.apache.commons.codec.binary.Base64 base64_52 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray49, false);
        org.apache.commons.codec.CodecPolicy codecPolicy53 = base64_52.getCodecPolicy();
        byte[] byteArray54 = null;
        java.lang.String str55 = base64_52.encodeAsString(byteArray54);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy16 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy16.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy17 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy17.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "LJIDQQK2IE======" + "'", str29, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy53 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy53.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNull(str55);
    }

    @Test
    public void test14655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14655");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3);
        char[] charArray5 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, false, false, 0);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray3);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray3, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec15 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str17 = quotedPrintableCodec15.decode("");
        java.lang.Object obj18 = null;
        java.lang.Object obj19 = quotedPrintableCodec15.decode(obj18);
        java.util.BitSet bitSet20 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder23 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder23.setDecodeTable(byteArray29);
        byte[] byteArray31 = quotedPrintableCodec22.encode(byteArray29);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray29);
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray32);
        byte[] byteArray35 = quotedPrintableCodec15.encode(byteArray34);
        java.lang.String str37 = quotedPrintableCodec15.decode("LJIDQQK2IE=3D3D=3D3D=3D3D=3D3D=3D3D=3D3D");
        java.nio.charset.Charset charset38 = quotedPrintableCodec15.getCharset();
        java.nio.charset.Charset charset40 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset40, false);
        java.lang.String str44 = quotedPrintableCodec42.decode("ZP8AZA");
        java.nio.charset.Charset charset46 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec48 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset46, false);
        java.lang.String str49 = quotedPrintableCodec42.encode("hi%21", charset46);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec51 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset46, false);
        java.lang.String str52 = quotedPrintableCodec15.decode("L343", charset46);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec54 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str56 = quotedPrintableCodec54.decode("");
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray58);
        byte[] byteArray60 = quotedPrintableCodec54.encode(byteArray59);
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray60);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray61);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray61);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray61, false, false);
        byte[] byteArray67 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray61);
        byte[] byteArray68 = quotedPrintableCodec15.decode(byteArray61);
        boolean boolean70 = base32_13.isInAlphabet(byteArray68, true);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNull(obj19);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 37, (byte) 48, (byte) 49, (byte) 37, (byte) 48, (byte) 48, (byte) 100, (byte) 37, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 119, (byte) 77, (byte) 116, (byte) -47, (byte) -35, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 119, (byte) 77, (byte) 116, (byte) 61, (byte) 68, (byte) 49, (byte) 61, (byte) 68, (byte) 68, (byte) 53 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "LJIDQQK2IE=3D=3D=3D=3D=3D=3D" + "'", str37, "LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertNotNull(charset38);
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "ZP8AZA" + "'", str44, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset46);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "hi%21" + "'", str49, "hi%21");
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "L343" + "'", str52, "L343");
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
    }

    @Test
    public void test14656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14656");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(76);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder2.setPadding((byte) -1);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder2.setLineSeparator(byteArray7);
        org.apache.commons.codec.binary.Base64.Builder builder9 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray15 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder9.setDecodeTable(byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy17 = null;
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder9.setDecodingPolicy(codecPolicy17);
        org.apache.commons.codec.binary.Base64 base64_19 = builder9.get();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64();
        byte[] byteArray21 = null;
        byte[] byteArray24 = base64_20.encode(byteArray21, 0, 0);
        org.apache.commons.codec.CodecPolicy codecPolicy25 = base64_20.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder9.setDecodingPolicy(codecPolicy25);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder8.setDecodingPolicy(codecPolicy25);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(base64_19);
        org.junit.Assert.assertNull(byteArray24);
        org.junit.Assert.assertTrue("'" + codecPolicy25 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy25.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
    }

    @Test
    public void test14657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14657");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(0, byteArray1, false, (byte) 0);
        byte[] byteArray5 = null;
        java.lang.String str6 = base32_4.encodeAsString(byteArray5);
        byte[] byteArray7 = null;
        byte[] byteArray8 = base32_4.decode(byteArray7);
        byte[] byteArray10 = base32_4.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder11 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setPadding((byte) 10);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setDecodeTable(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("ZAEAZAE=");
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder13.setDecodeTable(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setHexDecodeTable(false);
        org.apache.commons.codec.net.URLCodec uRLCodec22 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec24 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str26 = quotedPrintableCodec24.decode("");
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray28);
        byte[] byteArray30 = quotedPrintableCodec24.encode(byteArray29);
        byte[] byteArray31 = uRLCodec22.encode(byteArray30);
        java.lang.String str32 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray30);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray30);
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray30, false);
        java.lang.String str36 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, false, false);
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder18.setLineSeparator(byteArray30);
        java.lang.String str41 = base32_4.encodeAsString(byteArray30);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNull(byteArray8);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "" + "'", str32, "");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
    }

    @Test
    public void test14658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14658");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray3 = uRLCodec0.decode(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_9 = builder6.get();
        java.util.BitSet bitSet10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex13 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder15 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder15.setDecodeTable(byteArray21);
        java.lang.String str24 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray21, false);
        java.lang.String str25 = base64_14.encodeAsString(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray21);
        byte[] byteArray27 = hex13.encode(byteArray21);
        byte[] byteArray28 = quotedPrintableCodec12.encode(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet10, byteArray28);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray28);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder6.setDecodeTable(byteArray28);
        byte[] byteArray32 = uRLCodec0.decode(byteArray28);
        java.lang.String str34 = uRLCodec0.decode("DQo=");
        java.lang.String str35 = uRLCodec0.getDefaultCharset();
        java.lang.String str37 = uRLCodec0.decode("");
        java.lang.String str39 = uRLCodec0.encode("F326");
        java.lang.String str41 = uRLCodec0.decode("");
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base32_9);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "6401006401" + "'", str24, "6401006401");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "ZAEAZAE=" + "'", str25, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "DQo=" + "'", str34, "DQo=");
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "UTF-8" + "'", str35, "UTF-8");
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "F326" + "'", str39, "F326");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
    }

    @Test
    public void test14659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14659");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder2.setHexEncodeTable(false);
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec9 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str11 = quotedPrintableCodec9.decode("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray13);
        byte[] byteArray15 = quotedPrintableCodec9.encode(byteArray14);
        byte[] byteArray16 = uRLCodec7.encode(byteArray15);
        java.lang.String str17 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray15);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15, false, true, 0);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder2.setDecodeTable(byteArray21);
        org.apache.commons.codec.binary.Base32 base32_23 = builder22.get();
        byte[] byteArray25 = null;
        org.apache.commons.codec.binary.Base64.Builder builder28 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder28.setDecodeTable(byteArray34);
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder35.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder39 = builder37.setLineLength((int) (short) 1);
        org.apache.commons.codec.binary.Base64.Builder builder41 = builder37.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder41.setUrlSafe(true);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean47 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray46);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray46);
        org.apache.commons.codec.binary.Base32 base32_52 = new org.apache.commons.codec.binary.Base32((int) (short) 100);
        org.apache.commons.codec.CodecPolicy codecPolicy53 = base32_52.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_54 = new org.apache.commons.codec.binary.Base32(4, byteArray48, false, (byte) 0, codecPolicy53);
        org.apache.commons.codec.binary.Base64.Builder builder55 = builder43.setDecodingPolicy(codecPolicy53);
        org.apache.commons.codec.binary.Base32 base32_56 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray25, false, (byte) -1, codecPolicy53);
        java.util.BitSet bitSet57 = null;
        org.apache.commons.codec.binary.Base32.Builder builder58 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder60 = builder58.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder62 = builder60.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_64 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy65 = base32_64.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy66 = base32_64.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder67 = builder62.setDecodingPolicy(codecPolicy66);
        java.util.BitSet bitSet68 = null;
        byte[] byteArray70 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray71 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray70);
        byte[] byteArray73 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet68, byteArray70, false);
        org.apache.commons.codec.binary.Base32.Builder builder74 = builder62.setLineSeparator(byteArray73);
        byte[] byteArray75 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet57, byteArray73);
        byte[] byteArray77 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray73, true);
        byte[] byteArray78 = base32_56.decode(byteArray77);
        boolean boolean79 = org.apache.commons.codec.binary.Base64.isBase64(byteArray77);
        long long80 = base32_23.getEncodedLength(byteArray77);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(base32_23);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy53 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy53.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertTrue("'" + codecPolicy65 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy65.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy66 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy66.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
        org.junit.Assert.assertNotNull(builder74);
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray78);
        org.junit.Assert.assertArrayEquals(byteArray78, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + true + "'", boolean79 == true);
        org.junit.Assert.assertTrue("'" + long80 + "' != '" + 0L + "'", long80 == 0L);
    }

    @Test
    public void test14660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14660");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy5 = base32_4.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy6 = base32_4.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder2.setDecodingPolicy(codecPolicy6);
        byte[] byteArray12 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder7.setLineSeparator(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder15.setHexDecodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder17.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder21 = builder19.setPadding((byte) 1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + codecPolicy5 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy5.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy6 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy6.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
    }

    @Test
    public void test14661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14661");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("");
        java.lang.String str4 = colognePhonetic0.encode("f73d");
        java.nio.charset.Charset charset5 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        java.lang.String str9 = quotedPrintableCodec7.decode("ZP8AZA");
        byte[] byteArray14 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray14);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17);
        byte[] byteArray19 = quotedPrintableCodec7.decode(byteArray17);
        org.apache.commons.codec.binary.Hex hex21 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder23 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder23.setDecodeTable(byteArray29);
        java.lang.String str32 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray29, false);
        java.lang.String str33 = base64_22.encodeAsString(byteArray29);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray29);
        byte[] byteArray35 = hex21.encode(byteArray29);
        java.lang.String str36 = hex21.getCharsetName();
        java.nio.charset.Charset charset37 = hex21.getCharset();
        java.lang.String str38 = quotedPrintableCodec7.encode("", charset37);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec39 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset37);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj40 = colognePhonetic0.encode((java.lang.Object) charset37);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type sun.nio.cs.UTF_8.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "32" + "'", str4, "32");
        org.junit.Assert.assertNotNull(charset5);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "ZP8AZA" + "'", str9, "ZP8AZA");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "6401006401" + "'", str32, "6401006401");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "ZAEAZAE=" + "'", str33, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "UTF-8" + "'", str36, "UTF-8");
        org.junit.Assert.assertNotNull(charset37);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
    }

    @Test
    public void test14662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14662");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec3.encode(byteArray8);
        byte[] byteArray10 = uRLCodec1.encode(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray9);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray9, true);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true, false, 0);
        java.lang.String str18 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray17);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
    }

    @Test
    public void test14663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14663");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray7 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder1.setDecodeTable(byteArray7);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7, false);
        byte[] byteArray11 = uRLCodec0.decode(byteArray7);
        java.lang.String str13 = uRLCodec0.decode("");
        java.lang.String str15 = uRLCodec0.decode("6401006401");
        java.lang.String str16 = uRLCodec0.getDefaultCharset();
        java.lang.String str17 = uRLCodec0.getDefaultCharset();
        java.lang.String str19 = uRLCodec0.decode("FTF");
        java.lang.String str21 = uRLCodec0.encode("3D3836");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "6401006401" + "'", str10, "6401006401");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "6401006401" + "'", str15, "6401006401");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "UTF-8" + "'", str16, "UTF-8");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "UTF-8" + "'", str17, "UTF-8");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "FTF" + "'", str19, "FTF");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "3D3836" + "'", str21, "3D3836");
    }

    @Test
    public void test14664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14664");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64(100, byteArray1, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str7 = quotedPrintableCodec5.decode("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray9);
        byte[] byteArray11 = quotedPrintableCodec5.encode(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        byte[] byteArray15 = base64_3.encode(byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray12);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test14665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14665");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("LJTK", "64ff0064");
        java.lang.String str5 = metaphone0.encode("HI=3D=3D=3D=3D=3D=3D=EF=BF=BD");
        int int6 = metaphone0.getMaxCodeLen();
        boolean boolean9 = metaphone0.isMetaphoneEqual("c3NISVZlRT0NCg==", "MRIT2PINBI=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "HTTT" + "'", str5, "HTTT");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test14666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14666");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("F", false);
        int int3 = soundex2.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = soundex2.soundex("E300");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: E (index=4)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test14667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14667");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("hi!");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray2, false, (byte) 1);
        boolean boolean7 = base32_5.isInAlphabet((byte) 0);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -122 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test14668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14668");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec1.encode(byteArray8);
        java.lang.Object obj12 = quotedPrintableCodec1.decode((java.lang.Object) "hi!");
        java.lang.String str14 = quotedPrintableCodec1.encode("");
        java.lang.String str15 = quotedPrintableCodec1.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str20 = quotedPrintableCodec18.decode("");
        java.lang.String str21 = quotedPrintableCodec18.getDefaultCharset();
        java.lang.String str22 = quotedPrintableCodec18.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex24 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset25 = hex24.getCharset();
        java.lang.String str26 = quotedPrintableCodec18.decode("", charset25);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec28 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset25, false);
        java.lang.String str29 = quotedPrintableCodec1.decode("L200", charset25);
        org.apache.commons.codec.binary.Hex hex30 = new org.apache.commons.codec.binary.Hex(charset25);
        java.nio.charset.Charset charset31 = hex30.getCharset();
        java.lang.String str32 = hex30.getCharsetName();
        java.lang.String str33 = hex30.getCharsetName();
        java.lang.String str34 = hex30.getCharsetName();
        java.lang.String str35 = hex30.toString();
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + obj12 + "' != '" + "hi!" + "'", obj12, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "UTF-8" + "'", str21, "UTF-8");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "UTF-8" + "'", str22, "UTF-8");
        org.junit.Assert.assertNotNull(charset25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "" + "'", str26, "");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "L200" + "'", str29, "L200");
        org.junit.Assert.assertNotNull(charset31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "UTF-8" + "'", str32, "UTF-8");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "UTF-8" + "'", str34, "UTF-8");
    }

    @Test
    public void test14669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14669");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        int int3 = metaphone0.getMaxCodeLen();
        java.lang.String str5 = metaphone0.encode("ZP8AZA==");
        int int6 = metaphone0.getMaxCodeLen();
        java.lang.String str8 = metaphone0.metaphone("UTF-8");
        java.lang.String str10 = metaphone0.metaphone("");
        java.lang.String str12 = metaphone0.encode("");
        metaphone0.setMaxCodeLen((int) 'a');
        java.lang.String str16 = metaphone0.metaphone("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.String str18 = metaphone0.encode("emc%3D3D");
        java.lang.String str20 = metaphone0.encode("ZFE9PQ0K");
        int int21 = metaphone0.getMaxCodeLen();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "SPS" + "'", str5, "SPS");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "UTF" + "'", str8, "UTF");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "NJKMTNJKMKTT" + "'", str16, "NJKMTNJKMKTT");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "EMKTT" + "'", str18, "EMKTT");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "SFPKK" + "'", str20, "SFPKK");
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 97 + "'", int21 == 97);
    }

    @Test
    public void test14670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14670");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str4 = quotedPrintableCodec2.decode("ZP8AZA");
        byte[] byteArray5 = null;
        byte[] byteArray6 = quotedPrintableCodec2.encode(byteArray5);
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec2.encode(obj7);
        java.nio.charset.Charset charset9 = quotedPrintableCodec2.getCharset();
        java.lang.String str10 = quotedPrintableCodec2.getDefaultCharset();
        java.lang.String str12 = quotedPrintableCodec2.decode("MFDWW6KNKE6T2%3D%3D%3D");
        java.nio.charset.Charset charset14 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str15 = quotedPrintableCodec2.decode("Z200", charset14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ZP8AZA" + "'", str4, "ZP8AZA");
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "UTF-8" + "'", str10, "UTF-8");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "MFDWW6KNKE6T2%3D%3D%3D" + "'", str12, "MFDWW6KNKE6T2%3D%3D%3D");
    }

    @Test
    public void test14671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14671");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str6 = metaphone0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str8 = metaphone0.encode("TTT");
        metaphone0.setMaxCodeLen(0);
        java.lang.String str12 = metaphone0.metaphone("L232");
        java.lang.String str14 = metaphone0.encode("");
        int int15 = metaphone0.getMaxCodeLen();
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32(0, byteArray18, false, (byte) 0);
        byte[] byteArray22 = null;
        java.lang.String str23 = base32_21.encodeAsString(byteArray22);
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray28);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray28);
        byte[] byteArray32 = base32_21.encode(byteArray31);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy35 = base32_34.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy36 = base32_34.getCodecPolicy();
        boolean boolean38 = base32_34.isInAlphabet("64ff0064");
        byte[] byteArray43 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray43);
        long long45 = base32_34.getEncodedLength(byteArray44);
        byte[] byteArray46 = base32_21.decode(byteArray44);
        byte[] byteArray48 = base32_21.decode("");
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray48);
        boolean boolean51 = base32_49.isInAlphabet((byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj52 = metaphone0.encode((java.lang.Object) base32_49);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "LJTK" + "'", str6, "LJTK");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "T" + "'", str8, "T");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNull(str23);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy35 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy35.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy36 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy36.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long45 + "' != '" + 16L + "'", long45 == 16L);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test14672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14672");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.encode("T");
        java.lang.String str5 = quotedPrintableCodec1.decode("8");
        java.lang.String str7 = quotedPrintableCodec1.encode("W421");
        java.util.BitSet bitSet8 = null;
        java.util.BitSet bitSet9 = null;
        byte[] byteArray11 = org.apache.commons.codec.binary.Hex.decodeHex("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray11, false);
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray11, true);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false, false);
        char[] charArray21 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, false);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64("ZAEAZAE=");
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, false);
        char[] charArray26 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray23);
        byte[] byteArray27 = org.apache.commons.codec.binary.Hex.decodeHex(charArray26);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray21, byteArray27, (int) (byte) 1);
        byte[] byteArray30 = quotedPrintableCodec1.decode(byteArray27);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, false, false);
        java.lang.String str34 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray33);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "T" + "'", str3, "T");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "8" + "'", str5, "8");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "W421" + "'", str7, "W421");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNull(byteArray16);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new char[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61 });
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertArrayEquals(charArray26, new char[] { '6', '4', '0', '1', '0', '0', '6', '4', '0', '1' });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61 });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "WkFFQVpBRT0=" + "'", str34, "WkFFQVpBRT0=");
    }

    @Test
    public void test14673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14673");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength((int) (byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder14 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray20 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder14.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder23.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder9.setDecodeTableFormat(decodeTableFormat26);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder9.setPadding((byte) 10);
        org.apache.commons.codec.CodecPolicy codecPolicy31 = null;
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder30.setDecodingPolicy(codecPolicy31);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder30.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64 base64_35 = builder34.get();
        boolean boolean37 = base64_35.isInAlphabet("N");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(base64_35);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test14674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14674");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = uRLCodec2.encode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder12 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexEncodeTable(false);
        java.util.BitSet bitSet17 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder22.setDecodeTable(byteArray28);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray28, false);
        java.lang.String str32 = base64_21.encodeAsString(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray28);
        byte[] byteArray34 = hex20.encode(byteArray28);
        byte[] byteArray35 = quotedPrintableCodec19.encode(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder16.setDecodeTable(byteArray36);
        byte[] byteArray38 = uRLCodec2.encode(byteArray36);
        byte[] byteArray39 = hex0.decode(byteArray36);
        java.nio.charset.Charset charset40 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset40, false);
        java.lang.String str43 = quotedPrintableCodec42.getDefaultCharset();
        java.nio.charset.Charset charset45 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec47 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset45, false);
        org.apache.commons.codec.binary.Hex hex49 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_50 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder51 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray57 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder58 = builder51.setDecodeTable(byteArray57);
        java.lang.String str60 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray57, false);
        java.lang.String str61 = base64_50.encodeAsString(byteArray57);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray57);
        byte[] byteArray63 = hex49.encode(byteArray57);
        java.lang.String str64 = hex49.toString();
        java.nio.charset.Charset charset65 = hex49.getCharset();
        java.lang.String str66 = quotedPrintableCodec47.encode("64ff0064", charset65);
        org.apache.commons.codec.binary.Hex hex68 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_69 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder70 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray76 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder77 = builder70.setDecodeTable(byteArray76);
        java.lang.String str79 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray76, false);
        java.lang.String str80 = base64_69.encodeAsString(byteArray76);
        byte[] byteArray81 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray76);
        byte[] byteArray82 = hex68.encode(byteArray76);
        java.lang.String str83 = hex68.toString();
        java.lang.String str84 = hex68.getCharsetName();
        java.nio.charset.Charset charset85 = hex68.getCharset();
        java.lang.String str86 = quotedPrintableCodec47.encode("DQo%3D3D", charset85);
        java.lang.String str87 = quotedPrintableCodec42.decode("UTF-8", charset85);
        byte[] byteArray88 = null;
        byte[] byteArray89 = quotedPrintableCodec42.encode(byteArray88);
        java.lang.Object obj90 = null;
        java.lang.Object obj91 = quotedPrintableCodec42.decode(obj90);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str94 = quotedPrintableCodec42.decode("", "F326");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: F326");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "6401006401" + "'", str31, "6401006401");
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "ZAEAZAE=" + "'", str32, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "UTF-8" + "'", str43, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "6401006401" + "'", str60, "6401006401");
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "ZAEAZAE=" + "'", str61, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charset65);
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "64ff0064" + "'", str66, "64ff0064");
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder77);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "6401006401" + "'", str79, "6401006401");
        org.junit.Assert.assertEquals("'" + str80 + "' != '" + "ZAEAZAE=" + "'", str80, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "UTF-8" + "'", str84, "UTF-8");
        org.junit.Assert.assertNotNull(charset85);
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "DQo%3D3D" + "'", str86, "DQo%3D3D");
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "UTF-8" + "'", str87, "UTF-8");
        org.junit.Assert.assertNull(byteArray89);
        org.junit.Assert.assertNull(obj91);
    }

    @Test
    public void test14675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14675");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(2);
        boolean boolean3 = base32_1.isInAlphabet((byte) 10);
        byte[] byteArray4 = null;
        byte[] byteArray7 = base32_1.encode(byteArray4, 1, (int) (short) 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNull(byteArray7);
    }

    @Test
    public void test14676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14676");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (byte) 100);
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        java.lang.String str14 = base64_3.encodeAsString(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray10);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray10, true);
        char[] charArray18 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray10);
        boolean boolean20 = base32_1.isInAlphabet(byteArray10, true);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = base32_1.getCodecPolicy();
        boolean boolean23 = base32_1.isInAlphabet("2173784");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec26 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str28 = quotedPrintableCodec26.decode("");
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray30);
        byte[] byteArray32 = quotedPrintableCodec26.encode(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray33);
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray33, false, false, (int) (short) 0);
        byte[] byteArray39 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray38);
        java.lang.String str40 = base32_1.encodeAsString(byteArray39);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "ZAEAZAE=" + "'", str14, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertArrayEquals(charArray18, new char[] { '6', '4', '0', '1', '0', '0', '6', '4', '0', '1' });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + codecPolicy21 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy21.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
    }

    @Test
    public void test14677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14677");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setLineLength((int) '#');
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32(0, byteArray6, false, (byte) 0);
        byte[] byteArray10 = null;
        java.lang.String str11 = base32_9.encodeAsString(byteArray10);
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray16);
        byte[] byteArray20 = base32_9.encode(byteArray19);
        java.math.BigInteger bigInteger21 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray19);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray19);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder2.setDecodeTable(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder2.setHexEncodeTable(true);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNull(str11);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
    }

    @Test
    public void test14678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14678");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        java.lang.String str4 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str5 = quotedPrintableCodec1.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset8 = hex7.getCharset();
        java.lang.String str9 = quotedPrintableCodec1.decode("", charset8);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset8);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec11 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset8);
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex(charset8);
        java.lang.String str13 = hex12.getCharsetName();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
        org.junit.Assert.assertNotNull(charset8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "UTF-8" + "'", str13, "UTF-8");
    }

    @Test
    public void test14679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14679");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("38462");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 5.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14680");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        java.lang.String str12 = base64_1.encodeAsString(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray8);
        byte[] byteArray14 = hex0.encode(byteArray8);
        java.lang.String str15 = hex0.toString();
        java.lang.String str16 = hex0.getCharsetName();
        java.nio.charset.Charset charset17 = hex0.getCharset();
        java.lang.String str18 = hex0.toString();
        java.lang.String str19 = hex0.getCharsetName();
        java.lang.String str20 = hex0.getCharsetName();
        java.nio.charset.Charset charset21 = hex0.getCharset();
        byte[] byteArray22 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray23 = hex0.decode(byteArray22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ZAEAZAE=" + "'", str12, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "UTF-8" + "'", str16, "UTF-8");
        org.junit.Assert.assertNotNull(charset17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "UTF-8" + "'", str20, "UTF-8");
        org.junit.Assert.assertNotNull(charset21);
    }

    @Test
    public void test14681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14681");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("02");
        java.lang.String str2 = uRLCodec1.getEncoding();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "02" + "'", str2, "02");
    }

    @Test
    public void test14682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14682");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder10 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder10.setDecodeTable(byteArray16);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        java.lang.String str20 = base64_9.encodeAsString(byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        byte[] byteArray22 = hex8.encode(byteArray16);
        byte[] byteArray23 = quotedPrintableCodec7.encode(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder4.setDecodeTable(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder25.setDecodingPolicy(codecPolicy29);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder30.setPadding((byte) 100);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str36 = quotedPrintableCodec34.decode("");
        byte[] byteArray37 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray38 = quotedPrintableCodec34.decode(byteArray37);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray38, false);
        java.lang.String str41 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray40);
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray40);
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder32.setLineSeparator(byteArray40);
        byte[] byteArray45 = null;
        org.apache.commons.codec.binary.Base32 base32_48 = new org.apache.commons.codec.binary.Base32(0, byteArray45, false, (byte) 0);
        byte[] byteArray49 = null;
        java.lang.String str50 = base32_48.encodeAsString(byteArray49);
        byte[] byteArray55 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray55);
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray55);
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray55);
        byte[] byteArray59 = base32_48.encode(byteArray58);
        java.math.BigInteger bigInteger60 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray58);
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger60);
        char[] charArray63 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray61, false);
        java.lang.String str64 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray61);
        org.apache.commons.codec.binary.Base32.Builder builder65 = builder43.setDecodeTable(byteArray61);
        org.apache.commons.codec.binary.Base32.Builder builder67 = builder43.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder69 = builder43.setHexDecodeTable(true);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "6401006401" + "'", str19, "6401006401");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "ZAEAZAE=" + "'", str20, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNull(str50);
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger60);
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertNotNull(charArray63);
        org.junit.Assert.assertArrayEquals(charArray63, new char[] {});
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "" + "'", str64, "");
        org.junit.Assert.assertNotNull(builder65);
        org.junit.Assert.assertNotNull(builder67);
        org.junit.Assert.assertNotNull(builder69);
    }

    @Test
    public void test14683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14683");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("0");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
    }

    @Test
    public void test14684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14684");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("64ff0064", "NjQwMTAwNjQwMQ==");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("643d30313d3030643d3031");
        java.lang.String str10 = colognePhonetic0.colognePhonetic("");
        java.lang.String str12 = colognePhonetic0.encode("hi%21");
        java.lang.String str14 = colognePhonetic0.encode("LJIDQQK2IE%3D3D%3D3D%3D3D%3D3D%3D3D%3D3D");
        java.lang.String str16 = colognePhonetic0.colognePhonetic("");
        java.lang.String str18 = colognePhonetic0.encode("LJAUKQK2IFCT2DIK");
        java.lang.String str20 = colognePhonetic0.encode("LJIDQQK2IE\000\000\000\000\000\000");
        java.lang.String str22 = colognePhonetic0.encode("");
        boolean boolean25 = colognePhonetic0.isEncodeEqual("", "SPS");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "2" + "'", str8, "2");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "0" + "'", str12, "0");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "5242" + "'", str14, "5242");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "543824" + "'", str18, "543824");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "524" + "'", str20, "524");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test14685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14685");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder2.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setLineLength(0);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray13);
        char[] charArray17 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray13, false);
        byte[] byteArray18 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17);
        byte[] byteArray20 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder10.setLineSeparator(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder10.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32 base32_25 = builder24.get();
        java.util.BitSet bitSet26 = null;
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32((int) (byte) 1);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("LJTK");
        java.lang.String str31 = base32_28.encodeToString(byteArray30);
        byte[] byteArray33 = base32_28.decode("648=");
        byte[] byteArray34 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet26, byteArray33);
        byte[] byteArray35 = base32_25.decode(byteArray34);
        boolean boolean37 = base32_25.isInAlphabet((byte) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(base32_25);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 44, (byte) -108, (byte) -54 });
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "FSKMU===" + "'", str31, "FSKMU===");
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) -9 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 37, (byte) 70, (byte) 55 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 47 });
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test14686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14686");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, false);
        java.lang.String str12 = base64_1.encodeAsString(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray8);
        byte[] byteArray14 = hex0.encode(byteArray8);
        java.nio.charset.Charset charset15 = hex0.getCharset();
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex(charset15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str21 = quotedPrintableCodec19.decode("");
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray23);
        byte[] byteArray25 = quotedPrintableCodec19.encode(byteArray24);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25);
        byte[] byteArray29 = base32_17.encode(byteArray25, 1, (int) (short) 10);
        byte[] byteArray30 = hex16.decode(byteArray29);
        org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean36 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray35);
        org.apache.commons.codec.binary.Base64 base64_37 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray35);
        char[] charArray39 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray35, false);
        java.lang.String str40 = base64_32.encodeToString(byteArray35);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35, true, false);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray35);
        byte[] byteArray45 = hex16.encode(byteArray35);
        java.lang.String str46 = hex16.getCharsetName();
        java.util.BitSet bitSet47 = null;
        org.apache.commons.codec.binary.Base32 base32_50 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy51 = base32_50.getCodecPolicy();
        org.apache.commons.codec.net.URLCodec uRLCodec52 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec54 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str56 = quotedPrintableCodec54.decode("");
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray58);
        byte[] byteArray60 = quotedPrintableCodec54.encode(byteArray59);
        byte[] byteArray61 = uRLCodec52.encode(byteArray60);
        byte[] byteArray62 = base32_50.encode(byteArray60);
        byte[] byteArray65 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray62, true, false);
        char[] charArray66 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray62);
        byte[] byteArray67 = org.apache.commons.codec.binary.Hex.decodeHex(charArray66);
        byte[] byteArray68 = org.apache.commons.codec.binary.Hex.decodeHex(charArray66);
        byte[] byteArray69 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet47, byteArray68);
        byte[] byteArray70 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray69);
        byte[] byteArray71 = hex16.encode(byteArray69);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "6401006401" + "'", str11, "6401006401");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "ZAEAZAE=" + "'", str12, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "" + "'", str21, "");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNotNull(charArray39);
        org.junit.Assert.assertArrayEquals(charArray39, new char[] {});
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "" + "'", str40, "");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "UTF-8" + "'", str46, "UTF-8");
        org.junit.Assert.assertTrue("'" + codecPolicy51 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy51.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(charArray66);
        org.junit.Assert.assertArrayEquals(charArray66, new char[] {});
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
    }

    @Test
    public void test14687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14687");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("HI=3D=3D=3D=3D=3D=3D=0D=0A", false);
        java.lang.String str4 = soundex2.soundex("B230");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "B000" + "'", str4, "B000");
    }

    @Test
    public void test14688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14688");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("KK");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 40 });
    }

    @Test
    public void test14689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14689");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec0 = new org.apache.commons.codec.net.QuotedPrintableCodec();
        java.nio.charset.Charset charset2 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        java.lang.String str3 = quotedPrintableCodec0.encode("LJIDQQK2IE======", charset2);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str8 = quotedPrintableCodec6.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        byte[] byteArray12 = quotedPrintableCodec6.encode(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder15.setDecodeTable(byteArray21);
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder22.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet25 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec27 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder30 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray36 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder30.setDecodeTable(byteArray36);
        java.lang.String str39 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray36, false);
        java.lang.String str40 = base64_29.encodeAsString(byteArray36);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray36);
        byte[] byteArray42 = hex28.encode(byteArray36);
        byte[] byteArray43 = quotedPrintableCodec27.encode(byteArray42);
        byte[] byteArray44 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet25, byteArray43);
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder24.setLineSeparator(byteArray43);
        byte[] byteArray46 = base32_14.decode(byteArray43);
        java.util.BitSet bitSet47 = null;
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64("hi%21");
        byte[] byteArray50 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet47, byteArray49);
        byte[] byteArray51 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray50);
        boolean boolean53 = base32_14.isInAlphabet(byteArray51, false);
        byte[] byteArray54 = quotedPrintableCodec0.decode(byteArray51);
        java.lang.String str55 = quotedPrintableCodec0.getDefaultCharset();
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic56 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean59 = colognePhonetic56.isEncodeEqual("", "643d30313d3030643d3031");
        boolean boolean62 = colognePhonetic56.isEncodeEqual("64ff0064", "NjQwMTAwNjQwMQ==");
        java.lang.String str64 = colognePhonetic56.colognePhonetic("643d30313d3030643d3031");
        java.lang.String str66 = colognePhonetic56.encode("LJTK");
        java.lang.String str68 = colognePhonetic56.encode("UTF-8");
        boolean boolean71 = colognePhonetic56.isEncodeEqual("6481", "KKMT");
        java.lang.String str73 = colognePhonetic56.colognePhonetic("UTF");
        java.lang.Object obj74 = quotedPrintableCodec0.decode((java.lang.Object) "UTF");
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "LJIDQQK2IE=3D=3D=3D=3D=3D=3D" + "'", str3, "LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "6401006401" + "'", str39, "6401006401");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "ZAEAZAE=" + "'", str40, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "UTF-8" + "'", str55, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "2" + "'", str64, "2");
        org.junit.Assert.assertEquals("'" + str66 + "' != '" + "524" + "'", str66, "524");
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "023" + "'", str68, "023");
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "023" + "'", str73, "023");
        org.junit.Assert.assertEquals("'" + obj74 + "' != '" + "UTF" + "'", obj74, "UTF");
    }

    @Test
    public void test14690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14690");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (byte) 10);
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((int) (short) 100);
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder6 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray12 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder6.setDecodeTable(byteArray12);
        java.lang.String str15 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray12, false);
        byte[] byteArray16 = uRLCodec5.decode(byteArray12);
        java.lang.String str18 = uRLCodec5.encode("hi!");
        java.lang.String str19 = uRLCodec5.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec22 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str24 = quotedPrintableCodec22.decode("");
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray26);
        byte[] byteArray28 = quotedPrintableCodec22.encode(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray28);
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray29);
        byte[] byteArray31 = uRLCodec5.encode(byteArray29);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet4, byteArray31);
        boolean boolean34 = base32_3.isInAlphabet(byteArray31, false);
        boolean boolean36 = base32_1.isInAlphabet(byteArray31, false);
        byte[] byteArray37 = null;
        byte[] byteArray40 = base32_1.encode(byteArray37, (int) (short) 1, (int) (byte) -1);
        java.util.BitSet bitSet41 = null;
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("LJAUKQK2IFCT2DIK");
        byte[] byteArray44 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet41, byteArray43);
        boolean boolean46 = base32_1.isInAlphabet(byteArray43, true);
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray43);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "6401006401" + "'", str15, "6401006401");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "hi%21" + "'", str18, "hi%21");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "" + "'", str24, "");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertNull(byteArray40);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 44, (byte) -112, (byte) 20, (byte) 41, (byte) 2, (byte) -74, (byte) 32, (byte) 80, (byte) -109, (byte) -40, (byte) 50, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 76, (byte) 74, (byte) 65, (byte) 85, (byte) 75, (byte) 81, (byte) 75, (byte) 50, (byte) 73, (byte) 70, (byte) 67, (byte) 84, (byte) 50, (byte) 68, (byte) 73, (byte) 75 });
    }

    @Test
    public void test14691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14691");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1, false);
        java.lang.String str5 = quotedPrintableCodec3.decode("12121");
        java.lang.String str7 = quotedPrintableCodec3.encode("");
        java.lang.String str8 = quotedPrintableCodec3.getDefaultCharset();
        java.lang.Object obj9 = null;
        java.lang.Object obj10 = quotedPrintableCodec3.encode(obj9);
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "12121" + "'", str5, "12121");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "UTF-8" + "'", str8, "UTF-8");
        org.junit.Assert.assertNull(obj10);
    }

    @Test
    public void test14692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14692");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray3 = base64_1.decode("UTF-8");
        org.apache.commons.codec.CodecPolicy codecPolicy4 = base64_1.getCodecPolicy();
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("L200");
        long long7 = base64_1.getEncodedLength(byteArray6);
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        java.lang.Object obj9 = null;
        java.lang.Object obj10 = uRLCodec8.encode(obj9);
        java.lang.String str11 = uRLCodec8.getEncoding();
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("UTF-8");
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base32_18.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy20 = base32_18.getCodecPolicy();
        byte[] byteArray22 = base32_18.decode("6401006401");
        java.util.BitSet bitSet23 = null;
        byte[] byteArray28 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray28);
        byte[] byteArray30 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet23, byteArray28);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray28);
        java.lang.String str32 = base32_18.encodeAsString(byteArray31);
        byte[] byteArray34 = base32_18.decode("LJIDQQK2IE======");
        boolean boolean36 = base32_18.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.apache.commons.codec.net.URLCodec uRLCodec37 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec39 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str41 = quotedPrintableCodec39.decode("");
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray43);
        byte[] byteArray45 = quotedPrintableCodec39.encode(byteArray44);
        byte[] byteArray46 = uRLCodec37.encode(byteArray45);
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray45);
        byte[] byteArray48 = base32_18.decode(byteArray47);
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray47, false, false);
        char[] charArray53 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray51, false);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray13, (-1), 0, false, charArray53, 0);
        byte[] byteArray56 = uRLCodec8.encode(byteArray13);
        byte[] byteArray57 = base64_1.decode(byteArray56);
        org.apache.commons.codec.net.URLCodec uRLCodec58 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder59 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray65 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder66 = builder59.setDecodeTable(byteArray65);
        java.lang.String str68 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray65, false);
        byte[] byteArray69 = uRLCodec58.decode(byteArray65);
        java.lang.String str72 = uRLCodec58.encode("UTF-8", "UTF-8");
        java.lang.String str74 = uRLCodec58.decode("4WXDLY46GXS24NPDTXO5DXI2=0D=0A");
        byte[] byteArray79 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray79);
        byte[] byteArray81 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray79);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray79);
        byte[] byteArray83 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray79);
        byte[] byteArray84 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray83);
        java.math.BigInteger bigInteger85 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray83);
        byte[] byteArray86 = uRLCodec58.encode(byteArray83);
        boolean boolean87 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray86);
        boolean boolean89 = base64_1.isInAlphabet(byteArray86, true);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertTrue("'" + codecPolicy4 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy4.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 47, (byte) 109, (byte) 52 });
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 6L + "'", long7 == 6L);
        org.junit.Assert.assertNull(obj10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "UTF-8" + "'", str11, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy20 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy20.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "LJIDQQK2IE======" + "'", str32, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(charArray53);
        org.junit.Assert.assertArrayEquals(charArray53, new char[] {});
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 81, (byte) 49, (byte) 37, (byte) 55, (byte) 69 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 67, (byte) 94, (byte) -60 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder66);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "6401006401" + "'", str68, "6401006401");
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "UTF-8" + "'", str72, "UTF-8");
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "4WXDLY46GXS24NPDTXO5DXI2=0D=0A" + "'", str74, "4WXDLY46GXS24NPDTXO5DXI2=0D=0A");
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(bigInteger85);
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean87 + "' != '" + false + "'", boolean87 == false);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
    }

    @Test
    public void test14693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14693");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32(52, byteArray1, true);
    }

    @Test
    public void test14694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14694");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        java.lang.String str14 = base64_3.encodeAsString(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray10);
        byte[] byteArray16 = hex2.encode(byteArray10);
        byte[] byteArray17 = quotedPrintableCodec1.encode(byteArray16);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder20 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray26 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder20.setDecodeTable(byteArray26);
        byte[] byteArray28 = quotedPrintableCodec19.encode(byteArray26);
        byte[] byteArray29 = quotedPrintableCodec1.encode(byteArray26);
        org.apache.commons.codec.binary.Hex hex31 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str32 = hex31.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec33 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str37 = quotedPrintableCodec35.decode("");
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray39);
        byte[] byteArray41 = quotedPrintableCodec35.encode(byteArray40);
        byte[] byteArray42 = uRLCodec33.encode(byteArray41);
        org.apache.commons.codec.binary.Base32.Builder builder43 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder43.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder45.setHexEncodeTable(false);
        java.util.BitSet bitSet48 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec50 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex51 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_52 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder53 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray59 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder53.setDecodeTable(byteArray59);
        java.lang.String str62 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray59, false);
        java.lang.String str63 = base64_52.encodeAsString(byteArray59);
        byte[] byteArray64 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray59);
        byte[] byteArray65 = hex51.encode(byteArray59);
        byte[] byteArray66 = quotedPrintableCodec50.encode(byteArray65);
        byte[] byteArray67 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet48, byteArray66);
        org.apache.commons.codec.binary.Base32.Builder builder68 = builder47.setDecodeTable(byteArray67);
        byte[] byteArray69 = uRLCodec33.encode(byteArray67);
        byte[] byteArray70 = hex31.decode(byteArray67);
        java.nio.charset.Charset charset71 = hex31.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec73 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset71, false);
        java.lang.String str74 = quotedPrintableCodec1.decode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D", charset71);
        org.apache.commons.codec.binary.Base64 base64_76 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray77 = null;
        byte[] byteArray78 = base64_76.decode(byteArray77);
        boolean boolean79 = base64_76.isStrictDecoding();
        java.util.BitSet bitSet80 = null;
        byte[] byteArray85 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray86 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray85);
        byte[] byteArray87 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet80, byteArray85);
        boolean boolean88 = org.apache.commons.codec.binary.Base64.isBase64(byteArray85);
        byte[] byteArray89 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray85);
        java.lang.String str90 = base64_76.encodeToString(byteArray85);
        byte[] byteArray91 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray85);
        byte[] byteArray92 = quotedPrintableCodec1.decode(byteArray85);
        byte[] byteArray93 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray92);
        java.lang.String str94 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray93);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "ZAEAZAE=" + "'", str14, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "6401006401" + "'", str62, "6401006401");
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "ZAEAZAE=" + "'", str63, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset71);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "LJIDQQK2IE======" + "'", str74, "LJIDQQK2IE======");
        org.junit.Assert.assertNull(byteArray78);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertNotNull(byteArray85);
        org.junit.Assert.assertArrayEquals(byteArray85, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertTrue("'" + boolean88 + "' != '" + false + "'", boolean88 == false);
        org.junit.Assert.assertNotNull(byteArray89);
        org.junit.Assert.assertArrayEquals(byteArray89, new byte[] { (byte) 117 });
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "ZP8AZA==" + "'", str90, "ZP8AZA==");
        org.junit.Assert.assertNotNull(byteArray91);
        org.junit.Assert.assertArrayEquals(byteArray91, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray92);
        org.junit.Assert.assertArrayEquals(byteArray92, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray93);
        org.junit.Assert.assertArrayEquals(byteArray93, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str94 + "' != '" + "ZP8AZA" + "'", str94, "ZP8AZA");
    }

    @Test
    public void test14695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14695");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(false);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder10 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder10.setDecodeTable(byteArray16);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        java.lang.String str20 = base64_9.encodeAsString(byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        byte[] byteArray22 = hex8.encode(byteArray16);
        byte[] byteArray23 = quotedPrintableCodec7.encode(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder4.setDecodeTable(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder25.setDecodingPolicy(codecPolicy29);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder30.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder34 = builder32.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder32.setHexEncodeTable(false);
        byte[] byteArray38 = null;
        org.apache.commons.codec.binary.Base32.Builder builder41 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder43.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_47 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy48 = base32_47.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy49 = base32_47.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder50 = builder45.setDecodingPolicy(codecPolicy49);
        org.apache.commons.codec.binary.Base64.Builder builder51 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray57 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder58 = builder51.setDecodeTable(byteArray57);
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder58.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet62 = null;
        byte[] byteArray67 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray68 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray67);
        byte[] byteArray69 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet62, byteArray67);
        byte[] byteArray70 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray67);
        org.apache.commons.codec.binary.Base32 base32_73 = new org.apache.commons.codec.binary.Base32(0, byteArray70, false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy74 = base32_73.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder75 = builder58.setDecodingPolicy(codecPolicy74);
        org.apache.commons.codec.binary.Base32.Builder builder76 = builder45.setDecodingPolicy(codecPolicy74);
        org.apache.commons.codec.binary.Base32 base32_77 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray38, false, (byte) 0, codecPolicy74);
        org.apache.commons.codec.binary.Base32.Builder builder78 = builder36.setDecodingPolicy(codecPolicy74);
        org.apache.commons.codec.binary.Base32.Builder builder80 = builder36.setLineLength((int) (byte) -1);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "6401006401" + "'", str19, "6401006401");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "ZAEAZAE=" + "'", str20, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertTrue("'" + codecPolicy48 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy48.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy49 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy49.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy74 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy74.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertNotNull(builder76);
        org.junit.Assert.assertNotNull(builder78);
        org.junit.Assert.assertNotNull(builder80);
    }

    @Test
    public void test14696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14696");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setPadding((byte) 100);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setDecodingPolicy(codecPolicy10);
        org.apache.commons.codec.net.URLCodec uRLCodec13 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray16 = uRLCodec13.decode(byteArray15);
        java.lang.String str17 = uRLCodec13.getEncoding();
        java.lang.String str18 = uRLCodec13.getDefaultCharset();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        byte[] byteArray21 = null;
        byte[] byteArray22 = base64_20.decode(byteArray21);
        boolean boolean23 = base64_20.isStrictDecoding();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec25 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str27 = quotedPrintableCodec25.decode("");
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray29);
        byte[] byteArray31 = quotedPrintableCodec25.encode(byteArray30);
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31);
        boolean boolean34 = base64_20.isInAlphabet(byteArray31, false);
        byte[] byteArray35 = uRLCodec13.encode(byteArray31);
        org.apache.commons.codec.binary.Base32.Builder builder38 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder38.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_41 = builder40.get();
        org.apache.commons.codec.CodecPolicy codecPolicy42 = base32_41.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray31, false, (byte) 0, codecPolicy42);
        org.apache.commons.codec.binary.Base64.Builder builder44 = builder9.setDecodingPolicy(codecPolicy42);
        org.apache.commons.codec.binary.Base32.Builder builder45 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder45.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder47.setHexEncodeTable(false);
        java.util.BitSet bitSet50 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec52 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex53 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_54 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder55 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray61 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder62 = builder55.setDecodeTable(byteArray61);
        java.lang.String str64 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray61, false);
        java.lang.String str65 = base64_54.encodeAsString(byteArray61);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray61);
        byte[] byteArray67 = hex53.encode(byteArray61);
        byte[] byteArray68 = quotedPrintableCodec52.encode(byteArray67);
        byte[] byteArray69 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet50, byteArray68);
        org.apache.commons.codec.binary.Base32.Builder builder70 = builder49.setDecodeTable(byteArray69);
        org.apache.commons.codec.binary.Base32 base32_73 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy74 = base32_73.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder75 = builder70.setDecodingPolicy(codecPolicy74);
        org.apache.commons.codec.binary.Base64.Builder builder76 = builder44.setDecodingPolicy(codecPolicy74);
        org.apache.commons.codec.binary.Base64.Builder builder78 = builder76.setUrlSafe(false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "UTF-8" + "'", str17, "UTF-8");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "UTF-8" + "'", str18, "UTF-8");
        org.junit.Assert.assertNull(byteArray22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(base32_41);
        org.junit.Assert.assertTrue("'" + codecPolicy42 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy42.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "6401006401" + "'", str64, "6401006401");
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "ZAEAZAE=" + "'", str65, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray69);
        org.junit.Assert.assertArrayEquals(byteArray69, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertTrue("'" + codecPolicy74 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy74.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder75);
        org.junit.Assert.assertNotNull(builder76);
        org.junit.Assert.assertNotNull(builder78);
    }

    @Test
    public void test14697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14697");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = quotedPrintableCodec1.encode(obj4);
        java.nio.charset.Charset charset6 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset6);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str12 = quotedPrintableCodec10.decode("");
        java.lang.String str13 = quotedPrintableCodec10.getDefaultCharset();
        java.nio.charset.Charset charset14 = quotedPrintableCodec10.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec16 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset14, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset14);
        java.lang.String str18 = quotedPrintableCodec7.encode("emc=", charset14);
        java.lang.String str20 = quotedPrintableCodec7.encode("9z0=");
        byte[] byteArray21 = null;
        byte[] byteArray22 = quotedPrintableCodec7.decode(byteArray21);
        java.util.BitSet bitSet23 = null;
        java.util.BitSet bitSet24 = null;
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (byte) 1);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("LJTK");
        java.lang.String str30 = base32_27.encodeToString(byteArray29);
        org.apache.commons.codec.binary.Base32.Builder builder33 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder33.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_37 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy38 = base32_37.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy39 = base32_37.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder35.setDecodingPolicy(codecPolicy39);
        org.apache.commons.codec.binary.Base32 base32_41 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray29, false, (byte) 0, codecPolicy39);
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet24, byteArray29);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray29);
        byte[] byteArray44 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet23, byteArray29);
        boolean boolean45 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray44);
        byte[] byteArray46 = quotedPrintableCodec7.decode(byteArray44);
        java.math.BigInteger bigInteger47 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray46);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertNotNull(charset6);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "UTF-8" + "'", str13, "UTF-8");
        org.junit.Assert.assertNotNull(charset14);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "emc=3D" + "'", str18, "emc=3D");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "9z0=3D" + "'", str20, "9z0=3D");
        org.junit.Assert.assertNull(byteArray22);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 44, (byte) -108, (byte) -54 });
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "FSKMU===" + "'", str30, "FSKMU===");
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertTrue("'" + codecPolicy38 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy38.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy39 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy39.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 44, (byte) 61, (byte) 57, (byte) 52, (byte) 61, (byte) 67, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 76, (byte) 74, (byte) 84, (byte) 75, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 44, (byte) 61, (byte) 57, (byte) 52, (byte) 61, (byte) 67, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 44, (byte) -108, (byte) -54 });
        org.junit.Assert.assertNotNull(bigInteger47);
    }

    @Test
    public void test14698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14698");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32();
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32(0, byteArray4, false, (byte) 0);
        byte[] byteArray8 = null;
        java.lang.String str9 = base32_7.encodeAsString(byteArray8);
        byte[] byteArray14 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray14);
        byte[] byteArray18 = base32_7.encode(byteArray17);
        java.math.BigInteger bigInteger19 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray17);
        byte[] byteArray20 = base32_2.decode(byteArray17);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray20);
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray20, false);
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("FSKMU=3D=3D=3D");
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet24, byteArray26, false);
        byte[] byteArray31 = base64_23.encode(byteArray28, (int) (byte) 0, (int) (short) 0);
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray32);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger19);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 5 });
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "05" + "'", str21, "05");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 21, (byte) 34, (byte) -116 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 61, (byte) 49, (byte) 53, (byte) 34, (byte) 61, (byte) 56, (byte) 67 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
    }

    @Test
    public void test14699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14699");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str6 = metaphone0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str8 = metaphone0.encode("TTT");
        metaphone0.setMaxCodeLen(0);
        java.lang.String str12 = metaphone0.encode("MKKS");
        java.lang.String str14 = metaphone0.encode("");
        boolean boolean17 = metaphone0.isMetaphoneEqual("RFFv", "0d0a");
        int int18 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((int) '-');
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "LJTK" + "'", str6, "LJTK");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "T" + "'", str8, "T");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test14700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14700");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("462");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -29, (byte) -83 });
    }

    @Test
    public void test14701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14701");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec1.encode(byteArray8);
        java.lang.Object obj12 = quotedPrintableCodec1.decode((java.lang.Object) "hi!");
        java.lang.String str14 = quotedPrintableCodec1.decode("");
        java.nio.charset.Charset charset15 = quotedPrintableCodec1.getCharset();
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + obj12 + "' != '" + "hi!" + "'", obj12, "hi!");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(charset15);
    }

    @Test
    public void test14702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14702");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str5 = quotedPrintableCodec3.decode("");
        java.lang.String str6 = quotedPrintableCodec3.getDefaultCharset();
        java.lang.String str7 = quotedPrintableCodec3.getDefaultCharset();
        org.apache.commons.codec.binary.Hex hex9 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset10 = hex9.getCharset();
        java.lang.String str11 = quotedPrintableCodec3.decode("", charset10);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec14 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str16 = quotedPrintableCodec14.decode("");
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray18);
        byte[] byteArray20 = quotedPrintableCodec14.encode(byteArray19);
        java.nio.charset.Charset charset21 = quotedPrintableCodec14.getCharset();
        java.lang.String str22 = quotedPrintableCodec3.decode("", charset21);
        java.nio.charset.Charset charset23 = quotedPrintableCodec3.getCharset();
        org.apache.commons.codec.binary.Hex hex24 = new org.apache.commons.codec.binary.Hex(charset23);
        java.lang.String str25 = hex24.toString();
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean30 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray29);
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray29);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32(0, byteArray29, false, (byte) 1);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray29);
        byte[] byteArray36 = hex24.decode(byteArray35);
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64();
        byte[] byteArray40 = null;
        byte[] byteArray43 = base64_39.encode(byteArray40, 0, 0);
        org.apache.commons.codec.CodecPolicy codecPolicy44 = base64_39.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32(0, byteArray36, false, (byte) 0, codecPolicy44);
        byte[] byteArray47 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray36, true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
        org.junit.Assert.assertNotNull(charset10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(charset21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(charset23);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNull(byteArray43);
        org.junit.Assert.assertTrue("'" + codecPolicy44 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy44.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNull(byteArray47);
    }

    @Test
    public void test14703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14703");
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str2 = hex1.toString();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str7 = quotedPrintableCodec5.decode("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray9);
        byte[] byteArray11 = quotedPrintableCodec5.encode(byteArray10);
        byte[] byteArray12 = uRLCodec3.encode(byteArray11);
        org.apache.commons.codec.binary.Base32.Builder builder13 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder15.setHexEncodeTable(false);
        java.util.BitSet bitSet18 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec20 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex21 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder23 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray29 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder23.setDecodeTable(byteArray29);
        java.lang.String str32 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray29, false);
        java.lang.String str33 = base64_22.encodeAsString(byteArray29);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray29);
        byte[] byteArray35 = hex21.encode(byteArray29);
        byte[] byteArray36 = quotedPrintableCodec20.encode(byteArray35);
        byte[] byteArray37 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet18, byteArray36);
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder17.setDecodeTable(byteArray37);
        byte[] byteArray39 = uRLCodec3.encode(byteArray37);
        byte[] byteArray40 = hex1.decode(byteArray37);
        java.nio.charset.Charset charset41 = hex1.getCharset();
        java.lang.String str42 = hex1.toString();
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray45 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray44);
        java.lang.String str46 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray45);
        byte[] byteArray47 = hex1.encode(byteArray45);
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32(0, byteArray47, false);
        byte[] byteArray51 = org.apache.commons.codec.binary.Hex.decodeHex("");
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray51);
        byte[] byteArray53 = base32_49.encode(byteArray51);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec55 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str57 = quotedPrintableCodec55.decode("");
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray60 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray59);
        byte[] byteArray61 = quotedPrintableCodec55.encode(byteArray60);
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray61);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray62);
        byte[] byteArray64 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray62);
        java.lang.String str65 = base32_49.encodeAsString(byteArray62);
        boolean boolean66 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray62);
        byte[] byteArray67 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray62);
        byte[] byteArray71 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray62, true, true, 0);
        byte[] byteArray72 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray71);
        byte[] byteArray73 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray72);
        java.lang.String str75 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray73, false);
        byte[] byteArray76 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray73);
        byte[] byteArray80 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray76, false, true, 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "6401006401" + "'", str32, "6401006401");
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "ZAEAZAE=" + "'", str33, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(charset41);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "" + "'", str46, "");
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "" + "'", str57, "");
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "" + "'", str65, "");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray73);
        org.junit.Assert.assertArrayEquals(byteArray73, new byte[] {});
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "" + "'", str75, "");
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] {});
    }

    @Test
    public void test14704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14704");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str4 = quotedPrintableCodec2.decode("ZP8AZA");
        java.nio.charset.Charset charset6 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset6, false);
        java.lang.String str9 = quotedPrintableCodec2.encode("hi%21", charset6);
        java.lang.String str10 = quotedPrintableCodec2.getDefaultCharset();
        java.lang.String str12 = quotedPrintableCodec2.decode("O");
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(0, byteArray15);
        java.util.BitSet bitSet18 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec20 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str22 = quotedPrintableCodec20.decode("");
        byte[] byteArray23 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray24 = quotedPrintableCodec20.decode(byteArray23);
        boolean boolean25 = org.apache.commons.codec.binary.Base64.isBase64(byteArray23);
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet18, byteArray23);
        org.apache.commons.codec.binary.Base32 base32_29 = new org.apache.commons.codec.binary.Base32((-1), byteArray23, true, (byte) 0);
        java.lang.String str30 = base64_16.encodeAsString(byteArray23);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray31, true);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray33);
        byte[] byteArray35 = quotedPrintableCodec2.decode(byteArray33);
        java.util.BitSet bitSet36 = null;
        java.util.BitSet bitSet37 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec39 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str41 = quotedPrintableCodec39.decode("");
        byte[] byteArray42 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray43 = quotedPrintableCodec39.decode(byteArray42);
        byte[] byteArray45 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet37, byteArray42, false);
        boolean boolean46 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray42);
        byte[] byteArray47 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet36, byteArray42);
        byte[] byteArray48 = quotedPrintableCodec2.decode(byteArray42);
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ZP8AZA" + "'", str4, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi%21" + "'", str9, "hi%21");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "UTF-8" + "'", str10, "UTF-8");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "O" + "'", str12, "O");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "DQo=" + "'", str30, "DQo=");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "" + "'", str41, "");
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
    }

    @Test
    public void test14705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14705");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("OU=3D=3D=3D=3D=3D=3D", false);
        soundex2.setMaxLength((int) (byte) 100);
    }

    @Test
    public void test14706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14706");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex10 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder12 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder12.setDecodeTable(byteArray18);
        java.lang.String str21 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray18, false);
        java.lang.String str22 = base64_11.encodeAsString(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        byte[] byteArray24 = hex10.encode(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder9.setLineSeparator(byteArray18);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat26 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setDecodeTableFormat(decodeTableFormat26);
        byte[] byteArray28 = null;
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setEncodeTable(byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder27.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder31.setLineLength(0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_36 = builder35.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [d??d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "6401006401" + "'", str21, "6401006401");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "ZAEAZAE=" + "'", str22, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertTrue("'" + decodeTableFormat26 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat26.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test14707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14707");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(0, byteArray1, false, (byte) 0);
        byte[] byteArray5 = null;
        java.lang.String str6 = base32_4.encodeAsString(byteArray5);
        boolean boolean8 = base32_4.isInAlphabet("5242");
        org.apache.commons.codec.binary.Hex hex9 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str10 = hex9.toString();
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        byte[] byteArray14 = hex9.decode(byteArray13);
        java.lang.String str15 = hex9.toString();
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.Hex.decodeHex("");
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray22 = hex9.encode(byteArray18);
        org.apache.commons.codec.binary.Base32 base32_24 = new org.apache.commons.codec.binary.Base32();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec26 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str28 = quotedPrintableCodec26.decode("");
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray30);
        byte[] byteArray32 = quotedPrintableCodec26.encode(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32);
        byte[] byteArray36 = base32_24.encode(byteArray32, 1, (int) (short) 10);
        java.lang.String str37 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray32);
        org.apache.commons.codec.CodecPolicy codecPolicy39 = null;
        org.apache.commons.codec.binary.Base64 base64_40 = new org.apache.commons.codec.binary.Base64(0, byteArray32, false, codecPolicy39);
        boolean boolean41 = base64_40.isUrlSafe();
        byte[] byteArray43 = base64_40.decode("ZP8AZA==");
        byte[] byteArray44 = hex9.encode(byteArray43);
        java.lang.String str45 = base32_4.encodeAsString(byteArray44);
        boolean boolean47 = base32_4.isInAlphabet((byte) 0);
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "" + "'", str28, "");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 54, (byte) 52, (byte) 102, (byte) 102, (byte) 48, (byte) 48, (byte) 54, (byte) 52 });
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "GY2GMZRQGA3DI\000\000\000" + "'", str45, "GY2GMZRQGA3DI\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
    }

    @Test
    public void test14708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14708");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec2.decode("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray6);
        byte[] byteArray8 = quotedPrintableCodec2.encode(byteArray7);
        byte[] byteArray9 = uRLCodec0.encode(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder10 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder10.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setHexEncodeTable(false);
        java.util.BitSet bitSet15 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec17 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex18 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder20 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray26 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder20.setDecodeTable(byteArray26);
        java.lang.String str29 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray26, false);
        java.lang.String str30 = base64_19.encodeAsString(byteArray26);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray26);
        byte[] byteArray32 = hex18.encode(byteArray26);
        byte[] byteArray33 = quotedPrintableCodec17.encode(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet15, byteArray33);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder14.setDecodeTable(byteArray34);
        byte[] byteArray36 = uRLCodec0.encode(byteArray34);
        java.lang.String str38 = uRLCodec0.decode("643d30313d3030643d3031");
        java.util.BitSet bitSet39 = null;
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet39, byteArray41);
        boolean boolean43 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray41);
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray41, false, true, 0);
        java.lang.String str48 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray47);
        byte[] byteArray49 = uRLCodec0.encode(byteArray47);
        java.lang.Object obj50 = null;
        java.lang.Object obj51 = uRLCodec0.encode(obj50);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str54 = uRLCodec0.encode("7473685342684", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "6401006401" + "'", str29, "6401006401");
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "ZAEAZAE=" + "'", str30, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "643d30313d3030643d3031" + "'", str38, "643d30313d3030643d3031");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "" + "'", str48, "");
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNull(obj51);
    }

    @Test
    public void test14709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14709");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        metaphone0.setMaxCodeLen((int) '4');
        metaphone0.setMaxCodeLen((int) '-');
        metaphone0.setMaxCodeLen((int) '#');
        metaphone0.setMaxCodeLen(0);
    }

    @Test
    public void test14710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14710");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str4 = quotedPrintableCodec2.decode("ZP8AZA");
        java.nio.charset.Charset charset6 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset6, false);
        java.lang.String str9 = quotedPrintableCodec2.encode("hi%21", charset6);
        java.nio.charset.Charset charset10 = quotedPrintableCodec2.getCharset();
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64("WkFFQVpBRQ==");
        byte[] byteArray13 = quotedPrintableCodec2.decode(byteArray12);
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "ZP8AZA" + "'", str4, "ZP8AZA");
        org.junit.Assert.assertNotNull(charset6);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "hi%21" + "'", str9, "hi%21");
        org.junit.Assert.assertNotNull(charset10);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69 });
    }

    @Test
    public void test14711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14711");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str6 = metaphone0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str8 = metaphone0.encode("MQAQAZAB");
        int int9 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((-1));
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "LJTK" + "'", str6, "LJTK");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "MKKS" + "'", str8, "MKKS");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test14712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14712");
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray1);
        boolean boolean3 = org.apache.commons.codec.binary.Base64.isBase64(byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32(0, byteArray2, false, (byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec9 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str11 = quotedPrintableCodec9.decode("");
        byte[] byteArray12 = null;
        byte[] byteArray13 = quotedPrintableCodec9.encode(byteArray12);
        java.nio.charset.Charset charset15 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex(charset15);
        java.nio.charset.Charset charset17 = hex16.getCharset();
        java.lang.String str18 = quotedPrintableCodec9.decode("SPS", charset17);
        org.apache.commons.codec.binary.Hex hex20 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset21 = hex20.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec23 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset21, false);
        java.lang.String str24 = quotedPrintableCodec9.encode("SPS", charset21);
        java.nio.charset.Charset charset25 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec27 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset25, false);
        org.apache.commons.codec.binary.Base32 base32_29 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy30 = base32_29.getCodecPolicy();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec32 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex33 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder35 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray41 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder35.setDecodeTable(byteArray41);
        java.lang.String str44 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray41, false);
        java.lang.String str45 = base64_34.encodeAsString(byteArray41);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray41);
        byte[] byteArray47 = hex33.encode(byteArray41);
        byte[] byteArray48 = quotedPrintableCodec32.encode(byteArray47);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec50 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder51 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray57 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder58 = builder51.setDecodeTable(byteArray57);
        byte[] byteArray59 = quotedPrintableCodec50.encode(byteArray57);
        byte[] byteArray60 = quotedPrintableCodec32.encode(byteArray57);
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray57);
        java.lang.String str62 = base32_29.encodeAsString(byteArray61);
        byte[] byteArray63 = quotedPrintableCodec27.encode(byteArray61);
        byte[] byteArray64 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray61);
        byte[] byteArray65 = quotedPrintableCodec9.encode(byteArray61);
        byte[] byteArray66 = null;
        byte[] byteArray67 = quotedPrintableCodec9.encode(byteArray66);
        java.lang.String str69 = quotedPrintableCodec9.encode("ES");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj70 = base32_7.encode((java.lang.Object) quotedPrintableCodec9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNull(byteArray13);
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertNotNull(charset17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "SPS" + "'", str18, "SPS");
        org.junit.Assert.assertNotNull(charset21);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "SPS" + "'", str24, "SPS");
        org.junit.Assert.assertTrue("'" + codecPolicy30 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy30.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "6401006401" + "'", str44, "6401006401");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "ZAEAZAE=" + "'", str45, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str62, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNull(byteArray67);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "ES" + "'", str69, "ES");
    }

    @Test
    public void test14713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14713");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (byte) 0);
        boolean boolean7 = base64_6.isUrlSafe();
        boolean boolean9 = base64_6.isInAlphabet("643623643642");
        boolean boolean11 = base64_6.isInAlphabet("");
        byte[] byteArray13 = base64_6.decode("02");
        org.apache.commons.codec.CodecPolicy codecPolicy14 = base64_6.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder2.setDecodingPolicy(codecPolicy14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder2.setLineLength(76);
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder2.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32.Builder builder20 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder20.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder22.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder22.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder26.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder28.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder31 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder31.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder33.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder33.setHexEncodeTable(false);
        byte[] byteArray38 = null;
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder37.setDecodeTable(byteArray38);
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder37.setPadding((byte) -1);
        byte[] byteArray42 = null;
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder37.setEncodeTable(byteArray42);
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy46 = base32_45.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy47 = base32_45.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder48 = builder37.setDecodingPolicy(codecPolicy47);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder28.setDecodingPolicy(codecPolicy47);
        byte[] byteArray51 = null;
        org.apache.commons.codec.binary.Base64.Builder builder53 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray59 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder53.setDecodeTable(byteArray59);
        org.apache.commons.codec.binary.Base64.Builder builder62 = builder60.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Hex hex63 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_64 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder65 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray71 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder72 = builder65.setDecodeTable(byteArray71);
        java.lang.String str74 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray71, false);
        java.lang.String str75 = base64_64.encodeAsString(byteArray71);
        byte[] byteArray76 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray71);
        byte[] byteArray77 = hex63.encode(byteArray71);
        org.apache.commons.codec.binary.Base64.Builder builder78 = builder62.setLineSeparator(byteArray71);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat79 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder80 = builder78.setDecodeTableFormat(decodeTableFormat79);
        byte[] byteArray81 = null;
        org.apache.commons.codec.binary.Base64.Builder builder82 = builder80.setEncodeTable(byteArray81);
        byte[] byteArray84 = null;
        org.apache.commons.codec.binary.Base32 base32_87 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray84, false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy88 = base32_87.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder89 = builder80.setDecodingPolicy(codecPolicy88);
        org.apache.commons.codec.binary.Base64 base64_90 = new org.apache.commons.codec.binary.Base64(76, byteArray51, true, codecPolicy88);
        org.apache.commons.codec.binary.Base32.Builder builder91 = builder28.setDecodingPolicy(codecPolicy88);
        org.apache.commons.codec.binary.Base32.Builder builder92 = builder2.setDecodingPolicy(codecPolicy88);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45 });
        org.junit.Assert.assertTrue("'" + codecPolicy14 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy14.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertTrue("'" + codecPolicy46 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy46.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy47 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy47.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(byteArray71);
        org.junit.Assert.assertArrayEquals(byteArray71, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "6401006401" + "'", str74, "6401006401");
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "ZAEAZAE=" + "'", str75, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder78);
        org.junit.Assert.assertTrue("'" + decodeTableFormat79 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat79.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder80);
        org.junit.Assert.assertNotNull(builder82);
        org.junit.Assert.assertTrue("'" + codecPolicy88 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy88.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertNotNull(builder91);
        org.junit.Assert.assertNotNull(builder92);
    }

    @Test
    public void test14714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14714");
        java.nio.charset.Charset charset0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        java.nio.charset.Charset charset3 = hex1.getCharset();
        java.nio.charset.Charset charset4 = hex1.getCharset();
        java.util.BitSet bitSet5 = null;
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray10);
        java.lang.String str15 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10);
        char[] charArray17 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray10, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj18 = hex1.encode((java.lang.Object) charArray17);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class [C cannot be cast to class [B ([C and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset0);
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertNotNull(charset4);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "64ff0064" + "'", str13, "64ff0064");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "64ff0064" + "'", str15, "64ff0064");
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] { '6', '4', 'F', 'F', '0', '0', '6', '4' });
    }

    @Test
    public void test14715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14715");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        java.lang.String str14 = base64_3.encodeAsString(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray10);
        byte[] byteArray16 = hex2.encode(byteArray10);
        byte[] byteArray17 = quotedPrintableCodec1.encode(byteArray16);
        java.lang.String str18 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str19 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str20 = quotedPrintableCodec1.getDefaultCharset();
        java.nio.charset.Charset charset21 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset22 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec25 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str27 = quotedPrintableCodec25.decode("");
        byte[] byteArray28 = null;
        byte[] byteArray29 = quotedPrintableCodec25.encode(byteArray28);
        java.nio.charset.Charset charset31 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex(charset31);
        java.nio.charset.Charset charset33 = hex32.getCharset();
        java.lang.String str34 = quotedPrintableCodec25.decode("SPS", charset33);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec37 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str39 = quotedPrintableCodec37.decode("");
        java.lang.String str40 = quotedPrintableCodec37.getDefaultCharset();
        java.nio.charset.Charset charset41 = quotedPrintableCodec37.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec43 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset41, true);
        java.lang.String str44 = quotedPrintableCodec25.decode("hi!", charset41);
        java.lang.String str45 = quotedPrintableCodec1.encode("5a4145415a41453d0d0a", charset41);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec47 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset41, true);
        java.nio.charset.Charset charset48 = quotedPrintableCodec47.getCharset();
        java.nio.charset.Charset charset49 = quotedPrintableCodec47.getCharset();
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "ZAEAZAE=" + "'", str14, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "UTF-8" + "'", str18, "UTF-8");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "UTF-8" + "'", str20, "UTF-8");
        org.junit.Assert.assertNotNull(charset21);
        org.junit.Assert.assertNotNull(charset22);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "" + "'", str27, "");
        org.junit.Assert.assertNull(byteArray29);
        org.junit.Assert.assertNotNull(charset31);
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "SPS" + "'", str34, "SPS");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "" + "'", str39, "");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "UTF-8" + "'", str40, "UTF-8");
        org.junit.Assert.assertNotNull(charset41);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "hi!" + "'", str44, "hi!");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "5a4145415a41453d0d0a" + "'", str45, "5a4145415a41453d0d0a");
        org.junit.Assert.assertNotNull(charset48);
        org.junit.Assert.assertNotNull(charset49);
    }

    @Test
    public void test14716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14716");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy3 = base32_2.getCodecPolicy();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder8 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray14 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder8.setDecodeTable(byteArray14);
        java.lang.String str17 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray14, false);
        java.lang.String str18 = base64_7.encodeAsString(byteArray14);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray14);
        byte[] byteArray20 = hex6.encode(byteArray14);
        byte[] byteArray21 = quotedPrintableCodec5.encode(byteArray20);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec23 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder24 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray30 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder24.setDecodeTable(byteArray30);
        byte[] byteArray32 = quotedPrintableCodec23.encode(byteArray30);
        byte[] byteArray33 = quotedPrintableCodec5.encode(byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray30);
        java.lang.String str35 = base32_2.encodeAsString(byteArray34);
        java.lang.String str36 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray34);
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray34, true);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray34);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64(byteArray34);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray34);
        org.junit.Assert.assertTrue("'" + codecPolicy3 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy3.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "6401006401" + "'", str17, "6401006401");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "ZAEAZAE=" + "'", str18, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str35, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "5a4145415a41453d0d0a" + "'", str36, "5a4145415a41453d0d0a");
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 90, (byte) 65, (byte) 69, (byte) 65, (byte) 90, (byte) 65, (byte) 69, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 87, (byte) 107, (byte) 70, (byte) 70, (byte) 81, (byte) 86, (byte) 112, (byte) 66, (byte) 82, (byte) 84, (byte) 48, (byte) 78, (byte) 67, (byte) 103, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
    }

    @Test
    public void test14717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14717");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(7, byteArray1, true, (byte) 0);
    }

    @Test
    public void test14718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14718");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("d76d7w==\r\n");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "d76d7w==\r\n" + "'", str2, "d76d7w==\r\n");
    }

    @Test
    public void test14719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14719");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy2 = base32_1.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy3 = base32_1.getCodecPolicy();
        byte[] byteArray5 = base32_1.decode("6401006401");
        java.util.BitSet bitSet6 = null;
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet6, byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray11);
        java.lang.String str15 = base32_1.encodeAsString(byteArray14);
        byte[] byteArray17 = base32_1.decode("LJIDQQK2IE======");
        java.math.BigInteger bigInteger18 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger18);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray19);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray19);
        org.junit.Assert.assertTrue("'" + codecPolicy2 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy2.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy3 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy3.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "LJIDQQK2IE======" + "'", str15, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(bigInteger18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
    }

    @Test
    public void test14720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14720");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray6);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray6);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray6);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9);
        java.math.BigInteger bigInteger11 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger11);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray13);
        org.apache.commons.codec.binary.Base64.Builder builder16 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray22 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder16.setDecodeTable(byteArray22);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder25.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setUrlSafe(true);
        java.util.BitSet bitSet30 = null;
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray32);
        byte[] byteArray35 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet30, byteArray32, false);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder29.setDecodeTable(byteArray32);
        org.apache.commons.codec.net.URLCodec uRLCodec38 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray41 = uRLCodec38.decode(byteArray40);
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray41);
        org.apache.commons.codec.binary.Base64 base64_43 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray41);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray41);
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder29.setLineSeparator(byteArray44);
        org.apache.commons.codec.binary.Base32.Builder builder46 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray47 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base32.Builder builder48 = builder46.setDecodeTable(byteArray47);
        org.apache.commons.codec.binary.Base32.Builder builder50 = builder48.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base32 base32_53 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy54 = base32_53.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder55 = builder50.setDecodingPolicy(codecPolicy54);
        org.apache.commons.codec.binary.Base64.Builder builder56 = builder45.setDecodingPolicy(codecPolicy54);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_57 = new org.apache.commons.codec.binary.Base64(97, byteArray13, false, codecPolicy54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [dQ=3D=3D]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(bigInteger11);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 100, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) 81, (byte) 61, (byte) 51, (byte) 68, (byte) 61, (byte) 51, (byte) 68 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 90, (byte) 70, (byte) 69, (byte) 57, (byte) 77, (byte) 48, (byte) 81, (byte) 57, (byte) 77, (byte) 48, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertTrue("'" + codecPolicy54 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy54.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(builder56);
    }

    @Test
    public void test14721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14721");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        java.lang.String str14 = base64_3.encodeAsString(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray10);
        byte[] byteArray16 = hex2.encode(byteArray10);
        byte[] byteArray17 = quotedPrintableCodec1.encode(byteArray16);
        java.lang.String str18 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str19 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str21 = quotedPrintableCodec1.encode("3d38362d3d4235");
        java.lang.Object obj22 = null;
        java.lang.Object obj23 = quotedPrintableCodec1.decode(obj22);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "ZAEAZAE=" + "'", str14, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "UTF-8" + "'", str18, "UTF-8");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "3d38362d3d4235" + "'", str21, "3d38362d3d4235");
        org.junit.Assert.assertNull(obj23);
    }

    @Test
    public void test14722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14722");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray8 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec1.encode(byteArray8);
        java.lang.String str11 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str12 = quotedPrintableCodec1.getDefaultCharset();
        byte[] byteArray13 = null;
        byte[] byteArray14 = quotedPrintableCodec1.decode(byteArray13);
        byte[] byteArray15 = null;
        byte[] byteArray16 = quotedPrintableCodec1.decode(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("FSKMU===");
        byte[] byteArray19 = quotedPrintableCodec1.decode(byteArray18);
        byte[] byteArray20 = null;
        byte[] byteArray21 = quotedPrintableCodec1.encode(byteArray20);
        java.lang.Object obj22 = null;
        java.lang.Object obj23 = quotedPrintableCodec1.decode(obj22);
        java.lang.String str25 = quotedPrintableCodec1.encode("06243");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48, (byte) 100, (byte) 61, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "UTF-8" + "'", str11, "UTF-8");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF-8" + "'", str12, "UTF-8");
        org.junit.Assert.assertNull(byteArray14);
        org.junit.Assert.assertNull(byteArray16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 21, (byte) 34, (byte) -116 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 21, (byte) 34, (byte) -116 });
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertNull(obj23);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "06243" + "'", str25, "06243");
    }

    @Test
    public void test14723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14723");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        java.lang.String str3 = hex1.toString();
        java.nio.ByteBuffer byteBuffer4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex1.encode(byteBuffer4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset2);
    }

    @Test
    public void test14724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14724");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(76);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32(0, byteArray4, false, (byte) 0);
        byte[] byteArray8 = null;
        java.lang.String str9 = base32_7.encodeAsString(byteArray8);
        byte[] byteArray14 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray14);
        byte[] byteArray18 = base32_7.encode(byteArray17);
        java.math.BigInteger bigInteger19 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger19);
        char[] charArray22 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray20, false);
        boolean boolean23 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray20);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder2.setLineSeparator(byteArray24);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder2.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder2.setPadding((byte) 0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNull(str9);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger19);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test14725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14725");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) 0);
        org.apache.commons.codec.CodecPolicy codecPolicy3 = base32_2.getCodecPolicy();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str8 = quotedPrintableCodec6.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        byte[] byteArray12 = quotedPrintableCodec6.encode(byteArray11);
        byte[] byteArray13 = uRLCodec4.encode(byteArray12);
        byte[] byteArray14 = base32_2.encode(byteArray12);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, true, false);
        char[] charArray18 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray14);
        org.apache.commons.codec.language.Soundex soundex19 = new org.apache.commons.codec.language.Soundex(charArray18);
        org.apache.commons.codec.language.Soundex soundex20 = new org.apache.commons.codec.language.Soundex(charArray18);
        int int21 = soundex20.getMaxLength();
        soundex20.setMaxLength((int) (short) 10);
        java.lang.String str25 = soundex20.encode("0323");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = soundex20.soundex("JZVFC52N\r\nKRAXOTTK\r\nKF3U2UJF\r\nGNCCKM2E\r\nEUYEIJJQ\r\nIE======\r\n");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: J (index=9)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + codecPolicy3 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy3.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(charArray18);
        org.junit.Assert.assertArrayEquals(charArray18, new char[] {});
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
    }

    @Test
    public void test14726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14726");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(64);
        byte[] byteArray3 = base32_1.decode("");
        boolean boolean5 = base32_1.isInAlphabet((byte) -1);
        byte[] byteArray7 = base32_1.decode("LJIDQQK2IE\000\000\000\000\000\000");
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
    }

    @Test
    public void test14727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14727");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray3 = base64_1.decode("UTF-8");
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str9 = quotedPrintableCodec7.decode("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray11);
        byte[] byteArray13 = quotedPrintableCodec7.encode(byteArray12);
        byte[] byteArray14 = uRLCodec5.encode(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet4, byteArray13);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray13);
        long long17 = base64_1.getEncodedLength(byteArray13);
        boolean boolean18 = base64_1.isUrlSafe();
        byte[] byteArray19 = null;
        java.lang.String str20 = base64_1.encodeToString(byteArray19);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNull(str20);
    }

    @Test
    public void test14728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14728");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        boolean boolean4 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64((int) (short) 0, byteArray3);
        java.lang.String str6 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray3, true, (byte) 0);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test14729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14729");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32(0, byteArray1, false, (byte) 0);
        byte[] byteArray5 = null;
        java.lang.String str6 = base32_4.encodeAsString(byteArray5);
        byte[] byteArray11 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray11);
        byte[] byteArray15 = base32_4.encode(byteArray14);
        java.math.BigInteger bigInteger16 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger16);
        char[] charArray19 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray17, false);
        org.apache.commons.codec.language.Soundex soundex20 = new org.apache.commons.codec.language.Soundex(charArray19);
        org.apache.commons.codec.binary.Base32.Builder builder22 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder22.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder24.setHexDecodeTable(false);
        byte[] byteArray28 = null;
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray28);
        java.util.BitSet bitSet30 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec32 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex33 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder35 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray41 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder35.setDecodeTable(byteArray41);
        java.lang.String str44 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray41, false);
        java.lang.String str45 = base64_34.encodeAsString(byteArray41);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray41);
        byte[] byteArray47 = hex33.encode(byteArray41);
        byte[] byteArray48 = quotedPrintableCodec32.encode(byteArray47);
        byte[] byteArray49 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet30, byteArray48);
        java.lang.String str50 = base64_29.encodeToString(byteArray48);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder24.setDecodeTable(byteArray48);
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray48);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray52);
        byte[] byteArray54 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray52);
        org.apache.commons.codec.binary.Base32.Builder builder56 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder58 = builder56.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_60 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy61 = base32_60.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy62 = base32_60.getCodecPolicy();
        org.apache.commons.codec.binary.Base32.Builder builder63 = builder58.setDecodingPolicy(codecPolicy62);
        org.apache.commons.codec.binary.Base64 base64_64 = new org.apache.commons.codec.binary.Base64((int) '#', byteArray54, false, codecPolicy62);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj65 = soundex20.encode((java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(str6);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 79, (byte) 85, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0, (byte) 0 });
        org.junit.Assert.assertNotNull(bigInteger16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] {});
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "6401006401" + "'", str44, "6401006401");
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "ZAEAZAE=" + "'", str45, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "NjQwMTAwNjQwMQ==" + "'", str50, "NjQwMTAwNjQwMQ==");
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) -21, (byte) -115, (byte) 53, (byte) -45, (byte) 78, (byte) -72, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) -28 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) -28 });
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertTrue("'" + codecPolicy61 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy61.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy62 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy62.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder63);
    }

    @Test
    public void test14730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14730");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (short) 100, 7, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test14731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14731");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setPadding((byte) 0);
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setEncodeTable(byteArray5);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder4.setHexDecodeTable(false);
        java.util.BitSet bitSet9 = null;
        byte[] byteArray14 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet9, byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder8.setDecodeTable(byteArray17);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test14732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14732");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        int int3 = metaphone0.getMaxCodeLen();
        java.lang.String str5 = metaphone0.encode("ZP8AZA==");
        metaphone0.setMaxCodeLen(100);
        boolean boolean10 = metaphone0.isMetaphoneEqual("LKFP", "DQo=3D");
        int int11 = metaphone0.getMaxCodeLen();
        int int12 = metaphone0.getMaxCodeLen();
        boolean boolean15 = metaphone0.isMetaphoneEqual("", "24");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "SPS" + "'", str5, "SPS");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 100 + "'", int11 == 100);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test14733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14733");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setLineLength(0);
        org.apache.commons.codec.net.URLCodec uRLCodec14 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray17 = uRLCodec14.decode(byteArray16);
        org.apache.commons.codec.binary.Base32.Builder builder18 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder20.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_23 = builder20.get();
        java.util.BitSet bitSet24 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec26 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex27 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder29 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray35 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder29.setDecodeTable(byteArray35);
        java.lang.String str38 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray35, false);
        java.lang.String str39 = base64_28.encodeAsString(byteArray35);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray35);
        byte[] byteArray41 = hex27.encode(byteArray35);
        byte[] byteArray42 = quotedPrintableCodec26.encode(byteArray41);
        byte[] byteArray43 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet24, byteArray42);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray42);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder20.setDecodeTable(byteArray42);
        byte[] byteArray46 = uRLCodec14.decode(byteArray42);
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder13.setLineSeparator(byteArray46);
        org.apache.commons.codec.binary.Base64.Builder builder49 = builder13.setUrlSafe(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_50 = builder49.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [6401006401]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(base32_23);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "6401006401" + "'", str38, "6401006401");
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "ZAEAZAE=" + "'", str39, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 84, (byte) 65, (byte) 119, (byte) 78, (byte) 106, (byte) 81, (byte) 119, (byte) 77, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
    }

    @Test
    public void test14734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14734");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("SPS", true);
        org.apache.commons.codec.binary.Base64.Builder builder3 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray9 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder10 = builder3.setDecodeTable(byteArray9);
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder14 = builder12.setLineLength((int) (short) 1);
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder12.setLineLength((int) (byte) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec18 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray21 = uRLCodec18.decode(byteArray20);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray21);
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray21);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray21);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder16.setLineSeparator(byteArray21);
        byte[] byteArray26 = null;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder16.setDecodeTable(byteArray26);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder27.setLineLength((int) (short) -1);
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray34);
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray34);
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder29.setDecodeTable(byteArray37);
        byte[] byteArray39 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray37);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj40 = soundex2.encode((java.lang.Object) byteArray39);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 117 });
    }

    @Test
    public void test14735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14735");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str3 = quotedPrintableCodec1.decode("");
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = quotedPrintableCodec1.decode(byteArray4);
        java.lang.String str7 = quotedPrintableCodec1.decode("64ff0064");
        java.lang.String str9 = quotedPrintableCodec1.decode("");
        java.nio.charset.Charset charset10 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec11 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset10);
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex(charset10);
        java.nio.ByteBuffer byteBuffer13 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray14 = hex12.decode(byteBuffer13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "64ff0064" + "'", str7, "64ff0064");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(charset10);
    }

    @Test
    public void test14736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14736");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.encode("643d30313d3030643d3031");
        java.lang.String str6 = metaphone0.encode("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        java.lang.String str8 = metaphone0.encode("TTT");
        int int9 = metaphone0.getMaxCodeLen();
        java.lang.String str11 = metaphone0.encode("");
        int int12 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen(52);
        int int15 = metaphone0.getMaxCodeLen();
        org.apache.commons.codec.net.URLCodec uRLCodec16 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder17 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray23 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder17.setDecodeTable(byteArray23);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray23, false);
        byte[] byteArray27 = uRLCodec16.decode(byteArray23);
        java.lang.String str29 = uRLCodec16.encode("hi!");
        java.lang.String str31 = uRLCodec16.decode("NjQwMTAwNjQwMQ=3D=3D");
        java.lang.Object obj32 = null;
        java.lang.Object obj33 = uRLCodec16.encode(obj32);
        java.lang.Object obj34 = null;
        java.lang.Object obj35 = uRLCodec16.decode(obj34);
        java.lang.Object obj36 = null;
        java.lang.Object obj37 = uRLCodec16.decode(obj36);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = metaphone0.encode(obj37);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "TTT" + "'", str4, "TTT");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "LJTK" + "'", str6, "LJTK");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "T" + "'", str8, "T");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "6401006401" + "'", str26, "6401006401");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "hi%21" + "'", str29, "hi%21");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "NjQwMTAwNjQwMQ=3D=3D" + "'", str31, "NjQwMTAwNjQwMQ=3D=3D");
        org.junit.Assert.assertNull(obj33);
        org.junit.Assert.assertNull(obj35);
        org.junit.Assert.assertNull(obj37);
    }

    @Test
    public void test14737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14737");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("ZP8AZA");
        int int2 = soundex1.getMaxLength();
        int int5 = soundex1.difference("6248", "");
        soundex1.setMaxLength(7);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test14738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14738");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray6 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex13 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder15 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder15.setDecodeTable(byteArray21);
        java.lang.String str24 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray21, false);
        java.lang.String str25 = base64_14.encodeAsString(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray21);
        byte[] byteArray27 = hex13.encode(byteArray21);
        byte[] byteArray28 = quotedPrintableCodec12.encode(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet10, byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder9.setLineSeparator(byteArray28);
        org.apache.commons.codec.binary.Base64.Builder builder32 = builder30.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder32.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder36 = builder32.setLineLength(35);
        org.apache.commons.codec.binary.Base32 base32_38 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy39 = base32_38.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy40 = base32_38.getCodecPolicy();
        byte[] byteArray42 = base32_38.decode("Z200");
        byte[] byteArray44 = base32_38.decode("ZP8AZA");
        boolean boolean45 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray44);
        org.apache.commons.codec.binary.Base64.Builder builder46 = builder36.setDecodeTable(byteArray44);
        org.apache.commons.codec.binary.Base64.Builder builder48 = builder36.setLineLength(0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_49 = builder48.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must not contain the padding byte.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "6401006401" + "'", str24, "6401006401");
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "ZAEAZAE=" + "'", str25, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertTrue("'" + codecPolicy39 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy39.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy40 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy40.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) -50 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) -53, (byte) -63, (byte) -112 });
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(builder48);
    }

    @Test
    public void test14739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14739");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec0 = new org.apache.commons.codec.net.QuotedPrintableCodec();
        java.nio.charset.Charset charset2 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET;
        java.lang.String str3 = quotedPrintableCodec0.encode("LJIDQQK2IE======", charset2);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str8 = quotedPrintableCodec6.decode("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        byte[] byteArray12 = quotedPrintableCodec6.encode(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder15.setDecodeTable(byteArray21);
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder22.setLineLength((int) (byte) 10);
        java.util.BitSet bitSet25 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec27 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder30 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray36 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder30.setDecodeTable(byteArray36);
        java.lang.String str39 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray36, false);
        java.lang.String str40 = base64_29.encodeAsString(byteArray36);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray36);
        byte[] byteArray42 = hex28.encode(byteArray36);
        byte[] byteArray43 = quotedPrintableCodec27.encode(byteArray42);
        byte[] byteArray44 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet25, byteArray43);
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder24.setLineSeparator(byteArray43);
        byte[] byteArray46 = base32_14.decode(byteArray43);
        java.util.BitSet bitSet47 = null;
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64("hi%21");
        byte[] byteArray50 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet47, byteArray49);
        byte[] byteArray51 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray50);
        boolean boolean53 = base32_14.isInAlphabet(byteArray51, false);
        byte[] byteArray54 = quotedPrintableCodec0.decode(byteArray51);
        java.lang.String str55 = quotedPrintableCodec0.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec56 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec58 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str60 = quotedPrintableCodec58.decode("");
        byte[] byteArray62 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray62);
        byte[] byteArray64 = quotedPrintableCodec58.encode(byteArray63);
        byte[] byteArray65 = uRLCodec56.encode(byteArray64);
        org.apache.commons.codec.binary.Base32.Builder builder66 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder68 = builder66.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder70 = builder68.setHexEncodeTable(false);
        java.util.BitSet bitSet71 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec73 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Hex hex74 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64 base64_75 = new org.apache.commons.codec.binary.Base64();
        org.apache.commons.codec.binary.Base64.Builder builder76 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray82 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder83 = builder76.setDecodeTable(byteArray82);
        java.lang.String str85 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray82, false);
        java.lang.String str86 = base64_75.encodeAsString(byteArray82);
        byte[] byteArray87 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray82);
        byte[] byteArray88 = hex74.encode(byteArray82);
        byte[] byteArray89 = quotedPrintableCodec73.encode(byteArray88);
        byte[] byteArray90 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet71, byteArray89);
        org.apache.commons.codec.binary.Base32.Builder builder91 = builder70.setDecodeTable(byteArray90);
        byte[] byteArray92 = uRLCodec56.encode(byteArray90);
        boolean boolean93 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray92);
        java.math.BigInteger bigInteger94 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray92);
        byte[] byteArray95 = quotedPrintableCodec0.decode(byteArray92);
        java.lang.String str97 = quotedPrintableCodec0.decode("MKS");
        java.nio.charset.Charset charset98 = quotedPrintableCodec0.getCharset();
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "LJIDQQK2IE=3D=3D=3D=3D=3D=3D" + "'", str3, "LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "6401006401" + "'", str39, "6401006401");
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "ZAEAZAE=" + "'", str40, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 61, (byte) 56, (byte) 54, (byte) 45, (byte) 61, (byte) 66, (byte) 53 });
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "UTF-8" + "'", str55, "UTF-8");
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "" + "'", str60, "");
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] {});
        org.junit.Assert.assertNotNull(builder68);
        org.junit.Assert.assertNotNull(builder70);
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder83);
        org.junit.Assert.assertEquals("'" + str85 + "' != '" + "6401006401" + "'", str85, "6401006401");
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "ZAEAZAE=" + "'", str86, "ZAEAZAE=");
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] { (byte) 117 });
        org.junit.Assert.assertNotNull(byteArray88);
        org.junit.Assert.assertArrayEquals(byteArray88, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray89);
        org.junit.Assert.assertArrayEquals(byteArray89, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(byteArray90);
        org.junit.Assert.assertArrayEquals(byteArray90, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertNotNull(builder91);
        org.junit.Assert.assertNotNull(byteArray92);
        org.junit.Assert.assertArrayEquals(byteArray92, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + true + "'", boolean93 == true);
        org.junit.Assert.assertNotNull(bigInteger94);
        org.junit.Assert.assertNotNull(byteArray95);
        org.junit.Assert.assertArrayEquals(byteArray95, new byte[] { (byte) 54, (byte) 52, (byte) 48, (byte) 49, (byte) 48, (byte) 48, (byte) 54, (byte) 52, (byte) 48, (byte) 49 });
        org.junit.Assert.assertEquals("'" + str97 + "' != '" + "MKS" + "'", str97, "MKS");
        org.junit.Assert.assertNotNull(charset98);
    }

    @Test
    public void test14740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14740");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((-1));
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str6 = quotedPrintableCodec4.decode("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray10 = quotedPrintableCodec4.encode(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray11);
        byte[] byteArray13 = base32_2.encode(byteArray11);
        org.apache.commons.codec.binary.Base32 base32_15 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = base32_15.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy17 = base32_15.getCodecPolicy();
        byte[] byteArray19 = base32_15.decode("6401006401");
        java.util.BitSet bitSet20 = null;
        byte[] byteArray25 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        java.lang.String str29 = base32_15.encodeAsString(byteArray28);
        byte[] byteArray31 = base32_15.decode("LJIDQQK2IE======");
        boolean boolean33 = base32_15.isInAlphabet("LJIDQQK2IE=3D=3D=3D=3D=3D=3D");
        org.apache.commons.codec.net.URLCodec uRLCodec34 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec36 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str38 = quotedPrintableCodec36.decode("");
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray40);
        byte[] byteArray42 = quotedPrintableCodec36.encode(byteArray41);
        byte[] byteArray43 = uRLCodec34.encode(byteArray42);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray42);
        byte[] byteArray45 = base32_15.decode(byteArray44);
        byte[] byteArray48 = base32_2.encode(byteArray45, 76, 0);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray48);
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray49);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray50, false, false);
        org.apache.commons.codec.binary.Base64 base64_54 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray50);
        boolean boolean55 = base64_54.isUrlSafe();
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy16 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy16.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy17 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy17.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "LJIDQQK2IE======" + "'", str29, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
    }

    @Test
    public void test14741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14741");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("JTNB", false);
    }

    @Test
    public void test14742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14742");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray1);
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder4 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray10 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder4.setDecodeTable(byteArray10);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10, false);
        byte[] byteArray14 = uRLCodec3.decode(byteArray10);
        java.lang.String str16 = uRLCodec3.encode("hi!");
        java.lang.String str17 = uRLCodec3.getDefaultCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec20 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str22 = quotedPrintableCodec20.decode("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray24);
        byte[] byteArray26 = quotedPrintableCodec20.encode(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray26);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray27);
        byte[] byteArray29 = uRLCodec3.encode(byteArray27);
        byte[] byteArray30 = null;
        byte[] byteArray31 = uRLCodec3.decode(byteArray30);
        org.apache.commons.codec.binary.Base64.Builder builder32 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray38 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder39 = builder32.setDecodeTable(byteArray38);
        org.apache.commons.codec.binary.Base64.Builder builder41 = builder39.setLineLength((int) (byte) 10);
        org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy44 = base32_43.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder41.setDecodingPolicy(codecPolicy44);
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder41.setLineLength((int) '#');
        org.apache.commons.codec.binary.Base64.Builder builder49 = builder41.setPadding((byte) 0);
        org.apache.commons.codec.net.URLCodec uRLCodec50 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.binary.Base64.Builder builder51 = new org.apache.commons.codec.binary.Base64.Builder();
        byte[] byteArray57 = new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 };
        org.apache.commons.codec.binary.Base64.Builder builder58 = builder51.setDecodeTable(byteArray57);
        java.lang.String str60 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray57, false);
        byte[] byteArray61 = uRLCodec50.decode(byteArray57);
        java.lang.String str63 = uRLCodec50.encode("hi!");
        byte[] byteArray64 = null;
        byte[] byteArray65 = uRLCodec50.encode(byteArray64);
        java.lang.String str67 = uRLCodec50.decode("36343031303036343031");
        java.lang.String str69 = uRLCodec50.decode("LJAUKQK2IFCT2DIK");
        java.lang.String str71 = uRLCodec50.decode("2");
        org.apache.commons.codec.binary.Base32 base32_73 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.CodecPolicy codecPolicy74 = base32_73.getCodecPolicy();
        org.apache.commons.codec.CodecPolicy codecPolicy75 = base32_73.getCodecPolicy();
        byte[] byteArray77 = base32_73.decode("6401006401");
        java.util.BitSet bitSet78 = null;
        byte[] byteArray83 = new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 };
        byte[] byteArray84 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray83);
        byte[] byteArray85 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet78, byteArray83);
        byte[] byteArray86 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray83);
        java.lang.String str87 = base32_73.encodeAsString(byteArray86);
        byte[] byteArray88 = uRLCodec50.decode(byteArray86);
        org.apache.commons.codec.binary.Base64.Builder builder89 = builder41.setDecodeTable(byteArray86);
        byte[] byteArray90 = uRLCodec3.encode(byteArray86);
        long long91 = base32_2.getEncodedLength(byteArray86);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "6401006401" + "'", str13, "6401006401");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "hi%21" + "'", str16, "hi%21");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "UTF-8" + "'", str17, "UTF-8");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "" + "'", str22, "");
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNull(byteArray31);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertTrue("'" + codecPolicy44 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy44.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "6401006401" + "'", str60, "6401006401");
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 100, (byte) 1, (byte) 0, (byte) 100, (byte) 1 });
        org.junit.Assert.assertEquals("'" + str63 + "' != '" + "hi%21" + "'", str63, "hi%21");
        org.junit.Assert.assertNull(byteArray65);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "36343031303036343031" + "'", str67, "36343031303036343031");
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "LJAUKQK2IFCT2DIK" + "'", str69, "LJAUKQK2IFCT2DIK");
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "2" + "'", str71, "2");
        org.junit.Assert.assertTrue("'" + codecPolicy74 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy74.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy75 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy75.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] { (byte) -9, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] { (byte) 100, (byte) -1, (byte) 0, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray84);
        org.junit.Assert.assertArrayEquals(byteArray84, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray85);
        org.junit.Assert.assertArrayEquals(byteArray85, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 37, (byte) 48, (byte) 48, (byte) 100 });
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "LJIDQQK2IE======" + "'", str87, "LJIDQQK2IE======");
        org.junit.Assert.assertNotNull(byteArray88);
        org.junit.Assert.assertArrayEquals(byteArray88, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertNotNull(builder89);
        org.junit.Assert.assertNotNull(byteArray90);
        org.junit.Assert.assertArrayEquals(byteArray90, new byte[] { (byte) 90, (byte) 80, (byte) 56, (byte) 65, (byte) 90, (byte) 65 });
        org.junit.Assert.assertTrue("'" + long91 + "' != '" + 16L + "'", long91 == 16L);
    }

    @Test
    public void test14743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14743");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("F326");
    }

    @Test
    public void test14744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14744");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("ZP8AZA");
        java.lang.String str4 = metaphone0.metaphone("SPS");
        java.lang.String str6 = metaphone0.encode("");
        java.lang.String str8 = metaphone0.metaphone("ZAEAZAE=");
        int int9 = metaphone0.getMaxCodeLen();
        int int10 = metaphone0.getMaxCodeLen();
        java.lang.String str12 = metaphone0.metaphone("C130");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "SPS" + "'", str2, "SPS");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "SPS" + "'", str4, "SPS");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "SS" + "'", str8, "SS");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "K" + "'", str12, "K");
    }

    @Test
    public void test14745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest29.test14745");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("2");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("ZP8AZA==");
        boolean boolean7 = colognePhonetic0.isEncodeEqual("S000", "");
        java.lang.String str9 = colognePhonetic0.encode("UTF");
        java.lang.String str11 = colognePhonetic0.encode("");
        java.lang.String str13 = colognePhonetic0.encode("648");
        java.lang.String str15 = colognePhonetic0.encode("ZCUzRDAxJTNEMDBkJTNEMDE=3D");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "818" + "'", str4, "818");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "023" + "'", str9, "023");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "8724826214262" + "'", str15, "8724826214262");
    }
}
