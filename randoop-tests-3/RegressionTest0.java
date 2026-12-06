import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

    public static boolean debug = false;

    @Test
    public void test00001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00001");
        java.lang.String str0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_MAPPING_STRING;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "01230120022455012623010202" + "'", str0, "01230120022455012623010202");
    }

    @Test
    public void test00002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00002");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00003");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray2 = org.apache.commons.codec.binary.Hex.encodeHex(byteBuffer0, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00004");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec0.encode("01230120022455012623010202", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00005");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj2 = uRLCodec0.decode((java.lang.Object) 100.0d);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type java.lang.Double cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00006");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00007");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec0.decode("01230120022455012623010202", "01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 01230120022455012623010202");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00008");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray1 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00009");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec0.decode("", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00010");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray1, true);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00011");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Class<?> wildcardClass4 = uRLCodec0.getClass();
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test00012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00012");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.codec.binary.Hex.encodeHexString(byteBuffer0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00013");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = uRLCodec0.encode("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
    }

    @Test
    public void test00014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00014");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00015");
        char char0 = org.apache.commons.codec.language.Soundex.SILENT_MARKER;
        org.junit.Assert.assertTrue("'" + char0 + "' != '" + '-' + "'", char0 == '-');
    }

    @Test
    public void test00016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00016");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.encode("", charset4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00017");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.decode("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00018");
        java.lang.String str0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET_NAME;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "UTF-8" + "'", str0, "UTF-8");
    }

    @Test
    public void test00019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00019");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00020");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00021");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("hi!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hi!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00022");
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray4, false);
        org.apache.commons.codec.binary.Base32.Builder builder8 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_9 = builder8.get();
        byte[] byteArray10 = null;
        byte[] byteArray11 = base32_9.decode(byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy12 = base32_9.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64(10, byteArray4, true, codecPolicy12);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_16 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray4, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base32_9);
        org.junit.Assert.assertNull(byteArray11);
        org.junit.Assert.assertTrue("'" + codecPolicy12 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy12.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00023");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("01230120022455012623010202");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00024");
        char[] charArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex(charArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"[C.clone()\" because \"mapping\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00025");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.Object obj2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = hex1.decode(obj2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00026");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = uRLCodec0.encode("", "01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 01230120022455012623010202");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
    }

    @Test
    public void test00027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00027");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("BUFA====");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: BUFA====");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00028");
        byte[] byteArray3 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, false, true);
        char[] charArray7 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Hex.decodeHex(charArray7);
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, (int) (short) 1, (int) (byte) 100, true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 3 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
    }

    @Test
    public void test00029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00029");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        byte[] byteArray6 = uRLCodec3.decode(byteArray4);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = null;
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(0, byteArray6, false, codecPolicy8);
        byte[] byteArray11 = base64_9.decode("01230120022455012623010202");
        byte[] byteArray13 = base64_9.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setDecodeTable(byteArray13);
        java.lang.Class<?> wildcardClass15 = builder14.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test00030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00030");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, 0, (int) ' ', false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00031");
        int int0 = org.apache.commons.codec.binary.BaseNCodec.PEM_CHUNK_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 64 + "'", int0 == 64);
    }

    @Test
    public void test00032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00032");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray2 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray1);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00033");
        org.apache.commons.codec.binary.Base32 base32_0 = new org.apache.commons.codec.binary.Base32();
        java.lang.Object obj1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj2 = base32_0.decode(obj1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00034");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00035");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.decode("000100");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00036");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec2.encode("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00037");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = null;
        org.apache.commons.codec.binary.Hex hex4 = new org.apache.commons.codec.binary.Hex(charset3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = quotedPrintableCodec2.decode((java.lang.Object) hex4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Hex cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00038");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00039");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        org.junit.Assert.assertNotNull(soundex0);
    }

    @Test
    public void test00040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00040");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.encode("", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00041");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray1, false);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00042");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec2.decode("A000");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00043");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray2 = org.apache.commons.codec.binary.Hex.encodeHex(byteBuffer0, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00044");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec2.decode("13", charset7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00045");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.ByteBuffer byteBuffer2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex1.encode(byteBuffer2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00046");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.codec.binary.Hex.encodeHexString(byteBuffer0, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00047");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec2.decode("\ufffd\ufffd\ufffd", charset7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00048");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("BUFA====");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00049");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, false, 100);
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00050");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 1, (byte) -1, (byte) 10, (byte) 10 };
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder7 = builder0.setEncodeTable(byteArray6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 1, (byte) -1, (byte) 10, (byte) 10 });
    }

    @Test
    public void test00051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00051");
        char[] charArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00052");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = quotedPrintableCodec1.encode("");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00053");
        int int0 = org.apache.commons.codec.binary.BaseNCodec.MIME_CHUNK_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 76 + "'", int0 == 76);
    }

    @Test
    public void test00054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00054");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.encode("UTF-8", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test00055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00055");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("000100");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 000100");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00056");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00057");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.decode("000100");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00058");
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_6 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray2, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
    }

    @Test
    public void test00059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00059");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder27 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_28 = builder27.get();
        org.apache.commons.codec.net.URLCodec uRLCodec29 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray30 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray31 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray30);
        byte[] byteArray32 = uRLCodec29.decode(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder27.setDecodeTable(byteArray30);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj34 = quotedPrintableCodec2.encode((java.lang.Object) builder27);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base32$Builder cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(base32_28);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder33);
    }

    @Test
    public void test00060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00060");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec2.decode("hi!", charset7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00061");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray1);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00062");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00063");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        int int7 = soundex2.difference("", "hi!");
        java.lang.Object obj8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj9 = soundex2.encode(obj8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test00064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00064");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setEncodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder0.setLineLength(1);
        byte[] byteArray8 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setEncodeTable(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
    }

    @Test
    public void test00065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00065");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet6 = null;
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray9);
        byte[] byteArray13 = base64_5.decode(byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder14 = builder4.setEncodeTable(byteArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
    }

    @Test
    public void test00066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00066");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        java.lang.Class<?> wildcardClass10 = byteArray4.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test00067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00067");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec2.decode("QUFFQQ==");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00068");
        char[] charArray4 = new char[] { 'a', '4', '-', '-' };
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.codec.binary.Hex.decodeHex(charArray4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x2D at index 2.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray4);
        org.junit.Assert.assertArrayEquals(charArray4, new char[] { 'a', '4', '-', '-' });
    }

    @Test
    public void test00069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00069");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        byte[] byteArray3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex1.encode(byteArray3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00070");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.decode("13", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
    }

    @Test
    public void test00071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00071");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("BUFA====");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: BUFA====");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00072");
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray5, false, codecPolicy7);
        byte[] byteArray10 = base64_8.decode("01230120022455012623010202");
        byte[] byteArray12 = base64_8.decode("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray12);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        org.apache.commons.codec.binary.Base32.Builder builder27 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_28 = builder27.get();
        org.apache.commons.codec.net.URLCodec uRLCodec30 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray31 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray31);
        byte[] byteArray33 = uRLCodec30.decode(byteArray31);
        org.apache.commons.codec.CodecPolicy codecPolicy35 = null;
        org.apache.commons.codec.binary.Base64 base64_36 = new org.apache.commons.codec.binary.Base64(0, byteArray33, false, codecPolicy35);
        byte[] byteArray38 = base64_36.decode("01230120022455012623010202");
        byte[] byteArray40 = base64_36.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder27.setDecodeTable(byteArray40);
        byte[] byteArray46 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray47 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray46);
        org.apache.commons.codec.binary.Base64 base64_49 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray47, false);
        org.apache.commons.codec.binary.Base32.Builder builder51 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_52 = builder51.get();
        byte[] byteArray53 = null;
        byte[] byteArray54 = base32_52.decode(byteArray53);
        org.apache.commons.codec.CodecPolicy codecPolicy55 = base32_52.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_56 = new org.apache.commons.codec.binary.Base64(10, byteArray47, true, codecPolicy55);
        org.apache.commons.codec.binary.Base32 base32_57 = new org.apache.commons.codec.binary.Base32(0, byteArray40, false, (byte) 0, codecPolicy55);
        org.apache.commons.codec.binary.Base32 base32_58 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray23, true, (byte) 0, codecPolicy55);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_59 = new org.apache.commons.codec.binary.Base32(0, byteArray13, false, (byte) 10, codecPolicy55);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(base32_28);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(base32_52);
        org.junit.Assert.assertNull(byteArray54);
        org.junit.Assert.assertTrue("'" + codecPolicy55 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy55.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00073");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = quotedPrintableCodec2.encode("BUFA====");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00074");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.encode("000100", "A000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
    }

    @Test
    public void test00075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00075");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("01230120022455012623010202");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00076");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.encode("", "0");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
    }

    @Test
    public void test00077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00077");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray1 = org.apache.commons.codec.binary.Hex.encodeHex(byteBuffer0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00078");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex1.decode(byteArray2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"bytes\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00079");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00080");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.encode("023");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00081");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj4 = uRLCodec1.decode((java.lang.Object) base32_3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base32 cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00082");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = quotedPrintableCodec2.decode((java.lang.Object) uRLCodec7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.net.URLCodec cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00083");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        java.nio.charset.Charset charset3 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("", charset3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00084");
        char[] charArray0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray1, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00085");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00086");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = hex1.encode((java.lang.Object) (byte) -1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class java.lang.Byte cannot be cast to class [B (java.lang.Byte and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00087");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        java.lang.Class<?> wildcardClass15 = base64_4.getClass();
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test00088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00088");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        byte[] byteArray7 = uRLCodec4.decode(byteArray5);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray7, true, false);
        org.apache.commons.codec.binary.Base32.Builder builder14 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        org.apache.commons.codec.CodecPolicy codecPolicy22 = null;
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(0, byteArray20, false, codecPolicy22);
        byte[] byteArray25 = base64_23.decode("01230120022455012623010202");
        byte[] byteArray27 = base64_23.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder14.setDecodeTable(byteArray27);
        byte[] byteArray33 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray33);
        org.apache.commons.codec.binary.Base64 base64_36 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray34, false);
        org.apache.commons.codec.binary.Base32.Builder builder38 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_39 = builder38.get();
        byte[] byteArray40 = null;
        byte[] byteArray41 = base32_39.decode(byteArray40);
        org.apache.commons.codec.CodecPolicy codecPolicy42 = base32_39.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_43 = new org.apache.commons.codec.binary.Base64(10, byteArray34, true, codecPolicy42);
        org.apache.commons.codec.binary.Base32 base32_44 = new org.apache.commons.codec.binary.Base32(0, byteArray27, false, (byte) 0, codecPolicy42);
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray10, true, (byte) 0, codecPolicy42);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj46 = soundex2.encode((java.lang.Object) (byte) 0);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(base32_39);
        org.junit.Assert.assertNull(byteArray41);
        org.junit.Assert.assertTrue("'" + codecPolicy42 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy42.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00089");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        char[] charArray17 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray13, false);
        java.util.BitSet bitSet18 = null;
        java.util.BitSet bitSet19 = null;
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet19, byteArray21, false);
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray21);
        int int26 = org.apache.commons.codec.binary.Hex.decodeHex(charArray17, byteArray21, (-1));
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder27 = builder0.setEncodeTable(byteArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(charArray17);
        org.junit.Assert.assertArrayEquals(charArray17, new char[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test00090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00090");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        java.util.BitSet bitSet3 = null;
        java.util.BitSet bitSet4 = null;
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray7);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet3, byteArray7);
        java.lang.String str13 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj15 = hex1.decode((java.lang.Object) byteArray12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset2);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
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
    }

    @Test
    public void test00091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00091");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        org.apache.commons.codec.binary.Base32.Builder builder6 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_7 = builder6.get();
        byte[] byteArray8 = null;
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder6.setEncodeTable(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setPadding((byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = uRLCodec0.decode((java.lang.Object) builder11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base32$Builder cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
    }

    @Test
    public void test00092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00092");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("H000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.encode("", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "H000" + "'", str7, "H000");
    }

    @Test
    public void test00093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00093");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray2 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00094");
        java.nio.ByteBuffer byteBuffer0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.codec.binary.Hex.encodeHexString(byteBuffer0, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00095");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.decode("01230120022455012623010202", charset4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00096");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        java.lang.Object obj14 = uRLCodec0.encode((java.lang.Object) byteArray13);
        java.lang.String str16 = uRLCodec0.decode("000100");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = uRLCodec0.encode("\ufffd\ufffd\ufffd", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "000100" + "'", str16, "000100");
    }

    @Test
    public void test00097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00097");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("A000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00098");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("H000");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x48 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00099");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray16, false);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, true, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray23 = hex1.decode(byteArray22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test00100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00100");
        byte[] byteArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00101");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec2.encode("", "A000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00102");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray1);
        java.lang.Class<?> wildcardClass3 = base32_2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test00103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00103");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00104");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("H000");
        java.lang.String str4 = colognePhonetic0.encode("hi!");
        boolean boolean7 = colognePhonetic0.isEncodeEqual("01230120022455012623010202", "BUFA====");
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder8.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder8.setPadding((byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj19 = colognePhonetic0.encode((java.lang.Object) builder18);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base32$Builder.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "0" + "'", str4, "0");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test00105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00105");
        byte[] byteArray0 = null;
        java.lang.String str1 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test00106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00106");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        java.util.BitSet bitSet2 = null;
        java.util.BitSet bitSet3 = null;
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray5, false);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray5);
        long long9 = base64_1.getEncodedLength(byteArray5);
        boolean boolean10 = base64_1.isStrictDecoding();
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test00107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00107");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, true, (int) (short) 0);
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00108");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.encode("13", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00109");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00110");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray4);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray4);
        byte[] byteArray9 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray4);
        java.lang.Class<?> wildcardClass10 = byteArray4.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test00111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00111");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray5, false);
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray5, false);
        byte[] byteArray12 = base64_1.encode(byteArray5, (int) (short) 10, 0);
        java.util.BitSet bitSet13 = null;
        org.apache.commons.codec.binary.Base32.Builder builder14 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        org.apache.commons.codec.CodecPolicy codecPolicy22 = null;
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(0, byteArray20, false, codecPolicy22);
        byte[] byteArray25 = base64_23.decode("01230120022455012623010202");
        byte[] byteArray27 = base64_23.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder14.setDecodeTable(byteArray27);
        byte[] byteArray30 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray27, false);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, true, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj34 = base64_1.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
    }

    @Test
    public void test00112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00112");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray0, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00113");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        org.apache.commons.codec.binary.Base64.Builder builder3 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat4 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder3.setDecodeTableFormat(decodeTableFormat4);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat6 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder5.setDecodeTableFormat(decodeTableFormat6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = hex1.decode((java.lang.Object) decodeTableFormat6);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class org.apache.commons.codec.binary.Base64$DecodeTableFormat cannot be cast to class [C (org.apache.commons.codec.binary.Base64$DecodeTableFormat is in unnamed module of loader 'app'; [C is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertTrue("'" + decodeTableFormat4 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat4.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertTrue("'" + decodeTableFormat6 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat6.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test00114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00114");
        byte[] byteArray1 = null;
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray7, false);
        org.apache.commons.codec.binary.Base32.Builder builder11 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_12 = builder11.get();
        byte[] byteArray13 = null;
        byte[] byteArray14 = base32_12.decode(byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = base32_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(10, byteArray7, true, codecPolicy15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray1, true, (byte) 0, codecPolicy15);
        org.apache.commons.codec.binary.Base32.Builder builder19 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray23 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder19.setDecodeTable(byteArray23);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray23);
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray28);
        byte[] byteArray32 = base32_17.encode(byteArray28, (int) (byte) 100, (int) (short) 0);
        java.nio.charset.Charset charset33 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str38 = quotedPrintableCodec35.encode("", "UTF-8");
        java.nio.charset.Charset charset39 = quotedPrintableCodec35.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj40 = base32_17.encode((java.lang.Object) quotedPrintableCodec35);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(base32_12);
        org.junit.Assert.assertNull(byteArray14);
        org.junit.Assert.assertTrue("'" + codecPolicy15 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy15.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNull(charset39);
    }

    @Test
    public void test00115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00115");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("hi%21");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy17 = base64_16.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(1, byteArray2, false, (byte) 10, codecPolicy17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -122, (byte) 45, (byte) -75 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy17 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy17.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00116");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local1>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00117");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("04", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00118");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        byte[] byteArray5 = null;
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray11, false);
        org.apache.commons.codec.binary.Base32.Builder builder15 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_16 = builder15.get();
        byte[] byteArray17 = null;
        byte[] byteArray18 = base32_16.decode(byteArray17);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base32_16.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(10, byteArray11, true, codecPolicy19);
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray5, true, (byte) 0, codecPolicy19);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj22 = quotedPrintableCodec2.decode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type java.lang.Boolean cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(base32_16);
        org.junit.Assert.assertNull(byteArray18);
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00119");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.ByteBuffer byteBuffer1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = hex0.encode(byteBuffer1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00120");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray4);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec1.decode(byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = quotedPrintableCodec1.decode("hi%21");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
    }

    @Test
    public void test00121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00121");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1, false);
        java.nio.charset.Charset charset5 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec3.decode("000100", charset5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
    }

    @Test
    public void test00122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00122");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_17 = builder16.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test00123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00123");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "13");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("BUFA====", "BUFA====");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("13");
        java.lang.String str10 = colognePhonetic0.colognePhonetic("13");
        java.lang.String str12 = colognePhonetic0.encode("01230120022455012623010202");
        java.lang.String str14 = colognePhonetic0.colognePhonetic("H000");
        java.lang.Object obj15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = colognePhonetic0.encode(obj15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test00124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00124");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        java.lang.Object obj14 = uRLCodec0.encode((java.lang.Object) byteArray13);
        java.lang.String str16 = uRLCodec0.decode("000100");
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = uRLCodec0.encode((java.lang.Object) '-');
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Character cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(obj14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "000100" + "'", str16, "000100");
    }

    @Test
    public void test00125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00125");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, (int) (byte) 100, 32, true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00126");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00127");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_7 = builder6.get();
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64(0, byteArray12, false, codecPolicy14);
        byte[] byteArray17 = base64_15.decode("01230120022455012623010202");
        byte[] byteArray19 = base64_15.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder6.setDecodeTable(byteArray19);
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray19, false);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder25 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_26 = builder25.get();
        byte[] byteArray27 = null;
        byte[] byteArray28 = base32_26.decode(byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_26.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray19, false, codecPolicy29);
        byte[] byteArray32 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray32);
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray33, false);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray33);
        byte[] byteArray37 = base64_30.encode(byteArray33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = metaphone0.encode((java.lang.Object) byteArray37);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(base32_26);
        org.junit.Assert.assertNull(byteArray28);
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
    }

    @Test
    public void test00128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00128");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00129");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder13 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat14 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodeTableFormat(decodeTableFormat14);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        org.apache.commons.codec.CodecPolicy codecPolicy22 = null;
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(0, byteArray20, false, codecPolicy22);
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder13.setLineSeparator(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder25 = builder12.setEncodeTable(byteArray20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertTrue("'" + decodeTableFormat14 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat14.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder24);
    }

    @Test
    public void test00130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00130");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = uRLCodec1.decode(byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        byte[] byteArray9 = base64_7.decode("01230120022455012623010202");
        boolean boolean10 = base64_7.isStrictDecoding();
        boolean boolean12 = base64_7.isInAlphabet("");
        java.lang.Object obj13 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj14 = base64_7.decode(obj13);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test00131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00131");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray0, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00132");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.decode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: A000");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00133");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", false);
        // The following exception was thrown during execution in test generation
        try {
            int int5 = soundex2.difference("", "hi%21");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00134");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.decode("H000");
        java.lang.Object obj10 = null;
        java.lang.Object obj11 = uRLCodec0.decode(obj10);
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec0.encode(obj12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = uRLCodec0.encode("", "13");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 13");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "H000" + "'", str9, "H000");
        org.junit.Assert.assertNull(obj11);
        org.junit.Assert.assertNull(obj13);
    }

    @Test
    public void test00135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00135");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("13");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.encode(obj2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = uRLCodec1.decode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: 13");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
    }

    @Test
    public void test00136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00136");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray18 = base32_2.encode(byteArray16);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray22 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, (int) (short) 1, (int) ' ', true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
    }

    @Test
    public void test00137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00137");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str32 = quotedPrintableCodec2.encode("QUFFQQ==");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
    }

    @Test
    public void test00138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00138");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        soundex1.setMaxLength(100);
        int int4 = soundex1.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            int int7 = soundex1.difference("", "H000");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
    }

    @Test
    public void test00139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00139");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("AAEA");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: AAEA");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00140");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.encode("\ufffd\ufffd\ufffd", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00141");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        java.lang.String str5 = metaphone0.metaphone("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        java.lang.Object obj6 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj7 = metaphone0.encode(obj6);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "AKFB" + "'", str5, "AKFB");
    }

    @Test
    public void test00142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00142");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder1.setDecodeTable(byteArray5);
        byte[] byteArray10 = hex0.encode(byteArray5);
        java.nio.ByteBuffer byteBuffer11 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray12 = hex0.decode(byteBuffer11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00143");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (short) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true);
        byte[] byteArray11 = base32_1.encode(byteArray10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray10);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray10);
        byte[] byteArray14 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int16 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13, byteArray14, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"out\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 73, (byte) 82, (byte) 73, (byte) 87, (byte) 54, (byte) 80, (byte) 73, (byte) 78, (byte) 66, (byte) 73, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '4', '4', '5', '1', '6', 'f', '3', 'd', '0', 'd', '0', 'a' });
    }

    @Test
    public void test00144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00144");
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder2 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder2.setDecodeTable(byteArray6);
        byte[] byteArray11 = hex1.encode(byteArray6);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [000100]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00145");
        byte[] byteArray3 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, false, true);
        char[] charArray7 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3);
        char[] charArray9 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, false, false, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (4) than the specified maximum size of 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(charArray9);
        org.junit.Assert.assertArrayEquals(charArray9, new char[] { '0', '0', '0', '1', '0', '0' });
    }

    @Test
    public void test00146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00146");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setLineLength((int) (byte) -1);
        java.util.BitSet bitSet7 = null;
        java.util.BitSet bitSet8 = null;
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray10, false);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder14 = builder6.setEncodeTable(byteArray10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
    }

    @Test
    public void test00147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00147");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setLineLength((int) (byte) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray8 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        byte[] byteArray10 = uRLCodec7.decode(byteArray8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder12 = builder4.setEncodeTable(byteArray11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
    }

    @Test
    public void test00148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00148");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset7 = hex6.getCharset();
        java.lang.String str8 = quotedPrintableCodec1.decode("13", charset7);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec14 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray15 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray15);
        byte[] byteArray17 = uRLCodec14.decode(byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(0, byteArray17, false, codecPolicy19);
        byte[] byteArray22 = base64_20.decode("01230120022455012623010202");
        java.lang.Object obj23 = uRLCodec9.encode((java.lang.Object) byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj24 = quotedPrintableCodec1.encode((java.lang.Object) uRLCodec9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.net.URLCodec cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "13" + "'", str8, "13");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(obj23);
    }

    @Test
    public void test00149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00149");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        java.nio.charset.Charset charset3 = hex1.getCharset();
        java.nio.ByteBuffer byteBuffer4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex1.decode(byteBuffer4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00150");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.binary.Base32 base32_2 = builder0.get();
        boolean boolean4 = base32_2.isInAlphabet("");
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(base32_2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test00151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00151");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset7 = hex6.getCharset();
        java.lang.String str8 = quotedPrintableCodec1.decode("13", charset7);
        org.apache.commons.codec.binary.Hex hex9 = new org.apache.commons.codec.binary.Hex(charset7);
        java.nio.ByteBuffer byteBuffer10 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = hex9.encode(byteBuffer10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "13" + "'", str8, "13");
    }

    @Test
    public void test00152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00152");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder1.setDecodeTable(byteArray5);
        byte[] byteArray10 = hex0.encode(byteArray5);
        java.nio.ByteBuffer byteBuffer11 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray12 = hex0.encode(byteBuffer11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00153");
        java.math.BigInteger bigInteger0 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: bigInteger");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00154");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00155");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        byte[] byteArray16 = base64_14.decode("01230120022455012623010202");
        byte[] byteArray18 = base64_14.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder5.setDecodeTable(byteArray18);
        byte[] byteArray24 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray25, false);
        org.apache.commons.codec.binary.Base32.Builder builder29 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_30 = builder29.get();
        byte[] byteArray31 = null;
        byte[] byteArray32 = base32_30.decode(byteArray31);
        org.apache.commons.codec.CodecPolicy codecPolicy33 = base32_30.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64(10, byteArray25, true, codecPolicy33);
        org.apache.commons.codec.binary.Base32 base32_35 = new org.apache.commons.codec.binary.Base32(0, byteArray18, false, (byte) 0, codecPolicy33);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32(0, byteArray1, true, (byte) 10, codecPolicy33);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(base32_30);
        org.junit.Assert.assertNull(byteArray32);
        org.junit.Assert.assertTrue("'" + codecPolicy33 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy33.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00156");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        byte[] byteArray4 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray10, false);
        org.apache.commons.codec.binary.Base32.Builder builder14 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        byte[] byteArray16 = null;
        byte[] byteArray17 = base32_15.decode(byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy18 = base32_15.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64(10, byteArray10, true, codecPolicy18);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) '#', byteArray4, false, (byte) 0, codecPolicy18);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj21 = hex1.encode((java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class java.lang.Boolean cannot be cast to class [B (java.lang.Boolean and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNull(byteArray17);
        org.junit.Assert.assertTrue("'" + codecPolicy18 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy18.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00157");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        byte[] byteArray6 = uRLCodec3.decode(byteArray4);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, true, false);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray9);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray10, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray13 = hex0.decode(byteArray12);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x3D at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00158");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.decode("H000");
        java.lang.Object obj10 = null;
        java.lang.Object obj11 = uRLCodec0.decode(obj10);
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec0.encode(obj12);
        java.lang.String str14 = uRLCodec0.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = uRLCodec0.encode("", "023");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 023");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "H000" + "'", str9, "H000");
        org.junit.Assert.assertNull(obj11);
        org.junit.Assert.assertNull(obj13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "UTF-8" + "'", str14, "UTF-8");
    }

    @Test
    public void test00159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00159");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.binary.Base32 base32_2 = builder0.get();
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        byte[] byteArray5 = null;
        byte[] byteArray6 = base32_4.decode(byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = base32_4.getCodecPolicy();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray12);
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64(0, byteArray12);
        boolean boolean19 = base32_4.isInAlphabet(byteArray12, false);
        org.apache.commons.codec.net.URLCodec uRLCodec21 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray22 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        byte[] byteArray24 = uRLCodec21.decode(byteArray22);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64(0, byteArray24, false, codecPolicy26);
        byte[] byteArray29 = base64_27.decode("01230120022455012623010202");
        byte[] byteArray31 = base64_27.decode("");
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray31);
        boolean boolean33 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray32);
        boolean boolean35 = base32_4.isInAlphabet(byteArray32, true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder36 = builder0.setEncodeTable(byteArray32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(base32_2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertTrue("'" + codecPolicy7 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy7.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
    }

    @Test
    public void test00160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00160");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        byte[] byteArray15 = base64_4.encode(byteArray8);
        byte[] byteArray22 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray22, false, true);
        char[] charArray26 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, 32, (int) (byte) 10, false, charArray26, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertArrayEquals(charArray26, new char[] { '0', '0', '0', '1', '0', '0' });
    }

    @Test
    public void test00161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00161");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = quotedPrintableCodec2.decode("UTF-8");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00162");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00163");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setEncodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setHexDecodeTable(false);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder7.setLineSeparator(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setLineLength(10);
        org.apache.commons.codec.net.URLCodec uRLCodec14 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray15 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray15);
        byte[] byteArray17 = uRLCodec14.decode(byteArray15);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17, true, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder21 = builder11.setEncodeTable(byteArray20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00164");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec1.encode("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00165");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray6);
        byte[] byteArray9 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        org.apache.commons.codec.net.URLCodec uRLCodec13 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray14 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray14);
        byte[] byteArray16 = uRLCodec13.decode(byteArray14);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, true, false);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, true);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray16);
        byte[] byteArray23 = base64_12.encode(byteArray16);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray23);
        byte[] byteArray25 = base32_7.encode(byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj26 = uRLCodec0.decode((java.lang.Object) base32_7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base32 cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 73, (byte) 82, (byte) 73, (byte) 87, (byte) 54, (byte) 80, (byte) 73, (byte) 61 });
    }

    @Test
    public void test00166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00166");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local1>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00167");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("hi!", true);
        java.nio.charset.Charset charset3 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3, false);
        java.lang.String str8 = quotedPrintableCodec5.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        byte[] byteArray19 = quotedPrintableCodec5.encode(byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = soundex2.encode((java.lang.Object) byteArray19);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00168");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        char[] charArray21 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray17, false);
        org.apache.commons.codec.binary.Base32.Builder builder24 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray28 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray28, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder24.setDecodeTable(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray33);
        char[] charArray38 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray33, 0, (int) (short) 0, false, charArray38, 10);
        org.apache.commons.codec.binary.Base32 base32_42 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray33, true);
        int int44 = org.apache.commons.codec.binary.Hex.decodeHex(charArray21, byteArray33, 0);
        byte[] byteArray45 = org.apache.commons.codec.binary.Hex.decodeHex(charArray21);
        byte[] byteArray46 = base64_4.encode(byteArray45);
        java.lang.Object obj47 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj48 = base64_4.encode(obj47);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new char[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
    }

    @Test
    public void test00169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00169");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex1.encode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset2);
    }

    @Test
    public void test00170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00170");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("U310");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00171");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("hi!", true);
        // The following exception was thrown during execution in test generation
        try {
            int int5 = soundex2.difference("H", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00172");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        java.util.BitSet bitSet7 = null;
        java.util.BitSet bitSet8 = null;
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray10, false);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray10);
        int int15 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray10, (-1));
        org.apache.commons.codec.language.Soundex soundex16 = new org.apache.commons.codec.language.Soundex(charArray6);
        int int17 = soundex16.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = soundex16.soundex("AKFB");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: A (index=0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test00173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00173");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi%2521");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00174");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec2.decode(obj8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = quotedPrintableCodec2.encode("023", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNull(obj9);
    }

    @Test
    public void test00175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00175");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("UTF-8");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00176");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat3 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setDecodeTableFormat(decodeTableFormat3);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setLineLength(3);
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder4.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base32.Builder builder9 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_10 = builder9.get();
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder9.setEncodeTable(byteArray11);
        byte[] byteArray13 = null;
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder9.setEncodeTable(byteArray13);
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder17 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray21 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray21, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder17.setDecodeTable(byteArray21);
        byte[] byteArray26 = hex16.encode(byteArray21);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray21);
        byte[] byteArray30 = base32_15.encode(byteArray27, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder4.setDecodeTable(byteArray27);
        byte[] byteArray35 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35, false, true);
        char[] charArray39 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray35);
        byte[] byteArray40 = org.apache.commons.codec.binary.Hex.decodeHex(charArray39);
        byte[] byteArray41 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray40);
        java.lang.String str42 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray40);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray40);
        byte[] byteArray44 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray40);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder45 = builder31.setEncodeTable(byteArray44);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + decodeTableFormat3 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat3.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(base32_10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray39);
        org.junit.Assert.assertArrayEquals(charArray39, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "000100" + "'", str42, "000100");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
    }

    @Test
    public void test00177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00177");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.encode("AKFB");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00178");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        byte[] byteArray7 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int9 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray7, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"out\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
    }

    @Test
    public void test00179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00179");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = quotedPrintableCodec2.encode("UTF-8", "AAEA");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAEA");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
    }

    @Test
    public void test00180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00180");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4);
        byte[] byteArray9 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8);
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray9, true);
        org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray18 = new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 };
        boolean boolean20 = base64_13.isInAlphabet(byteArray18, true);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray23 = base32_11.encode(byteArray18, (int) '#', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 35 out of bounds for length 4");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test00181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00181");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str1 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00182");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00183");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (short) 0, (int) 'a', false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00184");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec2.encode("hi%21");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00185");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex1.decode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00186");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        byte[] byteArray7 = uRLCodec4.decode(byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(0, byteArray7, false, codecPolicy9);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder0.setLineSeparator(byteArray7);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, true, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder18 = builder0.setEncodeTable(byteArray17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test00187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00187");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00188");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        byte[] byteArray14 = base64_4.encode(byteArray8, 0, 1);
        org.apache.commons.codec.binary.Hex hex15 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset16 = hex15.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj17 = base64_4.encode((java.lang.Object) hex15);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(charset16);
    }

    @Test
    public void test00189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00189");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.decode("", "44513d3d");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 44513d3d");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00190");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00191");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.decode("hi!");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: A000");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00192");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00193");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (byte) -1);
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long3 = base64_1.getEncodedLength(byteArray2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"array\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00194");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        byte[] byteArray16 = base64_14.decode("01230120022455012623010202");
        byte[] byteArray18 = base64_14.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder5.setDecodeTable(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray18, false);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray21, false);
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32(32, byteArray21, false, (byte) 0);
        byte[] byteArray27 = uRLCodec1.decode(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = uRLCodec1.encode("H", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
    }

    @Test
    public void test00195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00195");
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray16, false);
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(64, byteArray19);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32(64, byteArray19, false, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
    }

    @Test
    public void test00196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00196");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("", "000100");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 000100");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00197");
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32(1, byteArray4, false, (byte) 100, codecPolicy7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00198");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset33 = hex32.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str36 = quotedPrintableCodec2.encode("H000", charset33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str38 = quotedPrintableCodec2.decode("hi%21");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "H000" + "'", str36, "H000");
    }

    @Test
    public void test00199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00199");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        soundex1.setMaxLength(100);
        int int4 = soundex1.getMaxLength();
        int int5 = soundex1.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = soundex1.soundex("AAEA");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: A (index=0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 100 + "'", int4 == 100);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test00200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00200");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic4 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean7 = colognePhonetic4.isEncodeEqual("", "13");
        boolean boolean10 = colognePhonetic4.isEncodeEqual("A000", "");
        java.lang.Object obj11 = metaphone0.encode((java.lang.Object) "");
        org.apache.commons.codec.binary.Base64.Builder builder12 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder14 = builder12.setPadding((byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj15 = metaphone0.encode((java.lang.Object) (byte) 0);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + obj11 + "' != '" + "" + "'", obj11, "");
        org.junit.Assert.assertNotNull(builder14);
    }

    @Test
    public void test00201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00201");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00202");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setEncodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder8.setDecodeTable(byteArray12);
        byte[] byteArray17 = hex7.encode(byteArray12);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        byte[] byteArray21 = base32_6.encode(byteArray18, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base32.Builder builder22 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray26 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray26, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder22.setDecodeTable(byteArray26);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder22.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder34 = builder22.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder22.setLineLength(10);
        byte[] byteArray40 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray40, false, true);
        char[] charArray44 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray40);
        byte[] byteArray45 = org.apache.commons.codec.binary.Hex.decodeHex(charArray44);
        byte[] byteArray46 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray45);
        java.lang.String str47 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray45);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray45);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder36.setLineSeparator(byteArray48);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj50 = base32_6.decode((java.lang.Object) builder49);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray44);
        org.junit.Assert.assertArrayEquals(charArray44, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "000100" + "'", str47, "000100");
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder49);
    }

    @Test
    public void test00203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00203");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("A000");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: A000");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00204");
        char[] charArray0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray1, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00205");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("U310");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00206");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("hi!", true);
        java.lang.Object obj3 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj4 = soundex2.encode(obj3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00207");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("AKFB");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x4B at index 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00208");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        java.lang.Object obj14 = uRLCodec0.encode((java.lang.Object) byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = uRLCodec0.encode((java.lang.Object) 64);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Integer cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(obj14);
    }

    @Test
    public void test00209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00209");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        char[] charArray10 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray6);
        java.math.BigInteger bigInteger11 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = quotedPrintableCodec2.encode((java.lang.Object) bigInteger11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.math.BigInteger cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(bigInteger11);
    }

    @Test
    public void test00210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00210");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec2.decode(obj8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNull(obj9);
    }

    @Test
    public void test00211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00211");
        org.apache.commons.codec.binary.Base64.Builder builder1 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64 base64_2 = builder1.get();
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        char[] charArray10 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Hex.decodeHex(charArray10);
        boolean boolean13 = base64_2.isInAlphabet(byteArray11, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_16 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray11, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(base64_2);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test00212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00212");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.metaphone("");
        org.apache.commons.codec.language.Metaphone metaphone3 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean6 = metaphone3.isMetaphoneEqual("000100", "01230120022455012623010202");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic7 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean10 = colognePhonetic7.isEncodeEqual("", "13");
        boolean boolean13 = colognePhonetic7.isEncodeEqual("A000", "");
        java.lang.Object obj14 = metaphone3.encode((java.lang.Object) "");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj15 = metaphone0.encode((java.lang.Object) metaphone3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + obj14 + "' != '" + "" + "'", obj14, "");
    }

    @Test
    public void test00213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00213");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = uRLCodec0.decode(obj8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = uRLCodec0.encode("5246467650513d3d", "BUFA====");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: BUFA====");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertNull(obj9);
    }

    @Test
    public void test00214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00214");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00215");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder22 = builder14.setEncodeTable(byteArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test00216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00216");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setLineLength(0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_21 = builder20.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
    }

    @Test
    public void test00217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00217");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("TOPA====");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00218");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray14);
        java.lang.String str16 = base32_5.encodeAsString(byteArray15);
        java.lang.Object obj17 = colognePhonetic0.encode((java.lang.Object) str16);
        java.lang.String str19 = colognePhonetic0.encode("44513d3d");
        java.lang.Object obj20 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj21 = colognePhonetic0.encode(obj20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "1) test00218(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str16 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str16, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertEquals("'" + obj17 + "' != '" + "04" + "'", obj17, "04");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "2" + "'", str19, "2");
    }

    @Test
    public void test00219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00219");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        org.apache.commons.codec.language.Soundex soundex6 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str8 = soundex6.soundex("AAEA");
        java.lang.Object obj9 = uRLCodec0.encode((java.lang.Object) "AAEA");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = uRLCodec0.encode("AAAQA%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD", "H000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: H000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertNotNull(soundex6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "A000" + "'", str8, "A000");
        org.junit.Assert.assertEquals("'" + obj9 + "' != '" + "AAEA" + "'", obj9, "AAEA");
    }

    @Test
    public void test00220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00220");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec2.encode("hi%2521", "QUFFQQ==");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: QUFFQQ==");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00221");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("H");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00222");
        org.apache.commons.codec.binary.Base64 base64_2 = new org.apache.commons.codec.binary.Base64(0);
        byte[] byteArray4 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true, false);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray11);
        byte[] byteArray18 = base64_7.encode(byteArray11);
        byte[] byteArray19 = base64_2.encode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray23);
        org.apache.commons.codec.binary.Base64 base64_26 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray24, false);
        org.apache.commons.codec.binary.Base32.Builder builder28 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_29 = builder28.get();
        byte[] byteArray30 = null;
        byte[] byteArray31 = base32_29.decode(byteArray30);
        org.apache.commons.codec.CodecPolicy codecPolicy32 = base32_29.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_33 = new org.apache.commons.codec.binary.Base64(10, byteArray24, true, codecPolicy32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64((int) ' ', byteArray19, false, codecPolicy32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [RFFvPQ==]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(base32_29);
        org.junit.Assert.assertNull(byteArray31);
        org.junit.Assert.assertTrue("'" + codecPolicy32 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy32.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00223");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray2 = hex0.decode(byteArray1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"bytes\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00224");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (short) -1);
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray16, false);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16, true, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = base32_1.decode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test00225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00225");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        byte[] byteArray16 = base64_14.decode("01230120022455012623010202");
        byte[] byteArray18 = base64_14.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder5.setDecodeTable(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray18, false);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray21, false);
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32(32, byteArray21, false, (byte) 0);
        byte[] byteArray27 = uRLCodec1.decode(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = uRLCodec1.decode("\ufffd\ufffd\ufffd");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
    }

    @Test
    public void test00226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00226");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec2.encode(obj7);
        java.nio.charset.Charset charset9 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec11 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset10);
        org.apache.commons.codec.binary.Hex hex13 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset14 = hex13.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec16 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset14, false);
        org.apache.commons.codec.binary.Hex hex17 = new org.apache.commons.codec.binary.Hex(charset14);
        java.lang.String str18 = quotedPrintableCodec11.encode("A", charset14);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj19 = quotedPrintableCodec2.decode((java.lang.Object) quotedPrintableCodec11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.net.QuotedPrintableCodec cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertNull(charset9);
        org.junit.Assert.assertNotNull(charset14);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "A" + "'", str18, "A");
    }

    @Test
    public void test00227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00227");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setPadding((byte) 0);
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(false);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray8, false);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray8, false);
        byte[] byteArray15 = base64_4.encode(byteArray8, (int) (short) 10, 0);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray15);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder0.setDecodeTable(byteArray16);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder0.setPadding((byte) 0);
        java.lang.Class<?> wildcardClass20 = builder0.getClass();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test00228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00228");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 1);
    }

    @Test
    public void test00229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00229");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        org.apache.commons.codec.binary.Base32.Builder builder8 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_9 = builder8.get();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder8.setEncodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder8.setEncodeTable(byteArray12);
        org.apache.commons.codec.binary.Base32 base32_14 = builder13.get();
        org.apache.commons.codec.net.URLCodec uRLCodec15 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray16 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray16);
        byte[] byteArray18 = uRLCodec15.decode(byteArray16);
        java.lang.String str20 = uRLCodec15.decode("01230120022455012623010202");
        java.lang.String str22 = uRLCodec15.encode("hi!");
        java.lang.String str24 = uRLCodec15.encode("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        org.apache.commons.codec.net.URLCodec uRLCodec26 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray27 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray27);
        byte[] byteArray29 = uRLCodec26.decode(byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy31 = null;
        org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64(0, byteArray29, false, codecPolicy31);
        byte[] byteArray34 = base64_32.decode("01230120022455012623010202");
        byte[] byteArray36 = base64_32.decode("");
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray36);
        byte[] byteArray38 = uRLCodec15.encode(byteArray36);
        byte[] byteArray39 = base32_14.decode(byteArray36);
        org.apache.commons.codec.binary.Base32.Builder builder41 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray45 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray45, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder41.setDecodeTable(byteArray45);
        byte[] byteArray50 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray45);
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray50);
        org.apache.commons.codec.binary.Base32 base32_54 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder55 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_56 = builder55.get();
        org.apache.commons.codec.net.URLCodec uRLCodec58 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray59 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray60 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray59);
        byte[] byteArray61 = uRLCodec58.decode(byteArray59);
        org.apache.commons.codec.CodecPolicy codecPolicy63 = null;
        org.apache.commons.codec.binary.Base64 base64_64 = new org.apache.commons.codec.binary.Base64(0, byteArray61, false, codecPolicy63);
        byte[] byteArray66 = base64_64.decode("01230120022455012623010202");
        byte[] byteArray68 = base64_64.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder69 = builder55.setDecodeTable(byteArray68);
        byte[] byteArray70 = base32_54.encode(byteArray68);
        java.lang.String str71 = base64_51.encodeToString(byteArray70);
        java.lang.String str72 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray70);
        byte[] byteArray75 = base32_14.encode(byteArray70, (int) (short) 10, (int) '#');
        byte[] byteArray76 = quotedPrintableCodec2.decode(byteArray75);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str79 = quotedPrintableCodec2.encode("AAAQA%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD", "hi%21");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi%21");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base32_9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(base32_14);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "01230120022455012623010202" + "'", str20, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi%21" + "'", str22, "hi%21");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD" + "'", str24, "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(base32_56);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "" + "'", str72, "");
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] {});
    }

    @Test
    public void test00230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00230");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.encode("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        org.apache.commons.codec.net.URLCodec uRLCodec11 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray12 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        byte[] byteArray14 = uRLCodec11.decode(byteArray12);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64(0, byteArray14, false, codecPolicy16);
        byte[] byteArray19 = base64_17.decode("01230120022455012623010202");
        byte[] byteArray21 = base64_17.decode("");
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray21);
        byte[] byteArray23 = uRLCodec0.encode(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str26 = uRLCodec0.encode("04", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD" + "'", str9, "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
    }

    @Test
    public void test00231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00231");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str2 = soundex0.encode("hi!");
        java.nio.charset.Charset charset3 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3, false);
        java.lang.String str8 = quotedPrintableCodec5.encode("", "UTF-8");
        java.lang.Object obj9 = soundex0.encode((java.lang.Object) "UTF-8");
        java.lang.String str11 = soundex0.encode("023");
        org.apache.commons.codec.net.URLCodec uRLCodec14 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray15 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray15);
        byte[] byteArray17 = uRLCodec14.decode(byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(0, byteArray17, false, codecPolicy19);
        byte[] byteArray22 = base64_20.decode("01230120022455012623010202");
        byte[] byteArray24 = base64_20.decode("");
        org.apache.commons.codec.binary.Base64 base64_26 = new org.apache.commons.codec.binary.Base64(10, byteArray24, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj27 = soundex0.encode((java.lang.Object) byteArray24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "H000" + "'", str2, "H000");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + obj9 + "' != '" + "U310" + "'", obj9, "U310");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
    }

    @Test
    public void test00232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00232");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15, true, false);
        boolean boolean22 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray21);
        boolean boolean23 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray21, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test00233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00233");
        byte[] byteArray0 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, true);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00234");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00235");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        byte[] byteArray16 = base64_4.decode("H000");
        boolean boolean17 = base64_4.isUrlSafe();
        org.apache.commons.codec.binary.Base32.Builder builder18 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_19 = builder18.get();
        org.apache.commons.codec.net.URLCodec uRLCodec20 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray21 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray21);
        byte[] byteArray23 = uRLCodec20.decode(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, true, false);
        java.lang.String str27 = base32_19.encodeAsString(byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = base64_4.encode(byteArray23, 32, (int) '-');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 31, (byte) 77, (byte) 52 });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(base32_19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "BUFA====" + "'", str27, "BUFA====");
    }

    @Test
    public void test00236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00236");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        java.nio.charset.Charset charset3 = hex1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = hex1.getCharsetName();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00237");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray13);
        java.lang.String str16 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray13);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "AAEA" + "'", str16, "AAEA");
    }

    @Test
    public void test00238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00238");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00239");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray14);
        java.lang.String str16 = base32_5.encodeAsString(byteArray15);
        java.lang.Object obj17 = colognePhonetic0.encode((java.lang.Object) str16);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (short) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = colognePhonetic0.encode((java.lang.Object) base64_19);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base64.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "2) test00239(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str16 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str16, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertEquals("'" + obj17 + "' != '" + "04" + "'", obj17, "04");
    }

    @Test
    public void test00240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00240");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        java.util.BitSet bitSet8 = null;
        java.util.BitSet bitSet9 = null;
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray11, false);
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray11);
        boolean boolean15 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray11);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32(1, byteArray11, true);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray11, true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = metaphone0.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
    }

    @Test
    public void test00241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00241");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("5246467650513d3d");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00242");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        java.lang.String str8 = metaphone0.metaphone("AAAQA%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD");
        java.util.BitSet bitSet9 = null;
        java.util.BitSet bitSet10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_12 = builder11.get();
        org.apache.commons.codec.net.URLCodec uRLCodec14 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray15 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray15);
        byte[] byteArray17 = uRLCodec14.decode(byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(0, byteArray17, false, codecPolicy19);
        byte[] byteArray22 = base64_20.decode("01230120022455012623010202");
        byte[] byteArray24 = base64_20.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder11.setDecodeTable(byteArray24);
        byte[] byteArray27 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray24, false);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj29 = metaphone0.encode((java.lang.Object) bitSet9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "AKFB" + "'", str8, "AKFB");
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(base32_12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00243");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        org.apache.commons.codec.binary.Base32 base32_6 = new org.apache.commons.codec.binary.Base32(1, byteArray5);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
    }

    @Test
    public void test00244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00244");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.lang.Object obj2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = hex0.decode(obj2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
    }

    @Test
    public void test00245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00245");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00246");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        java.lang.String str7 = uRLCodec0.encode("AAEA");
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec8.encode(obj12);
        org.apache.commons.codec.language.Soundex soundex14 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str16 = soundex14.soundex("AAEA");
        java.lang.Object obj17 = uRLCodec8.encode((java.lang.Object) "AAEA");
        java.util.BitSet bitSet18 = null;
        java.util.BitSet bitSet19 = null;
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet19, byteArray21, false);
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray21);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray21);
        byte[] byteArray26 = uRLCodec8.encode(byteArray25);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj27 = uRLCodec0.encode((java.lang.Object) uRLCodec8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.net.URLCodec cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "AAEA" + "'", str7, "AAEA");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj13);
        org.junit.Assert.assertNotNull(soundex14);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "A000" + "'", str16, "A000");
        org.junit.Assert.assertEquals("'" + obj17 + "' != '" + "AAEA" + "'", obj17, "AAEA");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
    }

    @Test
    public void test00247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00247");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec1.encode("H", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00248");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        int int7 = soundex2.difference("", "hi!");
        int int8 = soundex2.getMaxLength();
        soundex2.setMaxLength((int) (byte) 100);
        soundex2.setMaxLength(0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj14 = soundex2.encode((java.lang.Object) (byte) 100);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
    }

    @Test
    public void test00249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00249");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = hex1.getCharsetName();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00250");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00251");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("AAEA");
        // The following exception was thrown during execution in test generation
        try {
            int int4 = soundex1.difference("AAAQA%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD", "BUFA====");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: Q (index=16)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00252");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("TOPA====");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x54 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00253");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray2 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00254");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, false, (int) ' ');
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00255");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder14.setPadding((byte) 0);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        char[] charArray24 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray22, true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder25 = builder14.setEncodeTable(byteArray22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(charArray24);
        org.junit.Assert.assertArrayEquals(charArray24, new char[] {});
    }

    @Test
    public void test00256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00256");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray18);
        char[] charArray23 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (short) 0, false, charArray23, 10);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray18, true);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray18, 0);
        org.apache.commons.codec.language.Soundex soundex30 = new org.apache.commons.codec.language.Soundex(charArray6);
        java.nio.charset.Charset charset31 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec33 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset31, false);
        java.lang.String str36 = quotedPrintableCodec33.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder37 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray41 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray41, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder37.setDecodeTable(byteArray41);
        byte[] byteArray46 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray41);
        byte[] byteArray47 = quotedPrintableCodec33.encode(byteArray41);
        // The following exception was thrown during execution in test generation
        try {
            int int49 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray47, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00257");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray14);
        java.lang.String str16 = base32_5.encodeAsString(byteArray15);
        java.lang.Object obj17 = colognePhonetic0.encode((java.lang.Object) str16);
        byte[] byteArray20 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy22 = null;
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(0, byteArray20, false, codecPolicy22);
        byte[] byteArray27 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, false, true);
        char[] charArray31 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray27);
        byte[] byteArray32 = org.apache.commons.codec.binary.Hex.decodeHex(charArray31);
        java.lang.String str33 = base64_23.encodeAsString(byteArray32);
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64(100, byteArray32);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj35 = colognePhonetic0.encode((java.lang.Object) base64_34);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base64.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "3) test00257(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str16 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str16, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertEquals("'" + obj17 + "' != '" + "04" + "'", obj17, "04");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "AAEA" + "'", str33, "AAEA");
    }

    @Test
    public void test00258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00258");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray18 = base32_2.encode(byteArray16);
        boolean boolean19 = base32_2.isStrictDecoding();
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test00259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00259");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat3 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setDecodeTableFormat(decodeTableFormat3);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setLineLength(3);
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder4.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base32.Builder builder9 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_10 = builder9.get();
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder9.setEncodeTable(byteArray11);
        byte[] byteArray13 = null;
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder9.setEncodeTable(byteArray13);
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder17 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray21 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray21, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder17.setDecodeTable(byteArray21);
        byte[] byteArray26 = hex16.encode(byteArray21);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray21);
        byte[] byteArray30 = base32_15.encode(byteArray27, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder4.setDecodeTable(byteArray27);
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setPadding((byte) 100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_34 = builder31.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must not contain the padding byte.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + decodeTableFormat3 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat3.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(base32_10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
    }

    @Test
    public void test00260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00260");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray4);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec1.decode(byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = quotedPrintableCodec1.encode("", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
    }

    @Test
    public void test00261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00261");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder1.setDecodeTable(byteArray5);
        byte[] byteArray10 = hex0.encode(byteArray5);
        java.lang.Object obj11 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = hex0.encode(obj11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00262");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("\ufffd\ufffd\ufffd", true);
    }

    @Test
    public void test00263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00263");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("023");
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray5 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray1, 0, 100, false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -45, (byte) 109 });
    }

    @Test
    public void test00264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00264");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray23 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray15, 1, (int) 'a', true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
    }

    @Test
    public void test00265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00265");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        java.lang.String str9 = base32_1.encodeAsString(byteArray5);
        java.util.BitSet bitSet10 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec11 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray12 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        byte[] byteArray14 = uRLCodec11.decode(byteArray12);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, true, false);
        byte[] byteArray18 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet10, byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray21 = base32_1.encode(byteArray17, (int) (short) 0, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "BUFA====" + "'", str9, "BUFA====");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 37, (byte) 51, (byte) 68, (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00266");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setUrlSafe(false);
        byte[] byteArray4 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true, false);
        byte[] byteArray17 = base64_7.encode(byteArray11, 0, 1);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray17);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder20 = builder2.setEncodeTable(byteArray17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 68, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "44513d3d" + "'", str19, "44513d3d");
    }

    @Test
    public void test00267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00267");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "13");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("BUFA====", "BUFA====");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("13");
        java.lang.String str10 = colognePhonetic0.colognePhonetic("13");
        java.lang.String str12 = colognePhonetic0.encode("01230120022455012623010202");
        java.lang.String str14 = colognePhonetic0.colognePhonetic("H000");
        boolean boolean17 = colognePhonetic0.isEncodeEqual("5246467650513d3d", "QUFFQQ==");
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        char[] charArray24 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray20, false);
        org.apache.commons.codec.binary.Base32.Builder builder27 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray31 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder27.setDecodeTable(byteArray31);
        byte[] byteArray36 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray31);
        org.apache.commons.codec.binary.Base64 base64_37 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray36);
        char[] charArray41 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray36, 0, (int) (short) 0, false, charArray41, 10);
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray36, true);
        int int47 = org.apache.commons.codec.binary.Hex.decodeHex(charArray24, byteArray36, 0);
        byte[] byteArray48 = org.apache.commons.codec.binary.Hex.decodeHex(charArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj49 = colognePhonetic0.encode((java.lang.Object) byteArray48);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(charArray24);
        org.junit.Assert.assertArrayEquals(charArray24, new char[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
    }

    @Test
    public void test00268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00268");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec2.encode("000100");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00269");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00270");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "13");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("BUFA====", "BUFA====");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("023", "A000");
        java.lang.Object obj10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = colognePhonetic0.encode(obj10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test00271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00271");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.Object obj2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = hex1.encode(obj2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00272");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("H000");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: H000");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00273");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec3.encode("QUFFQQ==", "H");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: H");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
    }

    @Test
    public void test00274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00274");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.nio.ByteBuffer byteBuffer2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex0.encode(byteBuffer2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
    }

    @Test
    public void test00275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00275");
        byte[] byteArray0 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, false);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00276");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = soundex1.encode("AAAQA%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: Q (index=16)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00277");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00278");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("AAAQA%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD");
        org.junit.Assert.assertNotNull(byteArray1);
    }

    @Test
    public void test00279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00279");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setEncodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setHexDecodeTable(false);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder7.setLineSeparator(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setLineLength(10);
        org.apache.commons.codec.binary.Base32 base32_14 = builder11.get();
        java.lang.Object obj15 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = base32_14.encode(obj15);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(base32_14);
    }

    @Test
    public void test00280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00280");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        java.lang.String str6 = soundex2.encode("01230120022455012623010202");
        soundex2.setMaxLength(100);
        int int11 = soundex2.difference("", "04");
        java.lang.Object obj12 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = soundex2.encode(obj12);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test00281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00281");
        byte[] byteArray2 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(0, byteArray2, false, codecPolicy4);
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true, false);
        byte[] byteArray15 = base64_5.encode(byteArray9, 0, 1);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray15);
        java.lang.String str17 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray15);
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32(3);
        org.apache.commons.codec.CodecPolicy codecPolicy22 = base32_21.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray15, false, (byte) 0, codecPolicy22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [DQ==]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 68, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13 });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "44513d3d" + "'", str17, "44513d3d");
        org.junit.Assert.assertTrue("'" + codecPolicy22 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy22.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00282");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("hi%252521");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hi%252521");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00283");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setEncodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder8.setDecodeTable(byteArray12);
        byte[] byteArray17 = hex7.encode(byteArray12);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        byte[] byteArray21 = base32_6.encode(byteArray18, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base64.Builder builder22 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64 base64_23 = builder22.get();
        byte[] byteArray27 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, false, true);
        char[] charArray31 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray27);
        byte[] byteArray32 = org.apache.commons.codec.binary.Hex.decodeHex(charArray31);
        boolean boolean34 = base64_23.isInAlphabet(byteArray32, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj35 = base32_6.decode((java.lang.Object) base64_23);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(base64_23);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test00284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00284");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = uRLCodec0.decode(obj8);
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray16 = new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 };
        boolean boolean18 = base64_11.isInAlphabet(byteArray16, true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj19 = uRLCodec0.encode((java.lang.Object) boolean18);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Boolean cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertNull(obj9);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test00285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00285");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec2.encode(obj7);
        java.nio.charset.Charset charset10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = quotedPrintableCodec2.decode("QUFFQQ==", charset10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(obj8);
    }

    @Test
    public void test00286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00286");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00287");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        int int1 = metaphone0.getMaxCodeLen();
        java.lang.String str3 = metaphone0.metaphone("44513d3d");
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_7 = builder6.get();
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64(0, byteArray12, false, codecPolicy14);
        byte[] byteArray17 = base64_15.decode("01230120022455012623010202");
        byte[] byteArray19 = base64_15.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder6.setDecodeTable(byteArray19);
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray19, false);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder25 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_26 = builder25.get();
        byte[] byteArray27 = null;
        byte[] byteArray28 = base32_26.decode(byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_26.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray19, false, codecPolicy29);
        byte[] byteArray32 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray32);
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray33, false);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray33);
        byte[] byteArray37 = base64_30.encode(byteArray33);
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj39 = metaphone0.encode((java.lang.Object) byteArray33);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "TT" + "'", str3, "TT");
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(base32_26);
        org.junit.Assert.assertNull(byteArray28);
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
    }

    @Test
    public void test00288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00288");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("U310");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00289");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        int int7 = soundex2.difference("", "hi!");
        int int8 = soundex2.getMaxLength();
        soundex2.setMaxLength((int) (byte) 100);
        soundex2.setMaxLength(0);
        int int15 = soundex2.difference("000100", "000100");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 32 + "'", int8 == 32);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test00290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00290");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("hi!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hi!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00291");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("5246467650513d3d");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00292");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec2.decode(obj8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = quotedPrintableCodec2.encode("04313123131231312", "TT");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: TT");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNull(obj9);
    }

    @Test
    public void test00293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00293");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("01230120022455012623010202");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00294");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder4.setDecodeTable(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray13);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder18 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_19 = builder18.get();
        org.apache.commons.codec.net.URLCodec uRLCodec21 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray22 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        byte[] byteArray24 = uRLCodec21.decode(byteArray22);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64(0, byteArray24, false, codecPolicy26);
        byte[] byteArray29 = base64_27.decode("01230120022455012623010202");
        byte[] byteArray31 = base64_27.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder18.setDecodeTable(byteArray31);
        byte[] byteArray33 = base32_17.encode(byteArray31);
        java.lang.String str34 = base64_14.encodeToString(byteArray33);
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32(1, byteArray33, true);
        boolean boolean37 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = hex1.decode((java.lang.Object) byteArray33);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(base32_19);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
    }

    @Test
    public void test00295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00295");
        byte[] byteArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00296");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str2 = soundex0.soundex("AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A213" + "'", str2, "A213");
    }

    @Test
    public void test00297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00297");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset4 = hex3.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset4, false);
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex(charset4);
        java.lang.String str8 = quotedPrintableCodec1.encode("A", charset4);
        java.nio.charset.Charset charset10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset10, false);
        java.lang.String str15 = quotedPrintableCodec12.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder16 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray20 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder16.setDecodeTable(byteArray20);
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray26 = quotedPrintableCodec12.encode(byteArray20);
        org.apache.commons.codec.net.URLCodec uRLCodec27 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray28 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        byte[] byteArray30 = uRLCodec27.decode(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true, false);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true);
        byte[] byteArray36 = quotedPrintableCodec12.encode(byteArray30);
        org.apache.commons.codec.binary.Hex hex38 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset39 = hex38.getCharset();
        java.lang.String str40 = quotedPrintableCodec12.decode("H000", charset39);
        java.lang.String str41 = quotedPrintableCodec1.encode("A", charset39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str43 = quotedPrintableCodec1.decode("AAAQA???");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "A" + "'", str8, "A");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "H000" + "'", str40, "H000");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "A" + "'", str41, "A");
    }

    @Test
    public void test00298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00298");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        java.util.BitSet bitSet2 = null;
        java.util.BitSet bitSet3 = null;
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray5, false);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray5);
        long long9 = base64_1.getEncodedLength(byteArray5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec11 = new org.apache.commons.codec.net.QuotedPrintableCodec("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = base64_1.encode((java.lang.Object) quotedPrintableCodec11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + long9 + "' != '" + 0L + "'", long9 == 0L);
    }

    @Test
    public void test00299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00299");
        byte[] byteArray0 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, false);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00300");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00301");
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray5, false, codecPolicy7);
        byte[] byteArray10 = base64_8.decode("01230120022455012623010202");
        boolean boolean11 = base64_8.isStrictDecoding();
        byte[] byteArray12 = null;
        byte[] byteArray13 = base64_8.decode(byteArray12);
        byte[] byteArray17 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17, false, true);
        byte[] byteArray21 = base64_8.encode(byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_24 = new org.apache.commons.codec.binary.Base32((int) (short) 1, byteArray21, false, (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [AAEA]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(byteArray13);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
    }

    @Test
    public void test00302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00302");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("H000");
        java.lang.String str4 = colognePhonetic0.encode("hi!");
        boolean boolean7 = colognePhonetic0.isEncodeEqual("01230120022455012623010202", "BUFA====");
        org.apache.commons.codec.language.Soundex soundex9 = new org.apache.commons.codec.language.Soundex("");
        soundex9.setMaxLength(100);
        int int12 = soundex9.getMaxLength();
        int int13 = soundex9.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj14 = colognePhonetic0.encode((java.lang.Object) int13);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type java.lang.Integer.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "0" + "'", str4, "0");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
    }

    @Test
    public void test00303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00303");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset33 = hex32.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str36 = quotedPrintableCodec2.encode("H000", charset33);
        java.nio.charset.Charset charset38 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec40 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset38, false);
        java.lang.String str43 = quotedPrintableCodec40.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder44 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray48 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray48, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder52 = builder44.setDecodeTable(byteArray48);
        byte[] byteArray53 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray48);
        byte[] byteArray54 = quotedPrintableCodec40.encode(byteArray48);
        org.apache.commons.codec.net.URLCodec uRLCodec55 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray56 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray57 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray56);
        byte[] byteArray58 = uRLCodec55.decode(byteArray56);
        byte[] byteArray61 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray58, true, false);
        byte[] byteArray63 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray58, true);
        byte[] byteArray64 = quotedPrintableCodec40.encode(byteArray58);
        org.apache.commons.codec.binary.Hex hex66 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset67 = hex66.getCharset();
        java.lang.String str68 = quotedPrintableCodec40.decode("H000", charset67);
        java.lang.String str69 = quotedPrintableCodec2.encode("A213", charset67);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str71 = quotedPrintableCodec2.encode("PTBEPTBB");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "H000" + "'", str36, "H000");
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "" + "'", str43, "");
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset67);
        org.junit.Assert.assertEquals("'" + str68 + "' != '" + "H000" + "'", str68, "H000");
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "A213" + "'", str69, "A213");
    }

    @Test
    public void test00304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00304");
        char[] charArray0 = null;
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int3 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00305");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (short) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true);
        byte[] byteArray11 = base32_1.encode(byteArray10);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, false, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (8) than the specified maximum size of 4");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 73, (byte) 82, (byte) 73, (byte) 87, (byte) 54, (byte) 80, (byte) 73, (byte) 78, (byte) 66, (byte) 73, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 48, (byte) 75 });
    }

    @Test
    public void test00306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00306");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, true, false);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray6);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray11 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray6, 0, (int) (short) 10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
    }

    @Test
    public void test00307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00307");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("0");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00308");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        char[] charArray10 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Hex.decodeHex(charArray10);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray11);
        java.lang.String str13 = base32_2.encodeAsString(byteArray12);
        boolean boolean15 = base32_2.isInAlphabet("04");
        byte[] byteArray16 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long17 = base32_2.getEncodedLength(byteArray16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"array\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "4) test00308(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str13, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test00309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00309");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((int) (short) 1);
        byte[] byteArray9 = base32_7.decode("A000");
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder5.setDecodeTable(byteArray9);
        java.nio.charset.Charset charset11 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec13 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset11, false);
        java.lang.String str16 = quotedPrintableCodec13.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder17 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray21 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray21, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder17.setDecodeTable(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray21);
        byte[] byteArray27 = quotedPrintableCodec13.encode(byteArray21);
        org.apache.commons.codec.net.URLCodec uRLCodec28 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray29 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray30 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray29);
        byte[] byteArray31 = uRLCodec28.decode(byteArray29);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31, true, false);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31, true);
        byte[] byteArray37 = quotedPrintableCodec13.encode(byteArray31);
        org.apache.commons.codec.binary.Hex hex39 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset40 = hex39.getCharset();
        java.lang.String str41 = quotedPrintableCodec13.decode("H000", charset40);
        org.apache.commons.codec.binary.Hex hex43 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset44 = hex43.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec46 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset44, false);
        java.lang.String str47 = quotedPrintableCodec13.encode("H000", charset44);
        java.util.BitSet bitSet48 = null;
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray52 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet48, byteArray50, false);
        byte[] byteArray53 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray52);
        byte[] byteArray54 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray52);
        byte[] byteArray55 = quotedPrintableCodec13.decode(byteArray52);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder56 = builder10.setEncodeTable(byteArray55);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0 });
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "H000" + "'", str41, "H000");
        org.junit.Assert.assertNotNull(charset44);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "H000" + "'", str47, "H000");
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] {});
    }

    @Test
    public void test00310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00310");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("AAEA");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00311");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        java.lang.String str4 = colognePhonetic0.encode("\ufffd\ufffd\ufffd");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("AAEA");
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray8 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        byte[] byteArray10 = uRLCodec7.decode(byteArray8);
        java.lang.Object obj11 = null;
        java.lang.Object obj12 = uRLCodec7.encode(obj11);
        org.apache.commons.codec.language.Soundex soundex13 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str15 = soundex13.soundex("AAEA");
        java.lang.Object obj16 = uRLCodec7.encode((java.lang.Object) "AAEA");
        java.util.BitSet bitSet17 = null;
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray20);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray20);
        byte[] byteArray25 = uRLCodec7.encode(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj26 = colognePhonetic0.encode((java.lang.Object) byteArray24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
// flaky "5) test00311(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str4 + "' != '" + "04" + "'", str4, "04");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0" + "'", str6, "0");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj12);
        org.junit.Assert.assertNotNull(soundex13);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "A000" + "'", str15, "A000");
        org.junit.Assert.assertEquals("'" + obj16 + "' != '" + "AAEA" + "'", obj16, "AAEA");
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
    }

    @Test
    public void test00312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00312");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.decode("H000");
        java.lang.Object obj10 = null;
        java.lang.Object obj11 = uRLCodec0.decode(obj10);
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec0.encode(obj12);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet15 = null;
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray18);
        byte[] byteArray22 = base64_14.decode(byteArray21);
        byte[] byteArray23 = uRLCodec0.encode(byteArray21);
        java.lang.String str25 = uRLCodec0.encode("");
        java.lang.String str27 = uRLCodec0.encode("hi%2521");
        byte[] byteArray28 = null;
        byte[] byteArray29 = uRLCodec0.decode(byteArray28);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str32 = uRLCodec0.encode("", "13");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 13");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "H000" + "'", str9, "H000");
        org.junit.Assert.assertNull(obj11);
        org.junit.Assert.assertNull(obj13);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "hi%252521" + "'", str27, "hi%252521");
        org.junit.Assert.assertNull(byteArray29);
    }

    @Test
    public void test00313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00313");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00314");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("023");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.encode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: 023");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00315");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00316");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        org.apache.commons.codec.language.Soundex soundex6 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str8 = soundex6.soundex("AAEA");
        java.lang.Object obj9 = uRLCodec0.encode((java.lang.Object) "AAEA");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = uRLCodec0.decode("\ufffd\ufffd\ufffd", "TT");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: TT");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertNotNull(soundex6);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "A000" + "'", str8, "A000");
        org.junit.Assert.assertEquals("'" + obj9 + "' != '" + "AAEA" + "'", obj9, "AAEA");
    }

    @Test
    public void test00317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00317");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        java.lang.String str6 = soundex2.encode("01230120022455012623010202");
        java.lang.Object obj7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = soundex2.encode(obj7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test00318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00318");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex(charset1);
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex2.decode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
    }

    @Test
    public void test00319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00319");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.math.BigInteger bigInteger1 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"magnitude\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00320");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder0.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64(false);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray19, false);
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray19, false);
        byte[] byteArray26 = base64_15.encode(byteArray19, (int) (short) 10, 0);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder13.setDecodeTable(byteArray19);
        java.util.BitSet bitSet28 = null;
        java.util.BitSet bitSet29 = null;
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet29, byteArray31, false);
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet28, byteArray31);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray31);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder13.setLineSeparator(byteArray35);
        java.util.BitSet bitSet37 = null;
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray41 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet37, byteArray39, false);
        char[] charArray43 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray39, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder44 = builder13.setEncodeTable(byteArray39);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] {});
    }

    @Test
    public void test00321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00321");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("2");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00322");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, false, (int) (short) -1);
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00323");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (byte) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        java.lang.Object obj6 = null;
        java.lang.Object obj7 = uRLCodec2.encode(obj6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = base64_1.decode((java.lang.Object) uRLCodec2);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj7);
    }

    @Test
    public void test00324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00324");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec1.encode("AAAQA%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD", "A000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
    }

    @Test
    public void test00325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00325");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00326");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00327");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local1>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00328");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray18, false);
        org.apache.commons.codec.binary.Base32.Builder builder21 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray25 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder21.setDecodeTable(byteArray25);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder21.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder21.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder21.setLineLength(10);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder21.setHexDecodeTable(false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = base32_20.decode((java.lang.Object) builder37);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
    }

    @Test
    public void test00329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00329");
        byte[] byteArray2 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(0, byteArray2, false, codecPolicy4);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        java.lang.String str15 = base64_5.encodeAsString(byteArray14);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        char[] charArray22 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, false);
        org.apache.commons.codec.binary.Base32.Builder builder25 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray29 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray29, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder25.setDecodeTable(byteArray29);
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray29);
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray34);
        char[] charArray39 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray34, 0, (int) (short) 0, false, charArray39, 10);
        org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray34, true);
        int int45 = org.apache.commons.codec.binary.Hex.decodeHex(charArray22, byteArray34, 0);
        byte[] byteArray46 = org.apache.commons.codec.binary.Hex.decodeHex(charArray22);
        byte[] byteArray47 = base64_5.encode(byteArray46);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray46);
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32(0, byteArray48);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "AAEA" + "'", str15, "AAEA");
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(charArray22);
        org.junit.Assert.assertArrayEquals(charArray22, new char[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
    }

    @Test
    public void test00330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00330");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat3 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setDecodeTableFormat(decodeTableFormat3);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("AKFB");
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder9 = builder2.setEncodeTable(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + decodeTableFormat3 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat3.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) -95, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 65, (byte) 49, (byte) 65 });
    }

    @Test
    public void test00331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00331");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("H000");
        java.lang.String str9 = uRLCodec0.encode("\ufffd\ufffd\ufffd");
        org.apache.commons.codec.net.URLCodec uRLCodec11 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray12 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        byte[] byteArray14 = uRLCodec11.decode(byteArray12);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, true, false);
        org.apache.commons.codec.binary.Base32.Builder builder21 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_22 = builder21.get();
        org.apache.commons.codec.net.URLCodec uRLCodec24 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray25 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray25);
        byte[] byteArray27 = uRLCodec24.decode(byteArray25);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = null;
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64(0, byteArray27, false, codecPolicy29);
        byte[] byteArray32 = base64_30.decode("01230120022455012623010202");
        byte[] byteArray34 = base64_30.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder21.setDecodeTable(byteArray34);
        byte[] byteArray40 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray41 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray40);
        org.apache.commons.codec.binary.Base64 base64_43 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray41, false);
        org.apache.commons.codec.binary.Base32.Builder builder45 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_46 = builder45.get();
        byte[] byteArray47 = null;
        byte[] byteArray48 = base32_46.decode(byteArray47);
        org.apache.commons.codec.CodecPolicy codecPolicy49 = base32_46.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_50 = new org.apache.commons.codec.binary.Base64(10, byteArray41, true, codecPolicy49);
        org.apache.commons.codec.binary.Base32 base32_51 = new org.apache.commons.codec.binary.Base32(0, byteArray34, false, (byte) 0, codecPolicy49);
        org.apache.commons.codec.binary.Base32 base32_52 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray17, true, (byte) 0, codecPolicy49);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj53 = uRLCodec0.decode((java.lang.Object) base32_52);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base32 cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "H000" + "'", str7, "H000");
// flaky "6) test00331(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str9 + "' != '" + "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD" + "'", str9, "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(base32_22);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(base32_46);
        org.junit.Assert.assertNull(byteArray48);
        org.junit.Assert.assertTrue("'" + codecPolicy49 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy49.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00332");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00333");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = quotedPrintableCodec2.encode("U310", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
    }

    @Test
    public void test00334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00334");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("hi%252521");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 9.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00335");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00336");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray5, false, codecPolicy7);
        byte[] byteArray10 = base64_8.decode("01230120022455012623010202");
        java.util.BitSet bitSet12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_14 = builder13.get();
        org.apache.commons.codec.net.URLCodec uRLCodec16 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray17 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray17);
        byte[] byteArray19 = uRLCodec16.decode(byteArray17);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = null;
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64(0, byteArray19, false, codecPolicy21);
        byte[] byteArray24 = base64_22.decode("01230120022455012623010202");
        byte[] byteArray26 = base64_22.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder13.setDecodeTable(byteArray26);
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray26, false);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray29, false);
        byte[] byteArray32 = base64_8.encode(byteArray29);
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray29, false);
        byte[] byteArray35 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray29);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray39 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray29, 1, 100, false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(base32_14);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
    }

    @Test
    public void test00337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00337");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = uRLCodec1.decode(byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        byte[] byteArray9 = base64_7.decode("01230120022455012623010202");
        boolean boolean10 = base64_7.isUrlSafe();
        boolean boolean11 = base64_7.isStrictDecoding();
        byte[] byteArray12 = null;
        byte[] byteArray15 = base64_7.encode(byteArray12, (int) (short) -1, 64);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNull(byteArray15);
    }

    @Test
    public void test00338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00338");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("ACQUC===");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 0, (byte) 36, (byte) 20 });
    }

    @Test
    public void test00339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00339");
        char[] charArray0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder2 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder2.setDecodeTable(byteArray6);
        byte[] byteArray11 = hex1.encode(byteArray6);
        java.util.BitSet bitSet12 = null;
        char[] charArray13 = new char[] {};
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet12, byteArray14);
        byte[] byteArray16 = hex1.encode(byteArray14);
        byte[] byteArray20 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, false, true);
        char[] charArray24 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray20);
        byte[] byteArray25 = org.apache.commons.codec.binary.Hex.decodeHex(charArray24);
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray25);
        java.lang.String str27 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray25);
        java.lang.String str29 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25);
        byte[] byteArray30 = hex1.encode(byteArray25);
        // The following exception was thrown during execution in test generation
        try {
            int int32 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray25, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray24);
        org.junit.Assert.assertArrayEquals(charArray24, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "000100" + "'", str27, "000100");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "000100" + "'", str29, "000100");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00340");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        byte[] byteArray16 = base64_4.decode("H000");
        boolean boolean18 = base64_4.isInAlphabet("AAAQA%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 31, (byte) 77, (byte) 52 });
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test00341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00341");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec2.encode("BUFA====", "AAAQA???");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: AAAQA???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00342");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = uRLCodec1.decode(byteArray2);
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray2);
        org.apache.commons.codec.binary.Base32 base32_6 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray5);
        byte[] byteArray8 = null;
        org.apache.commons.codec.binary.Base32 base32_10 = new org.apache.commons.codec.binary.Base32(10, byteArray8, false);
        boolean boolean12 = base32_10.isInAlphabet("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = base32_6.decode((java.lang.Object) boolean12);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test00343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00343");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        int int7 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen(1);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = metaphone0.encode((java.lang.Object) byteArray11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 0, (byte) 16, (byte) 0, (byte) 65, (byte) 65, (byte) 20, (byte) 16, (byte) -60, (byte) 20, (byte) 17, (byte) 65, (byte) 12, (byte) 65, (byte) 65, (byte) 20, (byte) 16 });
    }

    @Test
    public void test00344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00344");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.decode("H000");
        java.lang.Object obj10 = null;
        java.lang.Object obj11 = uRLCodec0.decode(obj10);
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec0.encode(obj12);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet15 = null;
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray18);
        byte[] byteArray22 = base64_14.decode(byteArray21);
        byte[] byteArray23 = uRLCodec0.encode(byteArray21);
        java.lang.String str25 = uRLCodec0.encode("");
        java.lang.String str26 = uRLCodec0.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = uRLCodec0.encode("QUFFQQ==", "023");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 023");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "H000" + "'", str9, "H000");
        org.junit.Assert.assertNull(obj11);
        org.junit.Assert.assertNull(obj13);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "UTF-8" + "'", str26, "UTF-8");
    }

    @Test
    public void test00345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00345");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray1);
        byte[] byteArray4 = base32_2.decode("023");
        java.lang.Class<?> wildcardClass5 = base32_2.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) -42 });
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test00346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00346");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_SIMPLIFIED;
        java.lang.String str2 = soundex0.encode("hi!");
        java.nio.charset.Charset charset3 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3, false);
        java.lang.String str8 = quotedPrintableCodec5.encode("", "UTF-8");
        java.lang.Object obj9 = soundex0.encode((java.lang.Object) "UTF-8");
        java.lang.String str11 = soundex0.soundex("AAEA");
        int int12 = soundex0.getMaxLength();
        soundex0.setMaxLength((int) (short) 10);
        org.apache.commons.codec.binary.Base32.Builder builder15 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray19 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray19, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder15.setDecodeTable(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder15.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder15.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder15.setLineLength(10);
        byte[] byteArray33 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray33, false, true);
        char[] charArray37 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray33);
        byte[] byteArray38 = org.apache.commons.codec.binary.Hex.decodeHex(charArray37);
        byte[] byteArray39 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray38);
        java.lang.String str40 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray38);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray38);
        org.apache.commons.codec.binary.Base32.Builder builder42 = builder29.setLineSeparator(byteArray41);
        org.apache.commons.codec.binary.Base32.Builder builder44 = builder29.setLineLength((int) ' ');
        org.apache.commons.codec.binary.Base32 base32_45 = builder44.get();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj46 = soundex0.encode((java.lang.Object) base32_45);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "H000" + "'", str2, "H000");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + obj9 + "' != '" + "U310" + "'", obj9, "U310");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "A000" + "'", str11, "A000");
// flaky "7) test00346(RegressionTest0)":         org.junit.Assert.assertTrue("'" + int12 + "' != '" + 10 + "'", int12 == 10);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray37);
        org.junit.Assert.assertArrayEquals(charArray37, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "000100" + "'", str40, "000100");
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(base32_45);
    }

    @Test
    public void test00347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00347");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00348");
        byte[] byteArray2 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(0, byteArray2, false, codecPolicy4);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        java.lang.String str15 = base64_5.encodeAsString(byteArray14);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray14);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray16, false, (byte) 100, codecPolicy19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [AAEA]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "AAEA" + "'", str15, "AAEA");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
    }

    @Test
    public void test00349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00349");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        int int2 = soundex1.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = soundex1.soundex("AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: A (index=0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test00350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00350");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        byte[] byteArray14 = base64_4.encode(byteArray8, 0, 1);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray19 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray15, (int) '-', (int) 'a', false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 45 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
    }

    @Test
    public void test00351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00351");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray18);
        char[] charArray23 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (short) 0, false, charArray23, 10);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray18, true);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray18, 0);
        org.apache.commons.codec.language.Soundex soundex30 = new org.apache.commons.codec.language.Soundex(charArray6);
        org.apache.commons.codec.language.Soundex soundex31 = new org.apache.commons.codec.language.Soundex(charArray6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str33 = soundex31.encode("A");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: A (index=0)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test00352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00352");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(0);
        org.apache.commons.codec.binary.Base32.Builder builder3 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray7 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray7, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder3.setDecodeTable(byteArray7);
        org.apache.commons.codec.net.URLCodec uRLCodec12 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray13 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        byte[] byteArray15 = uRLCodec12.decode(byteArray13);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder3.setDecodeTable(byteArray15);
        byte[] byteArray17 = base32_2.encode(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray17, true);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [BUFA====]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 66, (byte) 85, (byte) 70, (byte) 65, (byte) 61, (byte) 61, (byte) 61, (byte) 61 });
    }

    @Test
    public void test00353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00353");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("AAAQA%25252525EF%25252525BF%25252525BD%25252525EF%25252525BF%25252525BD%2=\r\n5252525EF%25252525BF%25252525BD");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00354");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("");
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (short) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj10 = uRLCodec0.decode((java.lang.Object) base64_9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64 cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
    }

    @Test
    public void test00355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00355");
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(0, byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_11 = builder10.get();
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder10.setEncodeTable(byteArray12);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder10.setEncodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder10.setLineLength(1);
        org.apache.commons.codec.binary.Base32.Builder builder19 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray23 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder19.setDecodeTable(byteArray23);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray23);
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray28);
        org.apache.commons.codec.binary.Base32 base32_32 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder33 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_34 = builder33.get();
        org.apache.commons.codec.net.URLCodec uRLCodec36 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray37 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray37);
        byte[] byteArray39 = uRLCodec36.decode(byteArray37);
        org.apache.commons.codec.CodecPolicy codecPolicy41 = null;
        org.apache.commons.codec.binary.Base64 base64_42 = new org.apache.commons.codec.binary.Base64(0, byteArray39, false, codecPolicy41);
        byte[] byteArray44 = base64_42.decode("01230120022455012623010202");
        byte[] byteArray46 = base64_42.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder47 = builder33.setDecodeTable(byteArray46);
        byte[] byteArray48 = base32_32.encode(byteArray46);
        java.lang.String str49 = base64_29.encodeToString(byteArray48);
        java.lang.String str50 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray48);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder10.setLineSeparator(byteArray48);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj52 = base64_9.decode((java.lang.Object) builder10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(base32_11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(base32_34);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "" + "'", str49, "");
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "" + "'", str50, "");
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test00356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00356");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) -1);
    }

    @Test
    public void test00357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00357");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("H", "A");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00358");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec0.encode("ACQUC===", "13");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 13");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
    }

    @Test
    public void test00359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00359");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder3 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray7 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray7, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder3.setDecodeTable(byteArray7);
        byte[] byteArray12 = hex2.encode(byteArray7);
        java.util.BitSet bitSet13 = null;
        char[] charArray14 = new char[] {};
        byte[] byteArray15 = org.apache.commons.codec.binary.Hex.decodeHex(charArray14);
        byte[] byteArray16 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet13, byteArray15);
        byte[] byteArray17 = hex2.encode(byteArray15);
        byte[] byteArray18 = base64_1.decode(byteArray15);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray15);
        java.util.BitSet bitSet23 = null;
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet23, byteArray25, false);
        char[] charArray29 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray25, false);
        org.apache.commons.codec.binary.Base32.Builder builder32 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray36 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray36, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder32.setDecodeTable(byteArray36);
        byte[] byteArray41 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray36);
        org.apache.commons.codec.binary.Base64 base64_42 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray41);
        char[] charArray46 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray41, 0, (int) (short) 0, false, charArray46, 10);
        org.apache.commons.codec.binary.Base32 base32_50 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray41, true);
        int int52 = org.apache.commons.codec.binary.Hex.decodeHex(charArray29, byteArray41, 0);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray15, 1, (int) (byte) -1, true, charArray29, 0);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int52 + "' != '" + 0 + "'", int52 == 0);
    }

    @Test
    public void test00360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00360");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec2.encode(obj7);
        java.nio.charset.Charset charset9 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = quotedPrintableCodec2.encode("01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertNull(charset9);
    }

    @Test
    public void test00361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00361");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("AAAQA%25252525EF%25252525BF%25252525BD%25252525EF%25252525BF%25252525BD%25252525EF%25252525BF%25252525BD");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00362");
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder1.setDecodeTable(byteArray5);
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray5);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray11);
        byte[] byteArray21 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray21, false, true);
        char[] charArray25 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Hex.decodeHex(charArray25);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray26, true);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base32_28.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray14, false, (byte) 10, codecPolicy29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00363");
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray1, false, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00364");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi%2521");
        java.nio.charset.Charset charset2 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset2, false);
        java.lang.String str7 = quotedPrintableCodec4.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder8.setDecodeTable(byteArray12);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        byte[] byteArray18 = quotedPrintableCodec4.encode(byteArray12);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray18);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray19, true, true);
        byte[] byteArray23 = uRLCodec1.encode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str25 = uRLCodec1.decode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: hi%2521");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 80, (byte) 84, (byte) 65, (byte) 119, (byte) 80, (byte) 84, (byte) 65, (byte) 120, (byte) 80, (byte) 84, (byte) 65, (byte) 119, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 85, (byte) 70, (byte) 82, (byte) 66, (byte) 100, (byte) 49, (byte) 66, (byte) 85, (byte) 81, (byte) 88, (byte) 104, (byte) 81, (byte) 86, (byte) 69, (byte) 70, (byte) 51, (byte) 68, (byte) 81, (byte) 111, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 85, (byte) 70, (byte) 82, (byte) 66, (byte) 100, (byte) 49, (byte) 66, (byte) 85, (byte) 81, (byte) 88, (byte) 104, (byte) 81, (byte) 86, (byte) 69, (byte) 70, (byte) 51, (byte) 68, (byte) 81, (byte) 111, (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00365");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        int int2 = soundex1.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = soundex1.encode("hi%2521");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test00366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00366");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00367");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = soundex1.encode("U310");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: U (index=20)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00368");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray1);
        boolean boolean5 = org.apache.commons.codec.binary.Base64.isBase64(byteArray4);
        java.math.BigInteger bigInteger6 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray4);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger6);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(bigInteger6);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
    }

    @Test
    public void test00369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00369");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray18);
        char[] charArray23 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (short) 0, false, charArray23, 10);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray18, true);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray18, 0);
        byte[] byteArray30 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6);
        java.util.BitSet bitSet31 = null;
        byte[] byteArray33 = null;
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray33);
        byte[] byteArray35 = new byte[] {};
        java.lang.String str37 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray35, false);
        byte[] byteArray38 = base32_34.encode(byteArray35);
        byte[] byteArray39 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet31, byteArray38);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray39);
        // The following exception was thrown during execution in test generation
        try {
            int int42 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray39, 1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "" + "'", str37, "");
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
    }

    @Test
    public void test00370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00370");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        java.util.BitSet bitSet17 = null;
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray20);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj25 = quotedPrintableCodec2.encode((java.lang.Object) boolean24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Boolean cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test00371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00371");
        java.util.BitSet bitSet2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray16, false);
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(64, byteArray19);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray19);
        boolean boolean22 = org.apache.commons.codec.binary.Base64.isBase64(byteArray19);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray19);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test00372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00372");
        byte[] byteArray0 = null;
        java.lang.String str1 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test00373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00373");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        byte[] byteArray16 = base64_14.decode("01230120022455012623010202");
        byte[] byteArray18 = base64_14.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder5.setDecodeTable(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray18, false);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray21, false);
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32(32, byteArray21, false, (byte) 0);
        byte[] byteArray27 = uRLCodec1.decode(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = uRLCodec1.decode("PTBEPTBB");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
    }

    @Test
    public void test00374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00374");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        java.lang.String str6 = uRLCodec0.getEncoding();
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9, false);
        byte[] byteArray14 = uRLCodec0.encode(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = uRLCodec0.decode("01230120022455012623010202", "000100");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 000100");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test00375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00375");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder1.setDecodeTable(byteArray5);
        byte[] byteArray10 = hex0.encode(byteArray5);
        java.util.BitSet bitSet11 = null;
        char[] charArray12 = new char[] {};
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        byte[] byteArray14 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet11, byteArray13);
        byte[] byteArray15 = hex0.encode(byteArray13);
        byte[] byteArray19 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray19, false, true);
        char[] charArray23 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray19);
        byte[] byteArray24 = org.apache.commons.codec.binary.Hex.decodeHex(charArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray24);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray24);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray24);
        java.lang.String str28 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray24);
        byte[] byteArray29 = hex0.encode(byteArray24);
        java.lang.String str30 = hex0.toString();
        org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj33 = hex0.encode((java.lang.Object) base64_32);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class org.apache.commons.codec.binary.Base64 cannot be cast to class [B (org.apache.commons.codec.binary.Base64 is in unnamed module of loader 'app'; [B is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray23);
        org.junit.Assert.assertArrayEquals(charArray23, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "000100" + "'", str26, "000100");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "000100" + "'", str28, "000100");
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00376");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("hi%2521");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00377");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (short) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true);
        byte[] byteArray11 = base32_1.encode(byteArray10);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false);
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 73, (byte) 82, (byte) 73, (byte) 87, (byte) 54, (byte) 80, (byte) 73, (byte) 78, (byte) 66, (byte) 73, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 83, (byte) 86, (byte) 74, (byte) 74, (byte) 86, (byte) 122, (byte) 90, (byte) 81, (byte) 83, (byte) 85, (byte) 53, (byte) 67, (byte) 83, (byte) 84, (byte) 48, (byte) 57, (byte) 80, (byte) 84, (byte) 48, (byte) 57, (byte) 80, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test00378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00378");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        org.apache.commons.codec.binary.Base32.Builder builder8 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_9 = builder8.get();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder8.setEncodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder8.setEncodeTable(byteArray12);
        org.apache.commons.codec.binary.Base32 base32_14 = builder13.get();
        org.apache.commons.codec.net.URLCodec uRLCodec15 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray16 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray16);
        byte[] byteArray18 = uRLCodec15.decode(byteArray16);
        java.lang.String str20 = uRLCodec15.decode("01230120022455012623010202");
        java.lang.String str22 = uRLCodec15.encode("hi!");
        java.lang.String str24 = uRLCodec15.encode("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        org.apache.commons.codec.net.URLCodec uRLCodec26 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray27 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray27);
        byte[] byteArray29 = uRLCodec26.decode(byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy31 = null;
        org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64(0, byteArray29, false, codecPolicy31);
        byte[] byteArray34 = base64_32.decode("01230120022455012623010202");
        byte[] byteArray36 = base64_32.decode("");
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray36);
        byte[] byteArray38 = uRLCodec15.encode(byteArray36);
        byte[] byteArray39 = base32_14.decode(byteArray36);
        org.apache.commons.codec.binary.Base32.Builder builder41 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray45 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray45, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder41.setDecodeTable(byteArray45);
        byte[] byteArray50 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray45);
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray50);
        org.apache.commons.codec.binary.Base32 base32_54 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder55 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_56 = builder55.get();
        org.apache.commons.codec.net.URLCodec uRLCodec58 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray59 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray60 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray59);
        byte[] byteArray61 = uRLCodec58.decode(byteArray59);
        org.apache.commons.codec.CodecPolicy codecPolicy63 = null;
        org.apache.commons.codec.binary.Base64 base64_64 = new org.apache.commons.codec.binary.Base64(0, byteArray61, false, codecPolicy63);
        byte[] byteArray66 = base64_64.decode("01230120022455012623010202");
        byte[] byteArray68 = base64_64.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder69 = builder55.setDecodeTable(byteArray68);
        byte[] byteArray70 = base32_54.encode(byteArray68);
        java.lang.String str71 = base64_51.encodeToString(byteArray70);
        java.lang.String str72 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray70);
        byte[] byteArray75 = base32_14.encode(byteArray70, (int) (short) 10, (int) '#');
        byte[] byteArray76 = quotedPrintableCodec2.decode(byteArray75);
        java.lang.Object obj77 = null;
        java.lang.Object obj78 = quotedPrintableCodec2.decode(obj77);
        java.nio.charset.Charset charset80 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str81 = quotedPrintableCodec2.encode("QUFFQQ==", charset80);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base32_9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(base32_14);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "01230120022455012623010202" + "'", str20, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "hi%21" + "'", str22, "hi%21");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD" + "'", str24, "AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(base32_56);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray68);
        org.junit.Assert.assertArrayEquals(byteArray68, new byte[] {});
        org.junit.Assert.assertNotNull(builder69);
        org.junit.Assert.assertNotNull(byteArray70);
        org.junit.Assert.assertArrayEquals(byteArray70, new byte[] {});
        org.junit.Assert.assertEquals("'" + str71 + "' != '" + "" + "'", str71, "");
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "" + "'", str72, "");
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray76);
        org.junit.Assert.assertArrayEquals(byteArray76, new byte[] {});
        org.junit.Assert.assertNull(obj78);
    }

    @Test
    public void test00379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00379");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setUrlSafe(true);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        java.lang.String str11 = uRLCodec6.decode("01230120022455012623010202");
        java.lang.String str13 = uRLCodec6.encode("hi!");
        java.lang.Object obj14 = null;
        java.lang.Object obj15 = uRLCodec6.decode(obj14);
        org.apache.commons.codec.binary.Base32.Builder builder16 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_17 = builder16.get();
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder16.setEncodeTable(byteArray18);
        byte[] byteArray20 = null;
        org.apache.commons.codec.binary.Base32.Builder builder21 = builder16.setEncodeTable(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder22 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_23 = builder22.get();
        byte[] byteArray24 = null;
        byte[] byteArray25 = base32_23.decode(byteArray24);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base32_23.getCodecPolicy();
        byte[] byteArray31 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray31, false, true);
        char[] charArray35 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray31);
        org.apache.commons.codec.binary.Base64 base64_36 = new org.apache.commons.codec.binary.Base64(0, byteArray31);
        boolean boolean38 = base32_23.isInAlphabet(byteArray31, false);
        org.apache.commons.codec.net.URLCodec uRLCodec40 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray41 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray41);
        byte[] byteArray43 = uRLCodec40.decode(byteArray41);
        org.apache.commons.codec.CodecPolicy codecPolicy45 = null;
        org.apache.commons.codec.binary.Base64 base64_46 = new org.apache.commons.codec.binary.Base64(0, byteArray43, false, codecPolicy45);
        byte[] byteArray48 = base64_46.decode("01230120022455012623010202");
        byte[] byteArray50 = base64_46.decode("");
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray50);
        boolean boolean52 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray51);
        boolean boolean54 = base32_23.isInAlphabet(byteArray51, true);
        org.apache.commons.codec.binary.Base32.Builder builder55 = builder16.setDecodeTable(byteArray51);
        byte[] byteArray56 = uRLCodec6.encode(byteArray51);
        byte[] byteArray57 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray56);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder58 = builder4.setEncodeTable(byteArray56);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "01230120022455012623010202" + "'", str11, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "hi%21" + "'", str13, "hi%21");
        org.junit.Assert.assertNull(obj15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(base32_17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(base32_23);
        org.junit.Assert.assertNull(byteArray25);
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray35);
        org.junit.Assert.assertArrayEquals(charArray35, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(builder55);
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
    }

    @Test
    public void test00380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00380");
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray7 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray7, false, true);
        char[] charArray11 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.binary.Hex.decodeHex(charArray11);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        java.lang.String str14 = base32_3.encodeAsString(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray13);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray16);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray16, false, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "8) test00380(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str14 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str14, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
    }

    @Test
    public void test00381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00381");
        byte[] byteArray0 = null;
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray6, false);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray6);
        boolean boolean10 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray9);
        char[] charArray11 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 0, (int) '4', true, charArray11, 3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(charArray11);
        org.junit.Assert.assertArrayEquals(charArray11, new char[] {});
    }

    @Test
    public void test00382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00382");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (short) 1);
        boolean boolean2 = base64_1.isUrlSafe();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00383");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("0");
        java.util.BitSet bitSet3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_5 = builder4.get();
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray8 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        byte[] byteArray10 = uRLCodec7.decode(byteArray8);
        org.apache.commons.codec.CodecPolicy codecPolicy12 = null;
        org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64(0, byteArray10, false, codecPolicy12);
        byte[] byteArray15 = base64_13.decode("01230120022455012623010202");
        byte[] byteArray17 = base64_13.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder4.setDecodeTable(byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray17, false);
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64(64, byteArray20);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = soundex1.encode((java.lang.Object) byteArray20);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(base32_5);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
    }

    @Test
    public void test00384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00384");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = uRLCodec0.decode("AAAQA%25EF%25BF%25BD%25EF%25BF%25BD%25EF%25BF%25BD", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
    }

    @Test
    public void test00385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00385");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(100, byteArray1);
        boolean boolean4 = base32_2.isInAlphabet("BUFA====");
        boolean boolean5 = base32_2.isStrictDecoding();
        boolean boolean6 = base32_2.isStrictDecoding();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test00386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00386");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder0.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        boolean boolean8 = base32_6.isInAlphabet((byte) 1);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test00387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00387");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        byte[] byteArray3 = base32_1.decode(byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy4 = base32_1.getCodecPolicy();
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray9);
        boolean boolean16 = base32_1.isInAlphabet(byteArray9, false);
        org.apache.commons.codec.net.URLCodec uRLCodec18 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray19 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray19);
        byte[] byteArray21 = uRLCodec18.decode(byteArray19);
        org.apache.commons.codec.CodecPolicy codecPolicy23 = null;
        org.apache.commons.codec.binary.Base64 base64_24 = new org.apache.commons.codec.binary.Base64(0, byteArray21, false, codecPolicy23);
        byte[] byteArray26 = base64_24.decode("01230120022455012623010202");
        byte[] byteArray28 = base64_24.decode("");
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray28);
        boolean boolean30 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray29);
        boolean boolean32 = base32_1.isInAlphabet(byteArray29, true);
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64((int) (short) 1);
        byte[] byteArray36 = base64_34.decode("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj37 = base32_1.encode((java.lang.Object) "hi!");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNull(byteArray3);
        org.junit.Assert.assertTrue("'" + codecPolicy4 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy4.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) -122 });
    }

    @Test
    public void test00388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00388");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        java.lang.String str3 = quotedPrintableCodec2.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec2.decode("TOPA=3D=3D=3D=3D", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "UTF-8" + "'", str3, "UTF-8");
    }

    @Test
    public void test00389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00389");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset4 = hex3.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset4, false);
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex(charset4);
        java.lang.String str8 = quotedPrintableCodec1.encode("A", charset4);
        java.nio.charset.Charset charset10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset10, false);
        java.lang.String str15 = quotedPrintableCodec12.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder16 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray20 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder16.setDecodeTable(byteArray20);
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray26 = quotedPrintableCodec12.encode(byteArray20);
        org.apache.commons.codec.net.URLCodec uRLCodec27 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray28 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        byte[] byteArray30 = uRLCodec27.decode(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true, false);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true);
        byte[] byteArray36 = quotedPrintableCodec12.encode(byteArray30);
        org.apache.commons.codec.binary.Hex hex38 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset39 = hex38.getCharset();
        java.lang.String str40 = quotedPrintableCodec12.decode("H000", charset39);
        java.lang.String str41 = quotedPrintableCodec1.encode("A", charset39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str43 = quotedPrintableCodec1.encode("000100");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "A" + "'", str8, "A");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "H000" + "'", str40, "H000");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "A" + "'", str41, "A");
    }

    @Test
    public void test00390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00390");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        java.math.BigInteger bigInteger19 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray18);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray18);
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(0, byteArray21, false);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger19);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test00391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00391");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("", "13");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("A000", "");
        java.lang.String str8 = colognePhonetic0.encode("");
        java.lang.Object obj9 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj10 = colognePhonetic0.encode(obj9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test00392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00392");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32(10, byteArray1, false);
        org.apache.commons.codec.binary.Base64.Builder builder4 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat5 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setDecodeTableFormat(decodeTableFormat5);
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder4.setLineSeparator(byteArray11);
        java.lang.String str16 = base32_3.encodeAsString(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray20 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, 0, (int) (short) 10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 2 out of bounds for length 2");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertTrue("'" + decodeTableFormat5 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat5.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "BUFA====" + "'", str16, "BUFA====");
    }

    @Test
    public void test00393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00393");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("2");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00394");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean1 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local1>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00395");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset33 = hex32.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str36 = quotedPrintableCodec2.encode("H000", charset33);
        org.apache.commons.codec.binary.Hex hex37 = new org.apache.commons.codec.binary.Hex(charset33);
        java.nio.ByteBuffer byteBuffer38 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray39 = hex37.encode(byteBuffer38);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "H000" + "'", str36, "H000");
    }

    @Test
    public void test00396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00396");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("AAAQA%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD%2525EF%2525BF%2525BD");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00397");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = soundex2.soundex("hi%252521");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00398");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("TOPA=3D=3D=3D=3D");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x54 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00399");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        java.lang.String str4 = colognePhonetic0.encode("\ufffd\ufffd\ufffd");
        boolean boolean7 = colognePhonetic0.isEncodeEqual("", "hi%21");
        boolean boolean10 = colognePhonetic0.isEncodeEqual("UTF", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
// flaky "9) test00399(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str4 + "' != '" + "04" + "'", str4, "04");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test00400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00400");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        int int1 = metaphone0.getMaxCodeLen();
        boolean boolean4 = metaphone0.isMetaphoneEqual("5246467650513d3d", "hi!");
        java.lang.String str6 = metaphone0.metaphone("UTF");
        int int7 = metaphone0.getMaxCodeLen();
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder8.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder8.setPadding((byte) 100);
        byte[] byteArray20 = null;
        byte[] byteArray25 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray25);
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray26, false);
        org.apache.commons.codec.binary.Base32.Builder builder30 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_31 = builder30.get();
        byte[] byteArray32 = null;
        byte[] byteArray33 = base32_31.decode(byteArray32);
        org.apache.commons.codec.CodecPolicy codecPolicy34 = base32_31.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64(10, byteArray26, true, codecPolicy34);
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32((int) '#', byteArray20, false, (byte) 0, codecPolicy34);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder8.setDecodingPolicy(codecPolicy34);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = metaphone0.encode((java.lang.Object) builder37);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF" + "'", str6, "UTF");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(base32_31);
        org.junit.Assert.assertNull(byteArray33);
        org.junit.Assert.assertTrue("'" + codecPolicy34 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy34.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder37);
    }

    @Test
    public void test00401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00401");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(100, byteArray1);
        boolean boolean4 = base32_2.isInAlphabet("BUFA====");
        boolean boolean5 = base32_2.isStrictDecoding();
        org.apache.commons.codec.binary.Base32.Builder builder6 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_7 = builder6.get();
        byte[] byteArray8 = null;
        byte[] byteArray9 = base32_7.decode(byteArray8);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = base32_7.getCodecPolicy();
        byte[] byteArray15 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15, false, true);
        char[] charArray19 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray15);
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(0, byteArray15);
        boolean boolean22 = base32_7.isInAlphabet(byteArray15, false);
        org.apache.commons.codec.net.URLCodec uRLCodec24 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray25 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray25);
        byte[] byteArray27 = uRLCodec24.decode(byteArray25);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = null;
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64(0, byteArray27, false, codecPolicy29);
        byte[] byteArray32 = base64_30.decode("01230120022455012623010202");
        byte[] byteArray34 = base64_30.decode("");
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray34);
        boolean boolean36 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray35);
        boolean boolean38 = base32_7.isInAlphabet(byteArray35, true);
        byte[] byteArray39 = null;
        java.lang.String str40 = base32_7.encodeToString(byteArray39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj41 = base32_2.encode((java.lang.Object) byteArray39);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNull(byteArray9);
        org.junit.Assert.assertTrue("'" + codecPolicy10 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy10.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray19);
        org.junit.Assert.assertArrayEquals(charArray19, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNull(str40);
    }

    @Test
    public void test00402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00402");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        metaphone0.setMaxCodeLen((int) (short) 10);
        metaphone0.setMaxCodeLen(0);
        java.util.BitSet bitSet11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_13 = builder12.get();
        org.apache.commons.codec.net.URLCodec uRLCodec15 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray16 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray16);
        byte[] byteArray18 = uRLCodec15.decode(byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy20 = null;
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64(0, byteArray18, false, codecPolicy20);
        byte[] byteArray23 = base64_21.decode("01230120022455012623010202");
        byte[] byteArray25 = base64_21.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder12.setDecodeTable(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray25, false);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, true, false);
        boolean boolean32 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray31);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj33 = metaphone0.encode((java.lang.Object) boolean32);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(base32_13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test00403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00403");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("KFKK");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00404");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        java.nio.charset.Charset charset18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = quotedPrintableCodec2.encode("AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD", charset18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00405");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((int) (short) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = uRLCodec2.decode(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true);
        byte[] byteArray11 = base32_1.encode(byteArray10);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false);
        org.apache.commons.codec.net.URLCodec uRLCodec19 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray20 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray22 = uRLCodec19.decode(byteArray20);
        org.apache.commons.codec.CodecPolicy codecPolicy24 = null;
        org.apache.commons.codec.binary.Base64 base64_25 = new org.apache.commons.codec.binary.Base64(0, byteArray22, false, codecPolicy24);
        byte[] byteArray27 = base64_25.decode("01230120022455012623010202");
        byte[] byteArray29 = base64_25.decode("");
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64(10, byteArray29, false);
        char[] charArray32 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray29);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray13, (int) (short) 0, (int) (short) 10, false, charArray32, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 73, (byte) 82, (byte) 73, (byte) 87, (byte) 54, (byte) 80, (byte) 73, (byte) 78, (byte) 66, (byte) 73, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 48, (byte) 75 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(charArray32);
        org.junit.Assert.assertArrayEquals(charArray32, new char[] {});
    }

    @Test
    public void test00406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00406");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray18);
        char[] charArray23 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (short) 0, false, charArray23, 10);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray18, true);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray18, 0);
        org.apache.commons.codec.language.Soundex soundex30 = new org.apache.commons.codec.language.Soundex(charArray6);
        org.apache.commons.codec.language.Soundex soundex31 = new org.apache.commons.codec.language.Soundex(charArray6);
        java.lang.Object obj32 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj33 = soundex31.encode(obj32);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
    }

    @Test
    public void test00407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00407");
        byte[] byteArray0 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray1 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray0);
        byte[] byteArray2 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray1);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray2);
        org.junit.Assert.assertNotNull(byteArray0);
        org.junit.Assert.assertArrayEquals(byteArray0, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
    }

    @Test
    public void test00408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00408");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("AAEA", "000100");
        org.apache.commons.codec.language.Metaphone metaphone7 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean10 = metaphone7.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean13 = metaphone7.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        metaphone7.setMaxCodeLen((int) (short) 10);
        metaphone7.setMaxCodeLen(0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj18 = metaphone0.encode((java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test00409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00409");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.lang.String str2 = hex1.toString();
        java.nio.charset.Charset charset3 = hex1.getCharset();
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder4.setDecodeTable(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        byte[] byteArray14 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray15 = hex1.encode(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
    }

    @Test
    public void test00410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00410");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setEncodeTable(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "BUFA====" + "'", str12, "BUFA====");
    }

    @Test
    public void test00411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00411");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32(4);
        boolean boolean2 = base32_1.isStrictDecoding();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00412");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(100, byteArray1);
        byte[] byteArray3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = base32_2.isInAlphabet(byteArray3, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local3>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00413");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
    }

    @Test
    public void test00414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00414");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset7 = hex6.getCharset();
        java.lang.String str8 = quotedPrintableCodec1.decode("13", charset7);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset7, false);
        java.lang.String str12 = quotedPrintableCodec10.decode("");
        java.lang.String str14 = quotedPrintableCodec10.decode("01230120022455012623010202");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = quotedPrintableCodec10.decode("A", "ACQUC=3D=3D=3D");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ACQUC=3D=3D=3D");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "13" + "'", str8, "13");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "01230120022455012623010202" + "'", str14, "01230120022455012623010202");
    }

    @Test
    public void test00415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00415");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("QUFFQQ0K");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x51 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00416");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.nio.charset.Charset charset7 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec2.decode(obj8);
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0);
        byte[] byteArray13 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(0, byteArray13, false, codecPolicy15);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray20);
        byte[] byteArray27 = base64_16.encode(byteArray20);
        byte[] byteArray28 = base64_11.encode(byteArray27);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray29 = quotedPrintableCodec2.decode(byteArray27);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid quoted-printable encoding");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(charset7);
        org.junit.Assert.assertNull(obj9);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 61, (byte) 61 });
    }

    @Test
    public void test00417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00417");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("04");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00418");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("TOPA=3D=3D=3D=3D");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: TOPA=3D=3D=3D=3D");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00419");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        java.nio.charset.Charset charset18 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = quotedPrintableCodec2.decode("JTBE", charset18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00420");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setHexDecodeTable(true);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet4, byteArray6);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, true, (int) '-');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder14 = builder3.setEncodeTable(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
    }

    @Test
    public void test00421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00421");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setLineLength(0);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, true, false);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder20.setLineSeparator(byteArray23);
        boolean boolean29 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray23);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test00422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00422");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = uRLCodec1.decode(byteArray2);
        java.lang.String str6 = uRLCodec1.decode("01230120022455012623010202");
        java.lang.String str8 = uRLCodec1.encode("hi!");
        java.lang.String str10 = uRLCodec1.decode("H000");
        java.lang.Object obj11 = null;
        java.lang.Object obj12 = uRLCodec1.decode(obj11);
        java.lang.Object obj13 = null;
        java.lang.Object obj14 = uRLCodec1.encode(obj13);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet16 = null;
        java.util.BitSet bitSet17 = null;
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray19, false);
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray19);
        byte[] byteArray23 = base64_15.decode(byteArray22);
        byte[] byteArray24 = uRLCodec1.encode(byteArray22);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray24, false, (byte) -1);
        boolean boolean29 = base32_27.isInAlphabet((byte) 100);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "01230120022455012623010202" + "'", str6, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "hi%21" + "'", str8, "hi%21");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "H000" + "'", str10, "H000");
        org.junit.Assert.assertNull(obj12);
        org.junit.Assert.assertNull(obj14);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test00423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00423");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("A");
        java.lang.Object obj2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = soundex1.encode(obj2);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00424");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder0.setDecodeTable(byteArray12);
        java.util.BitSet bitSet15 = null;
        org.apache.commons.codec.binary.Base32.Builder builder16 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_17 = builder16.get();
        org.apache.commons.codec.net.URLCodec uRLCodec19 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray20 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray22 = uRLCodec19.decode(byteArray20);
        org.apache.commons.codec.CodecPolicy codecPolicy24 = null;
        org.apache.commons.codec.binary.Base64 base64_25 = new org.apache.commons.codec.binary.Base64(0, byteArray22, false, codecPolicy24);
        byte[] byteArray27 = base64_25.decode("01230120022455012623010202");
        byte[] byteArray29 = base64_25.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder16.setDecodeTable(byteArray29);
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray29, false);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray29, true, false);
        org.apache.commons.codec.binary.Base64 base64_36 = new org.apache.commons.codec.binary.Base64((int) (byte) -1, byteArray35);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder37 = builder0.setEncodeTable(byteArray35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(base32_17);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
    }

    @Test
    public void test00425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00425");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00426");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str4 = uRLCodec0.getEncoding();
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true, false);
        byte[] byteArray13 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray12);
        byte[] byteArray14 = uRLCodec0.encode(byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = uRLCodec0.decode("AAEA", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 37, (byte) 51, (byte) 68, (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 37, (byte) 51, (byte) 68, (byte) 37, (byte) 48, (byte) 68, (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00427");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder14.setPadding((byte) 0);
        byte[] byteArray21 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder22 = builder20.setEncodeTable(byteArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 13, (byte) 10 });
    }

    @Test
    public void test00428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00428");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray15);
        org.apache.commons.codec.binary.Base32.Builder builder21 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_22 = builder21.get();
        byte[] byteArray23 = null;
        byte[] byteArray24 = base32_22.decode(byteArray23);
        org.apache.commons.codec.CodecPolicy codecPolicy25 = base32_22.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_26 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray15, false, codecPolicy25);
        org.apache.commons.codec.binary.Base32 base32_29 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder30 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_31 = builder30.get();
        org.apache.commons.codec.net.URLCodec uRLCodec33 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray34 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray35 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray34);
        byte[] byteArray36 = uRLCodec33.decode(byteArray34);
        org.apache.commons.codec.CodecPolicy codecPolicy38 = null;
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64(0, byteArray36, false, codecPolicy38);
        byte[] byteArray41 = base64_39.decode("01230120022455012623010202");
        byte[] byteArray43 = base64_39.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder44 = builder30.setDecodeTable(byteArray43);
        byte[] byteArray45 = base32_29.encode(byteArray43);
        byte[] byteArray46 = base64_26.encode(byteArray43);
        boolean boolean47 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray43);
        boolean boolean48 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray43);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(base32_22);
        org.junit.Assert.assertNull(byteArray24);
        org.junit.Assert.assertTrue("'" + codecPolicy25 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy25.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(base32_31);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test00429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00429");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("H000");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 31, (byte) 77, (byte) 52 });
    }

    @Test
    public void test00430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00430");
        byte[] byteArray2 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(0, byteArray2, false, codecPolicy4);
        byte[] byteArray9 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, true);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        java.lang.String str15 = base64_5.encodeAsString(byteArray14);
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(100, byteArray14);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, false, false, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (4) than the specified maximum size of 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "AAEA" + "'", str15, "AAEA");
    }

    @Test
    public void test00431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00431");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat3 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setDecodeTableFormat(decodeTableFormat3);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setLineLength(3);
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder4.setPadding((byte) 1);
        org.apache.commons.codec.binary.Base64.Builder builder10 = builder4.setPadding((byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_11 = builder4.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + decodeTableFormat3 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat3.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test00432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00432");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.nio.charset.Charset charset6 = quotedPrintableCodec2.getCharset();
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = quotedPrintableCodec2.encode(obj7);
        java.nio.charset.Charset charset9 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = quotedPrintableCodec2.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(charset6);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertNull(charset9);
    }

    @Test
    public void test00433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00433");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset4 = hex3.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset4, false);
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex(charset4);
        java.lang.String str8 = quotedPrintableCodec1.encode("A", charset4);
        java.nio.charset.Charset charset10 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset10, false);
        java.lang.String str15 = quotedPrintableCodec12.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder16 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray20 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder16.setDecodeTable(byteArray20);
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray26 = quotedPrintableCodec12.encode(byteArray20);
        org.apache.commons.codec.net.URLCodec uRLCodec27 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray28 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        byte[] byteArray30 = uRLCodec27.decode(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true, false);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, true);
        byte[] byteArray36 = quotedPrintableCodec12.encode(byteArray30);
        org.apache.commons.codec.binary.Hex hex38 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset39 = hex38.getCharset();
        java.lang.String str40 = quotedPrintableCodec12.decode("H000", charset39);
        java.lang.String str41 = quotedPrintableCodec1.encode("A", charset39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str44 = quotedPrintableCodec1.encode("JTBE", "000G0\001\001\001");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 000G0???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset4);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "A" + "'", str8, "A");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset39);
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "H000" + "'", str40, "H000");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "A" + "'", str41, "A");
    }

    @Test
    public void test00434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00434");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        byte[] byteArray10 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray4);
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        java.util.BitSet bitSet15 = null;
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray18);
        boolean boolean22 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray18);
        char[] charArray23 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, 0, 76, false, charArray23, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 4 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(charArray23);
        org.junit.Assert.assertArrayEquals(charArray23, new char[] {});
    }

    @Test
    public void test00435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00435");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("\ufffd");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00436");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        int int1 = metaphone0.getMaxCodeLen();
        boolean boolean4 = metaphone0.isMetaphoneEqual("5246467650513d3d", "hi!");
        metaphone0.setMaxCodeLen(4);
        int int7 = metaphone0.getMaxCodeLen();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test00437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00437");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true, false);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray12);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64(0, byteArray13, false);
        char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj17 = quotedPrintableCodec4.decode((java.lang.Object) charArray16);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type [C cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '0', 'd', '0', 'a' });
    }

    @Test
    public void test00438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00438");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.colognePhonetic("BUFA====");
        java.lang.String str4 = colognePhonetic0.encode("\ufffd\ufffd\ufffd");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("AAEA");
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray8 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        byte[] byteArray10 = uRLCodec7.decode(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, true, false);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = colognePhonetic0.encode((java.lang.Object) byteArray13);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "13" + "'", str2, "13");
// flaky "10) test00438(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str4 + "' != '" + "04" + "'", str4, "04");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0" + "'", str6, "0");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 48, (byte) 75, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00439");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setHexEncodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder14.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setLineLength(0);
        org.apache.commons.codec.net.URLCodec uRLCodec21 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray22 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        byte[] byteArray24 = uRLCodec21.decode(byteArray22);
        java.lang.Object obj25 = null;
        java.lang.Object obj26 = uRLCodec21.encode(obj25);
        java.lang.String str27 = uRLCodec21.getEncoding();
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray34 = new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 };
        boolean boolean36 = base64_29.isInAlphabet(byteArray34, true);
        byte[] byteArray37 = uRLCodec21.encode(byteArray34);
        byte[] byteArray38 = null;
        byte[] byteArray39 = uRLCodec21.decode(byteArray38);
        org.apache.commons.codec.binary.Base32.Builder builder40 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_41 = builder40.get();
        byte[] byteArray42 = null;
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder40.setEncodeTable(byteArray42);
        byte[] byteArray44 = null;
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder40.setEncodeTable(byteArray44);
        org.apache.commons.codec.binary.Base32 base32_46 = builder45.get();
        org.apache.commons.codec.binary.Hex hex47 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder48 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray52 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray55 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray52, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder56 = builder48.setDecodeTable(byteArray52);
        byte[] byteArray57 = hex47.encode(byteArray52);
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray52);
        byte[] byteArray61 = base32_46.encode(byteArray58, 0, (int) (short) 10);
        char[] charArray63 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray61, false);
        byte[] byteArray64 = uRLCodec21.decode(byteArray61);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder65 = builder20.setEncodeTable(byteArray64);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "UTF-8" + "'", str27, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNull(byteArray39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(base32_41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(base32_46);
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder56);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] {});
        org.junit.Assert.assertNotNull(charArray63);
        org.junit.Assert.assertArrayEquals(charArray63, new char[] {});
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] {});
    }

    @Test
    public void test00440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00440");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        java.util.BitSet bitSet9 = null;
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray12);
        int int17 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8, byteArray12, (-1));
        org.apache.commons.codec.language.Soundex soundex18 = new org.apache.commons.codec.language.Soundex(charArray8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj19 = hex1.encode((java.lang.Object) charArray8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class [C cannot be cast to class [B ([C and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test00441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00441");
        byte[] byteArray1 = null;
        byte[] byteArray4 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray10, false);
        org.apache.commons.codec.binary.Base32.Builder builder14 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_15 = builder14.get();
        byte[] byteArray16 = null;
        byte[] byteArray17 = base32_15.decode(byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy18 = base32_15.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64(10, byteArray10, true, codecPolicy18);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray4, true, (byte) 0, codecPolicy18);
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy18);
        boolean boolean22 = base64_21.isUrlSafe();
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(base32_15);
        org.junit.Assert.assertNull(byteArray17);
        org.junit.Assert.assertTrue("'" + codecPolicy18 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy18.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test00442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00442");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        byte[] byteArray3 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray4);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray7);
        byte[] byteArray9 = quotedPrintableCodec1.decode(byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = quotedPrintableCodec1.getDefaultCharset();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
    }

    @Test
    public void test00443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00443");
        org.apache.commons.codec.binary.Base64 base64_2 = new org.apache.commons.codec.binary.Base64(0);
        byte[] byteArray4 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true, false);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray11);
        byte[] byteArray18 = base64_7.encode(byteArray11);
        byte[] byteArray19 = base64_2.encode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray19, true, false, (int) '-');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_25 = new org.apache.commons.codec.binary.Base64((int) '-', byteArray19, true);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [RFFvPQ==]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 85, (byte) 107, (byte) 90, (byte) 71, (byte) 100, (byte) 108, (byte) 66, (byte) 82, (byte) 80, (byte) 84, (byte) 48, (byte) 61, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00444");
        byte[] byteArray3 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3, false, true);
        char[] charArray7 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray3);
        byte[] byteArray8 = org.apache.commons.codec.binary.Hex.decodeHex(charArray7);
        byte[] byteArray9 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int11 = org.apache.commons.codec.binary.Hex.decodeHex(charArray7, byteArray9, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"out\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
    }

    @Test
    public void test00445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00445");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base32.Builder builder1 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_2 = builder1.get();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        byte[] byteArray7 = uRLCodec4.decode(byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(0, byteArray7, false, codecPolicy9);
        byte[] byteArray12 = base64_10.decode("01230120022455012623010202");
        byte[] byteArray14 = base64_10.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder1.setDecodeTable(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray14, false);
        java.math.BigInteger bigInteger18 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray17);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64(byteArray19);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(base32_2);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test00446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00446");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder0.setEncodeTable(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder3.setPadding((byte) 0);
        java.util.BitSet bitSet6 = null;
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray9);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray9);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, false, 0);
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder5.setDecodeTable(byteArray9);
        byte[] byteArray20 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray21);
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        org.apache.commons.codec.binary.Base64 base64_24 = new org.apache.commons.codec.binary.Base64(32, byteArray22);
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder5.setLineSeparator(byteArray22);
        java.util.BitSet bitSet26 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec27 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray28 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        byte[] byteArray30 = uRLCodec27.decode(byteArray28);
        java.lang.Object obj31 = null;
        java.lang.Object obj32 = uRLCodec27.encode(obj31);
        java.lang.String str33 = uRLCodec27.getEncoding();
        java.util.BitSet bitSet34 = null;
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet34, byteArray36, false);
        char[] charArray40 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray36, false);
        byte[] byteArray41 = uRLCodec27.encode(byteArray36);
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet26, byteArray36);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder43 = builder5.setEncodeTable(byteArray36);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "UTF-8" + "'", str33, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(charArray40);
        org.junit.Assert.assertArrayEquals(charArray40, new char[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
    }

    @Test
    public void test00447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00447");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("A");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: A");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00448");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setUrlSafe(false);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setEncodeTable(byteArray3);
        java.util.BitSet bitSet6 = null;
        org.apache.commons.codec.binary.Base32.Builder builder7 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_8 = builder7.get();
        org.apache.commons.codec.net.URLCodec uRLCodec10 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray11 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray11);
        byte[] byteArray13 = uRLCodec10.decode(byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(0, byteArray13, false, codecPolicy15);
        byte[] byteArray18 = base64_16.decode("01230120022455012623010202");
        byte[] byteArray20 = base64_16.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder21 = builder7.setDecodeTable(byteArray20);
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray20, false);
        org.apache.commons.codec.binary.Base64 base64_24 = new org.apache.commons.codec.binary.Base64(64, byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray23);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder0.setLineSeparator(byteArray23);
        org.apache.commons.codec.binary.Hex hex27 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder28 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray32 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder28.setDecodeTable(byteArray32);
        byte[] byteArray37 = hex27.encode(byteArray32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder38 = builder26.setEncodeTable(byteArray37);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(base32_8);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00449");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("AK");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x4B at index 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00450");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        java.lang.String str6 = uRLCodec0.getEncoding();
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(false);
        byte[] byteArray13 = new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 };
        boolean boolean15 = base64_8.isInAlphabet(byteArray13, true);
        byte[] byteArray16 = uRLCodec0.encode(byteArray13);
        java.lang.String str17 = uRLCodec0.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str20 = uRLCodec0.encode("4141415141010101", "BUFA====");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: BUFA====");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 100, (byte) -1, (byte) 100, (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 100, (byte) 37, (byte) 70, (byte) 70, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "UTF-8" + "'", str17, "UTF-8");
    }

    @Test
    public void test00451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00451");
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("UTF-8");
        java.util.BitSet bitSet2 = null;
        java.util.BitSet bitSet3 = null;
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray5, false);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray5);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8, true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = hex1.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class java.lang.Boolean cannot be cast to class [B (java.lang.Boolean and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test00452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00452");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray1, false);
    }

    @Test
    public void test00453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00453");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset33 = hex32.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str36 = quotedPrintableCodec2.encode("H000", charset33);
        java.util.BitSet bitSet37 = null;
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray41 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet37, byteArray39, false);
        byte[] byteArray42 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray41);
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray41);
        byte[] byteArray44 = quotedPrintableCodec2.decode(byteArray41);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str46 = quotedPrintableCodec2.encode("AAAQA%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD%252525EF%252525BF%252525BD");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "H000" + "'", str36, "H000");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
    }

    @Test
    public void test00454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00454");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray3);
        byte[] byteArray5 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray3);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray5);
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray5);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray5);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
    }

    @Test
    public void test00455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00455");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.String str9 = uRLCodec0.decode("H000");
        java.lang.Object obj10 = null;
        java.lang.Object obj11 = uRLCodec0.decode(obj10);
        java.lang.String str12 = uRLCodec0.getEncoding();
        java.lang.String str14 = uRLCodec0.decode("H");
        java.lang.Object obj15 = null;
        java.lang.Object obj16 = uRLCodec0.decode(obj15);
        org.apache.commons.codec.binary.Base64.Builder builder17 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat18 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setDecodeTableFormat(decodeTableFormat18);
        org.apache.commons.codec.net.URLCodec uRLCodec21 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray22 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray23 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray22);
        byte[] byteArray24 = uRLCodec21.decode(byteArray22);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64(0, byteArray24, false, codecPolicy26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder17.setLineSeparator(byteArray24);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder28.setLineLength(4);
        org.apache.commons.codec.binary.Base64.Builder builder31 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat32 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setDecodeTableFormat(decodeTableFormat32);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat34 = null;
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder31.setDecodeTableFormat(decodeTableFormat34);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat36 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder31.setDecodeTableFormat(decodeTableFormat36);
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder30.setDecodeTableFormat(decodeTableFormat36);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj39 = uRLCodec0.decode((java.lang.Object) builder38);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "H000" + "'", str9, "H000");
        org.junit.Assert.assertNull(obj11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF-8" + "'", str12, "UTF-8");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "H" + "'", str14, "H");
        org.junit.Assert.assertNull(obj16);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertTrue("'" + decodeTableFormat18 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat18.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + decodeTableFormat32 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat32.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertTrue("'" + decodeTableFormat36 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat36.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
    }

    @Test
    public void test00456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00456");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("000100");
    }

    @Test
    public void test00457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00457");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("04313123131231312");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 04313123131231312");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00458");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("AKFB");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00459");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.encode("H000");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00460");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat1 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodeTableFormat(decodeTableFormat1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat3 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setDecodeTableFormat(decodeTableFormat3);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat5 = null;
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder2.setDecodeTableFormat(decodeTableFormat5);
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder2.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64 base64_9 = builder8.get();
        java.util.BitSet bitSet10 = null;
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet11, byteArray13);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray15);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray15);
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder20 = builder8.setEncodeTable(byteArray18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertTrue("'" + decodeTableFormat1 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat1.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + decodeTableFormat3 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat3.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base64_9);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
    }

    @Test
    public void test00461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00461");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi%2521");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("0");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: hi%2521");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi%2521" + "'", str2, "hi%2521");
    }

    @Test
    public void test00462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00462");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("45XDVY5O7LTU45O53XOQ====");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00463");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00464");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("ACQUC===");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ACQUC===");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00465");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray3);
        byte[] byteArray5 = new byte[] {};
        java.lang.String str7 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray5, false);
        byte[] byteArray8 = base32_4.encode(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray8);
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32(64, byteArray10, false, (byte) -1);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray14);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
    }

    @Test
    public void test00466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00466");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        int int1 = metaphone0.getMaxCodeLen();
        boolean boolean4 = metaphone0.isMetaphoneEqual("5246467650513d3d", "hi!");
        int int5 = metaphone0.getMaxCodeLen();
        java.lang.String str7 = metaphone0.encode("");
        org.apache.commons.codec.language.Soundex soundex10 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        java.lang.String str12 = soundex10.encode("\ufffd\ufffd\ufffd");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = metaphone0.encode((java.lang.Object) soundex10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
// flaky "11) test00466(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str12 + "' != '" + "A200" + "'", str12, "A200");
    }

    @Test
    public void test00467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00467");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A000");
        java.util.BitSet bitSet2 = null;
        java.util.BitSet bitSet4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_6 = builder5.get();
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray9 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray9);
        byte[] byteArray11 = uRLCodec8.decode(byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray11, false, codecPolicy13);
        byte[] byteArray16 = base64_14.decode("01230120022455012623010202");
        byte[] byteArray18 = base64_14.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder5.setDecodeTable(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray18, false);
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64(64, byteArray21);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray21);
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray21);
        byte[] byteArray25 = uRLCodec1.encode(byteArray21);
        org.apache.commons.codec.binary.Base64 base64_26 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet27 = null;
        java.util.BitSet bitSet28 = null;
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet28, byteArray30, false);
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet27, byteArray30);
        byte[] byteArray34 = base64_26.decode(byteArray33);
        char[] charArray35 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj36 = uRLCodec1.decode((java.lang.Object) charArray35);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type [C cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(base32_6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(charArray35);
        org.junit.Assert.assertArrayEquals(charArray35, new char[] {});
    }

    @Test
    public void test00468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00468");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("13");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.encode(obj2);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_7 = builder6.get();
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray10 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray12 = uRLCodec9.decode(byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64(0, byteArray12, false, codecPolicy14);
        byte[] byteArray17 = base64_15.decode("01230120022455012623010202");
        byte[] byteArray19 = base64_15.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder6.setDecodeTable(byteArray19);
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray19, false);
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64(64, byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray22);
        boolean boolean25 = org.apache.commons.codec.binary.Base64.isBase64(byteArray22);
        byte[] byteArray26 = uRLCodec1.decode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = uRLCodec1.decode("13");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: 13");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
    }

    @Test
    public void test00469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00469");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        byte[] byteArray6 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false, true);
        char[] charArray10 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray6);
        byte[] byteArray11 = org.apache.commons.codec.binary.Hex.decodeHex(charArray10);
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray11);
        java.lang.String str13 = base32_2.encodeAsString(byteArray12);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray15);
        java.lang.String str17 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray15);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray10);
        org.junit.Assert.assertArrayEquals(charArray10, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
// flaky "12) test00469(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str13 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str13, "\ufffd\ufffd\ufffd");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
    }

    @Test
    public void test00470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00470");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray2 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray2);
        byte[] byteArray4 = uRLCodec1.decode(byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false, codecPolicy6);
        byte[] byteArray9 = base64_7.decode("01230120022455012623010202");
        java.util.BitSet bitSet11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_13 = builder12.get();
        org.apache.commons.codec.net.URLCodec uRLCodec15 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray16 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray16);
        byte[] byteArray18 = uRLCodec15.decode(byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy20 = null;
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64(0, byteArray18, false, codecPolicy20);
        byte[] byteArray23 = base64_21.decode("01230120022455012623010202");
        byte[] byteArray25 = base64_21.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder12.setDecodeTable(byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray25, false);
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray28, false);
        byte[] byteArray31 = base64_7.encode(byteArray28);
        boolean boolean33 = base64_7.isInAlphabet("");
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(base32_13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test00471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00471");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder6.setDecodeTable(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray10);
        byte[] byteArray16 = quotedPrintableCodec2.encode(byteArray10);
        org.apache.commons.codec.net.URLCodec uRLCodec17 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray18 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray18);
        byte[] byteArray20 = uRLCodec17.decode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true);
        byte[] byteArray26 = quotedPrintableCodec2.encode(byteArray20);
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset29 = hex28.getCharset();
        java.lang.String str30 = quotedPrintableCodec2.decode("H000", charset29);
        org.apache.commons.codec.binary.Hex hex32 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset33 = hex32.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset33, false);
        java.lang.String str36 = quotedPrintableCodec2.encode("H000", charset33);
        java.util.BitSet bitSet37 = null;
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray39);
        byte[] byteArray41 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet37, byteArray39);
        char[] charArray43 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray41, false);
        org.apache.commons.codec.language.Soundex soundex44 = new org.apache.commons.codec.language.Soundex(charArray43);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj45 = quotedPrintableCodec2.encode((java.lang.Object) charArray43);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type [C cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 68, (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "H000" + "'", str30, "H000");
        org.junit.Assert.assertNotNull(charset33);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "H000" + "'", str36, "H000");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] {});
    }

    @Test
    public void test00472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00472");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("QUFFQQ0K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00473");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base32.Builder builder1 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_2 = builder1.get();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        byte[] byteArray7 = uRLCodec4.decode(byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(0, byteArray7, false, codecPolicy9);
        byte[] byteArray12 = base64_10.decode("01230120022455012623010202");
        byte[] byteArray14 = base64_10.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder1.setDecodeTable(byteArray14);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray14, false);
        java.math.BigInteger bigInteger18 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray17);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray24 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray17, (int) (byte) 100, (int) (byte) 10, true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(base32_2);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test00474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00474");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        byte[] byteArray8 = uRLCodec5.decode(byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray8, false, codecPolicy10);
        byte[] byteArray13 = base64_11.decode("01230120022455012623010202");
        byte[] byteArray15 = base64_11.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder2.setDecodeTable(byteArray15);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray15, false);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32((int) (byte) 0, byteArray15, true, (byte) 10, codecPolicy21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
    }

    @Test
    public void test00475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00475");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_1 = builder0.get();
        org.apache.commons.codec.binary.Base32 base32_2 = builder0.get();
        org.apache.commons.codec.binary.Base32 base32_3 = builder0.get();
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray8);
        byte[] byteArray12 = base64_4.decode(byteArray11);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder14 = builder0.setEncodeTable(byteArray11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(base32_1);
        org.junit.Assert.assertNotNull(base32_2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] {});
    }

    @Test
    public void test00476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00476");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.String str5 = uRLCodec0.decode("01230120022455012623010202");
        java.lang.String str7 = uRLCodec0.encode("hi!");
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = uRLCodec0.decode(obj8);
        org.apache.commons.codec.binary.Base32.Builder builder10 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_11 = builder10.get();
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder10.setEncodeTable(byteArray12);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder10.setEncodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder16 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_17 = builder16.get();
        byte[] byteArray18 = null;
        byte[] byteArray19 = base32_17.decode(byteArray18);
        org.apache.commons.codec.CodecPolicy codecPolicy20 = base32_17.getCodecPolicy();
        byte[] byteArray25 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, false, true);
        char[] charArray29 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray25);
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64(0, byteArray25);
        boolean boolean32 = base32_17.isInAlphabet(byteArray25, false);
        org.apache.commons.codec.net.URLCodec uRLCodec34 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray35 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray36 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray35);
        byte[] byteArray37 = uRLCodec34.decode(byteArray35);
        org.apache.commons.codec.CodecPolicy codecPolicy39 = null;
        org.apache.commons.codec.binary.Base64 base64_40 = new org.apache.commons.codec.binary.Base64(0, byteArray37, false, codecPolicy39);
        byte[] byteArray42 = base64_40.decode("01230120022455012623010202");
        byte[] byteArray44 = base64_40.decode("");
        byte[] byteArray45 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray44);
        boolean boolean46 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray45);
        boolean boolean48 = base32_17.isInAlphabet(byteArray45, true);
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder10.setDecodeTable(byteArray45);
        byte[] byteArray50 = uRLCodec0.encode(byteArray45);
        java.lang.String str52 = uRLCodec0.decode("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str55 = uRLCodec0.encode("", "DQo=");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: DQo=");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "01230120022455012623010202" + "'", str5, "01230120022455012623010202");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "hi%21" + "'", str7, "hi%21");
        org.junit.Assert.assertNull(obj9);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(base32_11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(base32_17);
        org.junit.Assert.assertNull(byteArray19);
        org.junit.Assert.assertTrue("'" + codecPolicy20 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy20.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
    }

    @Test
    public void test00477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00477");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.String str5 = quotedPrintableCodec2.encode("", "UTF-8");
        java.lang.Object obj6 = null;
        java.lang.Object obj7 = quotedPrintableCodec2.decode(obj6);
        java.nio.charset.Charset charset9 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset9);
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset13 = hex12.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec15 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset13, false);
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex(charset13);
        java.lang.String str17 = quotedPrintableCodec10.encode("A", charset13);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset13);
        java.lang.String str19 = quotedPrintableCodec2.encode("000100", charset13);
        java.util.BitSet bitSet20 = null;
        char[] charArray21 = new char[] {};
        byte[] byteArray22 = org.apache.commons.codec.binary.Hex.decodeHex(charArray21);
        byte[] byteArray23 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray22);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray22, false);
        byte[] byteArray26 = quotedPrintableCodec2.decode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = quotedPrintableCodec2.decode("", "00a141");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 00a141");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNull(obj7);
        org.junit.Assert.assertNotNull(charset13);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "A" + "'", str17, "A");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "000100" + "'", str19, "000100");
        org.junit.Assert.assertNotNull(charArray21);
        org.junit.Assert.assertArrayEquals(charArray21, new char[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
    }

    @Test
    public void test00478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00478");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00479");
        byte[] byteArray1 = null;
        byte[] byteArray6 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray6);
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray7, false);
        org.apache.commons.codec.binary.Base32.Builder builder11 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_12 = builder11.get();
        byte[] byteArray13 = null;
        byte[] byteArray14 = base32_12.decode(byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = base32_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(10, byteArray7, true, codecPolicy15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) ' ', byteArray1, true, (byte) 0, codecPolicy15);
        org.apache.commons.codec.binary.Base32.Builder builder19 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray23 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray23, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder19.setDecodeTable(byteArray23);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray23);
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray28);
        byte[] byteArray32 = base32_17.encode(byteArray28, (int) (byte) 100, (int) (short) 0);
        java.lang.Class<?> wildcardClass33 = byteArray32.getClass();
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(base32_12);
        org.junit.Assert.assertNull(byteArray14);
        org.junit.Assert.assertTrue("'" + codecPolicy15 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy15.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test00480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00480");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec0.encode(obj4);
        java.lang.String str6 = uRLCodec0.getEncoding();
        java.util.BitSet bitSet7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_9 = builder8.get();
        org.apache.commons.codec.net.URLCodec uRLCodec11 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray12 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray12);
        byte[] byteArray14 = uRLCodec11.decode(byteArray12);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64(0, byteArray14, false, codecPolicy16);
        byte[] byteArray19 = base64_17.decode("01230120022455012623010202");
        byte[] byteArray21 = base64_17.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder8.setDecodeTable(byteArray21);
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray21, false);
        byte[] byteArray25 = uRLCodec0.encode(byteArray21);
        java.lang.String str26 = uRLCodec0.getDefaultCharset();
        java.util.BitSet bitSet27 = null;
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray31 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet27, byteArray29, false);
        byte[] byteArray32 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray31);
        java.lang.String str34 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray33);
        byte[] byteArray35 = uRLCodec0.encode(byteArray33);
        java.util.BitSet bitSet37 = null;
        org.apache.commons.codec.binary.Base32.Builder builder38 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_39 = builder38.get();
        org.apache.commons.codec.net.URLCodec uRLCodec41 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray42 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray42);
        byte[] byteArray44 = uRLCodec41.decode(byteArray42);
        org.apache.commons.codec.CodecPolicy codecPolicy46 = null;
        org.apache.commons.codec.binary.Base64 base64_47 = new org.apache.commons.codec.binary.Base64(0, byteArray44, false, codecPolicy46);
        byte[] byteArray49 = base64_47.decode("01230120022455012623010202");
        byte[] byteArray51 = base64_47.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder52 = builder38.setDecodeTable(byteArray51);
        byte[] byteArray54 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet37, byteArray51, false);
        byte[] byteArray55 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray51);
        org.apache.commons.codec.binary.Base32.Builder builder57 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_58 = builder57.get();
        byte[] byteArray59 = null;
        byte[] byteArray60 = base32_58.decode(byteArray59);
        org.apache.commons.codec.CodecPolicy codecPolicy61 = base32_58.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_62 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray51, false, codecPolicy61);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj63 = uRLCodec0.encode((java.lang.Object) codecPolicy61);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.CodecPolicy cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "UTF-8" + "'", str6, "UTF-8");
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(base32_9);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "UTF-8" + "'", str26, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "" + "'", str34, "");
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(base32_39);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] {});
        org.junit.Assert.assertNotNull(builder57);
        org.junit.Assert.assertNotNull(base32_58);
        org.junit.Assert.assertNull(byteArray60);
        org.junit.Assert.assertTrue("'" + codecPolicy61 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy61.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00481");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("AAAQA===");
    }

    @Test
    public void test00482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00482");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        java.lang.String str6 = soundex2.encode("01230120022455012623010202");
        soundex2.setMaxLength(100);
        int int11 = soundex2.difference("", "04");
        java.lang.String str13 = soundex2.encode("\ufffd\ufffd\ufffd");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
// flaky "13) test00482(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str13 + "' != '" + "A200" + "'", str13, "A200");
    }

    @Test
    public void test00483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00483");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("RFFvPQ0K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00484");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder3 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_4 = builder3.get();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray9, false, codecPolicy11);
        byte[] byteArray14 = base64_12.decode("01230120022455012623010202");
        byte[] byteArray16 = base64_12.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder3.setDecodeTable(byteArray16);
        byte[] byteArray18 = base32_2.encode(byteArray16);
        byte[] byteArray19 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = base32_2.isInAlphabet(byteArray19, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local3>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(base32_4);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
    }

    @Test
    public void test00485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00485");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray5, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_10 = builder9.get();
        byte[] byteArray11 = null;
        byte[] byteArray12 = base32_10.decode(byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base32_10.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(10, byteArray5, true, codecPolicy13);
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray5, true);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32(1, byteArray16);
        boolean boolean19 = base32_17.isInAlphabet((byte) 10);
        byte[] byteArray20 = null;
        byte[] byteArray21 = base32_17.decode(byteArray20);
        byte[] byteArray22 = null;
        java.lang.String str23 = base32_17.encodeToString(byteArray22);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(base32_10);
        org.junit.Assert.assertNull(byteArray12);
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNull(byteArray16);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertNull(str23);
    }

    @Test
    public void test00486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00486");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        byte[] byteArray3 = uRLCodec0.decode(byteArray1);
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray1);
        boolean boolean5 = org.apache.commons.codec.binary.Base64.isBase64(byteArray4);
        java.math.BigInteger bigInteger6 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray10 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, (int) (short) 0, (-1), false);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -2");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(bigInteger6);
    }

    @Test
    public void test00487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00487");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("01230120022455012623010202", false);
        soundex2.setMaxLength((int) ' ');
        java.lang.String str6 = soundex2.encode("01230120022455012623010202");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic7 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean10 = colognePhonetic7.isEncodeEqual("", "13");
        boolean boolean13 = colognePhonetic7.isEncodeEqual("A000", "");
        java.lang.String str15 = colognePhonetic7.encode("");
        java.lang.String str17 = colognePhonetic7.encode("");
        java.lang.String str19 = colognePhonetic7.colognePhonetic("hi%2521");
        boolean boolean22 = colognePhonetic7.isEncodeEqual("44513d3d", "hi%252521");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = soundex2.encode((java.lang.Object) boolean22);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0" + "'", str19, "0");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test00488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00488");
        byte[] byteArray2 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(0, byteArray2, false, codecPolicy4);
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray7 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray7);
        byte[] byteArray9 = uRLCodec6.decode(byteArray7);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true, false);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, true);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray9);
        byte[] byteArray16 = base64_5.encode(byteArray9);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder21 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat22 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setDecodeTableFormat(decodeTableFormat22);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setUrlSafe(true);
        byte[] byteArray26 = null;
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder23.setLineSeparator(byteArray26);
        byte[] byteArray32 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32, false, true);
        char[] charArray36 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray32);
        byte[] byteArray37 = org.apache.commons.codec.binary.Hex.decodeHex(charArray36);
        org.apache.commons.codec.binary.Base32 base32_39 = new org.apache.commons.codec.binary.Base32((int) 'a', byteArray37, true);
        org.apache.commons.codec.CodecPolicy codecPolicy40 = base32_39.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder41 = builder23.setDecodingPolicy(codecPolicy40);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_42 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray18, true, codecPolicy40);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [RFFvPQ==??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 82, (byte) 70, (byte) 70, (byte) 118, (byte) 80, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 68, (byte) 81, (byte) 111, (byte) 61 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertTrue("'" + decodeTableFormat22 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat22.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray36);
        org.junit.Assert.assertArrayEquals(charArray36, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + codecPolicy40 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy40.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder41);
    }

    @Test
    public void test00489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00489");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        int int7 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen(3);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec();
        java.nio.charset.Charset charset11 = quotedPrintableCodec10.getCharset();
        org.apache.commons.codec.binary.Hex hex12 = new org.apache.commons.codec.binary.Hex(charset11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = metaphone0.encode((java.lang.Object) charset11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(charset11);
    }

    @Test
    public void test00490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00490");
        org.apache.commons.codec.binary.Base64 base64_0 = new org.apache.commons.codec.binary.Base64();
        java.util.BitSet bitSet1 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray5, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_10 = builder9.get();
        byte[] byteArray11 = null;
        byte[] byteArray12 = base32_10.decode(byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base32_10.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(10, byteArray5, true, codecPolicy13);
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray5, true);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray5);
        boolean boolean19 = base64_0.isInAlphabet(byteArray17, false);
        org.apache.commons.codec.binary.Base32.Builder builder21 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray25 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder21.setDecodeTable(byteArray25);
        byte[] byteArray30 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray25);
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray30);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.binary.Base32.Builder builder35 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_36 = builder35.get();
        org.apache.commons.codec.net.URLCodec uRLCodec38 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray39 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray39);
        byte[] byteArray41 = uRLCodec38.decode(byteArray39);
        org.apache.commons.codec.CodecPolicy codecPolicy43 = null;
        org.apache.commons.codec.binary.Base64 base64_44 = new org.apache.commons.codec.binary.Base64(0, byteArray41, false, codecPolicy43);
        byte[] byteArray46 = base64_44.decode("01230120022455012623010202");
        byte[] byteArray48 = base64_44.decode("");
        org.apache.commons.codec.binary.Base32.Builder builder49 = builder35.setDecodeTable(byteArray48);
        byte[] byteArray50 = base32_34.encode(byteArray48);
        java.lang.String str51 = base64_31.encodeToString(byteArray50);
        java.lang.String str52 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray50);
        boolean boolean54 = base64_0.isInAlphabet(byteArray50, false);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(base32_10);
        org.junit.Assert.assertNull(byteArray12);
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNull(byteArray16);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(base32_36);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) -45, (byte) 93, (byte) -73, (byte) -45, (byte) 93, (byte) -76, (byte) -45, (byte) 109, (byte) -72, (byte) -25, (byte) -99, (byte) 53, (byte) -37, (byte) -83, (byte) -73, (byte) -45, (byte) 93, (byte) 54, (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "" + "'", str51, "");
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
    }

    @Test
    public void test00491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00491");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("ACQUC=3D=3D=3D");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ACQUC=3D=3D=3D");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00492");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("UTF-8");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 5.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00493");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset7 = hex6.getCharset();
        java.lang.String str8 = quotedPrintableCodec1.decode("13", charset7);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset7, false);
        java.lang.String str12 = quotedPrintableCodec10.decode("");
        java.lang.String str14 = quotedPrintableCodec10.decode("01230120022455012623010202");
        byte[] byteArray15 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray15);
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray16);
        byte[] byteArray18 = quotedPrintableCodec10.encode(byteArray16);
        java.lang.String str20 = quotedPrintableCodec10.decode("D000");
        org.apache.commons.codec.binary.Base32.Builder builder22 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_23 = builder22.get();
        byte[] byteArray24 = null;
        byte[] byteArray25 = base32_23.decode(byteArray24);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base32_23.getCodecPolicy();
        org.apache.commons.codec.net.URLCodec uRLCodec27 = new org.apache.commons.codec.net.URLCodec();
        byte[] byteArray28 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray28);
        byte[] byteArray30 = uRLCodec27.decode(byteArray28);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray28);
        boolean boolean33 = base32_23.isInAlphabet(byteArray31, true);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray31);
        byte[] byteArray37 = null;
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64((int) (byte) -1, byteArray37, false);
        java.nio.charset.Charset charset40 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec42 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset40, false);
        java.lang.String str45 = quotedPrintableCodec42.encode("", "UTF-8");
        org.apache.commons.codec.binary.Base32.Builder builder46 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray50 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray50, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder54 = builder46.setDecodeTable(byteArray50);
        byte[] byteArray55 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray50);
        byte[] byteArray56 = quotedPrintableCodec42.encode(byteArray50);
        java.lang.String str57 = base64_39.encodeToString(byteArray50);
        org.apache.commons.codec.CodecPolicy codecPolicy58 = base64_39.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_59 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray34, true, codecPolicy58);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj60 = quotedPrintableCodec10.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Boolean cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "13" + "'", str8, "13");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "01230120022455012623010202" + "'", str14, "01230120022455012623010202");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "D000" + "'", str20, "D000");
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(base32_23);
        org.junit.Assert.assertNull(byteArray25);
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "" + "'", str45, "");
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 61, (byte) 48, (byte) 48, (byte) 61, (byte) 48, (byte) 49, (byte) 61, (byte) 48, (byte) 48 });
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "AAEA" + "'", str57, "AAEA");
        org.junit.Assert.assertTrue("'" + codecPolicy58 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy58.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00494");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.charset.Charset charset2 = hex1.getCharset();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex1.decode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset2);
    }

    @Test
    public void test00495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00495");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("000100", "01230120022455012623010202");
        boolean boolean6 = metaphone0.isMetaphoneEqual("", "AAAQA%EF%BF%BD%EF%BF%BD%EF%BF%BD");
        int int7 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen(3);
        java.lang.String str11 = metaphone0.metaphone("BUFA====");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "BF" + "'", str11, "BF");
    }

    @Test
    public void test00496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00496");
        byte[] byteArray1 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray1);
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray2, false);
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray2);
        boolean boolean6 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray5);
        char[] charArray7 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray5);
        org.apache.commons.codec.language.Soundex soundex8 = new org.apache.commons.codec.language.Soundex(charArray7);
        java.lang.String str10 = soundex8.encode("41414541");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = soundex8.encode("UTF");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: U (index=20)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(charArray7);
        org.junit.Assert.assertArrayEquals(charArray7, new char[] {});
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test00497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00497");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        char[] charArray6 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, false);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray13 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder9.setDecodeTable(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 100, byteArray18);
        char[] charArray23 = null;
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (short) 0, false, charArray23, 10);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray18, true);
        int int29 = org.apache.commons.codec.binary.Hex.decodeHex(charArray6, byteArray18, 0);
        org.apache.commons.codec.language.Soundex soundex30 = new org.apache.commons.codec.language.Soundex(charArray6);
        soundex30.setMaxLength(0);
        java.lang.Class<?> wildcardClass33 = soundex30.getClass();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charArray6);
        org.junit.Assert.assertArrayEquals(charArray6, new char[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(wildcardClass33);
    }

    @Test
    public void test00498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00498");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy3);
        byte[] byteArray8 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false, true);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8);
        byte[] byteArray13 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
        java.lang.String str14 = base64_4.encodeAsString(byteArray13);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray13);
        boolean boolean16 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        java.math.BigInteger bigInteger17 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray13);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13, false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', '0', '0', '1', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "AAEA" + "'", str14, "AAEA");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(bigInteger17);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "000100" + "'", str19, "000100");
    }

    @Test
    public void test00499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00499");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder0.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder0.setHexDecodeTable(true);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder12.setHexDecodeTable(false);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setLineLength((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_17 = builder14.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test00500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00500");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64("");
        byte[] byteArray4 = quotedPrintableCodec1.encode(byteArray3);
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset7 = hex6.getCharset();
        java.lang.String str8 = quotedPrintableCodec1.decode("13", charset7);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset7, false);
        java.lang.String str12 = quotedPrintableCodec10.decode("");
        java.nio.charset.Charset charset13 = quotedPrintableCodec10.getCharset();
        org.apache.commons.codec.binary.Base64.Builder builder14 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat15 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder14.setDecodeTableFormat(decodeTableFormat15);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat17 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder14.setDecodeTableFormat(decodeTableFormat17);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder18.setLineLength(3);
        org.apache.commons.codec.binary.Base32.Builder builder21 = org.apache.commons.codec.binary.Base32.builder();
        org.apache.commons.codec.binary.Base32 base32_22 = builder21.get();
        byte[] byteArray23 = null;
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder21.setEncodeTable(byteArray23);
        byte[] byteArray25 = null;
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder21.setEncodeTable(byteArray25);
        org.apache.commons.codec.binary.Base32 base32_27 = builder26.get();
        org.apache.commons.codec.binary.Hex hex28 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base32.Builder builder29 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray33 = new byte[] { (byte) 0, (byte) 1, (byte) 0 };
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray33, false, true);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder29.setDecodeTable(byteArray33);
        byte[] byteArray38 = hex28.encode(byteArray33);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray33);
        byte[] byteArray42 = base32_27.encode(byteArray39, 0, (int) (short) 10);
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder18.setLineSeparator(byteArray39);
        org.apache.commons.codec.binary.Base64.Builder builder45 = builder18.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder18.setLineLength(4);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj48 = quotedPrintableCodec10.decode((java.lang.Object) builder47);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "13" + "'", str8, "13");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(charset13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + decodeTableFormat15 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat15.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertTrue("'" + decodeTableFormat17 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat17.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(base32_22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(base32_27);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 0, (byte) 1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 65, (byte) 65, (byte) 69, (byte) 65 });
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 48, (byte) 48, (byte) 48, (byte) 49, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
    }
}
