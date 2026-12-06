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
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00002");
        java.lang.String str0 = org.apache.commons.codec.binary.Hex.DEFAULT_CHARSET_NAME;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "UTF-8" + "'", str0, "UTF-8");
    }

    @Test
    public void test00003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00003");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00004");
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
    public void test00005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00005");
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
    public void test00006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00006");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00007");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00008");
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
    public void test00009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00009");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_6 = new org.apache.commons.codec.binary.Base32(1, byteArray5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00010");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.encode("0a");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00011");
        char[] charArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        // The following exception was thrown during execution in test generation
        try {
            int int4 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray2, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
    }

    @Test
    public void test00012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00012");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = base64_1.decode((java.lang.Object) 1.0f);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00013");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x20 at index 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
    }

    @Test
    public void test00014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00014");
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
    public void test00015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00015");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        java.nio.charset.Charset charset2 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset2, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = base32_1.decode((java.lang.Object) quotedPrintableCodec4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00016");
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
    public void test00017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00017");
        char[] charArray3 = new char[] { '4', 'a', '#' };
        byte[] byteArray7 = new byte[] { (byte) -1, (byte) 1, (byte) 1 };
        // The following exception was thrown during execution in test generation
        try {
            int int9 = org.apache.commons.codec.binary.Hex.decodeHex(charArray3, byteArray7, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 3.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray3);
        org.junit.Assert.assertArrayEquals(charArray3, new char[] { '4', 'a', '#' });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) -1, (byte) 1, (byte) 1 });
    }

    @Test
    public void test00018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00018");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray5, false, (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00019");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.encode("A000");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00020");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00021");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00022");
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
    public void test00023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00023");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00024");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = quotedPrintableCodec1.encode("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00025");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("0a");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00026");
        java.lang.String str0 = org.apache.commons.codec.language.Soundex.US_ENGLISH_MAPPING_STRING;
        org.junit.Assert.assertEquals("'" + str0 + "' != '" + "01230120022455012623010202" + "'", str0, "01230120022455012623010202");
    }

    @Test
    public void test00027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00027");
        byte[] byteArray6 = new byte[] { (byte) 1, (byte) 10, (byte) 0, (byte) 100, (byte) 0 };
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [???d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 1, (byte) 10, (byte) 0, (byte) 100, (byte) 0 });
    }

    @Test
    public void test00028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00028");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("A000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00029");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00030");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean2 = base64_1.isUrlSafe();
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = base64_1.decode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test00031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00031");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00032");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("hi!", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00033");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = hex1.decode(byteArray6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
    }

    @Test
    public void test00034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00034");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        // The following exception was thrown during execution in test generation
        try {
            int int4 = soundex1.difference("UTF-8", "01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: U (index=20)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00035");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder14 = builder0.setEncodeTable(byteArray13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00036");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: ");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00037");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.encode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00038");
        byte[] byteArray0 = null;
        java.lang.String str1 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test00039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00039");
        char char0 = org.apache.commons.codec.language.Soundex.SILENT_MARKER;
        org.junit.Assert.assertTrue("'" + char0 + "' != '" + '-' + "'", char0 == '-');
    }

    @Test
    public void test00040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00040");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        org.apache.commons.codec.language.Soundex soundex11 = new org.apache.commons.codec.language.Soundex(charArray8);
        // The following exception was thrown during execution in test generation
        try {
            int int14 = soundex11.difference("0a", "HUYEC=00=00=00");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
    }

    @Test
    public void test00041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00041");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        java.lang.String str7 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = uRLCodec1.encode((java.lang.Object) str7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "0a" + "'", str7, "0a");
    }

    @Test
    public void test00042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00042");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 01230120022455012623010202");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00043");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("0a");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0a");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00044");
        char[] charArray2 = new char[] { 'a', 'a' };
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            int int15 = org.apache.commons.codec.binary.Hex.decodeHex(charArray2, byteArray11, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray2);
        org.junit.Assert.assertArrayEquals(charArray2, new char[] { 'a', 'a' });
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test00045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00045");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        org.apache.commons.codec.binary.Hex hex2 = new org.apache.commons.codec.binary.Hex();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = uRLCodec1.encode((java.lang.Object) hex2);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Hex cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00046");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.decode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00047");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray1, true);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        byte[] byteArray9 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray13 = base64_3.encode(byteArray10, (int) (byte) 0, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 6 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00048");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = soundex1.encode((java.lang.Object) (short) 100);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00049");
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
    public void test00050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00050");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00051");
        int int0 = org.apache.commons.codec.binary.BaseNCodec.MIME_CHUNK_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 76 + "'", int0 == 76);
    }

    @Test
    public void test00052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00052");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00053");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj4 = soundex0.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
    }

    @Test
    public void test00054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00054");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) (byte) 1, byteArray1, false, (byte) 100, codecPolicy4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00055");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec1.encode("hi!");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00056");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec2.decode(obj3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec2.encode("01230120022455012623010202", "HUYEC\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj4);
    }

    @Test
    public void test00057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00057");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(true);
        boolean boolean2 = base64_1.isStrictDecoding();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false, false, 100);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj18 = base64_1.decode((java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
    }

    @Test
    public void test00058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00058");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray2 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray1);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00059");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(100, byteArray4, true);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [?d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
    }

    @Test
    public void test00060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00060");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("HUYEC\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: HUYEC???");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00061");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00062");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("hi!");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: hi!");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00063");
        char[] charArray5 = new char[] { '#', 'a', '-', 'a', '#' };
        byte[] byteArray6 = null;
        // The following exception was thrown during execution in test generation
        try {
            int int8 = org.apache.commons.codec.binary.Hex.decodeHex(charArray5, byteArray6, 4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 5.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray5);
        org.junit.Assert.assertArrayEquals(charArray5, new char[] { '#', 'a', '-', 'a', '#' });
    }

    @Test
    public void test00064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00064");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00065");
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
    public void test00066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00066");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00067");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("UTF-8");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00068");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00069");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        java.lang.String str7 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray4);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray4);
        byte[] byteArray9 = quotedPrintableCodec1.encode(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = quotedPrintableCodec1.encode("A000", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "0a" + "'", str7, "0a");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00070");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.nio.ByteBuffer byteBuffer2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex0.decode(byteBuffer2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00071");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00072");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.Class<?> wildcardClass8 = uRLCodec1.getClass();
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test00073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00073");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder5 = builder2.setEncodeTable(byteArray4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00074");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray2);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray3);
        java.lang.Class<?> wildcardClass5 = base32_4.getClass();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test00075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00075");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy2 = base64_1.getCodecPolicy();
        byte[] byteArray3 = null;
        // The following exception was thrown during execution in test generation
        try {
            long long4 = base64_1.getEncodedLength(byteArray3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"array\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + codecPolicy2 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy2.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00076");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str12 = uRLCodec1.encode("", "hi!");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: hi!");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
    }

    @Test
    public void test00077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00077");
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
    public void test00078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00078");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00079");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64((int) (byte) 10, byteArray1, true);
        boolean boolean4 = base64_3.isStrictDecoding();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test00080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00080");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec5 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(1, byteArray8, true);
        byte[] byteArray11 = uRLCodec5.encode(byteArray8);
        java.lang.String str12 = uRLCodec5.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = quotedPrintableCodec1.encode((java.lang.Object) uRLCodec5);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.net.URLCodec cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
    }

    @Test
    public void test00081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00081");
        byte[] byteArray0 = null;
        byte[] byteArray4 = null;
        char[] charArray12 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, (int) (byte) 10, (int) (short) 0, false, charArray12, (int) (byte) 0);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (-1), (int) (short) -1, true, charArray12, (int) (short) 0);
        byte[] byteArray20 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false);
        // The following exception was thrown during execution in test generation
        try {
            int int26 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12, byteArray20, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00082");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        java.lang.String str6 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray3);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray3);
        java.lang.Class<?> wildcardClass9 = byteArray3.getClass();
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test00083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00083");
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
    public void test00084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00084");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        java.lang.String str2 = soundex0.encode("0a");
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        byte[] byteArray19 = uRLCodec4.decode(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = soundex0.encode((java.lang.Object) byteArray19);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
    }

    @Test
    public void test00085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00085");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.decode("0A", "HUYEC\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00086");
        int int0 = org.apache.commons.codec.binary.BaseNCodec.PEM_CHUNK_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 64 + "'", int0 == 64);
    }

    @Test
    public void test00087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00087");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("Cg==");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: Cg==");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00088");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec4.encode("UTF-8", "0affff01ff00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0affff01ff00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
    }

    @Test
    public void test00089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00089");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        java.lang.String str5 = soundex0.soundex("");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        byte[] byteArray9 = null;
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setDecodeTable(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = soundex0.encode((java.lang.Object) byteArray9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
    }

    @Test
    public void test00090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00090");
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
    public void test00091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00091");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00092");
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(4, byteArray4, false, (byte) 1, codecPolicy13);
        char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("");
        // The following exception was thrown during execution in test generation
        try {
            int int20 = org.apache.commons.codec.binary.Hex.decodeHex(charArray16, byteArray18, 100);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '0', 'A' });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
    }

    @Test
    public void test00093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00093");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00094");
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
    public void test00095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00095");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        java.lang.String str3 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj6 = uRLCodec1.decode((java.lang.Object) (byte) 1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type java.lang.Byte cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test00096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00096");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        byte[] byteArray19 = uRLCodec4.decode(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder20 = builder2.setEncodeTable(byteArray19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
    }

    @Test
    public void test00097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00097");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("0a");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0a");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00098");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00099");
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
    public void test00100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00100");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(1, byteArray7, true);
        byte[] byteArray10 = uRLCodec4.encode(byteArray7);
        java.lang.String str11 = uRLCodec4.getDefaultCharset();
        java.lang.String str12 = uRLCodec4.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder13 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodingPolicy(codecPolicy14);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder15.setDecodeTable(byteArray20);
        byte[] byteArray22 = uRLCodec4.decode(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder23 = builder0.setEncodeTable(byteArray20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00101");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00102");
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
    public void test00103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00103");
        org.apache.commons.codec.binary.Base64 base64_2 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean3 = base64_2.isUrlSafe();
        byte[] byteArray5 = base64_2.decode("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) '#', byteArray5, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [Q1~]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
    }

    @Test
    public void test00104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00104");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.lang.String str2 = hex0.getCharsetName();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex0.encode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
    }

    @Test
    public void test00105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00105");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("KK");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: KK");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00106");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        org.apache.commons.codec.binary.Base64 base64_4 = builder0.get();
        java.lang.Class<?> wildcardClass5 = builder0.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(base64_4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test00107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00107");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = new byte[] { (byte) 10 };
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        java.lang.String str5 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray2);
        boolean boolean6 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray2);
        java.lang.Class<?> wildcardClass7 = byteArray2.getClass();
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0a" + "'", str5, "0a");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test00108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00108");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15, false, false, 100);
        byte[] byteArray22 = quotedPrintableCodec6.encode(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder23 = builder0.setEncodeTable(byteArray15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00109");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet("UTF-8");
        java.util.BitSet bitSet4 = null;
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = new byte[] { (byte) 10 };
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        byte[] byteArray10 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet4, byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray13 = base32_1.encode(byteArray10, 64, (int) '-');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 64 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00110");
        byte[] byteArray0 = null;
        java.lang.String str1 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray0);
        org.junit.Assert.assertNull(str1);
    }

    @Test
    public void test00111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00111");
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
    public void test00112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00112");
        org.apache.commons.codec.binary.Base64.Builder builder1 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy2 = null;
        org.apache.commons.codec.binary.Base64.Builder builder3 = builder1.setDecodingPolicy(codecPolicy2);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder3.setDecodeTable(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base64 base64_18 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base64_18.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((-1), byteArray14, true, (byte) 0, codecPolicy19);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64((-1), byteArray10, false, codecPolicy19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [PTBB]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "50544242" + "'", str11, "50544242");
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00113");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("hi!");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00114");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        byte[] byteArray5 = new byte[] { (byte) 100, (byte) 10, (byte) 10 };
        boolean boolean7 = base32_1.isInAlphabet(byteArray5, false);
        byte[] byteArray8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = base32_1.isInAlphabet(byteArray8, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local3>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 100, (byte) 10, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test00115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00115");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        soundex1.setMaxLength(76);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = soundex1.soundex("hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00116");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("0affff01ff00");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00117");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        org.apache.commons.codec.binary.Base32.Builder builder3 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder3.setDecodeTable(byteArray4);
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setDecodeTable(byteArray6);
        java.util.BitSet bitSet8 = null;
        java.util.BitSet bitSet9 = null;
        byte[] byteArray11 = new byte[] { (byte) 10 };
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray11, false);
        byte[] byteArray14 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet8, byteArray11);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray11);
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder5.setDecodeTable(byteArray11);
        java.util.BitSet bitSet17 = null;
        byte[] byteArray19 = new byte[] { (byte) 10 };
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray19, false);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray19);
        boolean boolean23 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray19);
        java.lang.String str25 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray19, false);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder16.setDecodeTable(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder0.setDecodeTable(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder28 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray29 = null;
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder28.setDecodeTable(byteArray29);
        byte[] byteArray31 = null;
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder30.setDecodeTable(byteArray31);
        java.util.BitSet bitSet33 = null;
        java.util.BitSet bitSet34 = null;
        byte[] byteArray36 = new byte[] { (byte) 10 };
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet34, byteArray36, false);
        byte[] byteArray39 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet33, byteArray36);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray36);
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder30.setDecodeTable(byteArray36);
        java.util.BitSet bitSet42 = null;
        byte[] byteArray44 = new byte[] { (byte) 10 };
        byte[] byteArray46 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet42, byteArray44, false);
        java.lang.String str47 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray44);
        boolean boolean48 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray44);
        java.lang.String str50 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray44, false);
        org.apache.commons.codec.binary.Base32.Builder builder51 = builder41.setDecodeTable(byteArray44);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder52 = builder27.setEncodeTable(byteArray44);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0a" + "'", str22, "0a");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "0A" + "'", str25, "0A");
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] {});
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "0a" + "'", str47, "0a");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "0A" + "'", str50, "0A");
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test00118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00118");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (byte) 100);
        java.lang.Object obj2 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = base64_1.decode(obj2);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00119");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        java.lang.String str1 = uRLCodec0.getDefaultCharset();
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "UTF-8" + "'", str1, "UTF-8");
    }

    @Test
    public void test00120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00120");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex0.decode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00121");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        java.nio.ByteBuffer byteBuffer2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex1.decode(byteBuffer2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00122");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray2);
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((-1), byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = base64_7.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray2, false, codecPolicy8);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray2, (int) 'a', (-1), true);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -2");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy8 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy8.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00123");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet((byte) 10);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        java.lang.String str9 = base32_1.encodeAsString(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder15 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray16 = null;
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder15.setDecodeTable(byteArray16);
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder17.setDecodeTable(byteArray18);
        java.util.BitSet bitSet20 = null;
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray23);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder17.setDecodeTable(byteArray23);
        java.util.BitSet bitSet29 = null;
        byte[] byteArray31 = new byte[] { (byte) 10 };
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet29, byteArray31, false);
        java.lang.String str34 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray31);
        boolean boolean35 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray31);
        java.lang.String str37 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray31, false);
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder28.setDecodeTable(byteArray31);
        char[] charArray40 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray31, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, (int) ' ', (int) '#', true, charArray40, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 3");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HUYEC\000\000\000" + "'", str9, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "0a" + "'", str34, "0a");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "0A" + "'", str37, "0A");
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(charArray40);
        org.junit.Assert.assertArrayEquals(charArray40, new char[] { '0', 'A' });
    }

    @Test
    public void test00124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00124");
        byte[] byteArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00125");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00126");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setPadding((byte) 10);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false, false, 100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder18 = builder2.setEncodeTable(byteArray11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
    }

    @Test
    public void test00127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00127");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 10);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00128");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        java.lang.String str7 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str10 = uRLCodec1.decode("A000", "01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 01230120022455012623010202");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
    }

    @Test
    public void test00129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00129");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.binary.Base64.Builder builder2 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setUrlSafe(true);
        java.nio.charset.Charset charset5 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec7.decode(obj8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false);
        byte[] byteArray14 = quotedPrintableCodec7.encode(byteArray13);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, true, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder2.setDecodeTable(byteArray17);
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean21 = base64_20.isUrlSafe();
        byte[] byteArray23 = base64_20.decode("UTF-8");
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder18.setDecodeTable(byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj25 = hex0.decode((java.lang.Object) builder24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class org.apache.commons.codec.binary.Base64$Builder cannot be cast to class [C (org.apache.commons.codec.binary.Base64$Builder is in unnamed module of loader 'app'; [C is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNull(obj9);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertNotNull(builder24);
    }

    @Test
    public void test00130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00130");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = uRLCodec1.encode("Cg", "0affff01ff00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0affff01ff00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
    }

    @Test
    public void test00131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00131");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        org.apache.commons.codec.binary.Base64 base64_4 = builder0.get();
        org.apache.commons.codec.binary.Base32.Builder builder5 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setLineLength((int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = base64_4.encode((java.lang.Object) 'a');
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(base64_4);
        org.junit.Assert.assertNotNull(builder7);
    }

    @Test
    public void test00132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00132");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.lang.String str2 = hex0.getCharsetName();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, false, false, 100);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray18 = hex0.decode(byteArray17);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x50 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
    }

    @Test
    public void test00133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00133");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("0A");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00134");
        org.apache.commons.codec.binary.Base64.Builder builder0 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setUrlSafe(true);
        java.nio.charset.Charset charset3 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec5 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3, false);
        java.lang.Object obj6 = null;
        java.lang.Object obj7 = quotedPrintableCodec5.decode(obj6);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false);
        byte[] byteArray12 = quotedPrintableCodec5.encode(byteArray11);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true, false);
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder0.setDecodeTable(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray20 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray15, (-1), (int) '4', true);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNull(obj7);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(builder16);
    }

    @Test
    public void test00135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00135");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = uRLCodec1.encode("A000", "PTBB");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: PTBB");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
    }

    @Test
    public void test00136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00136");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean14 = base32_12.isInAlphabet((byte) 10);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        java.lang.String str20 = base32_12.encodeAsString(byteArray19);
        boolean boolean21 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray19);
        byte[] byteArray22 = quotedPrintableCodec10.decode(byteArray19);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray22, false, (byte) 1);
        byte[] byteArray26 = uRLCodec1.decode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = uRLCodec1.decode("01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "HUYEC\000\000\000" + "'", str20, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
    }

    @Test
    public void test00137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00137");
        java.util.BitSet bitSet0 = null;
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        byte[] byteArray6 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray3);
        char[] charArray13 = new char[] { ' ', '-', '4' };
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray3, 0, 10, false, charArray13, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '0', 'A', '4' });
    }

    @Test
    public void test00138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00138");
        java.nio.charset.Charset charset1 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        java.util.BitSet bitSet3 = null;
        byte[] byteArray5 = new byte[] { (byte) 10 };
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray5, false);
        java.lang.String str8 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray5);
        boolean boolean9 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray5);
        byte[] byteArray10 = quotedPrintableCodec2.encode(byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(4, byteArray10, true, (byte) -1, codecPolicy13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "0a" + "'", str8, "0a");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00139");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, true);
        byte[] byteArray9 = uRLCodec3.encode(byteArray6);
        java.lang.String str10 = uRLCodec3.getDefaultCharset();
        java.lang.String str11 = uRLCodec3.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder12 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        org.apache.commons.codec.binary.Base64.Builder builder14 = builder12.setDecodingPolicy(codecPolicy13);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder14.setDecodeTable(byteArray19);
        byte[] byteArray21 = uRLCodec3.decode(byteArray19);
        java.util.BitSet bitSet23 = null;
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet23, byteArray26);
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray26, true);
        byte[] byteArray30 = uRLCodec3.decode(byteArray26);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj31 = hex1.decode((java.lang.Object) byteArray26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
    }

    @Test
    public void test00140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00140");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("KK");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00141");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        java.lang.String str9 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray6);
        boolean boolean10 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = soundex0.encode((java.lang.Object) byteArray6);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "0a" + "'", str9, "0a");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test00142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00142");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("Cg==");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: Cg==");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00143");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.nio.ByteBuffer byteBuffer2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex0.encode(byteBuffer2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00144");
        byte[] byteArray0 = null;
        byte[] byteArray4 = null;
        char[] charArray12 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, (int) (byte) 10, (int) (short) 0, false, charArray12, (int) (byte) 0);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (-1), (int) (short) -1, true, charArray12, (int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray17 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x20 at index 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '4', ' ', ' ', '4' });
    }

    @Test
    public void test00145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00145");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean9 = base32_7.isInAlphabet((byte) 10);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        long long13 = base32_7.getEncodedLength(byteArray12);
        java.lang.String str14 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray12);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder17 = builder2.setEncodeTable(byteArray16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 0L + "'", long13 == 0L);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test00146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00146");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00147");
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(4, byteArray4, false, (byte) 1, codecPolicy13);
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean21 = base32_19.isInAlphabet((byte) 10);
        java.util.BitSet bitSet22 = null;
        byte[] byteArray24 = new byte[] { (byte) 10 };
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet22, byteArray24, false);
        java.lang.String str27 = base32_19.encodeAsString(byteArray26);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray26);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray26);
        char[] charArray31 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray26, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, (int) ' ', (int) (byte) 10, true, charArray31, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "HUYEC\000\000\000" + "'", str27, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray31);
        org.junit.Assert.assertArrayEquals(charArray31, new char[] { '3', 'D', '3', '0', '4', '1' });
    }

    @Test
    public void test00148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00148");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("Cg==");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00149");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("0affff01ff00");
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setDecodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        java.util.BitSet bitSet14 = null;
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        byte[] byteArray20 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet14, byteArray17);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder11.setDecodeTable(byteArray17);
        java.util.BitSet bitSet23 = null;
        byte[] byteArray25 = new byte[] { (byte) 10 };
        byte[] byteArray27 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet23, byteArray25, false);
        java.lang.String str28 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25);
        boolean boolean29 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray25);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25, false);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder22.setDecodeTable(byteArray25);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder6.setDecodeTable(byteArray25);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        java.util.BitSet bitSet37 = null;
        java.util.BitSet bitSet38 = null;
        byte[] byteArray40 = new byte[] { (byte) 10 };
        byte[] byteArray42 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet38, byteArray40, false);
        byte[] byteArray43 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet37, byteArray40);
        byte[] byteArray47 = null;
        org.apache.commons.codec.binary.Base64 base64_48 = new org.apache.commons.codec.binary.Base64((-1), byteArray47);
        org.apache.commons.codec.CodecPolicy codecPolicy49 = base64_48.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_50 = new org.apache.commons.codec.binary.Base32(4, byteArray40, false, (byte) 1, codecPolicy49);
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray25, true, codecPolicy49);
        org.apache.commons.codec.CodecPolicy codecPolicy52 = base64_51.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_53 = new org.apache.commons.codec.binary.Base32(0, byteArray2, false, (byte) 10, codecPolicy52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -47, (byte) -89, (byte) -33, (byte) 125, (byte) -3, (byte) 53, (byte) 125, (byte) -3, (byte) 52 });
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "0a" + "'", str28, "0a");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "0A" + "'", str31, "0A");
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 67, (byte) 103 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy49 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy49.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy52 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy52.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00150");
        org.apache.commons.codec.binary.Base32.Builder builder0 = org.apache.commons.codec.binary.Base32.builder();
        java.nio.charset.Charset charset2 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset2, false);
        java.lang.Object obj5 = null;
        java.lang.Object obj6 = quotedPrintableCodec4.decode(obj5);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, false);
        byte[] byteArray11 = quotedPrintableCodec4.encode(byteArray10);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(0, byteArray10, true, (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder15 = builder0.setEncodeTable(byteArray10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNull(obj6);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
    }

    @Test
    public void test00151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00151");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        byte[] byteArray2 = null;
        byte[] byteArray3 = uRLCodec1.decode(byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = uRLCodec1.encode("PTBB", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00152");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("Cg");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00153");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str2 = hex1.getCharsetName();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.charset.Charset.name()\" because \"this.charset\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00154");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        java.lang.String str6 = quotedPrintableCodec4.decode("50544242");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = quotedPrintableCodec4.decode("023", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "50544242" + "'", str6, "50544242");
    }

    @Test
    public void test00155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00155");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray2);
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((-1), byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = base64_7.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray2, false, codecPolicy8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray2);
        boolean boolean11 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray10);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy8 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy8.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test00156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00156");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj2 = colognePhonetic0.encode(obj1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00157");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(1, byteArray7, true);
        byte[] byteArray10 = uRLCodec4.encode(byteArray7);
        java.lang.String str11 = uRLCodec4.getDefaultCharset();
        java.lang.String str12 = uRLCodec4.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder13 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodingPolicy(codecPolicy14);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder15.setDecodeTable(byteArray20);
        byte[] byteArray22 = uRLCodec4.decode(byteArray20);
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray26);
        byte[] byteArray28 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet24, byteArray27);
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray27, true);
        byte[] byteArray31 = uRLCodec4.decode(byteArray27);
        char[] charArray33 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray27, false);
        java.nio.charset.Charset charset34 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec35 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset34);
        java.util.BitSet bitSet36 = null;
        byte[] byteArray38 = new byte[] { (byte) 10 };
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet36, byteArray38, false);
        java.lang.String str41 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray38);
        boolean boolean42 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray38);
        byte[] byteArray43 = quotedPrintableCodec35.encode(byteArray38);
        int int45 = org.apache.commons.codec.binary.Hex.decodeHex(charArray33, byteArray38, 0);
        char[] charArray46 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray38);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj47 = base32_2.decode((java.lang.Object) charArray46);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(charArray33);
        org.junit.Assert.assertArrayEquals(charArray33, new char[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "0a" + "'", str41, "0a");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertNotNull(charArray46);
        org.junit.Assert.assertArrayEquals(charArray46, new char[] { '0', 'a' });
    }

    @Test
    public void test00158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00158");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.decode("K000", "A");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: A");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00159");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray4);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean9 = base32_7.isInAlphabet((byte) 10);
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        java.lang.String str15 = base32_7.encodeAsString(byteArray14);
        boolean boolean16 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray14);
        byte[] byteArray19 = base32_5.encode(byteArray14, 76, (int) (short) -1);
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32(0, byteArray14, false);
        java.lang.Class<?> wildcardClass22 = base32_21.getClass();
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HUYEC\000\000\000" + "'", str15, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass22);
    }

    @Test
    public void test00160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00160");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str8 = hex7.toString();
        java.lang.String str9 = hex7.toString();
        java.nio.charset.Charset charset10 = hex7.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = uRLCodec1.decode((java.lang.Object) charset10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type sun.nio.cs.UTF_8 cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertNotNull(charset10);
    }

    @Test
    public void test00161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00161");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("0a");
        // The following exception was thrown during execution in test generation
        try {
            int int14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8, byteArray12, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) -47 });
    }

    @Test
    public void test00162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00162");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("HYK");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00163");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = uRLCodec1.decode("A000", "HYK");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HYK");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
    }

    @Test
    public void test00164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00164");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet((byte) 0);
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setDecodeTable(byteArray5);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        java.util.BitSet bitSet9 = null;
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet9, byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder6.setDecodeTable(byteArray12);
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = new byte[] { (byte) 10 };
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        java.lang.String str23 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray20);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray20);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray20, false);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder17.setDecodeTable(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray30 = base32_1.encode(byteArray20, 0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 1 out of bounds for length 1");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "0a" + "'", str23, "0a");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "0A" + "'", str26, "0A");
        org.junit.Assert.assertNotNull(builder27);
    }

    @Test
    public void test00165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00165");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        java.nio.ByteBuffer byteBuffer4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex0.decode(byteBuffer4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
    }

    @Test
    public void test00166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00166");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        java.lang.String str3 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = uRLCodec1.decode("CmQA");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: hi!");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "hi!" + "'", str3, "hi!");
    }

    @Test
    public void test00167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00167");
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
    public void test00168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00168");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        java.lang.String str6 = quotedPrintableCodec4.decode("50544242");
        java.nio.charset.Charset charset8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = quotedPrintableCodec4.decode("Cg==", charset8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "50544242" + "'", str6, "50544242");
    }

    @Test
    public void test00169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00169");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("50544242");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00170");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        byte[] byteArray2 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray3 = hex0.decode(byteArray2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"bytes\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00171");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet((byte) 10);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        java.lang.String str9 = base32_1.encodeAsString(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec16 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean20 = base32_18.isInAlphabet((byte) 10);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        java.lang.String str26 = base32_18.encodeAsString(byteArray25);
        boolean boolean27 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray25);
        byte[] byteArray28 = quotedPrintableCodec16.decode(byteArray25);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray28, false, (byte) 1);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray28, true, false);
        // The following exception was thrown during execution in test generation
        try {
            int int36 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13, byteArray28, 76);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HUYEC\000\000\000" + "'", str9, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '3', 'D', '3', '0', '4', '1' });
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "HUYEC\000\000\000" + "'", str26, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00172");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        byte[] byteArray5 = new byte[] { (byte) 100, (byte) 10, (byte) 10 };
        boolean boolean7 = base32_1.isInAlphabet(byteArray5, false);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray5);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (6) than the specified maximum size of 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 100, (byte) 10, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test00173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00173");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = null;
        byte[] byteArray8 = base64_6.encode(byteArray7);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset11 = quotedPrintableCodec10.getCharset();
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean15 = base32_13.isInAlphabet((byte) 10);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        java.lang.String str21 = base32_13.encodeAsString(byteArray20);
        boolean boolean22 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray20);
        byte[] byteArray23 = quotedPrintableCodec10.encode(byteArray20);
        byte[] byteArray24 = base64_6.decode(byteArray23);
        org.apache.commons.codec.net.URLCodec uRLCodec26 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64(1, byteArray29, true);
        byte[] byteArray32 = uRLCodec26.encode(byteArray29);
        byte[] byteArray33 = base64_6.encode(byteArray29);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder34 = builder0.setEncodeTable(byteArray29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNull(byteArray8);
        org.junit.Assert.assertNotNull(charset11);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "HUYEC\000\000\000" + "'", str21, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
    }

    @Test
    public void test00174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00174");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32(true, (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj6 = colognePhonetic0.encode((java.lang.Object) (byte) -1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type java.lang.Byte.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
    }

    @Test
    public void test00175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00175");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean7 = base32_5.isInAlphabet((byte) 10);
        java.util.BitSet bitSet8 = null;
        byte[] byteArray10 = new byte[] { (byte) 10 };
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray10, false);
        java.lang.String str13 = base32_5.encodeAsString(byteArray12);
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray12);
        byte[] byteArray15 = quotedPrintableCodec3.decode(byteArray12);
        byte[] byteArray16 = uRLCodec1.decode(byteArray15);
        org.apache.commons.codec.binary.Base64.Builder builder17 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setDecodingPolicy(codecPolicy18);
        org.apache.commons.codec.binary.Base64 base64_20 = builder17.get();
        boolean boolean21 = base64_20.isUrlSafe();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj22 = uRLCodec1.encode((java.lang.Object) base64_20);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base64 cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HUYEC\000\000\000" + "'", str13, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(base64_20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test00176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00176");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.lang.String str2 = hex0.getCharsetName();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex0.decode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
    }

    @Test
    public void test00177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00177");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex(charset2);
        org.apache.commons.codec.binary.Base64.Builder builder4 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy5 = null;
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setDecodingPolicy(codecPolicy5);
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder4.setPadding((byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj9 = hex3.encode((java.lang.Object) builder4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class org.apache.commons.codec.binary.Base64$Builder cannot be cast to class [B (org.apache.commons.codec.binary.Base64$Builder is in unnamed module of loader 'app'; [B is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test00178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00178");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        java.lang.String str4 = soundex0.soundex("KK");
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray9);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray9);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray9);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray9);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32(0, byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj18 = soundex0.encode((java.lang.Object) base32_17);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "K000" + "'", str4, "K000");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "0a" + "'", str12, "0a");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test00179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00179");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        char[] charArray30 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray24, false);
        java.nio.charset.Charset charset31 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec32 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset31);
        java.util.BitSet bitSet33 = null;
        byte[] byteArray35 = new byte[] { (byte) 10 };
        byte[] byteArray37 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet33, byteArray35, false);
        java.lang.String str38 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray35);
        boolean boolean39 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray35);
        byte[] byteArray40 = quotedPrintableCodec32.encode(byteArray35);
        int int42 = org.apache.commons.codec.binary.Hex.decodeHex(charArray30, byteArray35, 0);
        java.util.BitSet bitSet44 = null;
        byte[] byteArray46 = new byte[] { (byte) 10 };
        byte[] byteArray48 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet44, byteArray46, false);
        java.lang.String str49 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray46);
        boolean boolean50 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray46);
        org.apache.commons.codec.binary.Base64 base64_51 = new org.apache.commons.codec.binary.Base64(0, byteArray46);
        byte[] byteArray52 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray46);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray46);
        boolean boolean54 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray53);
        // The following exception was thrown during execution in test generation
        try {
            int int56 = org.apache.commons.codec.binary.Hex.decodeHex(charArray30, byteArray53, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(charArray30);
        org.junit.Assert.assertArrayEquals(charArray30, new char[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "0a" + "'", str38, "0a");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "0a" + "'", str49, "0a");
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
    }

    @Test
    public void test00180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00180");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = base64_10.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32((-1), byteArray6, false, (byte) 0, codecPolicy11);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder4.setDecodingPolicy(codecPolicy11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj14 = uRLCodec1.decode((java.lang.Object) codecPolicy11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.CodecPolicy cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertTrue("'" + codecPolicy11 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy11.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder13);
    }

    @Test
    public void test00181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00181");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec2.decode(obj3);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false);
        byte[] byteArray9 = quotedPrintableCodec2.encode(byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean19 = base32_17.isInAlphabet((byte) 10);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        java.lang.String str25 = base32_17.encodeAsString(byteArray24);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray24);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray24);
        char[] charArray29 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray24, false);
        byte[] byteArray30 = org.apache.commons.codec.binary.Hex.decodeHex(charArray29);
        org.apache.commons.codec.language.Soundex soundex31 = new org.apache.commons.codec.language.Soundex(charArray29);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray12, (int) ' ', (int) (byte) 1, true, charArray29, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 32 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "HUYEC\000\000\000" + "'", str25, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray29);
        org.junit.Assert.assertArrayEquals(charArray29, new char[] { '3', 'D', '3', '0', '4', '1' });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00182");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        byte[] byteArray4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex0.encode(byteArray4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
    }

    @Test
    public void test00183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00183");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 01230120022455012623010202");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00184");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url((byte) 100);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00185");
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64((-1), byteArray2);
        org.apache.commons.codec.CodecPolicy codecPolicy4 = base64_3.getCodecPolicy();
        byte[] byteArray6 = base64_3.decode("PTBB");
        org.apache.commons.codec.CodecPolicy codecPolicy8 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64((int) (short) 1, byteArray6, true, codecPolicy8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + codecPolicy4 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy4.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00186");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean4 = base32_2.isInAlphabet((byte) 10);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = new byte[] { (byte) 10 };
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        java.lang.String str10 = base32_2.encodeAsString(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [PTBB??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "HUYEC\000\000\000" + "'", str10, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00187");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.String str4 = metaphone0.encode("");
        java.lang.String str6 = metaphone0.metaphone("Cg==");
        metaphone0.setMaxCodeLen((int) '-');
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(1, byteArray10, true);
        byte[] byteArray13 = null;
        byte[] byteArray14 = base64_12.encode(byteArray13);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec16 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset17 = quotedPrintableCodec16.getCharset();
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean21 = base32_19.isInAlphabet((byte) 10);
        java.util.BitSet bitSet22 = null;
        byte[] byteArray24 = new byte[] { (byte) 10 };
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet22, byteArray24, false);
        java.lang.String str27 = base32_19.encodeAsString(byteArray26);
        boolean boolean28 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray26);
        byte[] byteArray29 = quotedPrintableCodec16.encode(byteArray26);
        byte[] byteArray30 = base64_12.decode(byteArray29);
        org.apache.commons.codec.net.URLCodec uRLCodec32 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_37 = new org.apache.commons.codec.binary.Base64(1, byteArray35, true);
        byte[] byteArray38 = uRLCodec32.encode(byteArray35);
        byte[] byteArray39 = base64_12.encode(byteArray35);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray39);
        boolean boolean41 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj42 = metaphone0.encode((java.lang.Object) byteArray39);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "KK" + "'", str6, "KK");
        org.junit.Assert.assertNull(byteArray14);
        org.junit.Assert.assertNotNull(charset17);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "HUYEC\000\000\000" + "'", str27, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test00188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00188");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = soundex2.encode("UTF-8");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: U (index=20)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00189");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("84");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00190");
        org.apache.commons.codec.net.URLCodec uRLCodec2 = new org.apache.commons.codec.net.URLCodec("hi!");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, true, false);
        byte[] byteArray11 = uRLCodec2.encode(byteArray6);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(0, byteArray6, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00191");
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
    public void test00192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00192");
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
    public void test00193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00193");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec3.decode(obj4);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((-1), byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base64_8.getCodecPolicy();
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, true, false, 64);
        byte[] byteArray19 = base64_8.encode(byteArray16, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray20 = uRLCodec3.decode(byteArray19);
        byte[] byteArray21 = hex0.decode(byteArray20);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray25);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray26);
        org.apache.commons.codec.binary.Base32 base32_29 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean31 = base32_29.isInAlphabet((byte) 10);
        java.util.BitSet bitSet32 = null;
        byte[] byteArray34 = new byte[] { (byte) 10 };
        byte[] byteArray36 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet32, byteArray34, false);
        java.lang.String str37 = base32_29.encodeAsString(byteArray36);
        boolean boolean38 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray36);
        byte[] byteArray41 = base32_27.encode(byteArray36, 76, (int) (short) -1);
        org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32(0, byteArray36, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray44 = hex0.decode(byteArray36);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 3.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "HUYEC\000\000\000" + "'", str37, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
    }

    @Test
    public void test00194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00194");
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(1, byteArray2, true);
        byte[] byteArray5 = null;
        byte[] byteArray6 = base64_4.encode(byteArray5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset9 = quotedPrintableCodec8.getCharset();
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean13 = base32_11.isInAlphabet((byte) 10);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = base32_11.encodeAsString(byteArray18);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray18);
        byte[] byteArray21 = quotedPrintableCodec8.encode(byteArray18);
        byte[] byteArray22 = base64_4.decode(byteArray21);
        org.apache.commons.codec.binary.Base64 base64_26 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy27 = base64_26.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(76, byteArray21, false, (byte) 10, codecPolicy27);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [=3D0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "HUYEC\000\000\000" + "'", str19, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy27 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy27.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00195");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec2.encode("023");
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00196");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean4 = base32_2.isInAlphabet((byte) 10);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = new byte[] { (byte) 10 };
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        java.lang.String str10 = base32_2.encodeAsString(byteArray9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9);
        char[] charArray14 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray9, false);
        byte[] byteArray15 = org.apache.commons.codec.binary.Hex.decodeHex(charArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64(0, byteArray15, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "HUYEC\000\000\000" + "'", str10, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray14);
        org.junit.Assert.assertArrayEquals(charArray14, new char[] { '3', 'D', '3', '0', '4', '1' });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00197");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = quotedPrintableCodec2.decode("Cg==", "0affff01ff00");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(charset3);
    }

    @Test
    public void test00198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00198");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.String str4 = metaphone0.encode("");
        java.lang.String str6 = metaphone0.metaphone("Cg==");
        metaphone0.setMaxCodeLen((int) '-');
        org.apache.commons.codec.binary.Base64.Builder builder9 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setDecodingPolicy(codecPolicy10);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder9.setLineLength((int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = metaphone0.encode((java.lang.Object) 'a');
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "KK" + "'", str6, "KK");
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test00199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00199");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        int int3 = metaphone0.getMaxCodeLen();
        int int4 = metaphone0.getMaxCodeLen();
        org.apache.commons.codec.binary.Hex hex5 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str6 = hex5.toString();
        java.lang.String str7 = hex5.toString();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = metaphone0.encode((java.lang.Object) hex5);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test00200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00200");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_18 = new org.apache.commons.codec.binary.Base64(0, byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base64_18.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = uRLCodec1.encode((java.lang.Object) codecPolicy19);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.CodecPolicy cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "0a" + "'", str16, "0a");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00201");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, false, (int) (byte) 1);
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00202");
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(1, byteArray2, true);
        byte[] byteArray5 = null;
        byte[] byteArray6 = base64_4.encode(byteArray5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset9 = quotedPrintableCodec8.getCharset();
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean13 = base32_11.isInAlphabet((byte) 10);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = base32_11.encodeAsString(byteArray18);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray18);
        byte[] byteArray21 = quotedPrintableCodec8.encode(byteArray18);
        byte[] byteArray22 = base64_4.decode(byteArray21);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray26);
        byte[] byteArray30 = null;
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64((-1), byteArray30);
        org.apache.commons.codec.CodecPolicy codecPolicy32 = base64_31.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_33 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray26, false, codecPolicy32);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64(0, byteArray21, false, codecPolicy32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=3D0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "HUYEC\000\000\000" + "'", str19, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy32 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy32.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00203");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00204");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        soundex0.setMaxLength(0);
        org.apache.commons.codec.binary.Base32.Builder builder6 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setDecodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        java.util.BitSet bitSet14 = null;
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        byte[] byteArray20 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet14, byteArray17);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder11.setDecodeTable(byteArray17);
        java.util.BitSet bitSet23 = null;
        byte[] byteArray25 = new byte[] { (byte) 10 };
        byte[] byteArray27 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet23, byteArray25, false);
        java.lang.String str28 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25);
        boolean boolean29 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray25);
        java.lang.String str31 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray25, false);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder22.setDecodeTable(byteArray25);
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder6.setDecodeTable(byteArray25);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj34 = soundex0.encode((java.lang.Object) builder33);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "0a" + "'", str28, "0a");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "0A" + "'", str31, "0A");
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder33);
    }

    @Test
    public void test00205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00205");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray2 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet0, byteArray1);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00206");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("CmQA");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00207");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        java.lang.String str6 = quotedPrintableCodec4.decode("50544242");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = quotedPrintableCodec4.encode("PTBB", "CmQA");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: CmQA");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "50544242" + "'", str6, "50544242");
    }

    @Test
    public void test00208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00208");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("0a");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray1);
        boolean boolean3 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray1);
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -47 });
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test00209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00209");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("Cg");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x67 at index 1.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00210");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.Object obj1 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj2 = metaphone0.encode(obj1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00211");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet((byte) 10);
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray5);
        long long7 = base32_1.getEncodedLength(byteArray6);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str11 = uRLCodec9.encode("A000");
        java.lang.String str12 = uRLCodec9.getEncoding();
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16);
        byte[] byteArray19 = uRLCodec9.encode(byteArray16);
        byte[] byteArray20 = base32_1.decode(byteArray19);
        boolean boolean22 = base32_1.isInAlphabet((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertTrue("'" + long7 + "' != '" + 0L + "'", long7 == 0L);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "A000" + "'", str11, "A000");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF-8" + "'", str12, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 0 });
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test00212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00212");
        byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("A000");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray1, false, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid quoted-printable encoding");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) -96, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 111, (byte) 65, (byte) 65, (byte) 61 });
    }

    @Test
    public void test00213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00213");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("0");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00214");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("K", true);
        // The following exception was thrown during execution in test generation
        try {
            int int5 = soundex2.difference("HUYEC=00=00=00", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00215");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec2.decode(obj3);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false);
        byte[] byteArray9 = quotedPrintableCodec2.encode(byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        java.lang.Class<?> wildcardClass13 = byteArray8.getClass();
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test00216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00216");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj7 = null;
        java.lang.Object obj8 = uRLCodec6.decode(obj7);
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64((-1), byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy12 = base64_11.getCodecPolicy();
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray14);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray15, true, false, 64);
        byte[] byteArray22 = base64_11.encode(byteArray19, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray23 = uRLCodec6.decode(byteArray22);
        byte[] byteArray24 = quotedPrintableCodec1.decode(byteArray22);
        java.nio.charset.Charset charset26 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str27 = quotedPrintableCodec1.decode("", charset26);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNull(obj8);
        org.junit.Assert.assertTrue("'" + codecPolicy12 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy12.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
    }

    @Test
    public void test00217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00217");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("50544242");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec3 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str4 = quotedPrintableCodec3.getDefaultCharset();
        java.lang.Object obj5 = null;
        java.lang.Object obj6 = quotedPrintableCodec3.encode(obj5);
        java.nio.charset.Charset charset7 = quotedPrintableCodec3.getCharset();
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex(charset7);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj9 = soundex1.encode((java.lang.Object) hex8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertNull(obj6);
        org.junit.Assert.assertNotNull(charset7);
    }

    @Test
    public void test00218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00218");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("50544242");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 50544242");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00219");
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
    public void test00220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00220");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean5 = base32_3.isInAlphabet((byte) 10);
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        java.lang.String str11 = base32_3.encodeAsString(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray10);
        byte[] byteArray13 = quotedPrintableCodec1.decode(byteArray10);
        java.nio.charset.Charset charset14 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset16 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset16, false);
        java.lang.Object obj19 = null;
        java.lang.Object obj20 = quotedPrintableCodec18.decode(obj19);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray22, false);
        byte[] byteArray25 = quotedPrintableCodec18.encode(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32(0, byteArray24, true, (byte) 1);
        byte[] byteArray29 = quotedPrintableCodec1.encode(byteArray24);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray29);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HUYEC\000\000\000" + "'", str11, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(charset14);
        org.junit.Assert.assertNull(obj20);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNull(byteArray29);
        org.junit.Assert.assertNull(byteArray30);
    }

    @Test
    public void test00221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00221");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("0A");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00222");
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
    public void test00223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00223");
        byte[] byteArray6 = new byte[] { (byte) 1, (byte) 10, (byte) 1, (byte) 100, (byte) 10 };
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray6, false, (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [???d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 1, (byte) 10, (byte) 1, (byte) 100, (byte) 10 });
    }

    @Test
    public void test00224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00224");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder0.setDecodeTable(byteArray4);
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder5.setUrlSafe(false);
        org.apache.commons.codec.net.URLCodec uRLCodec9 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(1, byteArray12, true);
        byte[] byteArray15 = uRLCodec9.encode(byteArray12);
        java.lang.String str16 = uRLCodec9.getDefaultCharset();
        java.lang.String str17 = uRLCodec9.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder18 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder18.setDecodingPolicy(codecPolicy19);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder20.setDecodeTable(byteArray25);
        byte[] byteArray27 = uRLCodec9.decode(byteArray25);
        java.util.BitSet bitSet29 = null;
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray31);
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet29, byteArray32);
        org.apache.commons.codec.binary.Base64 base64_35 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray32, true);
        byte[] byteArray36 = uRLCodec9.decode(byteArray32);
        char[] charArray38 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray32, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder39 = builder7.setEncodeTable(byteArray32);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "" + "'", str17, "");
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(charArray38);
        org.junit.Assert.assertArrayEquals(charArray38, new char[] {});
    }

    @Test
    public void test00225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00225");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, true);
        byte[] byteArray9 = uRLCodec3.encode(byteArray6);
        java.lang.String str10 = uRLCodec3.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = uRLCodec1.decode((java.lang.Object) uRLCodec3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.net.URLCodec cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "" + "'", str10, "");
    }

    @Test
    public void test00226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00226");
        org.apache.commons.codec.language.Soundex soundex0 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        org.apache.commons.codec.binary.Base64.Builder builder1 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy2 = null;
        org.apache.commons.codec.binary.Base64.Builder builder3 = builder1.setDecodingPolicy(codecPolicy2);
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean7 = base32_5.isInAlphabet((byte) 10);
        java.util.BitSet bitSet8 = null;
        byte[] byteArray10 = new byte[] { (byte) 10 };
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray10, false);
        java.lang.String str13 = base32_5.encodeAsString(byteArray12);
        org.apache.commons.codec.binary.Base64.Builder builder14 = builder1.setLineSeparator(byteArray12);
        boolean boolean15 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = soundex0.encode((java.lang.Object) boolean15);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(soundex0);
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HUYEC\000\000\000" + "'", str13, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test00227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00227");
        byte[] byteArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true);
        org.junit.Assert.assertNull(byteArray2);
    }

    @Test
    public void test00228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00228");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.Object obj5 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj6 = colognePhonetic0.encode(obj5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
    }

    @Test
    public void test00229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00229");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = uRLCodec1.decode("A", "0A");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0A");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
    }

    @Test
    public void test00230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00230");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.encode("Cg==");
        java.lang.Object obj7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = colognePhonetic0.encode(obj7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "84" + "'", str6, "84");
    }

    @Test
    public void test00231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00231");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = hex0.encode((java.lang.Object) (short) -1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class java.lang.Short cannot be cast to class [B (java.lang.Short and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
    }

    @Test
    public void test00232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00232");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = uRLCodec1.encode("A", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00233");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        java.lang.String str6 = quotedPrintableCodec4.decode("50544242");
        org.apache.commons.codec.binary.Base64.Builder builder7 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy8 = null;
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setDecodingPolicy(codecPolicy8);
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder9.setDecodeTable(byteArray14);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = quotedPrintableCodec4.decode((java.lang.Object) builder15);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "50544242" + "'", str6, "50544242");
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test00234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00234");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setDecodeTable(byteArray5);
        org.apache.commons.codec.binary.Base32.Builder builder7 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray8 = null;
        org.apache.commons.codec.binary.Base32.Builder builder9 = builder7.setDecodeTable(byteArray8);
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setDecodeTable(byteArray10);
        java.util.BitSet bitSet12 = null;
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        byte[] byteArray18 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet12, byteArray15);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray15);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder9.setDecodeTable(byteArray15);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray23);
        boolean boolean27 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray23);
        java.lang.String str29 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray23, false);
        org.apache.commons.codec.binary.Base32.Builder builder30 = builder20.setDecodeTable(byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder4.setDecodeTable(byteArray23);
        org.apache.commons.codec.binary.Base32 base32_33 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean35 = base32_33.isInAlphabet((byte) 10);
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_40 = new org.apache.commons.codec.binary.Base64(1, byteArray38, true);
        byte[] byteArray41 = base32_33.decode(byteArray38);
        org.apache.commons.codec.binary.Base32.Builder builder42 = builder31.setLineSeparator(byteArray41);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj43 = hex0.decode((java.lang.Object) builder42);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class org.apache.commons.codec.binary.Base32$Builder cannot be cast to class [C (org.apache.commons.codec.binary.Base32$Builder is in unnamed module of loader 'app'; [C is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "0a" + "'", str26, "0a");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "0A" + "'", str29, "0A");
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(builder42);
    }

    @Test
    public void test00235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00235");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex3 = new org.apache.commons.codec.binary.Hex(charset2);
        java.nio.ByteBuffer byteBuffer4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex3.encode(byteBuffer4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
    }

    @Test
    public void test00236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00236");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray4);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean9 = base32_7.isInAlphabet((byte) 10);
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        java.lang.String str15 = base32_7.encodeAsString(byteArray14);
        boolean boolean16 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray14);
        byte[] byteArray19 = base32_5.encode(byteArray14, 76, (int) (short) -1);
        org.apache.commons.codec.binary.Base32.Builder builder22 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray24 = null;
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base64_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32((-1), byteArray24, false, (byte) 0, codecPolicy29);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder22.setDecodingPolicy(codecPolicy29);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_32 = new org.apache.commons.codec.binary.Base32((int) (short) -1, byteArray14, true, (byte) 10, codecPolicy29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HUYEC\000\000\000" + "'", str15, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder31);
    }

    @Test
    public void test00237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00237");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec4.decode("", "50544242");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 50544242");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
    }

    @Test
    public void test00238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00238");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        java.lang.String str7 = uRLCodec1.getEncoding();
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = uRLCodec1.encode("Q2c9PQ0K", "50544242");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 50544242");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "UTF-8" + "'", str8, "UTF-8");
    }

    @Test
    public void test00239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00239");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("474");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00240");
        org.apache.commons.codec.net.URLCodec uRLCodec0 = new org.apache.commons.codec.net.URLCodec();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str3 = uRLCodec0.decode("Q21RQQ", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00241");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("KK");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x4B at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00242");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray4, false);
        byte[] byteArray11 = null;
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy20 = base64_19.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32((-1), byteArray15, false, (byte) 0, codecPolicy20);
        org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32(76, byteArray11, true, (byte) 0, codecPolicy20);
        org.apache.commons.codec.binary.Base64 base64_23 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray8, false, codecPolicy20);
        java.lang.Object obj24 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj25 = base64_23.decode(obj24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy20 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy20.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00243");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("Cg==", false);
        // The following exception was thrown during execution in test generation
        try {
            int int5 = soundex2.difference("0", "hi!");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00244");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean14 = base32_12.isInAlphabet((byte) 10);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        java.lang.String str20 = base32_12.encodeAsString(byteArray19);
        boolean boolean21 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray19);
        byte[] byteArray22 = quotedPrintableCodec10.decode(byteArray19);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray22, false, (byte) 1);
        byte[] byteArray26 = uRLCodec1.decode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str29 = uRLCodec1.encode("50544242", "0A");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0A");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "HUYEC\000\000\000" + "'", str20, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
    }

    @Test
    public void test00245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00245");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("");
        soundex1.setMaxLength(76);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = new byte[] { (byte) 10 };
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        java.lang.String str10 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray7);
        boolean boolean11 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray7);
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(0, byteArray7);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray15);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray16);
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean21 = base32_19.isInAlphabet((byte) 10);
        java.util.BitSet bitSet22 = null;
        byte[] byteArray24 = new byte[] { (byte) 10 };
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet22, byteArray24, false);
        java.lang.String str27 = base32_19.encodeAsString(byteArray26);
        boolean boolean28 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray26);
        byte[] byteArray31 = base32_17.encode(byteArray26, 76, (int) (short) -1);
        boolean boolean33 = base64_12.isInAlphabet(byteArray26, false);
        org.apache.commons.codec.binary.Base32.Builder builder34 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray35 = null;
        org.apache.commons.codec.binary.Base32.Builder builder36 = builder34.setDecodeTable(byteArray35);
        org.apache.commons.codec.binary.Base32.Builder builder37 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray38 = null;
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder37.setDecodeTable(byteArray38);
        byte[] byteArray40 = null;
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder39.setDecodeTable(byteArray40);
        java.util.BitSet bitSet42 = null;
        java.util.BitSet bitSet43 = null;
        byte[] byteArray45 = new byte[] { (byte) 10 };
        byte[] byteArray47 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet43, byteArray45, false);
        byte[] byteArray48 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet42, byteArray45);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray45);
        org.apache.commons.codec.binary.Base32.Builder builder50 = builder39.setDecodeTable(byteArray45);
        java.util.BitSet bitSet51 = null;
        byte[] byteArray53 = new byte[] { (byte) 10 };
        byte[] byteArray55 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet51, byteArray53, false);
        java.lang.String str56 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray53);
        boolean boolean57 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray53);
        java.lang.String str59 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray53, false);
        org.apache.commons.codec.binary.Base32.Builder builder60 = builder50.setDecodeTable(byteArray53);
        org.apache.commons.codec.binary.Base32.Builder builder61 = builder34.setDecodeTable(byteArray53);
        byte[] byteArray62 = base64_12.encode(byteArray53);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj63 = soundex1.encode((java.lang.Object) base64_12);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "0a" + "'", str10, "0a");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "HUYEC\000\000\000" + "'", str27, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "0a" + "'", str56, "0a");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + true + "'", boolean57 == true);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "0A" + "'", str59, "0A");
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
    }

    @Test
    public void test00246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00246");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = uRLCodec1.encode("", "CmQA");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: CmQA");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
    }

    @Test
    public void test00247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00247");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean5 = base32_3.isInAlphabet((byte) 10);
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        java.lang.String str11 = base32_3.encodeAsString(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray10);
        byte[] byteArray13 = quotedPrintableCodec1.decode(byteArray10);
        java.nio.charset.Charset charset14 = quotedPrintableCodec1.getCharset();
        java.lang.String str15 = quotedPrintableCodec1.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec1.encode("", "Cg");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: Cg");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HUYEC\000\000\000" + "'", str11, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(charset14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
    }

    @Test
    public void test00248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00248");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00249");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj4 = quotedPrintableCodec1.decode((java.lang.Object) "0affff01ff00");
        byte[] byteArray5 = null;
        byte[] byteArray6 = quotedPrintableCodec1.encode(byteArray5);
        org.apache.commons.codec.binary.Base64.Builder builder7 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy8 = null;
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder7.setDecodingPolicy(codecPolicy8);
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder7.setLineLength(0);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder7.setLineLength((int) (byte) -1);
        java.util.BitSet bitSet15 = null;
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray21 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet15, byteArray18);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray18);
        byte[] byteArray26 = null;
        byte[] byteArray30 = null;
        org.apache.commons.codec.binary.Base64 base64_31 = new org.apache.commons.codec.binary.Base64((-1), byteArray30);
        org.apache.commons.codec.CodecPolicy codecPolicy32 = base64_31.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_33 = new org.apache.commons.codec.binary.Base32((-1), byteArray26, false, (byte) 0, codecPolicy32);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray22, false, (byte) 1, codecPolicy32);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder13.setDecodingPolicy(codecPolicy32);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj36 = quotedPrintableCodec1.decode((java.lang.Object) builder35);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertEquals("'" + obj4 + "' != '" + "0affff01ff00" + "'", obj4, "0affff01ff00");
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy32 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy32.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test00250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00250");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray6);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray6);
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64((int) '-', byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [CmQA]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
    }

    @Test
    public void test00251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00251");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("0affff01ff00");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0affff01ff00");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00252");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("Q2c=");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x51 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00253");
        org.apache.commons.codec.binary.Base64.Builder builder1 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy2 = null;
        org.apache.commons.codec.binary.Base64.Builder builder3 = builder1.setDecodingPolicy(codecPolicy2);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder3.setDecodeTable(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray10, false, codecPolicy13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [PTBB]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "50544242" + "'", str11, "50544242");
    }

    @Test
    public void test00254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00254");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("CmQA");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00255");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64(10);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(1, byteArray9, true);
        byte[] byteArray12 = base32_4.decode(byteArray9);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray12, false);
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = base64_1.encode((java.lang.Object) (short) 10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
    }

    @Test
    public void test00256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00256");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00257");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder0.setLineLength((int) 'a');
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray14 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray13);
        char[] charArray15 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray14);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder16 = builder6.setEncodeTable(byteArray14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(charArray15);
        org.junit.Assert.assertArrayEquals(charArray15, new char[] { '0', 'a', 'f', 'f', 'f', 'f', '0', '1', 'f', 'f', '0', '0' });
    }

    @Test
    public void test00258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00258");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        org.apache.commons.codec.net.URLCodec uRLCodec31 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_36 = new org.apache.commons.codec.binary.Base64(1, byteArray34, true);
        byte[] byteArray37 = uRLCodec31.encode(byteArray34);
        org.apache.commons.codec.binary.Base64.Builder builder39 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy40 = null;
        org.apache.commons.codec.binary.Base64.Builder builder41 = builder39.setDecodingPolicy(codecPolicy40);
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder39.setPadding((byte) -1);
        byte[] byteArray50 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray51 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray50);
        org.apache.commons.codec.binary.Base64.Builder builder52 = builder43.setDecodeTable(byteArray51);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec55 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_57 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean59 = base32_57.isInAlphabet((byte) 10);
        java.util.BitSet bitSet60 = null;
        byte[] byteArray62 = new byte[] { (byte) 10 };
        byte[] byteArray64 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet60, byteArray62, false);
        java.lang.String str65 = base32_57.encodeAsString(byteArray64);
        boolean boolean66 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray64);
        byte[] byteArray67 = quotedPrintableCodec55.decode(byteArray64);
        org.apache.commons.codec.binary.Base32 base32_70 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray67, false, (byte) 1);
        org.apache.commons.codec.CodecPolicy codecPolicy71 = base32_70.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder72 = builder52.setDecodingPolicy(codecPolicy71);
        org.apache.commons.codec.binary.Base64 base64_73 = new org.apache.commons.codec.binary.Base64((int) 'a', byteArray34, true, codecPolicy71);
        byte[] byteArray74 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray34);
        byte[] byteArray75 = uRLCodec1.decode(byteArray74);
        java.util.BitSet bitSet76 = null;
        org.apache.commons.codec.binary.Base32 base32_78 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean80 = base32_78.isInAlphabet((byte) 10);
        byte[] byteArray82 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray83 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray82);
        long long84 = base32_78.getEncodedLength(byteArray83);
        java.lang.String str85 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray83);
        byte[] byteArray86 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet76, byteArray83);
        byte[] byteArray87 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray86);
        java.lang.String str88 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray86);
        java.math.BigInteger bigInteger89 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray86);
        byte[] byteArray90 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger89);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj91 = uRLCodec1.encode((java.lang.Object) bigInteger89);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.math.BigInteger cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "HUYEC\000\000\000" + "'", str65, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + codecPolicy71 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy71.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder72);
        org.junit.Assert.assertNotNull(byteArray74);
        org.junit.Assert.assertArrayEquals(byteArray74, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray75);
        org.junit.Assert.assertArrayEquals(byteArray75, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(byteArray82);
        org.junit.Assert.assertArrayEquals(byteArray82, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray83);
        org.junit.Assert.assertArrayEquals(byteArray83, new byte[] {});
        org.junit.Assert.assertTrue("'" + long84 + "' != '" + 0L + "'", long84 == 0L);
        org.junit.Assert.assertEquals("'" + str85 + "' != '" + "" + "'", str85, "");
        org.junit.Assert.assertNotNull(byteArray86);
        org.junit.Assert.assertArrayEquals(byteArray86, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray87);
        org.junit.Assert.assertArrayEquals(byteArray87, new byte[] {});
        org.junit.Assert.assertEquals("'" + str88 + "' != '" + "" + "'", str88, "");
        org.junit.Assert.assertNotNull(bigInteger89);
        org.junit.Assert.assertNotNull(byteArray90);
        org.junit.Assert.assertArrayEquals(byteArray90, new byte[] {});
    }

    @Test
    public void test00259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00259");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray16);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder13.setDecodeTable(byteArray16);
        byte[] byteArray24 = null;
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder23.setLineSeparator(byteArray24);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder25.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_29 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean31 = base32_29.isInAlphabet((byte) 10);
        java.util.BitSet bitSet32 = null;
        byte[] byteArray34 = new byte[] { (byte) 10 };
        byte[] byteArray36 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet32, byteArray34, false);
        java.lang.String str37 = base32_29.encodeAsString(byteArray36);
        boolean boolean38 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray36);
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder25.setLineSeparator(byteArray36);
        java.lang.Class<?> wildcardClass40 = builder39.getClass();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0a" + "'", str19, "0a");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0A" + "'", str22, "0A");
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "HUYEC\000\000\000" + "'", str37, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(wildcardClass40);
    }

    @Test
    public void test00260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00260");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        org.apache.commons.codec.language.Metaphone metaphone3 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str5 = metaphone3.encode("01230120022455012623010202");
        int int6 = metaphone3.getMaxCodeLen();
        int int7 = metaphone3.getMaxCodeLen();
        boolean boolean10 = metaphone3.isMetaphoneEqual("", "0a");
        java.lang.String str12 = metaphone3.encode("0");
        boolean boolean15 = metaphone3.isMetaphoneEqual("K", "");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = colognePhonetic0.encode((java.lang.Object) metaphone3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.language.Metaphone.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "0" + "'", str12, "0");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test00261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00261");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        java.util.BitSet bitSet11 = null;
        java.util.BitSet bitSet12 = null;
        byte[] byteArray14 = new byte[] { (byte) 10 };
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray14, false);
        byte[] byteArray17 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet11, byteArray14);
        byte[] byteArray21 = null;
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64((-1), byteArray21);
        org.apache.commons.codec.CodecPolicy codecPolicy23 = base64_22.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_24 = new org.apache.commons.codec.binary.Base32(4, byteArray14, false, (byte) 1, codecPolicy23);
        char[] charArray26 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray14, false);
        org.apache.commons.codec.language.Soundex soundex27 = new org.apache.commons.codec.language.Soundex(charArray26);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj28 = uRLCodec1.encode((java.lang.Object) soundex27);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.language.Soundex cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy23 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy23.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(charArray26);
        org.junit.Assert.assertArrayEquals(charArray26, new char[] { '0', 'A' });
    }

    @Test
    public void test00262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00262");
        org.apache.commons.codec.binary.Base32 base32_1 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean3 = base32_1.isInAlphabet((byte) 10);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        java.lang.String str9 = base32_1.encodeAsString(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray8);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        char[] charArray13 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, false);
        byte[] byteArray14 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13);
        org.apache.commons.codec.language.Soundex soundex15 = new org.apache.commons.codec.language.Soundex(charArray13);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((byte) 0);
        byte[] byteArray21 = new byte[] { (byte) 100, (byte) 10, (byte) 10 };
        boolean boolean23 = base32_17.isInAlphabet(byteArray21, false);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray21);
        java.math.BigInteger bigInteger25 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            int int27 = org.apache.commons.codec.binary.Hex.decodeHex(charArray13, byteArray21, 76);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "HUYEC\000\000\000" + "'", str9, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray13);
        org.junit.Assert.assertArrayEquals(charArray13, new char[] { '3', 'D', '3', '0', '4', '1' });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 100, (byte) 10, (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(bigInteger25);
    }

    @Test
    public void test00263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00263");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("HUYEC\000\000\000", "CmQA");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: CmQA");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00264");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.encode("A");
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray12);
        long long14 = base32_8.getEncodedLength(byteArray13);
        java.lang.String str15 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray13);
        java.math.BigInteger bigInteger16 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj17 = colognePhonetic0.encode((java.lang.Object) bigInteger16);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type java.math.BigInteger.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0" + "'", str6, "0");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + long14 + "' != '" + 0L + "'", long14 == 0L);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertNotNull(bigInteger16);
    }

    @Test
    public void test00265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00265");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray3);
        byte[] byteArray5 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray4, true);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64(byteArray4);
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test00266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00266");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        java.lang.String str5 = soundex0.soundex("");
        soundex0.setMaxLength((int) 'a');
        java.lang.Object obj8 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj9 = soundex0.encode(obj8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "" + "'", str5, "");
    }

    @Test
    public void test00267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00267");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = uRLCodec1.decode("474", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
    }

    @Test
    public void test00268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00268");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray14 = quotedPrintableCodec1.encode(byteArray11);
        java.nio.charset.Charset charset15 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec1.encode("", "HUYEC\000\000\000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset15);
    }

    @Test
    public void test00269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00269");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str3 = quotedPrintableCodec1.getDefaultCharset();
        java.nio.charset.Charset charset4 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec1.decode("A000", "0affff01ff00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0affff01ff00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "UTF-8" + "'", str3, "UTF-8");
        org.junit.Assert.assertNotNull(charset4);
    }

    @Test
    public void test00270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00270");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.String str4 = metaphone0.encode("");
        java.lang.String str6 = metaphone0.metaphone("Cg==");
        metaphone0.setMaxCodeLen(100);
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setDecodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        java.util.BitSet bitSet14 = null;
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        byte[] byteArray20 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet14, byteArray17);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder11.setDecodeTable(byteArray17);
        byte[] byteArray23 = null;
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder11.setDecodeTable(byteArray23);
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder11.setHexDecodeTable(true);
        byte[] byteArray27 = null;
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder11.setLineSeparator(byteArray27);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj29 = metaphone0.encode((java.lang.Object) byteArray27);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "KK" + "'", str6, "KK");
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
    }

    @Test
    public void test00271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00271");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj2 = colognePhonetic0.encode((java.lang.Object) "01230120022455012623010202");
        java.lang.String str4 = colognePhonetic0.encode("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("Q21RQQ");
        org.apache.commons.codec.net.URLCodec uRLCodec8 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_13 = new org.apache.commons.codec.binary.Base64(1, byteArray11, true);
        byte[] byteArray14 = uRLCodec8.encode(byteArray11);
        java.lang.String str15 = uRLCodec8.getDefaultCharset();
        java.lang.String str16 = uRLCodec8.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder17 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setDecodingPolicy(codecPolicy18);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder19.setDecodeTable(byteArray24);
        byte[] byteArray26 = uRLCodec8.decode(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj27 = colognePhonetic0.encode((java.lang.Object) uRLCodec8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.net.URLCodec.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "" + "'", obj2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "474" + "'", str6, "474");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "" + "'", str15, "");
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "" + "'", str16, "");
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00272");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, true, (int) (short) 100);
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00273");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec3.decode(obj4);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((-1), byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base64_8.getCodecPolicy();
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, true, false, 64);
        byte[] byteArray19 = base64_8.encode(byteArray16, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray20 = uRLCodec3.decode(byteArray19);
        byte[] byteArray21 = hex0.decode(byteArray20);
        java.nio.ByteBuffer byteBuffer22 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray23 = hex0.decode(byteBuffer22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test00274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00274");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        byte[] byteArray19 = uRLCodec4.decode(byteArray18);
        byte[] byteArray20 = uRLCodec1.encode(byteArray18);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray27 = null;
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64((-1), byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base64_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray23, false, codecPolicy29);
        byte[] byteArray31 = uRLCodec1.encode(byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str34 = uRLCodec1.decode("", "50544242");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 50544242");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
    }

    @Test
    public void test00275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00275");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = uRLCodec1.encode("HYK");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: ");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00276");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        org.apache.commons.codec.binary.Base64 base64_4 = builder0.get();
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("Cg==");
        java.lang.String str7 = base64_4.encodeAsString(byteArray6);
        org.apache.commons.codec.net.URLCodec uRLCodec12 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64(1, byteArray15, true);
        byte[] byteArray18 = uRLCodec12.encode(byteArray15);
        java.lang.String str19 = uRLCodec12.getDefaultCharset();
        java.lang.String str20 = uRLCodec12.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder21 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy22 = null;
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setDecodingPolicy(codecPolicy22);
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = new byte[] { (byte) 10 };
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet24, byteArray26, false);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder23.setDecodeTable(byteArray28);
        byte[] byteArray30 = uRLCodec12.decode(byteArray28);
        java.util.BitSet bitSet32 = null;
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray34);
        byte[] byteArray36 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet32, byteArray35);
        org.apache.commons.codec.binary.Base64 base64_38 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray35, true);
        byte[] byteArray39 = uRLCodec12.decode(byteArray35);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray35);
        char[] charArray41 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray35);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray6, 0, (int) (byte) 100, false, charArray41, 76);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 76 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(base64_4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "Cg==" + "'", str7, "Cg==");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "" + "'", str19, "");
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "" + "'", str20, "");
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(charArray41);
        org.junit.Assert.assertArrayEquals(charArray41, new char[] {});
    }

    @Test
    public void test00277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00277");
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(4, byteArray4, false, (byte) 1, codecPolicy13);
        char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        org.apache.commons.codec.language.Soundex soundex17 = new org.apache.commons.codec.language.Soundex(charArray16);
        org.apache.commons.codec.binary.Base64.Builder builder18 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy19 = null;
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder18.setDecodingPolicy(codecPolicy19);
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder18.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder18.setLineLength((int) 'a');
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray27);
        byte[] byteArray31 = null;
        org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64((-1), byteArray31);
        org.apache.commons.codec.CodecPolicy codecPolicy33 = base64_32.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray27, false, codecPolicy33);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder24.setDecodingPolicy(codecPolicy33);
        org.apache.commons.codec.CodecPolicy codecPolicy36 = null;
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder35.setDecodingPolicy(codecPolicy36);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj38 = soundex17.encode((java.lang.Object) codecPolicy36);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '0', 'A' });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy33 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy33.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder37);
    }

    @Test
    public void test00278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00278");
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder1.setLineLength(1);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder1.setEncodeTable(byteArray4);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray9);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray9);
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64(0, byteArray9);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray17);
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray18);
        org.apache.commons.codec.binary.Base32 base32_21 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean23 = base32_21.isInAlphabet((byte) 10);
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = new byte[] { (byte) 10 };
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet24, byteArray26, false);
        java.lang.String str29 = base32_21.encodeAsString(byteArray28);
        boolean boolean30 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray28);
        byte[] byteArray33 = base32_19.encode(byteArray28, 76, (int) (short) -1);
        boolean boolean35 = base64_14.isInAlphabet(byteArray28, false);
        org.apache.commons.codec.binary.Base32.Builder builder36 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray37 = null;
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder36.setDecodeTable(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder39 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray40 = null;
        org.apache.commons.codec.binary.Base32.Builder builder41 = builder39.setDecodeTable(byteArray40);
        byte[] byteArray42 = null;
        org.apache.commons.codec.binary.Base32.Builder builder43 = builder41.setDecodeTable(byteArray42);
        java.util.BitSet bitSet44 = null;
        java.util.BitSet bitSet45 = null;
        byte[] byteArray47 = new byte[] { (byte) 10 };
        byte[] byteArray49 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet45, byteArray47, false);
        byte[] byteArray50 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet44, byteArray47);
        byte[] byteArray51 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray47);
        org.apache.commons.codec.binary.Base32.Builder builder52 = builder41.setDecodeTable(byteArray47);
        java.util.BitSet bitSet53 = null;
        byte[] byteArray55 = new byte[] { (byte) 10 };
        byte[] byteArray57 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet53, byteArray55, false);
        java.lang.String str58 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray55);
        boolean boolean59 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray55);
        java.lang.String str61 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray55, false);
        org.apache.commons.codec.binary.Base32.Builder builder62 = builder52.setDecodeTable(byteArray55);
        org.apache.commons.codec.binary.Base32.Builder builder63 = builder36.setDecodeTable(byteArray55);
        byte[] byteArray64 = base64_14.encode(byteArray55);
        org.apache.commons.codec.binary.Base32.Builder builder65 = builder1.setDecodeTable(byteArray64);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_66 = new org.apache.commons.codec.binary.Base32((int) (byte) 1, byteArray64);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [Cg==]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "0a" + "'", str12, "0a");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "HUYEC\000\000\000" + "'", str29, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder41);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] {});
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "0a" + "'", str58, "0a");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertEquals("'" + str61 + "' != '" + "0A" + "'", str61, "0A");
        org.junit.Assert.assertNotNull(builder62);
        org.junit.Assert.assertNotNull(builder63);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(builder65);
    }

    @Test
    public void test00279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00279");
        byte[] byteArray2 = org.apache.commons.codec.binary.Hex.decodeHex("A000");
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2, false, false);
        byte[] byteArray9 = null;
        byte[] byteArray13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64((-1), byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = base64_14.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_16 = new org.apache.commons.codec.binary.Base32((-1), byteArray9, false, (byte) 0, codecPolicy15);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32(64, byteArray2, false, (byte) 0, codecPolicy15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -96, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 111, (byte) 65, (byte) 65, (byte) 61 });
        org.junit.Assert.assertTrue("'" + codecPolicy15 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy15.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00280");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        boolean boolean29 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray28);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
    }

    @Test
    public void test00281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00281");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, 0, 1, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00282");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder0.setEncodeTable(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_5 = builder0.get();
        java.nio.charset.Charset charset6 = null;
        org.apache.commons.codec.binary.Hex hex7 = new org.apache.commons.codec.binary.Hex(charset6);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = base32_5.encode((java.lang.Object) hex7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(base32_5);
    }

    @Test
    public void test00283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00283");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("hi!", false);
        // The following exception was thrown during execution in test generation
        try {
            int int5 = soundex2.difference("K", "");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: K (index=10)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00284");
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
    public void test00285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00285");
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
    public void test00286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00286");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder2.setDecodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder2.setHexDecodeTable(true);
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder2.setLineSeparator(byteArray18);
        org.apache.commons.codec.binary.Base64 base64_21 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean22 = base64_21.isUrlSafe();
        byte[] byteArray24 = base64_21.decode("UTF-8");
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean28 = base32_26.isInAlphabet((byte) 10);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray30);
        long long32 = base32_26.getEncodedLength(byteArray31);
        java.lang.String str33 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray31);
        byte[] byteArray34 = base64_21.encode(byteArray31);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder35 = builder2.setEncodeTable(byteArray34);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + long32 + "' != '" + 0L + "'", long32 == 0L);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "" + "'", str33, "");
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
    }

    @Test
    public void test00287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00287");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.util.BitSet bitSet5 = null;
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean9 = base32_7.isInAlphabet((byte) 10);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        long long13 = base32_7.getEncodedLength(byteArray12);
        java.lang.String str14 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray12);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray12);
        byte[] byteArray16 = uRLCodec1.decode(byteArray15);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = uRLCodec1.encode("UTF-8", "0a");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0a");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + long13 + "' != '" + 0L + "'", long13 == 0L);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "" + "'", str14, "");
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
    }

    @Test
    public void test00288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00288");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray6);
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray6);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray12);
        java.util.BitSet bitSet17 = null;
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = new byte[] { (byte) 10 };
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        byte[] byteArray23 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet17, byteArray20);
        byte[] byteArray27 = null;
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64((-1), byteArray27);
        org.apache.commons.codec.CodecPolicy codecPolicy29 = base64_28.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32(4, byteArray20, false, (byte) 1, codecPolicy29);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32(10, byteArray13, true, (byte) 0, codecPolicy29);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_32 = new org.apache.commons.codec.binary.Base64(0, byteArray6, false, codecPolicy29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [CmQA]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy29 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy29.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00289");
        byte[] byteArray0 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray10);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) -1, (-1), true, charArray12, (int) (short) 10);
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean17 = base64_16.isUrlSafe();
        byte[] byteArray19 = base64_16.decode("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            int int21 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12, byteArray19, 64);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', 'a', 'f', 'f', 'f', 'f', '0', '1', 'f', 'f', '0', '0' });
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
    }

    @Test
    public void test00290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00290");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray16);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder13.setDecodeTable(byteArray16);
        char[] charArray25 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray16, false);
        org.apache.commons.codec.language.Soundex soundex26 = new org.apache.commons.codec.language.Soundex(charArray25);
        int int27 = soundex26.getMaxLength();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0a" + "'", str19, "0a");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0A" + "'", str22, "0A");
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '0', 'A' });
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 4 + "'", int27 == 4);
    }

    @Test
    public void test00291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00291");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00292");
        byte[] byteArray4 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((int) 'a', byteArray4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [?d?]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
    }

    @Test
    public void test00293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00293");
        byte[] byteArray0 = null;
        byte[] byteArray1 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray0);
        org.junit.Assert.assertNull(byteArray1);
    }

    @Test
    public void test00294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00294");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        metaphone0.setMaxCodeLen(0);
        java.lang.String str7 = metaphone0.encode("Cg==");
        int int8 = metaphone0.getMaxCodeLen();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test00295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00295");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder2.setDecodeTable(byteArray14);
        byte[] byteArray17 = null;
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64(1, byteArray17, true);
        byte[] byteArray20 = null;
        byte[] byteArray21 = base64_19.encode(byteArray20);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec23 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset24 = quotedPrintableCodec23.getCharset();
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean28 = base32_26.isInAlphabet((byte) 10);
        java.util.BitSet bitSet29 = null;
        byte[] byteArray31 = new byte[] { (byte) 10 };
        byte[] byteArray33 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet29, byteArray31, false);
        java.lang.String str34 = base32_26.encodeAsString(byteArray33);
        boolean boolean35 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray33);
        byte[] byteArray36 = quotedPrintableCodec23.encode(byteArray33);
        byte[] byteArray37 = base64_19.decode(byteArray36);
        org.apache.commons.codec.net.URLCodec uRLCodec39 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_44 = new org.apache.commons.codec.binary.Base64(1, byteArray42, true);
        byte[] byteArray45 = uRLCodec39.encode(byteArray42);
        byte[] byteArray46 = base64_19.encode(byteArray42);
        java.util.BitSet bitSet47 = null;
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean51 = base32_49.isInAlphabet((byte) 10);
        byte[] byteArray53 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray54 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray53);
        long long55 = base32_49.getEncodedLength(byteArray54);
        java.lang.String str56 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray54);
        byte[] byteArray57 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet47, byteArray54);
        byte[] byteArray58 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray57);
        byte[] byteArray59 = base64_19.encode(byteArray57);
        org.apache.commons.codec.binary.Base32.Builder builder60 = builder15.setLineSeparator(byteArray59);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec62 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset63 = quotedPrintableCodec62.getCharset();
        java.nio.charset.Charset charset64 = quotedPrintableCodec62.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec65 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset64);
        java.lang.String str67 = quotedPrintableCodec65.decode("50544242");
        org.apache.commons.codec.binary.Base64 base64_69 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean70 = base64_69.isUrlSafe();
        byte[] byteArray72 = base64_69.decode("UTF-8");
        java.util.BitSet bitSet74 = null;
        java.util.BitSet bitSet75 = null;
        byte[] byteArray77 = new byte[] { (byte) 10 };
        byte[] byteArray79 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet75, byteArray77, false);
        byte[] byteArray80 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet74, byteArray77);
        byte[] byteArray81 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray77);
        byte[] byteArray85 = null;
        byte[] byteArray89 = null;
        org.apache.commons.codec.binary.Base64 base64_90 = new org.apache.commons.codec.binary.Base64((-1), byteArray89);
        org.apache.commons.codec.CodecPolicy codecPolicy91 = base64_90.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_92 = new org.apache.commons.codec.binary.Base32((-1), byteArray85, false, (byte) 0, codecPolicy91);
        org.apache.commons.codec.binary.Base32 base32_93 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray81, false, (byte) 1, codecPolicy91);
        java.math.BigInteger bigInteger94 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray81);
        byte[] byteArray95 = base64_69.encode(byteArray81);
        byte[] byteArray96 = quotedPrintableCodec65.encode(byteArray95);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder97 = builder15.setEncodeTable(byteArray96);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNull(byteArray21);
        org.junit.Assert.assertNotNull(charset24);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "HUYEC\000\000\000" + "'", str34, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertTrue("'" + long55 + "' != '" + 0L + "'", long55 == 0L);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "" + "'", str56, "");
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(charset63);
        org.junit.Assert.assertNotNull(charset64);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "50544242" + "'", str67, "50544242");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertNotNull(byteArray72);
        org.junit.Assert.assertArrayEquals(byteArray72, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertNotNull(byteArray77);
        org.junit.Assert.assertArrayEquals(byteArray77, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray79);
        org.junit.Assert.assertArrayEquals(byteArray79, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray80);
        org.junit.Assert.assertArrayEquals(byteArray80, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray81);
        org.junit.Assert.assertArrayEquals(byteArray81, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy91 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy91.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(bigInteger94);
        org.junit.Assert.assertNotNull(byteArray95);
        org.junit.Assert.assertArrayEquals(byteArray95, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray96);
        org.junit.Assert.assertArrayEquals(byteArray96, new byte[] {});
    }

    @Test
    public void test00296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00296");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("0a");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray2);
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2, false, false, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (4) than the specified maximum size of -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -47 });
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 61, (byte) 68, (byte) 49 });
    }

    @Test
    public void test00297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00297");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        org.apache.commons.codec.language.Soundex soundex11 = new org.apache.commons.codec.language.Soundex(charArray8);
        java.lang.String str13 = soundex11.soundex("023");
        int int14 = soundex11.getMaxLength();
        int int17 = soundex11.difference("A", "A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str19 = soundex11.soundex("0affff01ff00");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: F (index=5)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test00298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00298");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("HUYEC\000\000\000");
        byte[] byteArray4 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(0, byteArray4, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj7 = colognePhonetic0.encode((java.lang.Object) 0);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type java.lang.Integer.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "08" + "'", str2, "08");
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 13, (byte) 10 });
    }

    @Test
    public void test00299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00299");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, true);
        java.lang.String str8 = quotedPrintableCodec7.getDefaultCharset();
        java.nio.charset.Charset charset10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = quotedPrintableCodec7.decode("", charset10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "UTF-8" + "'", str8, "UTF-8");
    }

    @Test
    public void test00300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00300");
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        java.lang.String str7 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray4);
        boolean boolean8 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray4);
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(0, byteArray4);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray4);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray4);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32(0, byteArray4);
        byte[] byteArray16 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray17);
        byte[] byteArray19 = base32_12.encode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray23);
        boolean boolean27 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray23);
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64(0, byteArray23);
        byte[] byteArray32 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray33);
        long long35 = base64_28.getEncodedLength(byteArray34);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray38 = base32_12.encode(byteArray34, (int) (byte) 100, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 100 out of bounds for length 6");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "0a" + "'", str7, "0a");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 73, (byte) 78, (byte) 87, (byte) 86, (byte) 67, (byte) 81, (byte) 73, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "0a" + "'", str26, "0a");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
        org.junit.Assert.assertTrue("'" + long35 + "' != '" + 8L + "'", long35 == 8L);
    }

    @Test
    public void test00301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00301");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("0A");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj3 = uRLCodec1.decode((java.lang.Object) "CmQA");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: 0A");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00302");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("50544242");
        java.lang.String str2 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.encode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: 50544242");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "50544242" + "'", str2, "50544242");
    }

    @Test
    public void test00303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00303");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.lang.String str3 = hex0.toString();
        java.nio.ByteBuffer byteBuffer4 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray5 = hex0.decode(byteBuffer4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00304");
        char[] charArray0 = null;
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean4 = base32_2.isInAlphabet((byte) 10);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray6);
        long long8 = base32_2.getEncodedLength(byteArray7);
        org.apache.commons.codec.net.URLCodec uRLCodec10 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str12 = uRLCodec10.encode("A000");
        java.lang.String str13 = uRLCodec10.getEncoding();
        byte[] byteArray17 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17);
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray17);
        byte[] byteArray20 = uRLCodec10.encode(byteArray17);
        byte[] byteArray21 = base32_2.decode(byteArray20);
        // The following exception was thrown during execution in test generation
        try {
            int int23 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray20, 64);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + long8 + "' != '" + 0L + "'", long8 == 0L);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "A000" + "'", str12, "A000");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "UTF-8" + "'", str13, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 0 });
    }

    @Test
    public void test00305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00305");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("50544242", "HUYEC\000\000\000");
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_18 = new org.apache.commons.codec.binary.Base64(0, byteArray13);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray13, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj21 = colognePhonetic0.encode((java.lang.Object) byteArray13);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "0a" + "'", str16, "0a");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
    }

    @Test
    public void test00306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00306");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("Cg==", "HUYEC=00=00=00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC=00=00=00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00307");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base64.Builder builder3 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder3.setDecodingPolicy(codecPolicy4);
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder3.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat8 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder3.setDecodeTableFormat(decodeTableFormat8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj10 = quotedPrintableCodec1.encode((java.lang.Object) builder9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertTrue("'" + decodeTableFormat8 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat8.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder9);
    }

    @Test
    public void test00308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00308");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        java.lang.String str6 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray3);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray3);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray12);
        org.apache.commons.codec.binary.Base32 base32_15 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean17 = base32_15.isInAlphabet((byte) 10);
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = new byte[] { (byte) 10 };
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        java.lang.String str23 = base32_15.encodeAsString(byteArray22);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray22);
        byte[] byteArray27 = base32_13.encode(byteArray22, 76, (int) (short) -1);
        boolean boolean29 = base64_8.isInAlphabet(byteArray22, false);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean33 = base32_31.isInAlphabet((byte) 10);
        java.util.BitSet bitSet34 = null;
        byte[] byteArray36 = new byte[] { (byte) 10 };
        byte[] byteArray38 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet34, byteArray36, false);
        java.lang.String str39 = base32_31.encodeAsString(byteArray38);
        byte[] byteArray40 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray38);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray38);
        char[] charArray43 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray38, false);
        byte[] byteArray44 = org.apache.commons.codec.binary.Hex.decodeHex(charArray43);
        org.apache.commons.codec.language.Soundex soundex45 = new org.apache.commons.codec.language.Soundex(charArray43);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj46 = base64_8.decode((java.lang.Object) charArray43);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "HUYEC\000\000\000" + "'", str23, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "HUYEC\000\000\000" + "'", str39, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(charArray43);
        org.junit.Assert.assertArrayEquals(charArray43, new char[] { '3', 'D', '3', '0', '4', '1' });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00309");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("UTF-8");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00310");
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32(4, byteArray4, false, (byte) 1, codecPolicy13);
        char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray4, false);
        byte[] byteArray17 = org.apache.commons.codec.binary.Hex.decodeHex(charArray16);
        byte[] byteArray18 = org.apache.commons.codec.binary.Hex.decodeHex(charArray16);
        org.apache.commons.codec.net.URLCodec uRLCodec23 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_28 = new org.apache.commons.codec.binary.Base64(1, byteArray26, true);
        byte[] byteArray29 = uRLCodec23.encode(byteArray26);
        java.lang.String str30 = uRLCodec23.getDefaultCharset();
        java.lang.String str31 = uRLCodec23.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder32 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy33 = null;
        org.apache.commons.codec.binary.Base64.Builder builder34 = builder32.setDecodingPolicy(codecPolicy33);
        java.util.BitSet bitSet35 = null;
        byte[] byteArray37 = new byte[] { (byte) 10 };
        byte[] byteArray39 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet35, byteArray37, false);
        org.apache.commons.codec.binary.Base64.Builder builder40 = builder34.setDecodeTable(byteArray39);
        byte[] byteArray41 = uRLCodec23.decode(byteArray39);
        java.util.BitSet bitSet43 = null;
        byte[] byteArray45 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray45);
        byte[] byteArray47 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet43, byteArray46);
        org.apache.commons.codec.binary.Base64 base64_49 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray46, true);
        byte[] byteArray50 = uRLCodec23.decode(byteArray46);
        char[] charArray52 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray46, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray18, 0, (int) (byte) 1, true, charArray52, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(charArray16);
        org.junit.Assert.assertArrayEquals(charArray16, new char[] { '0', 'A' });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "" + "'", str30, "");
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "" + "'", str31, "");
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertNotNull(charArray52);
        org.junit.Assert.assertArrayEquals(charArray52, new char[] {});
    }

    @Test
    public void test00311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00311");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("HUYEC=00=00=00");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x48 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00312");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset3 = quotedPrintableCodec2.getCharset();
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean7 = base32_5.isInAlphabet((byte) 10);
        java.util.BitSet bitSet8 = null;
        byte[] byteArray10 = new byte[] { (byte) 10 };
        byte[] byteArray12 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet8, byteArray10, false);
        java.lang.String str13 = base32_5.encodeAsString(byteArray12);
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray12);
        byte[] byteArray15 = quotedPrintableCodec2.encode(byteArray12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = metaphone0.encode((java.lang.Object) quotedPrintableCodec2);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "HUYEC\000\000\000" + "'", str13, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00313");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder0.setLineLength((int) 'a');
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        byte[] byteArray13 = null;
        org.apache.commons.codec.binary.Base64 base64_14 = new org.apache.commons.codec.binary.Base64((-1), byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy15 = base64_14.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray9, false, codecPolicy15);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder6.setDecodingPolicy(codecPolicy15);
        org.apache.commons.codec.CodecPolicy codecPolicy18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setDecodingPolicy(codecPolicy18);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder19.setLineLength(64);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder19.setUrlSafe(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy15 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy15.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
    }

    @Test
    public void test00314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00314");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        byte[] byteArray19 = uRLCodec4.decode(byteArray18);
        byte[] byteArray20 = uRLCodec1.encode(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str22 = uRLCodec1.encode("K000");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: ");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00315");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder0.setDecodeTable(byteArray4);
        byte[] byteArray7 = null;
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((-1), byteArray7, false, (byte) 0, codecPolicy13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder5.setDecodingPolicy(codecPolicy13);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder5.setPadding((byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_18 = builder17.get();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"this.decodeTable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test00316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00316");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(true, (byte) 1);
        org.apache.commons.codec.language.Metaphone metaphone3 = new org.apache.commons.codec.language.Metaphone();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj4 = base32_2.decode((java.lang.Object) metaphone3);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00317");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        org.apache.commons.codec.net.URLCodec uRLCodec12 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str14 = uRLCodec12.encode("A000");
        java.lang.String str15 = uRLCodec12.getEncoding();
        java.util.BitSet bitSet16 = null;
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean20 = base32_18.isInAlphabet((byte) 10);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray22);
        long long24 = base32_18.getEncodedLength(byteArray23);
        java.lang.String str25 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray23);
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet16, byteArray23);
        byte[] byteArray27 = uRLCodec12.decode(byteArray26);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27);
        // The following exception was thrown during execution in test generation
        try {
            int int30 = org.apache.commons.codec.binary.Hex.decodeHex(charArray8, byteArray28, (int) '4');
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "A000" + "'", str14, "A000");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "UTF-8" + "'", str15, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertTrue("'" + long24 + "' != '" + 0L + "'", long24 == 0L);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "" + "'", str25, "");
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00318");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(1);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64((-1), byteArray4);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = base64_5.getCodecPolicy();
        byte[] byteArray8 = base64_5.decode("PTBB");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder9 = builder0.setEncodeTable(byteArray8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + codecPolicy6 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy6.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00319");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("UFRCQg0K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00320");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((-1), byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = base64_6.getCodecPolicy();
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, true, false, 64);
        byte[] byteArray17 = base64_6.encode(byteArray14, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray18 = uRLCodec1.decode(byteArray17);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str21 = uRLCodec1.encode("0A", "84");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 84");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertTrue("'" + codecPolicy7 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy7.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
    }

    @Test
    public void test00321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00321");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("0a");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("Q21RQQ");
        java.lang.String str6 = colognePhonetic0.encode("08");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "474" + "'", str4, "474");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
    }

    @Test
    public void test00322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00322");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("Q21RQQ");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: Q21RQQ");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00323");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        byte[] byteArray19 = uRLCodec4.decode(byteArray18);
        byte[] byteArray20 = uRLCodec1.encode(byteArray18);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str23 = uRLCodec1.decode("K000", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00324");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("Q2c9PQ0K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00325");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        org.apache.commons.codec.binary.Base64.Builder builder4 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy5 = null;
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setDecodingPolicy(codecPolicy5);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder6.setDecodeTable(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray11);
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray15 = uRLCodec1.decode(byteArray11);
        java.nio.charset.Charset charset19 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec21 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset19, false);
        java.lang.Object obj22 = null;
        java.lang.Object obj23 = quotedPrintableCodec21.decode(obj22);
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray25, false);
        byte[] byteArray28 = quotedPrintableCodec21.encode(byteArray27);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, true, false);
        org.apache.commons.codec.net.URLCodec uRLCodec36 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_41 = new org.apache.commons.codec.binary.Base64(1, byteArray39, true);
        byte[] byteArray42 = uRLCodec36.encode(byteArray39);
        java.lang.String str43 = uRLCodec36.getDefaultCharset();
        java.lang.String str44 = uRLCodec36.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder45 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy46 = null;
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder45.setDecodingPolicy(codecPolicy46);
        java.util.BitSet bitSet48 = null;
        byte[] byteArray50 = new byte[] { (byte) 10 };
        byte[] byteArray52 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet48, byteArray50, false);
        org.apache.commons.codec.binary.Base64.Builder builder53 = builder47.setDecodeTable(byteArray52);
        byte[] byteArray54 = uRLCodec36.decode(byteArray52);
        java.util.BitSet bitSet56 = null;
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray59 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray58);
        byte[] byteArray60 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet56, byteArray59);
        org.apache.commons.codec.binary.Base64 base64_62 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray59, true);
        byte[] byteArray63 = uRLCodec36.decode(byteArray59);
        boolean boolean64 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray59);
        char[] charArray65 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray59);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray31, 0, 0, false, charArray65, 4);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, 0, (int) (short) 1, false, charArray65, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 10 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNull(obj23);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "" + "'", str43, "");
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "" + "'", str44, "");
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray52);
        org.junit.Assert.assertArrayEquals(byteArray52, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder53);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray60);
        org.junit.Assert.assertArrayEquals(byteArray60, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray63);
        org.junit.Assert.assertArrayEquals(byteArray63, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(charArray65);
        org.junit.Assert.assertArrayEquals(charArray65, new char[] {});
    }

    @Test
    public void test00326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00326");
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray1 = org.apache.commons.codec.binary.Hex.decodeHex("Q21RQQ");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Illegal hexadecimal character 0x51 at index 0.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00327");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj4 = quotedPrintableCodec1.decode((java.lang.Object) "0affff01ff00");
        java.lang.String str5 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj7 = quotedPrintableCodec1.decode((java.lang.Object) "04");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertEquals("'" + obj4 + "' != '" + "0affff01ff00" + "'", obj4, "0affff01ff00");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
        org.junit.Assert.assertEquals("'" + obj7 + "' != '" + "04" + "'", obj7, "04");
    }

    @Test
    public void test00328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00328");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray3);
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray4);
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean9 = base32_7.isInAlphabet((byte) 10);
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        java.lang.String str15 = base32_7.encodeAsString(byteArray14);
        boolean boolean16 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray14);
        byte[] byteArray19 = base32_5.encode(byteArray14, 76, (int) (short) -1);
        org.apache.commons.codec.binary.Base32 base32_23 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean25 = base32_23.isInAlphabet((byte) 10);
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray27);
        long long29 = base32_23.getEncodedLength(byteArray28);
        boolean boolean30 = base32_23.isStrictDecoding();
        org.apache.commons.codec.binary.Base32 base32_32 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean34 = base32_32.isInAlphabet((byte) 10);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray36);
        long long38 = base32_32.getEncodedLength(byteArray37);
        java.lang.String str39 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray37);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray37);
        boolean boolean42 = base32_23.isInAlphabet(byteArray37, false);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        long long45 = base32_23.getEncodedLength(byteArray44);
        org.apache.commons.codec.binary.Base64.Builder builder47 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy48 = null;
        org.apache.commons.codec.binary.Base64.Builder builder49 = builder47.setDecodingPolicy(codecPolicy48);
        org.apache.commons.codec.binary.Base64 base64_50 = builder47.get();
        byte[] byteArray51 = null;
        org.apache.commons.codec.binary.Base64.Builder builder52 = builder47.setDecodeTable(byteArray51);
        org.apache.commons.codec.binary.Base64.Builder builder54 = builder52.setUrlSafe(false);
        java.util.BitSet bitSet56 = null;
        java.util.BitSet bitSet57 = null;
        byte[] byteArray59 = new byte[] { (byte) 10 };
        byte[] byteArray61 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet57, byteArray59, false);
        byte[] byteArray62 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet56, byteArray59);
        byte[] byteArray66 = null;
        org.apache.commons.codec.binary.Base64 base64_67 = new org.apache.commons.codec.binary.Base64((-1), byteArray66);
        org.apache.commons.codec.CodecPolicy codecPolicy68 = base64_67.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_69 = new org.apache.commons.codec.binary.Base32(4, byteArray59, false, (byte) 1, codecPolicy68);
        org.apache.commons.codec.binary.Base64.Builder builder70 = builder54.setDecodingPolicy(codecPolicy68);
        org.apache.commons.codec.binary.Base64 base64_71 = new org.apache.commons.codec.binary.Base64(0, byteArray44, false, codecPolicy68);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_72 = new org.apache.commons.codec.binary.Base64(0, byteArray14, true, codecPolicy68);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "HUYEC\000\000\000" + "'", str15, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertTrue("'" + long29 + "' != '" + 0L + "'", long29 == 0L);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertTrue("'" + long38 + "' != '" + 0L + "'", long38 == 0L);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "" + "'", str39, "");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertTrue("'" + long45 + "' != '" + 0L + "'", long45 == 0L);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(builder49);
        org.junit.Assert.assertNotNull(base64_50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray62);
        org.junit.Assert.assertArrayEquals(byteArray62, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy68 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy68.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder70);
    }

    @Test
    public void test00329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00329");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        java.lang.Object obj5 = quotedPrintableCodec1.encode((java.lang.Object) "UFRK");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str7 = quotedPrintableCodec1.decode("Cg==");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + obj5 + "' != '" + "UFRK" + "'", obj5, "UFRK");
    }

    @Test
    public void test00330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00330");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5);
        java.nio.charset.Charset charset10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = quotedPrintableCodec8.decode("0affff01ff00", charset10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00331");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        int int4 = soundex0.getMaxLength();
        int int7 = soundex0.difference("Q21RQQ==\r\n", "");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test00332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00332");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("01230120022455012623010202");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00333");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        java.lang.String str6 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray3);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray3);
        byte[] byteArray10 = base64_8.decode("HUYEC=00=00=00");
        boolean boolean11 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray15 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray10, 10, (-1), false);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -2");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 29, (byte) 70, (byte) 4 });
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test00334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00334");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder4.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder4.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder15.setLineLength(0);
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setEncodeTable(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder17.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder22 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy23 = null;
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder22.setDecodingPolicy(codecPolicy23);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder22.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat27 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder22.setDecodeTableFormat(decodeTableFormat27);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder17.setDecodeTableFormat(decodeTableFormat27);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setUrlSafe(false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean38 = base32_36.isInAlphabet((byte) 10);
        java.util.BitSet bitSet39 = null;
        byte[] byteArray41 = new byte[] { (byte) 10 };
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet39, byteArray41, false);
        java.lang.String str44 = base32_36.encodeAsString(byteArray43);
        boolean boolean45 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray43);
        byte[] byteArray46 = quotedPrintableCodec34.decode(byteArray43);
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray46, false, (byte) 1);
        org.apache.commons.codec.CodecPolicy codecPolicy50 = base32_49.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder51 = builder31.setDecodingPolicy(codecPolicy50);
        org.apache.commons.codec.binary.Base64.Builder builder53 = builder51.setUrlSafe(true);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + decodeTableFormat27 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat27.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "HUYEC\000\000\000" + "'", str44, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + codecPolicy50 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy50.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertNotNull(builder53);
    }

    @Test
    public void test00335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00335");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = base64_5.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_7 = new org.apache.commons.codec.binary.Base32((-1), byteArray1, false, (byte) 0, codecPolicy6);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray10);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray11);
        java.lang.String str13 = base32_7.encodeAsString(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray17 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11, (int) (byte) 10, (-1), false);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -2");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + codecPolicy6 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy6.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
    }

    @Test
    public void test00336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00336");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.decode("Q2c=", "KK");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: KK");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00337");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray1 = null;
        byte[] byteArray3 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray1, false);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00338");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder2.setDecodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder15.setPadding((byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_18 = builder17.get();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"this.decodeTable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
    }

    @Test
    public void test00339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00339");
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base64 base64_4 = new org.apache.commons.codec.binary.Base64(1, byteArray2, true);
        byte[] byteArray5 = null;
        byte[] byteArray6 = base64_4.encode(byteArray5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset9 = quotedPrintableCodec8.getCharset();
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean13 = base32_11.isInAlphabet((byte) 10);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = base32_11.encodeAsString(byteArray18);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray18);
        byte[] byteArray21 = quotedPrintableCodec8.encode(byteArray18);
        byte[] byteArray22 = base64_4.decode(byteArray21);
        org.apache.commons.codec.net.URLCodec uRLCodec24 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_29 = new org.apache.commons.codec.binary.Base64(1, byteArray27, true);
        byte[] byteArray30 = uRLCodec24.encode(byteArray27);
        byte[] byteArray31 = base64_4.encode(byteArray27);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray27, true, (byte) 0);
        boolean boolean36 = base32_34.isInAlphabet((byte) 0);
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("08");
        byte[] byteArray39 = base32_34.decode(byteArray38);
        boolean boolean40 = org.apache.commons.codec.binary.Base64.isBase64(byteArray39);
        java.lang.Class<?> wildcardClass41 = byteArray39.getClass();
        org.junit.Assert.assertNull(byteArray6);
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "HUYEC\000\000\000" + "'", str19, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) -45 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertNotNull(wildcardClass41);
    }

    @Test
    public void test00340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00340");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64("HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 29, (byte) 70, (byte) 4 });
    }

    @Test
    public void test00341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00341");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.encode("Cg==");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("08");
        java.util.BitSet bitSet9 = null;
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean13 = base32_11.isInAlphabet((byte) 10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray15);
        long long17 = base32_11.getEncodedLength(byteArray16);
        java.lang.String str18 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray16);
        byte[] byteArray19 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet9, byteArray16);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray19);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj21 = colognePhonetic0.encode((java.lang.Object) byteArray19);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "84" + "'", str6, "84");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertTrue("'" + long17 + "' != '" + 0L + "'", long17 == 0L);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "" + "'", str18, "");
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
    }

    @Test
    public void test00342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00342");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("UFRK");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00343");
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder1.setDecodeTable(byteArray2);
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base32.Builder builder5 = builder3.setDecodeTable(byteArray4);
        java.util.BitSet bitSet6 = null;
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        byte[] byteArray12 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet6, byteArray9);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray9);
        org.apache.commons.codec.binary.Base32.Builder builder14 = builder3.setDecodeTable(byteArray9);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        java.lang.String str20 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray17);
        boolean boolean21 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray17);
        java.lang.String str23 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray17, false);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder14.setDecodeTable(byteArray17);
        byte[] byteArray25 = null;
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder24.setLineSeparator(byteArray25);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder26.setHexEncodeTable(false);
        org.apache.commons.codec.binary.Base32 base32_30 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean32 = base32_30.isInAlphabet((byte) 10);
        java.util.BitSet bitSet33 = null;
        byte[] byteArray35 = new byte[] { (byte) 10 };
        byte[] byteArray37 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet33, byteArray35, false);
        java.lang.String str38 = base32_30.encodeAsString(byteArray37);
        boolean boolean39 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray37);
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder26.setLineSeparator(byteArray37);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32((int) '#', byteArray37, false, (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "0a" + "'", str20, "0a");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "0A" + "'", str23, "0A");
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "HUYEC\000\000\000" + "'", str38, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertNotNull(builder40);
    }

    @Test
    public void test00344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00344");
        java.util.BitSet bitSet1 = null;
        java.util.BitSet bitSet2 = null;
        byte[] byteArray4 = new byte[] { (byte) 10 };
        byte[] byteArray6 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet2, byteArray4, false);
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet1, byteArray4);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray4);
        byte[] byteArray12 = null;
        byte[] byteArray16 = null;
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64((-1), byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy18 = base64_17.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_19 = new org.apache.commons.codec.binary.Base32((-1), byteArray12, false, (byte) 0, codecPolicy18);
        org.apache.commons.codec.binary.Base32 base32_20 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray8, false, (byte) 1, codecPolicy18);
        java.math.BigInteger bigInteger21 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray8);
        byte[] byteArray22 = org.apache.commons.codec.binary.Base64.encodeInteger(bigInteger21);
        java.lang.String str23 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray22);
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy18 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy18.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(bigInteger21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] {});
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "" + "'", str23, "");
    }

    @Test
    public void test00345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00345");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00346");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec4 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset3, true);
        java.lang.Class<?> wildcardClass7 = charset3.getClass();
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test00347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00347");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        metaphone0.setMaxCodeLen((-1));
        int int6 = metaphone0.getMaxCodeLen();
        boolean boolean9 = metaphone0.isMetaphoneEqual("Q2c9PQ0K", "hi!");
        org.apache.commons.codec.binary.Base32.Builder builder11 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder14 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base32.Builder builder16 = builder14.setDecodeTable(byteArray15);
        byte[] byteArray17 = null;
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder16.setDecodeTable(byteArray17);
        java.util.BitSet bitSet19 = null;
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet19, byteArray22);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray22);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder16.setDecodeTable(byteArray22);
        java.util.BitSet bitSet28 = null;
        byte[] byteArray30 = new byte[] { (byte) 10 };
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet28, byteArray30, false);
        java.lang.String str33 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30);
        boolean boolean34 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray30);
        java.lang.String str36 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray30, false);
        org.apache.commons.codec.binary.Base32.Builder builder37 = builder27.setDecodeTable(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder38 = builder11.setDecodeTable(byteArray30);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray30);
        java.util.BitSet bitSet42 = null;
        java.util.BitSet bitSet43 = null;
        byte[] byteArray45 = new byte[] { (byte) 10 };
        byte[] byteArray47 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet43, byteArray45, false);
        byte[] byteArray48 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet42, byteArray45);
        byte[] byteArray52 = null;
        org.apache.commons.codec.binary.Base64 base64_53 = new org.apache.commons.codec.binary.Base64((-1), byteArray52);
        org.apache.commons.codec.CodecPolicy codecPolicy54 = base64_53.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_55 = new org.apache.commons.codec.binary.Base32(4, byteArray45, false, (byte) 1, codecPolicy54);
        org.apache.commons.codec.binary.Base64 base64_56 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray30, true, codecPolicy54);
        org.apache.commons.codec.CodecPolicy codecPolicy57 = base64_56.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj58 = metaphone0.encode((java.lang.Object) base64_56);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "0a" + "'", str33, "0a");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "0A" + "'", str36, "0A");
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 67, (byte) 103 });
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy54 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy54.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + codecPolicy57 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy57.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00348");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        java.lang.String str2 = hex0.toString();
        java.lang.String str3 = hex0.getCharsetName();
        java.lang.Object obj4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = hex0.decode(obj4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "UTF-8" + "'", str3, "UTF-8");
    }

    @Test
    public void test00349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00349");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        java.lang.String str10 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray5);
        java.lang.String str11 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray5);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray12 = hex0.decode(byteArray5);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 3.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "CmQA" + "'", str10, "CmQA");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "CmQA" + "'", str11, "CmQA");
    }

    @Test
    public void test00350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00350");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((-1), byteArray5);
        org.apache.commons.codec.CodecPolicy codecPolicy7 = base64_6.getCodecPolicy();
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, true, false, 64);
        byte[] byteArray17 = base64_6.encode(byteArray14, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray18 = uRLCodec1.decode(byteArray17);
        byte[] byteArray20 = null;
        org.apache.commons.codec.binary.Base64 base64_22 = new org.apache.commons.codec.binary.Base64(1, byteArray20, true);
        boolean boolean23 = base64_22.isUrlSafe();
        boolean boolean24 = base64_22.isUrlSafe();
        byte[] byteArray25 = null;
        byte[] byteArray26 = base64_22.encode(byteArray25);
        java.lang.Object obj27 = uRLCodec1.encode((java.lang.Object) byteArray26);
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertTrue("'" + codecPolicy7 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy7.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNull(byteArray26);
        org.junit.Assert.assertNull(obj27);
    }

    @Test
    public void test00351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00351");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("Cg==", "Cg==");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("", "");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("PTBB");
        java.lang.Object obj9 = colognePhonetic0.encode((java.lang.Object) "PTBB");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = colognePhonetic0.encode((java.lang.Object) 4L);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type java.lang.Long.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + obj9 + "' != '" + "121" + "'", obj9, "121");
    }

    @Test
    public void test00352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00352");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.decode("HUYEC\000\000\000", "Q21RQQ\r\n");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: Q21RQQ??");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00353");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("UFRCQg0K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00354");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base64 base64_3 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false);
    }

    @Test
    public void test00355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00355");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj2 = colognePhonetic0.encode((java.lang.Object) "01230120022455012623010202");
        java.lang.String str4 = colognePhonetic0.encode("UTF-8");
        java.lang.Object obj5 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj6 = colognePhonetic0.encode(obj5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "" + "'", obj2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
    }

    @Test
    public void test00356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00356");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray16);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder13.setDecodeTable(byteArray16);
        char[] charArray25 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray16, false);
        org.apache.commons.codec.language.Soundex soundex26 = new org.apache.commons.codec.language.Soundex(charArray25);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray29);
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray30);
        org.apache.commons.codec.binary.Base32 base32_33 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean35 = base32_33.isInAlphabet((byte) 10);
        java.util.BitSet bitSet36 = null;
        byte[] byteArray38 = new byte[] { (byte) 10 };
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet36, byteArray38, false);
        java.lang.String str41 = base32_33.encodeAsString(byteArray40);
        boolean boolean42 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray40);
        byte[] byteArray45 = base32_31.encode(byteArray40, 76, (int) (short) -1);
        byte[] byteArray46 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray40);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray46, false, true);
        // The following exception was thrown during execution in test generation
        try {
            int int51 = org.apache.commons.codec.binary.Hex.decodeHex(charArray25, byteArray46, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index -1 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0a" + "'", str19, "0a");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0A" + "'", str22, "0A");
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(charArray25);
        org.junit.Assert.assertArrayEquals(charArray25, new char[] { '0', 'A' });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "HUYEC\000\000\000" + "'", str41, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
    }

    @Test
    public void test00357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00357");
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
    public void test00358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00358");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder0.setLineLength((int) 'a');
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder0.setDecodeTable(byteArray7);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_9 = builder8.get();
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"this.decodeTable\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
    }

    @Test
    public void test00359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00359");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("Q2c=");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("023", "HYK");
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        byte[] byteArray15 = base64_12.decode("PTBB");
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        byte[] byteArray21 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray20);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray21, true, true);
        java.lang.String str25 = base64_12.encodeAsString(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj26 = colognePhonetic0.encode((java.lang.Object) byteArray24);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "48" + "'", str6, "48");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "UFRCQg0K" + "'", str25, "UFRCQg0K");
    }

    @Test
    public void test00360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00360");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", false);
        org.apache.commons.codec.net.URLCodec uRLCodec4 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray7 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(1, byteArray7, true);
        byte[] byteArray10 = uRLCodec4.encode(byteArray7);
        java.lang.String str11 = uRLCodec4.getDefaultCharset();
        java.lang.String str12 = uRLCodec4.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder13 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy14 = null;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder13.setDecodingPolicy(codecPolicy14);
        java.util.BitSet bitSet16 = null;
        byte[] byteArray18 = new byte[] { (byte) 10 };
        byte[] byteArray20 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet16, byteArray18, false);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder15.setDecodeTable(byteArray20);
        byte[] byteArray22 = uRLCodec4.decode(byteArray20);
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray26);
        byte[] byteArray28 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet24, byteArray27);
        org.apache.commons.codec.binary.Base64 base64_30 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray27, true);
        byte[] byteArray31 = uRLCodec4.decode(byteArray27);
        boolean boolean32 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray27);
        char[] charArray33 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray27);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj34 = soundex2.encode((java.lang.Object) charArray33);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "" + "'", str12, "");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertNotNull(charArray33);
        org.junit.Assert.assertArrayEquals(charArray33, new char[] {});
    }

    @Test
    public void test00361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00361");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean14 = base32_12.isInAlphabet((byte) 10);
        java.util.BitSet bitSet15 = null;
        byte[] byteArray17 = new byte[] { (byte) 10 };
        byte[] byteArray19 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet15, byteArray17, false);
        java.lang.String str20 = base32_12.encodeAsString(byteArray19);
        boolean boolean21 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray19);
        byte[] byteArray22 = quotedPrintableCodec10.decode(byteArray19);
        org.apache.commons.codec.binary.Base32 base32_25 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray22, false, (byte) 1);
        byte[] byteArray26 = uRLCodec1.decode(byteArray22);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str28 = uRLCodec1.encode("K");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: ");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "HUYEC\000\000\000" + "'", str20, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
    }

    @Test
    public void test00362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00362");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setHexEncodeTable(true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset7 = quotedPrintableCodec6.getCharset();
        org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean11 = base32_9.isInAlphabet((byte) 10);
        java.util.BitSet bitSet12 = null;
        byte[] byteArray14 = new byte[] { (byte) 10 };
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray14, false);
        java.lang.String str17 = base32_9.encodeAsString(byteArray16);
        boolean boolean18 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray16);
        byte[] byteArray19 = quotedPrintableCodec6.encode(byteArray16);
        java.lang.String str20 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray16);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray16);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder22 = builder2.setEncodeTable(byteArray16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(charset7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "HUYEC\000\000\000" + "'", str17, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "PTBB" + "'", str20, "PTBB");
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test00363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00363");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setLineLength(0);
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64((-1), byteArray6);
        org.apache.commons.codec.CodecPolicy codecPolicy8 = base64_7.getCodecPolicy();
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray10);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray11, true, false, 64);
        byte[] byteArray18 = base64_7.encode(byteArray15, (int) (short) 10, (int) (byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder0.setDecodeTable(byteArray18);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray24 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray25 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray24);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray25);
        byte[] byteArray27 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray25);
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray27);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray27);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray27);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder19.setDecodeTable(byteArray27);
        byte[] byteArray35 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35, true, false);
        java.lang.String str40 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray35);
        java.lang.String str41 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafeString(byteArray35);
        byte[] byteArray43 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35, false);
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray43);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder45 = builder31.setEncodeTable(byteArray43);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertTrue("'" + codecPolicy8 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy8.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str40 + "' != '" + "CmQA" + "'", str40, "CmQA");
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "CmQA" + "'", str41, "CmQA");
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81, (byte) 61, (byte) 61, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00364");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        org.apache.commons.codec.binary.Base64.Builder builder1 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy2 = null;
        org.apache.commons.codec.binary.Base64.Builder builder3 = builder1.setDecodingPolicy(codecPolicy2);
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder1.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder1.setLineLength((int) 'a');
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray10);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base64 base64_15 = new org.apache.commons.codec.binary.Base64((-1), byteArray14);
        org.apache.commons.codec.CodecPolicy codecPolicy16 = base64_15.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray10, false, codecPolicy16);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder7.setDecodingPolicy(codecPolicy16);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj19 = hex0.encode((java.lang.Object) builder18);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class org.apache.commons.codec.binary.Base64$Builder cannot be cast to class [B (org.apache.commons.codec.binary.Base64$Builder is in unnamed module of loader 'app'; [B is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy16 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy16.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder18);
    }

    @Test
    public void test00365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00365");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", true);
        soundex2.setMaxLength(0);
        // The following exception was thrown during execution in test generation
        try {
            int int7 = soundex2.difference("HUYEC=00=00=00", "08");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: H (index=7)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00366");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("Q21RQQ\r\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00367");
        char[] charArray0 = null;
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2, false);
        // The following exception was thrown during execution in test generation
        try {
            int int6 = org.apache.commons.codec.binary.Hex.decodeHex(charArray0, byteArray2, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
    }

    @Test
    public void test00368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00368");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        soundex0.setMaxLength((-1));
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, true);
        org.apache.commons.codec.net.URLCodec uRLCodec10 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str11 = uRLCodec10.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec13 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec15 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean19 = base32_17.isInAlphabet((byte) 10);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        java.lang.String str25 = base32_17.encodeAsString(byteArray24);
        boolean boolean26 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray24);
        byte[] byteArray27 = quotedPrintableCodec15.decode(byteArray24);
        byte[] byteArray28 = uRLCodec13.decode(byteArray27);
        byte[] byteArray29 = uRLCodec10.encode(byteArray27);
        byte[] byteArray30 = base64_8.decode(byteArray27);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("");
        org.apache.commons.codec.binary.Base32 base32_35 = new org.apache.commons.codec.binary.Base32(0, byteArray33, true);
        java.lang.String str36 = base64_8.encodeAsString(byteArray33);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj37 = soundex0.encode((java.lang.Object) byteArray33);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "HUYEC\000\000\000" + "'", str25, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "" + "'", str36, "");
    }

    @Test
    public void test00369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00369");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00370");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        org.apache.commons.codec.language.Soundex soundex11 = new org.apache.commons.codec.language.Soundex(charArray8);
        java.lang.String str13 = soundex11.soundex("023");
        int int14 = soundex11.getMaxLength();
        int int17 = soundex11.difference("A", "A000");
        // The following exception was thrown during execution in test generation
        try {
            int int20 = soundex11.difference("B000", "Cg==");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: G (index=6)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
    }

    @Test
    public void test00371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00371");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str9 = uRLCodec1.encode("0", "0a");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0a");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
    }

    @Test
    public void test00372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00372");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int3 = soundex0.getMaxLength();
        soundex0.setMaxLength(0);
        java.lang.String str7 = soundex0.encode("K");
        int int10 = soundex0.difference("Q2c9PQ0K", "KK");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray13);
        byte[] byteArray17 = null;
        org.apache.commons.codec.binary.Base64 base64_18 = new org.apache.commons.codec.binary.Base64((-1), byteArray17);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base64_18.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_20 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray13, false, codecPolicy19);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = new byte[] { (byte) 10 };
        byte[] byteArray25 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet21, byteArray23, false);
        boolean boolean27 = base64_20.isInAlphabet(byteArray23, false);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe(byteArray23);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj29 = soundex0.encode((java.lang.Object) byteArray23);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "K000" + "'", str7, "K000");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 1 + "'", int10 == 1);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00373");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj4 = quotedPrintableCodec1.decode((java.lang.Object) "0affff01ff00");
        java.lang.String str5 = quotedPrintableCodec1.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec1.encode("08", "K000");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: K000");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertEquals("'" + obj4 + "' != '" + "0affff01ff00" + "'", obj4, "0affff01ff00");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
    }

    @Test
    public void test00374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00374");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, 1, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00375");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("0");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00376");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec2.decode(obj3);
        org.apache.commons.codec.language.Soundex soundex5 = org.apache.commons.codec.language.Soundex.US_ENGLISH;
        int int8 = soundex5.difference("", "0a");
        int int9 = soundex5.getMaxLength();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj10 = quotedPrintableCodec2.encode((java.lang.Object) int9);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Integer cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(soundex5);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
    }

    @Test
    public void test00377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00377");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = new byte[] { (byte) 10 };
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        java.lang.String str5 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray2);
        boolean boolean6 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray2);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64(byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2, false, true, (int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Input array too big, the output array would be bigger (4) than the specified maximum size of 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "0a" + "'", str5, "0a");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test00378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00378");
        java.nio.charset.Charset charset1 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset1);
        java.util.BitSet bitSet3 = null;
        byte[] byteArray5 = new byte[] { (byte) 10 };
        byte[] byteArray7 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet3, byteArray5, false);
        java.lang.String str8 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray5);
        boolean boolean9 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray5);
        byte[] byteArray10 = quotedPrintableCodec2.encode(byteArray5);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(0, byteArray10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "0a" + "'", str8, "0a");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00379");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        metaphone0.setMaxCodeLen((-1));
        int int6 = metaphone0.getMaxCodeLen();
        java.lang.Object obj7 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj8 = metaphone0.encode(obj7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + (-1) + "'", int6 == (-1));
    }

    @Test
    public void test00380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00380");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec1.encode("", "50544242");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 50544242");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00381");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj2 = null;
        java.lang.Object obj3 = uRLCodec1.decode(obj2);
        org.apache.commons.codec.binary.Base64.Builder builder4 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy5 = null;
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder4.setDecodingPolicy(codecPolicy5);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder6.setDecodeTable(byteArray11);
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray11);
        boolean boolean14 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray15 = uRLCodec1.decode(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder16 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy17 = null;
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder16.setDecodingPolicy(codecPolicy17);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder16.setLineLength(0);
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder16.setLineLength((int) (byte) -1);
        java.util.BitSet bitSet24 = null;
        java.util.BitSet bitSet25 = null;
        byte[] byteArray27 = new byte[] { (byte) 10 };
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet25, byteArray27, false);
        byte[] byteArray30 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet24, byteArray27);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray27);
        byte[] byteArray35 = null;
        byte[] byteArray39 = null;
        org.apache.commons.codec.binary.Base64 base64_40 = new org.apache.commons.codec.binary.Base64((-1), byteArray39);
        org.apache.commons.codec.CodecPolicy codecPolicy41 = base64_40.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_42 = new org.apache.commons.codec.binary.Base32((-1), byteArray35, false, (byte) 0, codecPolicy41);
        org.apache.commons.codec.binary.Base32 base32_43 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray31, false, (byte) 1, codecPolicy41);
        org.apache.commons.codec.binary.Base64.Builder builder44 = builder22.setDecodingPolicy(codecPolicy41);
        byte[] byteArray46 = null;
        org.apache.commons.codec.binary.Base64 base64_47 = new org.apache.commons.codec.binary.Base64((-1), byteArray46);
        org.apache.commons.codec.CodecPolicy codecPolicy48 = base64_47.getCodecPolicy();
        byte[] byteArray50 = base64_47.decode("PTBB");
        org.apache.commons.codec.binary.Base64.Builder builder51 = builder22.setDecodeTable(byteArray50);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj52 = uRLCodec1.decode((java.lang.Object) builder51);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj3);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy41 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy41.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertTrue("'" + codecPolicy48 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy48.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder51);
    }

    @Test
    public void test00382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00382");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        java.lang.String str2 = uRLCodec1.getDefaultCharset();
        org.apache.commons.codec.binary.Base64.Builder builder3 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder3.setDecodingPolicy(codecPolicy4);
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder3.setLineLength(0);
        byte[] byteArray9 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64((-1), byteArray9);
        org.apache.commons.codec.CodecPolicy codecPolicy11 = base64_10.getCodecPolicy();
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray14 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray13);
        byte[] byteArray18 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray14, true, false, 64);
        byte[] byteArray21 = base64_10.encode(byteArray18, (int) (short) 10, (int) (byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder3.setDecodeTable(byteArray21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = uRLCodec1.encode((java.lang.Object) builder22);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base64$Builder cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "hi!" + "'", str2, "hi!");
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertTrue("'" + codecPolicy11 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy11.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test00383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00383");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray14 = quotedPrintableCodec1.encode(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = quotedPrintableCodec1.decode("0", "HUYEC=00=00=00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC=00=00=00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00384");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64 base64_3 = builder0.get();
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder0.setDecodeTable(byteArray4);
        byte[] byteArray7 = null;
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((-1), byteArray11);
        org.apache.commons.codec.CodecPolicy codecPolicy13 = base64_12.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((-1), byteArray7, false, (byte) 0, codecPolicy13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder5.setDecodingPolicy(codecPolicy13);
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("0affff01ff00");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder18 = builder15.setEncodeTable(byteArray17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base64_3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertTrue("'" + codecPolicy13 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy13.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) -47, (byte) -89, (byte) -33, (byte) 125, (byte) -3, (byte) 53, (byte) 125, (byte) -3, (byte) 52 });
    }

    @Test
    public void test00385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00385");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        org.apache.commons.codec.binary.Base64.Builder builder2 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy3 = null;
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder2.setDecodingPolicy(codecPolicy3);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder2.setPadding((byte) -1);
        byte[] byteArray13 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray14 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray13);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder6.setDecodeTable(byteArray14);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder6.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setLineLength(0);
        byte[] byteArray20 = null;
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder19.setEncodeTable(byteArray20);
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder19.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder24 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy25 = null;
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder24.setDecodingPolicy(codecPolicy25);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder24.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat29 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder24.setDecodeTableFormat(decodeTableFormat29);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder19.setDecodeTableFormat(decodeTableFormat29);
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder33.setLineLength((int) (short) 0);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj36 = hex0.encode((java.lang.Object) builder35);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class org.apache.commons.codec.binary.Base64$Builder cannot be cast to class [B (org.apache.commons.codec.binary.Base64$Builder is in unnamed module of loader 'app'; [B is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertTrue("'" + decodeTableFormat29 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat29.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
    }

    @Test
    public void test00386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00386");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean5 = base32_3.isInAlphabet((byte) 10);
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        java.lang.String str11 = base32_3.encodeAsString(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray10);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray10, false, false, 100);
        byte[] byteArray17 = quotedPrintableCodec1.encode(byteArray10);
        java.lang.Class<?> wildcardClass18 = byteArray10.getClass();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HUYEC\000\000\000" + "'", str11, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test00387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00387");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength((int) 'a');
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder0.setPadding((byte) -1);
        byte[] byteArray5 = org.apache.commons.codec.binary.BaseNCodec.getChunkSeparator();
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder0.setLineSeparator(byteArray5);
        org.apache.commons.codec.binary.Base32 base32_7 = builder0.get();
        java.lang.Class<?> wildcardClass8 = base32_7.getClass();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(base32_7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test00388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00388");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setLineLength(1);
        org.apache.commons.codec.binary.Base32 base32_3 = builder2.get();
        java.lang.Class<?> wildcardClass4 = base32_3.getClass();
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(base32_3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test00389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00389");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec3.decode(obj4);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((-1), byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base64_8.getCodecPolicy();
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, true, false, 64);
        byte[] byteArray19 = base64_8.encode(byteArray16, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray20 = uRLCodec3.decode(byteArray19);
        byte[] byteArray21 = hex0.decode(byteArray20);
        java.nio.charset.Charset charset22 = hex0.getCharset();
        java.lang.String str23 = hex0.getCharsetName();
        byte[] byteArray27 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27);
        byte[] byteArray31 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, true, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj32 = hex0.decode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class java.lang.Boolean cannot be cast to class [C (java.lang.Boolean and [C are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(charset22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "UTF-8" + "'", str23, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
    }

    @Test
    public void test00390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00390");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        int int1 = metaphone0.getMaxCodeLen();
        java.lang.String str3 = metaphone0.encode("0affff01ff00");
        java.lang.Object obj4 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj5 = metaphone0.encode(obj4);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "FF" + "'", str3, "FF");
    }

    @Test
    public void test00391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00391");
        byte[] byteArray0 = null;
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, true, false);
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00392");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray14 = quotedPrintableCodec1.encode(byteArray11);
        java.nio.charset.Charset charset15 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str18 = quotedPrintableCodec1.encode("UTF-8", "UFRK");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: UFRK");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset15);
    }

    @Test
    public void test00393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00393");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("Q2c=", "0a");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0a");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00394");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.encode("A");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("0A", "UFRCQg0K");
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray13);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray13);
        org.apache.commons.codec.binary.Base64 base64_18 = new org.apache.commons.codec.binary.Base64(0, byteArray13);
        org.apache.commons.codec.CodecPolicy codecPolicy19 = base64_18.getCodecPolicy();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj20 = colognePhonetic0.encode((java.lang.Object) base64_18);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base64.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0" + "'", str6, "0");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "0a" + "'", str16, "0a");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + codecPolicy19 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy19.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00395");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) -1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00396");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        byte[] byteArray2 = null;
        byte[] byteArray3 = uRLCodec1.decode(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder5 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray6 = null;
        org.apache.commons.codec.binary.Base32.Builder builder7 = builder5.setDecodeTable(byteArray6);
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray9 = null;
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setDecodeTable(byteArray9);
        byte[] byteArray11 = null;
        org.apache.commons.codec.binary.Base32.Builder builder12 = builder10.setDecodeTable(byteArray11);
        java.util.BitSet bitSet13 = null;
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        byte[] byteArray19 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet13, byteArray16);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray16);
        org.apache.commons.codec.binary.Base32.Builder builder21 = builder10.setDecodeTable(byteArray16);
        java.util.BitSet bitSet22 = null;
        byte[] byteArray24 = new byte[] { (byte) 10 };
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet22, byteArray24, false);
        java.lang.String str27 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray24);
        boolean boolean28 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray24);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray24, false);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder21.setDecodeTable(byteArray24);
        org.apache.commons.codec.binary.Base32.Builder builder32 = builder5.setDecodeTable(byteArray24);
        char[] charArray33 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray24);
        org.apache.commons.codec.binary.Base32 base32_35 = new org.apache.commons.codec.binary.Base32((int) (byte) -1, byteArray24, true);
        byte[] byteArray39 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray24, false, true, (int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj40 = uRLCodec1.encode((java.lang.Object) (byte) 10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type java.lang.Byte cannot be URL encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray3);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "0a" + "'", str27, "0a");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "0A" + "'", str30, "0A");
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder32);
        org.junit.Assert.assertNotNull(charArray33);
        org.junit.Assert.assertArrayEquals(charArray33, new char[] { '0', 'a' });
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] { (byte) 67, (byte) 103 });
    }

    @Test
    public void test00397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00397");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("UFRK");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: UFRK");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00398");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.String str4 = metaphone0.encode("");
        java.lang.String str6 = metaphone0.metaphone("Cg==");
        int int7 = metaphone0.getMaxCodeLen();
        metaphone0.setMaxCodeLen((int) (byte) -1);
        java.lang.Object obj10 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj11 = metaphone0.encode(obj10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "KK" + "'", str6, "KK");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test00399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00399");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        byte[] byteArray11 = uRLCodec1.encode(byteArray8);
        java.lang.String str13 = uRLCodec1.decode("0a");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str16 = uRLCodec1.encode("A", "\ufffd\ufffd\ufffd");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 7KO42???");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "0a" + "'", str13, "0a");
    }

    @Test
    public void test00400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00400");
        java.util.BitSet bitSet0 = null;
        byte[] byteArray2 = new byte[] { (byte) 10 };
        byte[] byteArray4 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray2, false);
        byte[] byteArray5 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray4);
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, true);
        java.lang.String str9 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray8);
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "505442420d0a" + "'", str9, "505442420d0a");
    }

    @Test
    public void test00401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00401");
        byte[] byteArray3 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray3);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((-1), byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base64_8.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray3, false, codecPolicy9);
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64((int) ' ', byteArray3);
        byte[] byteArray13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = base64_12.isInAlphabet(byteArray13, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local3>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
    }

    @Test
    public void test00402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00402");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("84");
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
    public void test00403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00403");
        byte[] byteArray0 = null;
        char[] charArray8 = new char[] { '4', ' ', ' ', '4' };
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 10, (int) (short) 0, false, charArray8, (int) (byte) 0);
        org.apache.commons.codec.language.Soundex soundex11 = new org.apache.commons.codec.language.Soundex(charArray8);
        java.lang.String str13 = soundex11.soundex("023");
        int int14 = soundex11.getMaxLength();
        int int17 = soundex11.difference("A", "A000");
        org.apache.commons.codec.binary.Base32.Builder builder19 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray20 = null;
        org.apache.commons.codec.binary.Base32.Builder builder21 = builder19.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder22 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray23 = null;
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder22.setDecodeTable(byteArray23);
        byte[] byteArray25 = null;
        org.apache.commons.codec.binary.Base32.Builder builder26 = builder24.setDecodeTable(byteArray25);
        java.util.BitSet bitSet27 = null;
        java.util.BitSet bitSet28 = null;
        byte[] byteArray30 = new byte[] { (byte) 10 };
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet28, byteArray30, false);
        byte[] byteArray33 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet27, byteArray30);
        byte[] byteArray34 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray30);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder24.setDecodeTable(byteArray30);
        java.util.BitSet bitSet36 = null;
        byte[] byteArray38 = new byte[] { (byte) 10 };
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet36, byteArray38, false);
        java.lang.String str41 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray38);
        boolean boolean42 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray38);
        java.lang.String str44 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray38, false);
        org.apache.commons.codec.binary.Base32.Builder builder45 = builder35.setDecodeTable(byteArray38);
        org.apache.commons.codec.binary.Base32.Builder builder46 = builder19.setDecodeTable(byteArray38);
        byte[] byteArray47 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray38);
        java.util.BitSet bitSet50 = null;
        java.util.BitSet bitSet51 = null;
        byte[] byteArray53 = new byte[] { (byte) 10 };
        byte[] byteArray55 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet51, byteArray53, false);
        byte[] byteArray56 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet50, byteArray53);
        byte[] byteArray60 = null;
        org.apache.commons.codec.binary.Base64 base64_61 = new org.apache.commons.codec.binary.Base64((-1), byteArray60);
        org.apache.commons.codec.CodecPolicy codecPolicy62 = base64_61.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_63 = new org.apache.commons.codec.binary.Base32(4, byteArray53, false, (byte) 1, codecPolicy62);
        org.apache.commons.codec.binary.Base64 base64_64 = new org.apache.commons.codec.binary.Base64((int) (byte) 0, byteArray38, true, codecPolicy62);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj65 = soundex11.encode((java.lang.Object) byteArray38);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '4', ' ', ' ', '4' });
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "" + "'", str13, "");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "0a" + "'", str41, "0a");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "0A" + "'", str44, "0A");
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertNotNull(byteArray47);
        org.junit.Assert.assertArrayEquals(byteArray47, new byte[] { (byte) 67, (byte) 103 });
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy62 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy62.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00404");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        java.lang.String str4 = soundex0.soundex("KK");
        java.lang.String str6 = soundex0.soundex("0");
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray9);
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = soundex0.encode((java.lang.Object) byteArray10);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Soundex encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "K000" + "'", str4, "K000");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
    }

    @Test
    public void test00405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00405");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = uRLCodec1.encode("");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: ");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00406");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj2 = colognePhonetic0.encode((java.lang.Object) "01230120022455012623010202");
        java.lang.String str4 = colognePhonetic0.encode("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("Q21RQQ");
        java.lang.String str8 = colognePhonetic0.encode("\ufffd\ufffd\ufffd");
        org.apache.commons.codec.binary.Base64.Builder builder9 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy10 = null;
        org.apache.commons.codec.binary.Base64.Builder builder11 = builder9.setDecodingPolicy(codecPolicy10);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder9.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat14 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder9.setDecodeTableFormat(decodeTableFormat14);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj16 = colognePhonetic0.encode((java.lang.Object) decodeTableFormat14);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base64$DecodeTableFormat.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "" + "'", obj2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "474" + "'", str6, "474");
// flaky "1) test00406(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str8 + "' != '" + "4" + "'", str8, "4");
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertTrue("'" + decodeTableFormat14 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat14.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder15);
    }

    @Test
    public void test00407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00407");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str8 = quotedPrintableCodec1.decode("50544242", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00408");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, 0, (int) (byte) 100, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00409");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean4 = base32_2.isInAlphabet((byte) 10);
        java.util.BitSet bitSet5 = null;
        byte[] byteArray7 = new byte[] { (byte) 10 };
        byte[] byteArray9 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet5, byteArray7, false);
        java.lang.String str10 = base32_2.encodeAsString(byteArray9);
        boolean boolean11 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray9);
        byte[] byteArray15 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray9, false, false, 100);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray9, false);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "HUYEC\000\000\000" + "'", str10, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
    }

    @Test
    public void test00410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00410");
        org.apache.commons.codec.binary.Base32 base32_2 = new org.apache.commons.codec.binary.Base32(false, (byte) -1);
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
    public void test00411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00411");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj2 = colognePhonetic0.encode((java.lang.Object) "01230120022455012623010202");
        java.lang.String str4 = colognePhonetic0.encode("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("Q21RQQ");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("48");
        java.lang.Object obj9 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj10 = colognePhonetic0.encode(obj9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"Object.getClass()\" because \"object\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "" + "'", obj2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "474" + "'", str6, "474");
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
    }

    @Test
    public void test00412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00412");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder2.setDecodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder2.setHexDecodeTable(true);
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base32.Builder builder19 = builder2.setLineSeparator(byteArray18);
        byte[] byteArray21 = org.apache.commons.codec.binary.Base64.decodeBase64UrlSafe("K");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder22 = builder19.setEncodeTable(byteArray21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
    }

    @Test
    public void test00413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00413");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        metaphone0.setMaxCodeLen(0);
        java.lang.String str7 = metaphone0.metaphone("0affff01ff00");
        org.apache.commons.codec.binary.Base32.Builder builder8 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray9 = null;
        org.apache.commons.codec.binary.Base32.Builder builder10 = builder8.setDecodeTable(byteArray9);
        org.apache.commons.codec.binary.Base32.Builder builder11 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setDecodeTable(byteArray14);
        java.util.BitSet bitSet16 = null;
        java.util.BitSet bitSet17 = null;
        byte[] byteArray19 = new byte[] { (byte) 10 };
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray19, false);
        byte[] byteArray22 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet16, byteArray19);
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray19);
        org.apache.commons.codec.binary.Base32.Builder builder24 = builder13.setDecodeTable(byteArray19);
        java.util.BitSet bitSet25 = null;
        byte[] byteArray27 = new byte[] { (byte) 10 };
        byte[] byteArray29 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet25, byteArray27, false);
        java.lang.String str30 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27);
        boolean boolean31 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray27);
        java.lang.String str33 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray27, false);
        org.apache.commons.codec.binary.Base32.Builder builder34 = builder24.setDecodeTable(byteArray27);
        org.apache.commons.codec.binary.Base32.Builder builder35 = builder8.setDecodeTable(byteArray27);
        java.lang.Class<?> wildcardClass36 = byteArray27.getClass();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj37 = metaphone0.encode((java.lang.Object) wildcardClass36);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "" + "'", str7, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "0a" + "'", str30, "0a");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "0A" + "'", str33, "0A");
        org.junit.Assert.assertNotNull(builder34);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(wildcardClass36);
    }

    @Test
    public void test00414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00414");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.nio.charset.Charset charset2 = hex0.getCharset();
        java.nio.ByteBuffer byteBuffer3 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray4 = hex0.encode(byteBuffer3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
    }

    @Test
    public void test00415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00415");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("Cg==", "Cg==");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("", "");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("50544242");
        org.apache.commons.codec.binary.Base32.Builder builder9 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base32.Builder builder11 = builder9.setDecodeTable(byteArray10);
        byte[] byteArray12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder11.setDecodeTable(byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray17 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray16);
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32((int) '4', byteArray17);
        boolean boolean19 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder13.setDecodeTable(byteArray17);
        org.apache.commons.codec.binary.Base32.Builder builder22 = builder20.setPadding((byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = colognePhonetic0.encode((java.lang.Object) builder22);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type org.apache.commons.codec.binary.Base32$Builder.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertNotNull(builder11);
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test00416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00416");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.getCharsetName();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, true);
        byte[] byteArray9 = uRLCodec3.encode(byteArray6);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean16 = base32_14.isInAlphabet((byte) 10);
        java.util.BitSet bitSet17 = null;
        byte[] byteArray19 = new byte[] { (byte) 10 };
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray19, false);
        java.lang.String str22 = base32_14.encodeAsString(byteArray21);
        boolean boolean23 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray21);
        byte[] byteArray24 = quotedPrintableCodec12.decode(byteArray21);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray24, false, (byte) 1);
        byte[] byteArray28 = uRLCodec3.decode(byteArray24);
        java.util.BitSet bitSet29 = null;
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean33 = base32_31.isInAlphabet((byte) 10);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray35);
        long long37 = base32_31.getEncodedLength(byteArray36);
        java.lang.String str38 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray36);
        byte[] byteArray39 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet29, byteArray36);
        java.math.BigInteger bigInteger40 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray39);
        byte[] byteArray41 = uRLCodec3.encode(byteArray39);
        byte[] byteArray42 = hex0.encode(byteArray39);
        java.util.BitSet bitSet43 = null;
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean47 = base32_45.isInAlphabet((byte) 10);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray49);
        long long51 = base32_45.getEncodedLength(byteArray50);
        java.lang.String str52 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray50);
        byte[] byteArray53 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet43, byteArray50);
        byte[] byteArray54 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray53);
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray53, true);
        byte[] byteArray57 = hex0.decode(byteArray53);
        org.apache.commons.codec.binary.Base64.Builder builder58 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy59 = null;
        org.apache.commons.codec.binary.Base64.Builder builder60 = builder58.setDecodingPolicy(codecPolicy59);
        org.apache.commons.codec.binary.Base64.Builder builder62 = builder58.setPadding((byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj63 = hex0.encode((java.lang.Object) (byte) -1);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class java.lang.Byte cannot be cast to class [B (java.lang.Byte and [B are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "UTF-8" + "'", str1, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "HUYEC\000\000\000" + "'", str22, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 0L + "'", long37 == 0L);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertTrue("'" + long51 + "' != '" + 0L + "'", long51 == 0L);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(builder58);
        org.junit.Assert.assertNotNull(builder60);
        org.junit.Assert.assertNotNull(builder62);
    }

    @Test
    public void test00417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00417");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("0affff01ff00");
        java.lang.String str3 = soundex1.soundex("0");
        soundex1.setMaxLength((int) (byte) 1);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "" + "'", str3, "");
    }

    @Test
    public void test00418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00418");
        byte[] byteArray1 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) (short) 100, byteArray1, false, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00419");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        java.nio.charset.Charset charset3 = null;
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = quotedPrintableCodec1.encode("HUYEC%3D00%3D00%3D00", charset3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00420");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) ' ', (int) (short) 10, false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00421");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard("PUQx");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00422");
        byte[] byteArray1 = null;
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base32 base32_5 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray1, true, (byte) 0, codecPolicy4);
    }

    @Test
    public void test00423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00423");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Standard((byte) 1);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00424");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("HUYEC=00=00=00");
    }

    @Test
    public void test00425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00425");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = quotedPrintableCodec10.decode("BI\000\000\000\000\000\000", "\ufffd\ufffd\ufffd\ufffd\ufffd\ufffd");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: BI??????");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00426");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, false);
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec2.decode(obj3);
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray8 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray6, false);
        byte[] byteArray9 = quotedPrintableCodec2.encode(byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8, true, false);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray16 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray12, (int) (byte) 0, (int) (short) 100, false);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Index 0 out of bounds for length 0");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
    }

    @Test
    public void test00427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00427");
        byte[] byteArray6 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray7 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray6);
        char[] charArray8 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray7);
        org.apache.commons.codec.language.Soundex soundex9 = new org.apache.commons.codec.language.Soundex(charArray8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str11 = soundex9.encode("Q21RQQ==\r\n");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: Q (index=16)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(charArray8);
        org.junit.Assert.assertArrayEquals(charArray8, new char[] { '0', 'a', 'f', 'f', 'f', 'f', '0', '1', 'f', 'f', '0', '0' });
    }

    @Test
    public void test00428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00428");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.lang.String str6 = quotedPrintableCodec1.decode("HUYEC\000\000\000");
        org.apache.commons.codec.language.Metaphone metaphone7 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str9 = metaphone7.encode("01230120022455012623010202");
        java.lang.Object obj11 = metaphone7.encode((java.lang.Object) "UFRCQg0K");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj12 = quotedPrintableCodec1.encode((java.lang.Object) metaphone7);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.language.Metaphone cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HUYEC\000\000\000" + "'", str6, "HUYEC\000\000\000");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertEquals("'" + obj11 + "' != '" + "UFRK" + "'", obj11, "UFRK");
    }

    @Test
    public void test00429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00429");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset5);
        java.lang.String str7 = hex6.getCharsetName();
        java.nio.ByteBuffer byteBuffer8 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray9 = hex6.encode(byteBuffer8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
    }

    @Test
    public void test00430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00430");
        byte[] byteArray2 = org.apache.commons.codec.binary.Hex.decodeHex("");
        byte[] byteArray5 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray2, false, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32(10, byteArray2, true, (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: pad must not be in alphabet or whitespace");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] {});
    }

    @Test
    public void test00431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00431");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset5);
        java.lang.String str7 = hex6.toString();
        java.nio.charset.Charset charset8 = hex6.getCharset();
        java.lang.String str9 = hex6.getCharsetName();
        java.nio.ByteBuffer byteBuffer10 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray11 = hex6.encode(byteBuffer10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
        org.junit.Assert.assertNotNull(charset8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "UTF-8" + "'", str9, "UTF-8");
    }

    @Test
    public void test00432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00432");
        byte[] byteArray1 = null;
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64((-1), byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy17 = base64_16.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_18 = new org.apache.commons.codec.binary.Base32(4, byteArray8, false, (byte) 1, codecPolicy17);
        char[] charArray20 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray8, false);
        byte[] byteArray21 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray8);
        org.apache.commons.codec.binary.Base64.Builder builder23 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy24 = null;
        org.apache.commons.codec.binary.Base64.Builder builder25 = builder23.setDecodingPolicy(codecPolicy24);
        org.apache.commons.codec.binary.Base64 base64_26 = builder23.get();
        byte[] byteArray27 = null;
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder23.setDecodeTable(byteArray27);
        org.apache.commons.codec.binary.Base64.Builder builder30 = builder28.setUrlSafe(false);
        java.util.BitSet bitSet32 = null;
        java.util.BitSet bitSet33 = null;
        byte[] byteArray35 = new byte[] { (byte) 10 };
        byte[] byteArray37 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet33, byteArray35, false);
        byte[] byteArray38 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet32, byteArray35);
        byte[] byteArray42 = null;
        org.apache.commons.codec.binary.Base64 base64_43 = new org.apache.commons.codec.binary.Base64((-1), byteArray42);
        org.apache.commons.codec.CodecPolicy codecPolicy44 = base64_43.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32(4, byteArray35, false, (byte) 1, codecPolicy44);
        org.apache.commons.codec.binary.Base64.Builder builder46 = builder30.setDecodingPolicy(codecPolicy44);
        org.apache.commons.codec.binary.Base64 base64_47 = new org.apache.commons.codec.binary.Base64((int) '-', byteArray21, true, codecPolicy44);
        org.apache.commons.codec.binary.Base64 base64_48 = new org.apache.commons.codec.binary.Base64(0, byteArray1, false, codecPolicy44);
        org.apache.commons.codec.net.URLCodec uRLCodec50 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec52 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_54 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean56 = base32_54.isInAlphabet((byte) 10);
        java.util.BitSet bitSet57 = null;
        byte[] byteArray59 = new byte[] { (byte) 10 };
        byte[] byteArray61 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet57, byteArray59, false);
        java.lang.String str62 = base32_54.encodeAsString(byteArray61);
        boolean boolean63 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray61);
        byte[] byteArray64 = quotedPrintableCodec52.decode(byteArray61);
        byte[] byteArray65 = uRLCodec50.decode(byteArray64);
        boolean boolean67 = base64_48.isInAlphabet(byteArray65, true);
        boolean boolean68 = org.apache.commons.codec.binary.Base64.isArrayByteBase64(byteArray65);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy17 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy17.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(charArray20);
        org.junit.Assert.assertArrayEquals(charArray20, new char[] { '0', 'A' });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(base64_26);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder30);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy44 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy44.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder46);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(byteArray59);
        org.junit.Assert.assertArrayEquals(byteArray59, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray61);
        org.junit.Assert.assertArrayEquals(byteArray61, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str62 + "' != '" + "HUYEC\000\000\000" + "'", str62, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertNotNull(byteArray64);
        org.junit.Assert.assertArrayEquals(byteArray64, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray65);
        org.junit.Assert.assertArrayEquals(byteArray65, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + true + "'", boolean67 == true);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
    }

    @Test
    public void test00433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00433");
        org.apache.commons.codec.binary.Base64.Builder builder1 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy2 = null;
        org.apache.commons.codec.binary.Base64.Builder builder3 = builder1.setDecodingPolicy(codecPolicy2);
        java.util.BitSet bitSet4 = null;
        byte[] byteArray6 = new byte[] { (byte) 10 };
        byte[] byteArray8 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet4, byteArray6, false);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder3.setDecodeTable(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray8);
        java.lang.String str11 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray10);
        org.apache.commons.codec.binary.Base64.Builder builder14 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy15 = null;
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder14.setDecodingPolicy(codecPolicy15);
        org.apache.commons.codec.binary.Base64 base64_17 = builder14.get();
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder14.setDecodeTable(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder19.setUrlSafe(false);
        java.util.BitSet bitSet23 = null;
        java.util.BitSet bitSet24 = null;
        byte[] byteArray26 = new byte[] { (byte) 10 };
        byte[] byteArray28 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet24, byteArray26, false);
        byte[] byteArray29 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet23, byteArray26);
        byte[] byteArray33 = null;
        org.apache.commons.codec.binary.Base64 base64_34 = new org.apache.commons.codec.binary.Base64((-1), byteArray33);
        org.apache.commons.codec.CodecPolicy codecPolicy35 = base64_34.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32(4, byteArray26, false, (byte) 1, codecPolicy35);
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder21.setDecodingPolicy(codecPolicy35);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32 base32_38 = new org.apache.commons.codec.binary.Base32((int) (short) 10, byteArray10, true, (byte) 10, codecPolicy35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain Base32 characters: [PTBB]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder1);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "50544242" + "'", str11, "50544242");
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(base64_17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertTrue("'" + codecPolicy35 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy35.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder37);
    }

    @Test
    public void test00434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00434");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("Q2c=");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("023", "HYK");
        boolean boolean12 = colognePhonetic0.isEncodeEqual("hi!", "Q2c=");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "48" + "'", str6, "48");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test00435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00435");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_3 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean5 = base32_3.isInAlphabet((byte) 10);
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        java.lang.String str11 = base32_3.encodeAsString(byteArray10);
        boolean boolean12 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray10);
        byte[] byteArray13 = quotedPrintableCodec1.decode(byteArray10);
        byte[] byteArray14 = null;
        byte[] byteArray15 = quotedPrintableCodec1.encode(byteArray14);
        org.apache.commons.codec.binary.Hex hex17 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset18 = hex17.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec20 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj21 = null;
        java.lang.Object obj22 = uRLCodec20.decode(obj21);
        byte[] byteArray24 = null;
        org.apache.commons.codec.binary.Base64 base64_25 = new org.apache.commons.codec.binary.Base64((-1), byteArray24);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = base64_25.getCodecPolicy();
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray28);
        byte[] byteArray33 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray29, true, false, 64);
        byte[] byteArray36 = base64_25.encode(byteArray33, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray37 = uRLCodec20.decode(byteArray36);
        byte[] byteArray38 = hex17.decode(byteArray37);
        java.nio.charset.Charset charset39 = hex17.getCharset();
        org.apache.commons.codec.binary.Hex hex40 = new org.apache.commons.codec.binary.Hex(charset39);
        java.lang.String str41 = quotedPrintableCodec1.decode("UTF-8", charset39);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str44 = quotedPrintableCodec1.decode("FF", "HYK");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HYK");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "HUYEC\000\000\000" + "'", str11, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNull(byteArray15);
        org.junit.Assert.assertNotNull(charset18);
        org.junit.Assert.assertNull(obj22);
        org.junit.Assert.assertTrue("'" + codecPolicy26 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy26.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] {});
        org.junit.Assert.assertNotNull(charset39);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "UTF-8" + "'", str41, "UTF-8");
    }

    @Test
    public void test00436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00436");
        org.apache.commons.codec.language.Soundex soundex0 = new org.apache.commons.codec.language.Soundex();
        java.lang.String str2 = soundex0.soundex("0a");
        int int5 = soundex0.difference("UFRCQg0K", "0374");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "A000" + "'", str2, "A000");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test00437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00437");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("K");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00438");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("0a");
        java.lang.String str2 = uRLCodec1.getEncoding();
        java.lang.String str3 = uRLCodec1.getEncoding();
        java.lang.Class<?> wildcardClass4 = uRLCodec1.getClass();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0a" + "'", str2, "0a");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "0a" + "'", str3, "0a");
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test00439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00439");
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((int) '-', byteArray1, false, (byte) 0);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str7 = quotedPrintableCodec6.getDefaultCharset();
        java.lang.Object obj8 = null;
        java.lang.Object obj9 = quotedPrintableCodec6.encode(obj8);
        java.nio.charset.Charset charset10 = quotedPrintableCodec6.getCharset();
        org.apache.commons.codec.binary.Hex hex11 = new org.apache.commons.codec.binary.Hex(charset10);
        java.lang.String str12 = hex11.getCharsetName();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = base32_4.encode((java.lang.Object) hex11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Base-N encode is not a byte[]");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "UTF-8" + "'", str7, "UTF-8");
        org.junit.Assert.assertNull(obj9);
        org.junit.Assert.assertNotNull(charset10);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "UTF-8" + "'", str12, "UTF-8");
    }

    @Test
    public void test00440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00440");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.Object obj2 = colognePhonetic0.encode((java.lang.Object) "01230120022455012623010202");
        java.lang.String str4 = colognePhonetic0.encode("UTF-8");
        java.lang.String str6 = colognePhonetic0.colognePhonetic("");
        java.nio.charset.Charset charset7 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset7);
        java.util.BitSet bitSet9 = null;
        byte[] byteArray11 = new byte[] { (byte) 10 };
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet9, byteArray11, false);
        java.lang.String str14 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray11);
        boolean boolean15 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray11);
        byte[] byteArray16 = quotedPrintableCodec8.encode(byteArray11);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj17 = colognePhonetic0.encode((java.lang.Object) byteArray16);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + obj2 + "' != '" + "" + "'", obj2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "" + "'", str6, "");
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "0a" + "'", str14, "0a");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00441");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        java.lang.String str6 = uRLCodec1.encode("0a");
        org.apache.commons.codec.language.Soundex soundex8 = new org.apache.commons.codec.language.Soundex("023");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj9 = uRLCodec1.decode((java.lang.Object) soundex8);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.language.Soundex cannot be URL decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
    }

    @Test
    public void test00442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00442");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("A000");
        java.lang.String str4 = colognePhonetic0.colognePhonetic("UTF-8");
        java.lang.String str6 = colognePhonetic0.encode("A");
        boolean boolean9 = colognePhonetic0.isEncodeEqual("0A", "UFRCQg0K");
        java.lang.String str11 = colognePhonetic0.colognePhonetic("0");
        java.util.BitSet bitSet12 = null;
        org.apache.commons.codec.binary.Base32.Builder builder13 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray14 = null;
        org.apache.commons.codec.binary.Base32.Builder builder15 = builder13.setDecodeTable(byteArray14);
        org.apache.commons.codec.binary.Base32.Builder builder16 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray17 = null;
        org.apache.commons.codec.binary.Base32.Builder builder18 = builder16.setDecodeTable(byteArray17);
        byte[] byteArray19 = null;
        org.apache.commons.codec.binary.Base32.Builder builder20 = builder18.setDecodeTable(byteArray19);
        java.util.BitSet bitSet21 = null;
        java.util.BitSet bitSet22 = null;
        byte[] byteArray24 = new byte[] { (byte) 10 };
        byte[] byteArray26 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet22, byteArray24, false);
        byte[] byteArray27 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray24);
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder18.setDecodeTable(byteArray24);
        java.util.BitSet bitSet30 = null;
        byte[] byteArray32 = new byte[] { (byte) 10 };
        byte[] byteArray34 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet30, byteArray32, false);
        java.lang.String str35 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray32);
        boolean boolean36 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray32);
        java.lang.String str38 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray32, false);
        org.apache.commons.codec.binary.Base32.Builder builder39 = builder29.setDecodeTable(byteArray32);
        org.apache.commons.codec.binary.Base32.Builder builder40 = builder13.setDecodeTable(byteArray32);
        byte[] byteArray41 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray32);
        java.lang.String str42 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray41);
        boolean boolean43 = org.apache.commons.codec.binary.Base64.isBase64(byteArray41);
        byte[] byteArray44 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray41);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj45 = colognePhonetic0.encode((java.lang.Object) byteArray44);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type [B.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "023" + "'", str4, "023");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0" + "'", str6, "0");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "" + "'", str11, "");
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "0a" + "'", str35, "0a");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "0A" + "'", str38, "0A");
        org.junit.Assert.assertNotNull(builder39);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 67, (byte) 103 });
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "Q2c=" + "'", str42, "Q2c=");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] { (byte) 67, (byte) 103 });
    }

    @Test
    public void test00443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00443");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.Object obj4 = metaphone0.encode((java.lang.Object) "UFRCQg0K");
        org.apache.commons.codec.net.URLCodec uRLCodec7 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_12 = new org.apache.commons.codec.binary.Base64(1, byteArray10, true);
        byte[] byteArray13 = uRLCodec7.encode(byteArray10);
        org.apache.commons.codec.binary.Base64.Builder builder15 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy16 = null;
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder15.setDecodingPolicy(codecPolicy16);
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder15.setPadding((byte) -1);
        byte[] byteArray26 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray27 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray26);
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder19.setDecodeTable(byteArray27);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec31 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_33 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean35 = base32_33.isInAlphabet((byte) 10);
        java.util.BitSet bitSet36 = null;
        byte[] byteArray38 = new byte[] { (byte) 10 };
        byte[] byteArray40 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet36, byteArray38, false);
        java.lang.String str41 = base32_33.encodeAsString(byteArray40);
        boolean boolean42 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray40);
        byte[] byteArray43 = quotedPrintableCodec31.decode(byteArray40);
        org.apache.commons.codec.binary.Base32 base32_46 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray43, false, (byte) 1);
        org.apache.commons.codec.CodecPolicy codecPolicy47 = base32_46.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder48 = builder28.setDecodingPolicy(codecPolicy47);
        org.apache.commons.codec.binary.Base64 base64_49 = new org.apache.commons.codec.binary.Base64((int) 'a', byteArray10, true, codecPolicy47);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj50 = metaphone0.encode((java.lang.Object) true);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + obj4 + "' != '" + "UFRK" + "'", obj4, "UFRK");
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray40);
        org.junit.Assert.assertArrayEquals(byteArray40, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "HUYEC\000\000\000" + "'", str41, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + codecPolicy47 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy47.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder48);
    }

    @Test
    public void test00444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00444");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("K000");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00445");
        java.util.BitSet bitSet1 = null;
        byte[] byteArray3 = new byte[] { (byte) 10 };
        byte[] byteArray5 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray3, false);
        java.lang.String str6 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray3);
        boolean boolean7 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray3);
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(0, byteArray3);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray3);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.decodeBase64(byteArray3);
        java.lang.Class<?> wildcardClass11 = byteArray3.getClass();
        org.junit.Assert.assertNotNull(byteArray3);
        org.junit.Assert.assertArrayEquals(byteArray3, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "0a" + "'", str6, "0a");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 103, (byte) 61, (byte) 61 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] {});
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test00446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00446");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str3 = uRLCodec1.encode("A000");
        java.lang.String str4 = uRLCodec1.getEncoding();
        byte[] byteArray8 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        byte[] byteArray10 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray8);
        byte[] byteArray11 = uRLCodec1.encode(byteArray8);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str14 = uRLCodec1.encode("Cg==", "UFRCQg0K");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: UFRCQg0K");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "A000" + "'", str3, "A000");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "UTF-8" + "'", str4, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
    }

    @Test
    public void test00447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00447");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = quotedPrintableCodec10.decode("Q2c9PQ0K", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00448");
        org.apache.commons.codec.language.Soundex soundex1 = new org.apache.commons.codec.language.Soundex("023");
        // The following exception was thrown during execution in test generation
        try {
            int int4 = soundex1.difference("", "Q21RQQ");
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: The character is not mapped: Q (index=16)");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00449");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.nio.charset.Charset charset3 = hex0.getCharset();
        java.lang.String str4 = hex0.toString();
        java.lang.String str5 = hex0.getCharsetName();
        java.nio.ByteBuffer byteBuffer6 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray7 = hex0.encode(byteBuffer6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "UTF-8" + "'", str5, "UTF-8");
    }

    @Test
    public void test00450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00450");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset1 = hex0.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj4 = null;
        java.lang.Object obj5 = uRLCodec3.decode(obj4);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64((-1), byteArray7);
        org.apache.commons.codec.CodecPolicy codecPolicy9 = base64_8.getCodecPolicy();
        byte[] byteArray11 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray11);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray12, true, false, 64);
        byte[] byteArray19 = base64_8.encode(byteArray16, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray20 = uRLCodec3.decode(byteArray19);
        byte[] byteArray21 = hex0.decode(byteArray20);
        java.nio.charset.Charset charset22 = hex0.getCharset();
        java.lang.String str23 = hex0.getCharsetName();
        org.apache.commons.codec.binary.Base32 base32_26 = new org.apache.commons.codec.binary.Base32(true, (byte) -1);
        org.apache.commons.codec.binary.Base32 base32_28 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean30 = base32_28.isInAlphabet((byte) 10);
        java.util.BitSet bitSet31 = null;
        byte[] byteArray33 = new byte[] { (byte) 10 };
        byte[] byteArray35 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet31, byteArray33, false);
        java.lang.String str36 = base32_28.encodeAsString(byteArray35);
        byte[] byteArray37 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray35);
        byte[] byteArray38 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray35);
        java.math.BigInteger bigInteger39 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray35);
        java.lang.String str40 = base32_26.encodeAsString(byteArray35);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj41 = hex0.decode((java.lang.Object) base32_26);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class org.apache.commons.codec.binary.Base32 cannot be cast to class [C (org.apache.commons.codec.binary.Base32 is in unnamed module of loader 'app'; [C is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset1);
        org.junit.Assert.assertNull(obj5);
        org.junit.Assert.assertTrue("'" + codecPolicy9 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy9.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] {});
        org.junit.Assert.assertNotNull(charset22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "UTF-8" + "'", str23, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "HUYEC\000\000\000" + "'", str36, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(byteArray37);
        org.junit.Assert.assertArrayEquals(byteArray37, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray38);
        org.junit.Assert.assertArrayEquals(byteArray38, new byte[] { (byte) 80, (byte) 84, (byte) 66, (byte) 66 });
        org.junit.Assert.assertNotNull(bigInteger39);
// flaky "2) test00450(RegressionTest0)":         org.junit.Assert.assertEquals("'" + str40 + "' != '" + "\ufffd\ufffd\ufffd" + "'", str40, "\ufffd\ufffd\ufffd");
    }

    @Test
    public void test00451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00451");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("", false);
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
    public void test00452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00452");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.nio.charset.Charset charset3 = quotedPrintableCodec1.getCharset();
        java.lang.String str5 = quotedPrintableCodec1.decode("50544242");
        java.util.BitSet bitSet6 = null;
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64(1, byteArray9, true);
        byte[] byteArray13 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray9, false);
        byte[] byteArray14 = quotedPrintableCodec1.encode(byteArray13);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str17 = quotedPrintableCodec1.decode("Q21RQQ==\r\n", "hi!");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Invalid URL encoding: not a valid digit (radix 16): 61");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertNotNull(charset3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "50544242" + "'", str5, "50544242");
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] {});
    }

    @Test
    public void test00453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00453");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        java.lang.String str2 = metaphone0.encode("01230120022455012623010202");
        java.lang.String str4 = metaphone0.encode("");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_8 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean10 = base32_8.isInAlphabet((byte) 10);
        java.util.BitSet bitSet11 = null;
        byte[] byteArray13 = new byte[] { (byte) 10 };
        byte[] byteArray15 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet11, byteArray13, false);
        java.lang.String str16 = base32_8.encodeAsString(byteArray15);
        boolean boolean17 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray15);
        byte[] byteArray18 = quotedPrintableCodec6.decode(byteArray15);
        java.nio.charset.Charset charset19 = quotedPrintableCodec6.getCharset();
        java.lang.String str20 = quotedPrintableCodec6.getDefaultCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj21 = metaphone0.encode((java.lang.Object) quotedPrintableCodec6);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "" + "'", str2, "");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "HUYEC\000\000\000" + "'", str16, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(charset19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "UTF-8" + "'", str20, "UTF-8");
    }

    @Test
    public void test00454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00454");
        org.apache.commons.codec.language.Soundex soundex2 = new org.apache.commons.codec.language.Soundex("PTBB", true);
    }

    @Test
    public void test00455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00455");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, false, (-1));
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00456");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        byte[] byteArray11 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray12 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder4.setDecodeTable(byteArray12);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder4.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder17 = builder15.setLineLength(0);
        byte[] byteArray18 = null;
        org.apache.commons.codec.binary.Base64.Builder builder19 = builder17.setEncodeTable(byteArray18);
        org.apache.commons.codec.binary.Base64.Builder builder21 = builder17.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder22 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy23 = null;
        org.apache.commons.codec.binary.Base64.Builder builder24 = builder22.setDecodingPolicy(codecPolicy23);
        org.apache.commons.codec.binary.Base64.Builder builder26 = builder22.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat27 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder28 = builder22.setDecodeTableFormat(decodeTableFormat27);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder17.setDecodeTableFormat(decodeTableFormat27);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setUrlSafe(false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec34 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_36 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean38 = base32_36.isInAlphabet((byte) 10);
        java.util.BitSet bitSet39 = null;
        byte[] byteArray41 = new byte[] { (byte) 10 };
        byte[] byteArray43 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet39, byteArray41, false);
        java.lang.String str44 = base32_36.encodeAsString(byteArray43);
        boolean boolean45 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray43);
        byte[] byteArray46 = quotedPrintableCodec34.decode(byteArray43);
        org.apache.commons.codec.binary.Base32 base32_49 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray46, false, (byte) 1);
        org.apache.commons.codec.CodecPolicy codecPolicy50 = base32_49.getCodecPolicy();
        org.apache.commons.codec.binary.Base64.Builder builder51 = builder31.setDecodingPolicy(codecPolicy50);
        org.apache.commons.codec.binary.Base32 base32_53 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean55 = base32_53.isInAlphabet((byte) 10);
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray58 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray57);
        long long59 = base32_53.getEncodedLength(byteArray58);
        boolean boolean60 = base32_53.isStrictDecoding();
        org.apache.commons.codec.binary.Base32 base32_62 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean64 = base32_62.isInAlphabet((byte) 10);
        byte[] byteArray66 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray67 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray66);
        long long68 = base32_62.getEncodedLength(byteArray67);
        java.lang.String str69 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray67);
        boolean boolean70 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray67);
        boolean boolean72 = base32_53.isInAlphabet(byteArray67, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder73 = builder31.setEncodeTable(byteArray67);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(builder19);
        org.junit.Assert.assertNotNull(builder21);
        org.junit.Assert.assertNotNull(builder22);
        org.junit.Assert.assertNotNull(builder24);
        org.junit.Assert.assertNotNull(builder26);
        org.junit.Assert.assertTrue("'" + decodeTableFormat27 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat27.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray43);
        org.junit.Assert.assertArrayEquals(byteArray43, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "HUYEC\000\000\000" + "'", str44, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(byteArray46);
        org.junit.Assert.assertArrayEquals(byteArray46, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + codecPolicy50 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy50.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder51);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray58);
        org.junit.Assert.assertArrayEquals(byteArray58, new byte[] {});
        org.junit.Assert.assertTrue("'" + long59 + "' != '" + 0L + "'", long59 == 0L);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(byteArray66);
        org.junit.Assert.assertArrayEquals(byteArray66, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray67);
        org.junit.Assert.assertArrayEquals(byteArray67, new byte[] {});
        org.junit.Assert.assertTrue("'" + long68 + "' != '" + 0L + "'", long68 == 0L);
        org.junit.Assert.assertEquals("'" + str69 + "' != '" + "" + "'", str69, "");
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
    }

    @Test
    public void test00457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00457");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.lang.String str6 = quotedPrintableCodec1.decode("HUYEC\000\000\000");
        org.apache.commons.codec.binary.Hex hex8 = new org.apache.commons.codec.binary.Hex();
        java.nio.charset.Charset charset9 = hex8.getCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec11 = new org.apache.commons.codec.net.URLCodec("A");
        java.lang.Object obj12 = null;
        java.lang.Object obj13 = uRLCodec11.decode(obj12);
        byte[] byteArray15 = null;
        org.apache.commons.codec.binary.Base64 base64_16 = new org.apache.commons.codec.binary.Base64((-1), byteArray15);
        org.apache.commons.codec.CodecPolicy codecPolicy17 = base64_16.getCodecPolicy();
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray19);
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray20, true, false, 64);
        byte[] byteArray27 = base64_16.encode(byteArray24, (int) (short) 10, (int) (byte) 100);
        byte[] byteArray28 = uRLCodec11.decode(byteArray27);
        byte[] byteArray29 = hex8.decode(byteArray28);
        java.nio.charset.Charset charset30 = hex8.getCharset();
        org.apache.commons.codec.binary.Hex hex31 = new org.apache.commons.codec.binary.Hex(charset30);
        java.lang.String str32 = quotedPrintableCodec1.decode("PTBB", charset30);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str35 = quotedPrintableCodec1.encode("", "HUYEC%3D00%3D00%3D00");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: HUYEC%3D00%3D00%3D00");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "HUYEC\000\000\000" + "'", str6, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(charset9);
        org.junit.Assert.assertNull(obj13);
        org.junit.Assert.assertTrue("'" + codecPolicy17 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy17.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] {});
        org.junit.Assert.assertNotNull(charset30);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "PTBB" + "'", str32, "PTBB");
    }

    @Test
    public void test00458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00458");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("Q21RQQ\r\n");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00459");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("0a");
        byte[] byteArray2 = null;
        byte[] byteArray3 = uRLCodec1.decode(byteArray2);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str6 = uRLCodec1.decode("Cv__Af8A", "50544242");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 50544242");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray3);
    }

    @Test
    public void test00460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00460");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder0.setLineSeparator(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder14 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy15 = null;
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder14.setDecodingPolicy(codecPolicy15);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder14.setPadding((byte) -1);
        byte[] byteArray25 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray25);
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder18.setDecodeTable(byteArray26);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder18.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setLineLength(0);
        byte[] byteArray32 = null;
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setEncodeTable(byteArray32);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder31.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder36 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy37 = null;
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder36.setDecodingPolicy(codecPolicy37);
        org.apache.commons.codec.binary.Base64.Builder builder40 = builder36.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat41 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder36.setDecodeTableFormat(decodeTableFormat41);
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder31.setDecodeTableFormat(decodeTableFormat41);
        org.apache.commons.codec.binary.Base64.Builder builder44 = builder13.setDecodeTableFormat(decodeTableFormat41);
        org.apache.commons.codec.binary.Base64.Builder builder45 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy46 = null;
        org.apache.commons.codec.binary.Base64.Builder builder47 = builder45.setDecodingPolicy(codecPolicy46);
        org.apache.commons.codec.binary.Base64 base64_48 = builder45.get();
        byte[] byteArray49 = null;
        org.apache.commons.codec.binary.Base64.Builder builder50 = builder45.setDecodeTable(byteArray49);
        org.apache.commons.codec.binary.Base64.Builder builder52 = builder50.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat53 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE;
        org.apache.commons.codec.binary.Base64.Builder builder54 = builder50.setDecodeTableFormat(decodeTableFormat53);
        org.apache.commons.codec.binary.Base64.Builder builder55 = builder44.setDecodeTableFormat(decodeTableFormat53);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_56 = builder44.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertTrue("'" + decodeTableFormat41 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat41.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder44);
        org.junit.Assert.assertNotNull(builder45);
        org.junit.Assert.assertNotNull(builder47);
        org.junit.Assert.assertNotNull(base64_48);
        org.junit.Assert.assertNotNull(builder50);
        org.junit.Assert.assertNotNull(builder52);
        org.junit.Assert.assertTrue("'" + decodeTableFormat53 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE + "'", decodeTableFormat53.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.URL_SAFE));
        org.junit.Assert.assertNotNull(builder54);
        org.junit.Assert.assertNotNull(builder55);
    }

    @Test
    public void test00461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00461");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset5);
        java.lang.String str7 = hex6.toString();
        java.nio.ByteBuffer byteBuffer8 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray9 = hex6.decode(byteBuffer8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00462");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec("Q21RQQ==\r\n");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.IllegalCharsetNameException; message: Q21RQQ==??");
        } catch (java.nio.charset.IllegalCharsetNameException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00463");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.Object obj3 = null;
        java.lang.Object obj4 = quotedPrintableCodec1.encode(obj3);
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec10 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset5, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = quotedPrintableCodec10.decode("UTF-8", "");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: ");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertNull(obj4);
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00464");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder0.setLineSeparator(byteArray11);
        org.apache.commons.codec.net.URLCodec uRLCodec16 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        java.lang.String str18 = uRLCodec16.encode("A000");
        java.lang.String str19 = uRLCodec16.getEncoding();
        java.util.BitSet bitSet20 = null;
        org.apache.commons.codec.binary.Base32 base32_22 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean24 = base32_22.isInAlphabet((byte) 10);
        byte[] byteArray26 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray27 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray26);
        long long28 = base32_22.getEncodedLength(byteArray27);
        java.lang.String str29 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray27);
        byte[] byteArray30 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet20, byteArray27);
        byte[] byteArray31 = uRLCodec16.decode(byteArray30);
        org.apache.commons.codec.binary.Base64 base64_33 = new org.apache.commons.codec.binary.Base64(100, byteArray31, true);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64.Builder builder34 = builder13.setEncodeTable(byteArray31);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 64 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "A000" + "'", str18, "A000");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "UTF-8" + "'", str19, "UTF-8");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] {});
        org.junit.Assert.assertTrue("'" + long28 + "' != '" + 0L + "'", long28 == 0L);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "" + "'", str29, "");
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
    }

    @Test
    public void test00465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00465");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder0.setLineSeparator(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder14 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy15 = null;
        org.apache.commons.codec.binary.Base64.Builder builder16 = builder14.setDecodingPolicy(codecPolicy15);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder14.setPadding((byte) -1);
        byte[] byteArray25 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray26 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray25);
        org.apache.commons.codec.binary.Base64.Builder builder27 = builder18.setDecodeTable(byteArray26);
        org.apache.commons.codec.binary.Base64.Builder builder29 = builder18.setUrlSafe(false);
        org.apache.commons.codec.binary.Base64.Builder builder31 = builder29.setLineLength(0);
        byte[] byteArray32 = null;
        org.apache.commons.codec.binary.Base64.Builder builder33 = builder31.setEncodeTable(byteArray32);
        org.apache.commons.codec.binary.Base64.Builder builder35 = builder31.setPadding((byte) 100);
        org.apache.commons.codec.binary.Base64.Builder builder36 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy37 = null;
        org.apache.commons.codec.binary.Base64.Builder builder38 = builder36.setDecodingPolicy(codecPolicy37);
        org.apache.commons.codec.binary.Base64.Builder builder40 = builder36.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.DecodeTableFormat decodeTableFormat41 = org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD;
        org.apache.commons.codec.binary.Base64.Builder builder42 = builder36.setDecodeTableFormat(decodeTableFormat41);
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder31.setDecodeTableFormat(decodeTableFormat41);
        org.apache.commons.codec.binary.Base64.Builder builder44 = builder13.setDecodeTableFormat(decodeTableFormat41);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_45 = builder13.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [=0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder14);
        org.junit.Assert.assertNotNull(builder16);
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray26);
        org.junit.Assert.assertArrayEquals(byteArray26, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNotNull(builder35);
        org.junit.Assert.assertNotNull(builder36);
        org.junit.Assert.assertNotNull(builder38);
        org.junit.Assert.assertNotNull(builder40);
        org.junit.Assert.assertTrue("'" + decodeTableFormat41 + "' != '" + org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD + "'", decodeTableFormat41.equals(org.apache.commons.codec.binary.Base64.DecodeTableFormat.STANDARD));
        org.junit.Assert.assertNotNull(builder42);
        org.junit.Assert.assertNotNull(builder43);
        org.junit.Assert.assertNotNull(builder44);
    }

    @Test
    public void test00466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00466");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("PUQx");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00467");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setPadding((byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_3 = builder2.get();
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [??]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
    }

    @Test
    public void test00468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00468");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset5);
        java.nio.ByteBuffer byteBuffer7 = null;
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray8 = hex6.encode(byteBuffer7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot invoke \"java.nio.ByteBuffer.remaining()\" because \"byteBuffer\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(charset5);
    }

    @Test
    public void test00469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00469");
        org.apache.commons.codec.language.Metaphone metaphone0 = new org.apache.commons.codec.language.Metaphone();
        boolean boolean3 = metaphone0.isMetaphoneEqual("", "");
        metaphone0.setMaxCodeLen((-1));
        boolean boolean8 = metaphone0.isMetaphoneEqual("08", "01230120022455012623010202");
        metaphone0.setMaxCodeLen((int) 'a');
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64();
        java.lang.Class<?> wildcardClass12 = base64_11.getClass();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj13 = metaphone0.encode((java.lang.Object) base64_11);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Parameter supplied to Metaphone encode is not of type java.lang.String");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test00470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00470");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("HUYEC%3D00%3D00%3D00");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
    }

    @Test
    public void test00471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00471");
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
    public void test00472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00472");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.lang.String str2 = quotedPrintableCodec1.getDefaultCharset();
        java.lang.String str4 = quotedPrintableCodec1.decode("Q21RQQ");
        byte[] byteArray6 = null;
        byte[] byteArray10 = null;
        org.apache.commons.codec.binary.Base64 base64_11 = new org.apache.commons.codec.binary.Base64((-1), byteArray10);
        org.apache.commons.codec.CodecPolicy codecPolicy12 = base64_11.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_13 = new org.apache.commons.codec.binary.Base32((-1), byteArray6, false, (byte) 0, codecPolicy12);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj14 = quotedPrintableCodec1.decode((java.lang.Object) base32_13);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Objects of type org.apache.commons.codec.binary.Base32 cannot be quoted-printable decoded");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "UTF-8" + "'", str2, "UTF-8");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "Q21RQQ" + "'", str4, "Q21RQQ");
        org.junit.Assert.assertTrue("'" + codecPolicy12 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy12.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00473");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("1d4604");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 1d4604");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00474");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base64.Builder builder4 = builder0.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder6 = builder0.setLineLength((int) 'a');
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base64.Builder builder8 = builder0.setDecodeTable(byteArray7);
        org.apache.commons.codec.binary.Base64.Builder builder10 = builder8.setUrlSafe(true);
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setLineLength(0);
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
    }

    @Test
    public void test00475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00475");
        org.apache.commons.codec.binary.Base64.Builder builder0 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy1 = null;
        org.apache.commons.codec.binary.Base64.Builder builder2 = builder0.setDecodingPolicy(codecPolicy1);
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder13 = builder0.setLineSeparator(byteArray11);
        org.apache.commons.codec.binary.Base64.Builder builder15 = builder0.setPadding((byte) 0);
        java.lang.Class<?> wildcardClass16 = builder15.getClass();
        org.junit.Assert.assertNotNull(builder0);
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(builder15);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test00476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00476");
        org.apache.commons.codec.binary.Base32.Builder builder0 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray1 = null;
        org.apache.commons.codec.binary.Base32.Builder builder2 = builder0.setDecodeTable(byteArray1);
        byte[] byteArray3 = null;
        org.apache.commons.codec.binary.Base32.Builder builder4 = builder2.setDecodeTable(byteArray3);
        java.util.BitSet bitSet5 = null;
        java.util.BitSet bitSet6 = null;
        byte[] byteArray8 = new byte[] { (byte) 10 };
        byte[] byteArray10 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet6, byteArray8, false);
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet5, byteArray8);
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray8);
        org.apache.commons.codec.binary.Base32.Builder builder13 = builder2.setDecodeTable(byteArray8);
        java.util.BitSet bitSet14 = null;
        byte[] byteArray16 = new byte[] { (byte) 10 };
        byte[] byteArray18 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet14, byteArray16, false);
        java.lang.String str19 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16);
        boolean boolean20 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray16);
        java.lang.String str22 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray16, false);
        org.apache.commons.codec.binary.Base32.Builder builder23 = builder13.setDecodeTable(byteArray16);
        byte[] byteArray24 = null;
        org.apache.commons.codec.binary.Base32.Builder builder25 = builder23.setLineSeparator(byteArray24);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder25.setHexEncodeTable(false);
        org.apache.commons.codec.CodecPolicy codecPolicy28 = null;
        org.apache.commons.codec.binary.Base32.Builder builder29 = builder27.setDecodingPolicy(codecPolicy28);
        org.apache.commons.codec.binary.Base32.Builder builder31 = builder27.setPadding((byte) 0);
        byte[] byteArray32 = null;
        org.apache.commons.codec.binary.Base32.Builder builder33 = builder31.setDecodeTable(byteArray32);
        byte[] byteArray35 = null;
        org.apache.commons.codec.binary.Base64 base64_37 = new org.apache.commons.codec.binary.Base64(1, byteArray35, true);
        byte[] byteArray38 = null;
        byte[] byteArray39 = base64_37.encode(byteArray38);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec41 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset42 = quotedPrintableCodec41.getCharset();
        org.apache.commons.codec.binary.Base32 base32_44 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean46 = base32_44.isInAlphabet((byte) 10);
        java.util.BitSet bitSet47 = null;
        byte[] byteArray49 = new byte[] { (byte) 10 };
        byte[] byteArray51 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet47, byteArray49, false);
        java.lang.String str52 = base32_44.encodeAsString(byteArray51);
        boolean boolean53 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray51);
        byte[] byteArray54 = quotedPrintableCodec41.encode(byteArray51);
        byte[] byteArray55 = base64_37.decode(byteArray54);
        byte[] byteArray57 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray54, false);
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base32.Builder builder58 = builder33.setEncodeTable(byteArray54);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: encodeTable must have exactly 32 entries.");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(builder2);
        org.junit.Assert.assertNotNull(builder4);
        org.junit.Assert.assertNotNull(byteArray8);
        org.junit.Assert.assertArrayEquals(byteArray8, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(builder13);
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "0a" + "'", str19, "0a");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "0A" + "'", str22, "0A");
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNotNull(builder25);
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder29);
        org.junit.Assert.assertNotNull(builder31);
        org.junit.Assert.assertNotNull(builder33);
        org.junit.Assert.assertNull(byteArray39);
        org.junit.Assert.assertNotNull(charset42);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray51);
        org.junit.Assert.assertArrayEquals(byteArray51, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "HUYEC\000\000\000" + "'", str52, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray55);
        org.junit.Assert.assertArrayEquals(byteArray55, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] { (byte) 80, (byte) 84, (byte) 78, (byte) 69, (byte) 77, (byte) 69, (byte) 69, (byte) 61 });
    }

    @Test
    public void test00477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00477");
        java.util.BitSet bitSet0 = null;
        org.apache.commons.codec.binary.Base32.Builder builder1 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray2 = null;
        org.apache.commons.codec.binary.Base32.Builder builder3 = builder1.setDecodeTable(byteArray2);
        org.apache.commons.codec.binary.Base32.Builder builder4 = new org.apache.commons.codec.binary.Base32.Builder();
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base32.Builder builder6 = builder4.setDecodeTable(byteArray5);
        byte[] byteArray7 = null;
        org.apache.commons.codec.binary.Base32.Builder builder8 = builder6.setDecodeTable(byteArray7);
        java.util.BitSet bitSet9 = null;
        java.util.BitSet bitSet10 = null;
        byte[] byteArray12 = new byte[] { (byte) 10 };
        byte[] byteArray14 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet10, byteArray12, false);
        byte[] byteArray15 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet9, byteArray12);
        byte[] byteArray16 = org.apache.commons.codec.binary.Base64.decodeBase64Standard(byteArray12);
        org.apache.commons.codec.binary.Base32.Builder builder17 = builder6.setDecodeTable(byteArray12);
        java.util.BitSet bitSet18 = null;
        byte[] byteArray20 = new byte[] { (byte) 10 };
        byte[] byteArray22 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet18, byteArray20, false);
        java.lang.String str23 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray20);
        boolean boolean24 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray20);
        java.lang.String str26 = org.apache.commons.codec.binary.Hex.encodeHexString(byteArray20, false);
        org.apache.commons.codec.binary.Base32.Builder builder27 = builder17.setDecodeTable(byteArray20);
        org.apache.commons.codec.binary.Base32.Builder builder28 = builder1.setDecodeTable(byteArray20);
        byte[] byteArray29 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray20);
        boolean boolean30 = org.apache.commons.codec.binary.Base64.isBase64Url(byteArray20);
        byte[] byteArray31 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray20);
        byte[] byteArray32 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet0, byteArray20);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder6);
        org.junit.Assert.assertNotNull(builder8);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] {});
        org.junit.Assert.assertNotNull(builder17);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "0a" + "'", str23, "0a");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "0A" + "'", str26, "0A");
        org.junit.Assert.assertNotNull(builder27);
        org.junit.Assert.assertNotNull(builder28);
        org.junit.Assert.assertNotNull(byteArray29);
        org.junit.Assert.assertArrayEquals(byteArray29, new byte[] { (byte) 67, (byte) 103 });
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00478");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        boolean boolean3 = colognePhonetic0.isEncodeEqual("Cg==", "Cg==");
        boolean boolean6 = colognePhonetic0.isEncodeEqual("", "");
        java.lang.String str8 = colognePhonetic0.colognePhonetic("50544242");
        boolean boolean11 = colognePhonetic0.isEncodeEqual("U310", "Cv__Af8A");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test00479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00479");
        byte[] byteArray2 = org.apache.commons.codec.binary.Base64.decodeBase64("0a");
        org.apache.commons.codec.binary.Base64 base64_5 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy6 = base64_5.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_7 = new org.apache.commons.codec.binary.Base64(0, byteArray2, true, codecPolicy6);
        byte[] byteArray8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = base64_7.isInAlphabet(byteArray8, true);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot read the array length because \"<local3>\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray2);
        org.junit.Assert.assertArrayEquals(byteArray2, new byte[] { (byte) -47 });
        org.junit.Assert.assertTrue("'" + codecPolicy6 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy6.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
    }

    @Test
    public void test00480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00480");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("hi!");
        byte[] byteArray5 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5);
        byte[] byteArray9 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray5, true, false);
        byte[] byteArray10 = uRLCodec1.encode(byteArray5);
        java.lang.String str11 = uRLCodec1.getEncoding();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str13 = uRLCodec1.encode("U310");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: hi!");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray5);
        org.junit.Assert.assertArrayEquals(byteArray5, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65, (byte) 13, (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 37, (byte) 48, (byte) 65, (byte) 100, (byte) 37, (byte) 48, (byte) 48 });
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "hi!" + "'", str11, "hi!");
    }

    @Test
    public void test00481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00481");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.getCharsetName();
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray6 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_8 = new org.apache.commons.codec.binary.Base64(1, byteArray6, true);
        byte[] byteArray9 = uRLCodec3.encode(byteArray6);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec12 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_14 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean16 = base32_14.isInAlphabet((byte) 10);
        java.util.BitSet bitSet17 = null;
        byte[] byteArray19 = new byte[] { (byte) 10 };
        byte[] byteArray21 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet17, byteArray19, false);
        java.lang.String str22 = base32_14.encodeAsString(byteArray21);
        boolean boolean23 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray21);
        byte[] byteArray24 = quotedPrintableCodec12.decode(byteArray21);
        org.apache.commons.codec.binary.Base32 base32_27 = new org.apache.commons.codec.binary.Base32((int) (short) 0, byteArray24, false, (byte) 1);
        byte[] byteArray28 = uRLCodec3.decode(byteArray24);
        java.util.BitSet bitSet29 = null;
        org.apache.commons.codec.binary.Base32 base32_31 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean33 = base32_31.isInAlphabet((byte) 10);
        byte[] byteArray35 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray35);
        long long37 = base32_31.getEncodedLength(byteArray36);
        java.lang.String str38 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray36);
        byte[] byteArray39 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet29, byteArray36);
        java.math.BigInteger bigInteger40 = org.apache.commons.codec.binary.Base64.decodeInteger(byteArray39);
        byte[] byteArray41 = uRLCodec3.encode(byteArray39);
        byte[] byteArray42 = hex0.encode(byteArray39);
        java.util.BitSet bitSet43 = null;
        org.apache.commons.codec.binary.Base32 base32_45 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean47 = base32_45.isInAlphabet((byte) 10);
        byte[] byteArray49 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray50 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray49);
        long long51 = base32_45.getEncodedLength(byteArray50);
        java.lang.String str52 = org.apache.commons.codec.binary.Base64.encodeBase64String(byteArray50);
        byte[] byteArray53 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet43, byteArray50);
        byte[] byteArray54 = org.apache.commons.codec.net.QuotedPrintableCodec.decodeQuotedPrintable(byteArray53);
        byte[] byteArray56 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray53, true);
        byte[] byteArray57 = hex0.decode(byteArray53);
        java.lang.String str58 = hex0.toString();
        org.apache.commons.codec.binary.Base64.Builder builder59 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy60 = null;
        org.apache.commons.codec.binary.Base64.Builder builder61 = builder59.setDecodingPolicy(codecPolicy60);
        org.apache.commons.codec.binary.Base64.Builder builder63 = builder61.setUrlSafe(false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj64 = hex0.encode((java.lang.Object) builder61);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: class org.apache.commons.codec.binary.Base64$Builder cannot be cast to class [B (org.apache.commons.codec.binary.Base64$Builder is in unnamed module of loader 'app'; [B is in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "UTF-8" + "'", str1, "UTF-8");
        org.junit.Assert.assertNotNull(byteArray6);
        org.junit.Assert.assertArrayEquals(byteArray6, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "HUYEC\000\000\000" + "'", str22, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] { (byte) 10 });
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(byteArray35);
        org.junit.Assert.assertArrayEquals(byteArray35, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertTrue("'" + long37 + "' != '" + 0L + "'", long37 == 0L);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "" + "'", str38, "");
        org.junit.Assert.assertNotNull(byteArray39);
        org.junit.Assert.assertArrayEquals(byteArray39, new byte[] {});
        org.junit.Assert.assertNotNull(bigInteger40);
        org.junit.Assert.assertNotNull(byteArray41);
        org.junit.Assert.assertArrayEquals(byteArray41, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray50);
        org.junit.Assert.assertArrayEquals(byteArray50, new byte[] {});
        org.junit.Assert.assertTrue("'" + long51 + "' != '" + 0L + "'", long51 == 0L);
        org.junit.Assert.assertEquals("'" + str52 + "' != '" + "" + "'", str52, "");
        org.junit.Assert.assertNotNull(byteArray53);
        org.junit.Assert.assertArrayEquals(byteArray53, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray54);
        org.junit.Assert.assertArrayEquals(byteArray54, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray56);
        org.junit.Assert.assertArrayEquals(byteArray56, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray57);
        org.junit.Assert.assertArrayEquals(byteArray57, new byte[] {});
        org.junit.Assert.assertNotNull(builder59);
        org.junit.Assert.assertNotNull(builder61);
        org.junit.Assert.assertNotNull(builder63);
    }

    @Test
    public void test00482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00482");
        org.apache.commons.codec.language.ColognePhonetic colognePhonetic0 = new org.apache.commons.codec.language.ColognePhonetic();
        java.lang.String str2 = colognePhonetic0.encode("0a");
        boolean boolean5 = colognePhonetic0.isEncodeEqual("HUYEC\000\000\000", "K");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec7 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_9 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean11 = base32_9.isInAlphabet((byte) 10);
        java.util.BitSet bitSet12 = null;
        byte[] byteArray14 = new byte[] { (byte) 10 };
        byte[] byteArray16 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet12, byteArray14, false);
        java.lang.String str17 = base32_9.encodeAsString(byteArray16);
        boolean boolean18 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray16);
        byte[] byteArray19 = quotedPrintableCodec7.decode(byteArray16);
        java.nio.charset.Charset charset20 = quotedPrintableCodec7.getCharset();
        java.nio.charset.Charset charset22 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec24 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset22, false);
        java.lang.Object obj25 = null;
        java.lang.Object obj26 = quotedPrintableCodec24.decode(obj25);
        byte[] byteArray28 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray28, false);
        byte[] byteArray31 = quotedPrintableCodec24.encode(byteArray30);
        org.apache.commons.codec.binary.Base32 base32_34 = new org.apache.commons.codec.binary.Base32(0, byteArray30, true, (byte) 1);
        byte[] byteArray35 = quotedPrintableCodec7.encode(byteArray30);
        java.nio.charset.Charset charset36 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec38 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset36, false);
        java.lang.Object obj39 = null;
        java.lang.Object obj40 = quotedPrintableCodec38.decode(obj39);
        byte[] byteArray42 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray44 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray42, false);
        byte[] byteArray45 = quotedPrintableCodec38.encode(byteArray44);
        byte[] byteArray48 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray44, true, false);
        byte[] byteArray49 = quotedPrintableCodec7.decode(byteArray44);
        java.nio.charset.Charset charset50 = quotedPrintableCodec7.getCharset();
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj51 = colognePhonetic0.encode((java.lang.Object) charset50);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: This method's parameter was expected to be of the type java.lang.String. But actually it was of the type sun.nio.cs.UTF_8.");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "0" + "'", str2, "0");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray16);
        org.junit.Assert.assertArrayEquals(byteArray16, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "HUYEC\000\000\000" + "'", str17, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(charset20);
        org.junit.Assert.assertNull(obj26);
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNull(byteArray35);
        org.junit.Assert.assertNull(obj40);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray44);
        org.junit.Assert.assertArrayEquals(byteArray44, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray45);
        org.junit.Assert.assertArrayEquals(byteArray45, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray48);
        org.junit.Assert.assertArrayEquals(byteArray48, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray49);
        org.junit.Assert.assertArrayEquals(byteArray49, new byte[] {});
        org.junit.Assert.assertNotNull(charset50);
    }

    @Test
    public void test00483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00483");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("023");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00484");
        java.nio.charset.Charset charset0 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec2 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset0, true);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str5 = quotedPrintableCodec2.decode("Q21RQQ", "0a6400");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 0a6400");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00485");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64("P200");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00486");
        byte[] byteArray1 = null;
        byte[] byteArray5 = null;
        org.apache.commons.codec.binary.Base64 base64_9 = new org.apache.commons.codec.binary.Base64(true);
        org.apache.commons.codec.CodecPolicy codecPolicy10 = base64_9.getCodecPolicy();
        org.apache.commons.codec.binary.Base32 base32_11 = new org.apache.commons.codec.binary.Base32((-1), byteArray5, false, (byte) 0, codecPolicy10);
        org.apache.commons.codec.binary.Base32 base32_12 = new org.apache.commons.codec.binary.Base32(76, byteArray1, true, (byte) 0, codecPolicy10);
        boolean boolean14 = base32_12.isInAlphabet((byte) -1);
        org.junit.Assert.assertTrue("'" + codecPolicy10 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy10.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test00487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00487");
        byte[] byteArray0 = null;
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray4 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) 1, (int) ' ', false);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: Cannot load from byte/boolean array because \"data\" is null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00488");
        org.apache.commons.codec.binary.Hex hex0 = new org.apache.commons.codec.binary.Hex();
        java.lang.String str1 = hex0.toString();
        java.lang.String str2 = hex0.toString();
        java.lang.String str3 = hex0.toString();
        java.nio.charset.Charset charset4 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec6 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset4, false);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj7 = hex0.decode((java.lang.Object) false);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: class java.lang.Boolean cannot be cast to class [C (java.lang.Boolean and [C are in module java.base of loader 'bootstrap')");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00489");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("");
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64(1, byteArray4, true);
        byte[] byteArray7 = uRLCodec1.encode(byteArray4);
        java.lang.String str8 = uRLCodec1.getDefaultCharset();
        java.lang.String str9 = uRLCodec1.getEncoding();
        org.apache.commons.codec.binary.Base64.Builder builder10 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy11 = null;
        org.apache.commons.codec.binary.Base64.Builder builder12 = builder10.setDecodingPolicy(codecPolicy11);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        org.apache.commons.codec.binary.Base64.Builder builder18 = builder12.setDecodeTable(byteArray17);
        byte[] byteArray19 = uRLCodec1.decode(byteArray17);
        java.util.BitSet bitSet21 = null;
        byte[] byteArray23 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray24 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray23);
        byte[] byteArray25 = org.apache.commons.codec.net.URLCodec.encodeUrl(bitSet21, byteArray24);
        org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) (short) 10, byteArray24, true);
        byte[] byteArray28 = uRLCodec1.decode(byteArray24);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str30 = uRLCodec1.decode("U310");
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: ");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray4);
        org.junit.Assert.assertArrayEquals(byteArray4, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray7);
        org.junit.Assert.assertArrayEquals(byteArray7, new byte[] {});
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "" + "'", str8, "");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "" + "'", str9, "");
        org.junit.Assert.assertNotNull(builder10);
        org.junit.Assert.assertNotNull(builder12);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(builder18);
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray25);
        org.junit.Assert.assertArrayEquals(byteArray25, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
    }

    @Test
    public void test00490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00490");
        org.apache.commons.codec.binary.Base64 base64_1 = new org.apache.commons.codec.binary.Base64((int) (byte) 100);
        boolean boolean2 = base64_1.isUrlSafe();
        org.apache.commons.codec.binary.Base64.Builder builder3 = org.apache.commons.codec.binary.Base64.builder();
        org.apache.commons.codec.CodecPolicy codecPolicy4 = null;
        org.apache.commons.codec.binary.Base64.Builder builder5 = builder3.setDecodingPolicy(codecPolicy4);
        org.apache.commons.codec.binary.Base64.Builder builder7 = builder3.setPadding((byte) -1);
        org.apache.commons.codec.binary.Base64.Builder builder9 = builder3.setLineLength((int) 'a');
        byte[] byteArray12 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray13 = org.apache.commons.codec.binary.Base64.encodeBase64Chunked(byteArray12);
        byte[] byteArray16 = null;
        org.apache.commons.codec.binary.Base64 base64_17 = new org.apache.commons.codec.binary.Base64((-1), byteArray16);
        org.apache.commons.codec.CodecPolicy codecPolicy18 = base64_17.getCodecPolicy();
        org.apache.commons.codec.binary.Base64 base64_19 = new org.apache.commons.codec.binary.Base64((int) (byte) 1, byteArray12, false, codecPolicy18);
        org.apache.commons.codec.binary.Base64.Builder builder20 = builder9.setDecodingPolicy(codecPolicy18);
        org.apache.commons.codec.CodecPolicy codecPolicy21 = null;
        org.apache.commons.codec.binary.Base64.Builder builder22 = builder20.setDecodingPolicy(codecPolicy21);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj23 = base64_1.decode((java.lang.Object) builder22);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Parameter supplied to Base-N decode is not a byte[] or a String");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(builder3);
        org.junit.Assert.assertNotNull(builder5);
        org.junit.Assert.assertNotNull(builder7);
        org.junit.Assert.assertNotNull(builder9);
        org.junit.Assert.assertNotNull(byteArray12);
        org.junit.Assert.assertArrayEquals(byteArray12, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray13);
        org.junit.Assert.assertArrayEquals(byteArray13, new byte[] {});
        org.junit.Assert.assertTrue("'" + codecPolicy18 + "' != '" + org.apache.commons.codec.CodecPolicy.LENIENT + "'", codecPolicy18.equals(org.apache.commons.codec.CodecPolicy.LENIENT));
        org.junit.Assert.assertNotNull(builder20);
        org.junit.Assert.assertNotNull(builder22);
    }

    @Test
    public void test00491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00491");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("A000");
        // The following exception was thrown during execution in test generation
        try {
            java.lang.String str4 = uRLCodec1.encode("Cg", "01230120022455012623010202");
            org.junit.Assert.fail("Expected exception of type java.io.UnsupportedEncodingException; message: 01230120022455012623010202");
        } catch (java.io.UnsupportedEncodingException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00492");
        org.apache.commons.codec.net.URLCodec uRLCodec1 = new org.apache.commons.codec.net.URLCodec("0a");
        byte[] byteArray4 = null;
        org.apache.commons.codec.binary.Base64 base64_6 = new org.apache.commons.codec.binary.Base64((int) (short) -1, byteArray4, false);
        byte[] byteArray8 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(1, byteArray8, true);
        byte[] byteArray11 = null;
        byte[] byteArray12 = base64_10.encode(byteArray11);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec14 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset15 = quotedPrintableCodec14.getCharset();
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean19 = base32_17.isInAlphabet((byte) 10);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        java.lang.String str25 = base32_17.encodeAsString(byteArray24);
        boolean boolean26 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray24);
        byte[] byteArray27 = quotedPrintableCodec14.encode(byteArray24);
        byte[] byteArray28 = base64_10.decode(byteArray27);
        byte[] byteArray31 = base64_6.encode(byteArray28, (int) (short) -1, 0);
        org.apache.commons.codec.binary.Base64 base64_33 = new org.apache.commons.codec.binary.Base64(4, byteArray31, true);
        byte[] byteArray34 = uRLCodec1.encode(byteArray31);
        // The following exception was thrown during execution in test generation
        try {
            char[] charArray38 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray31, (int) '#', (-1), true);
            org.junit.Assert.fail("Expected exception of type java.lang.NegativeArraySizeException; message: -2");
        } catch (java.lang.NegativeArraySizeException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNull(byteArray12);
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "HUYEC\000\000\000" + "'", str25, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray31);
        org.junit.Assert.assertArrayEquals(byteArray31, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray34);
        org.junit.Assert.assertArrayEquals(byteArray34, new byte[] {});
    }

    @Test
    public void test00493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00493");
        byte[] byteArray0 = null;
        byte[] byteArray4 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray0, false, false, (int) '#');
        org.junit.Assert.assertNull(byteArray4);
    }

    @Test
    public void test00494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00494");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Base32 base32_4 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean6 = base32_4.isInAlphabet((byte) 10);
        java.util.BitSet bitSet7 = null;
        byte[] byteArray9 = new byte[] { (byte) 10 };
        byte[] byteArray11 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet7, byteArray9, false);
        java.lang.String str12 = base32_4.encodeAsString(byteArray11);
        boolean boolean13 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray11);
        byte[] byteArray14 = quotedPrintableCodec1.encode(byteArray11);
        java.nio.charset.Charset charset15 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex16 = new org.apache.commons.codec.binary.Hex(charset15);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec18 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset15, true);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec19 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset15);
        org.apache.commons.codec.binary.Base64.Builder builder21 = new org.apache.commons.codec.binary.Base64.Builder();
        org.apache.commons.codec.binary.Base64.Builder builder23 = builder21.setUrlSafe(true);
        java.nio.charset.Charset charset24 = null;
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec26 = new org.apache.commons.codec.net.QuotedPrintableCodec(charset24, false);
        java.lang.Object obj27 = null;
        java.lang.Object obj28 = quotedPrintableCodec26.decode(obj27);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("");
        byte[] byteArray32 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray30, false);
        byte[] byteArray33 = quotedPrintableCodec26.encode(byteArray32);
        byte[] byteArray36 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray32, true, false);
        org.apache.commons.codec.binary.Base64.Builder builder37 = builder21.setDecodeTable(byteArray36);
        org.apache.commons.codec.binary.Base64 base64_39 = new org.apache.commons.codec.binary.Base64(false);
        boolean boolean40 = base64_39.isUrlSafe();
        byte[] byteArray42 = base64_39.decode("UTF-8");
        org.apache.commons.codec.binary.Base64.Builder builder43 = builder37.setDecodeTable(byteArray42);
        org.apache.commons.codec.binary.Base32 base32_44 = new org.apache.commons.codec.binary.Base32((int) (short) -1, byteArray42);
        // The following exception was thrown during execution in test generation
        try {
            java.lang.Object obj45 = quotedPrintableCodec19.encode((java.lang.Object) base32_44);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.EncoderException; message: Objects of type org.apache.commons.codec.binary.Base32 cannot be quoted-printable encoded");
        } catch (org.apache.commons.codec.EncoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(byteArray9);
        org.junit.Assert.assertArrayEquals(byteArray9, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "HUYEC\000\000\000" + "'", str12, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(byteArray14);
        org.junit.Assert.assertArrayEquals(byteArray14, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertNotNull(builder23);
        org.junit.Assert.assertNull(obj28);
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray32);
        org.junit.Assert.assertArrayEquals(byteArray32, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray33);
        org.junit.Assert.assertArrayEquals(byteArray33, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray36);
        org.junit.Assert.assertArrayEquals(byteArray36, new byte[] {});
        org.junit.Assert.assertNotNull(builder37);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(byteArray42);
        org.junit.Assert.assertArrayEquals(byteArray42, new byte[] { (byte) 81, (byte) 49, (byte) 126 });
        org.junit.Assert.assertNotNull(builder43);
    }

    @Test
    public void test00495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00495");
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Hex hex1 = new org.apache.commons.codec.binary.Hex("0");
            org.junit.Assert.fail("Expected exception of type java.nio.charset.UnsupportedCharsetException; message: 0");
        } catch (java.nio.charset.UnsupportedCharsetException e) {
            // Expected exception.
        }
    }

    @Test
    public void test00496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00496");
        java.util.BitSet bitSet1 = null;
        org.apache.commons.codec.net.URLCodec uRLCodec3 = new org.apache.commons.codec.net.URLCodec("");
        java.lang.String str4 = uRLCodec3.getDefaultCharset();
        org.apache.commons.codec.net.URLCodec uRLCodec6 = new org.apache.commons.codec.net.URLCodec("UTF-8");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec8 = new org.apache.commons.codec.net.QuotedPrintableCodec(true);
        org.apache.commons.codec.binary.Base32 base32_10 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean12 = base32_10.isInAlphabet((byte) 10);
        java.util.BitSet bitSet13 = null;
        byte[] byteArray15 = new byte[] { (byte) 10 };
        byte[] byteArray17 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet13, byteArray15, false);
        java.lang.String str18 = base32_10.encodeAsString(byteArray17);
        boolean boolean19 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray17);
        byte[] byteArray20 = quotedPrintableCodec8.decode(byteArray17);
        byte[] byteArray21 = uRLCodec6.decode(byteArray20);
        byte[] byteArray22 = uRLCodec3.encode(byteArray20);
        byte[] byteArray23 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray22);
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet1, byteArray22);
        org.apache.commons.codec.CodecPolicy codecPolicy26 = null;
        // The following exception was thrown during execution in test generation
        try {
            org.apache.commons.codec.binary.Base64 base64_27 = new org.apache.commons.codec.binary.Base64((int) ' ', byteArray24, false, codecPolicy26);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: lineSeparator must not contain base64 characters: [%0A]");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "" + "'", str4, "");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(byteArray15);
        org.junit.Assert.assertArrayEquals(byteArray15, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray17);
        org.junit.Assert.assertArrayEquals(byteArray17, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "HUYEC\000\000\000" + "'", str18, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray21);
        org.junit.Assert.assertArrayEquals(byteArray21, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray23);
        org.junit.Assert.assertArrayEquals(byteArray23, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 37, (byte) 48, (byte) 65 });
    }

    @Test
    public void test00497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00497");
        byte[] byteArray0 = null;
        byte[] byteArray10 = new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 };
        byte[] byteArray11 = org.apache.commons.codec.net.URLCodec.decodeUrl(byteArray10);
        char[] charArray12 = org.apache.commons.codec.binary.Hex.encodeHex(byteArray11);
        org.apache.commons.codec.binary.Hex.encodeHex(byteArray0, (int) (byte) -1, (-1), true, charArray12, (int) (short) 10);
        byte[] byteArray18 = new byte[] { (byte) 10, (byte) 100, (byte) 0 };
        byte[] byteArray19 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray18);
        byte[] byteArray20 = org.apache.commons.codec.binary.Base64.encodeBase64URLSafe(byteArray19);
        // The following exception was thrown during execution in test generation
        try {
            int int22 = org.apache.commons.codec.binary.Hex.decodeHex(charArray12, byteArray19, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Output array is not large enough to accommodate decoded data.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(byteArray10);
        org.junit.Assert.assertArrayEquals(byteArray10, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray11);
        org.junit.Assert.assertArrayEquals(byteArray11, new byte[] { (byte) 10, (byte) -1, (byte) -1, (byte) 1, (byte) -1, (byte) 0 });
        org.junit.Assert.assertNotNull(charArray12);
        org.junit.Assert.assertArrayEquals(charArray12, new char[] { '0', 'a', 'f', 'f', 'f', 'f', '0', '1', 'f', 'f', '0', '0' });
        org.junit.Assert.assertNotNull(byteArray18);
        org.junit.Assert.assertArrayEquals(byteArray18, new byte[] { (byte) 10, (byte) 100, (byte) 0 });
        org.junit.Assert.assertNotNull(byteArray19);
        org.junit.Assert.assertArrayEquals(byteArray19, new byte[] { (byte) 67, (byte) 109, (byte) 81, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray20);
        org.junit.Assert.assertArrayEquals(byteArray20, new byte[] { (byte) 81, (byte) 50, (byte) 49, (byte) 82, (byte) 81, (byte) 81 });
    }

    @Test
    public void test00498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00498");
        byte[] byteArray1 = org.apache.commons.codec.binary.Base64.decodeBase64Standard("K000");
        org.junit.Assert.assertNotNull(byteArray1);
        org.junit.Assert.assertArrayEquals(byteArray1, new byte[] { (byte) 43, (byte) 77, (byte) 52 });
    }

    @Test
    public void test00499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00499");
        boolean boolean1 = org.apache.commons.codec.binary.Base64.isBase64Url("08");
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test00500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test00500");
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec1 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset2 = quotedPrintableCodec1.getCharset();
        java.lang.String str4 = quotedPrintableCodec1.encode("hi!");
        java.nio.charset.Charset charset5 = quotedPrintableCodec1.getCharset();
        org.apache.commons.codec.binary.Hex hex6 = new org.apache.commons.codec.binary.Hex(charset5);
        byte[] byteArray8 = null;
        org.apache.commons.codec.binary.Base64 base64_10 = new org.apache.commons.codec.binary.Base64(1, byteArray8, true);
        byte[] byteArray11 = null;
        byte[] byteArray12 = base64_10.encode(byteArray11);
        org.apache.commons.codec.net.QuotedPrintableCodec quotedPrintableCodec14 = new org.apache.commons.codec.net.QuotedPrintableCodec(false);
        java.nio.charset.Charset charset15 = quotedPrintableCodec14.getCharset();
        org.apache.commons.codec.binary.Base32 base32_17 = new org.apache.commons.codec.binary.Base32((byte) 0);
        boolean boolean19 = base32_17.isInAlphabet((byte) 10);
        java.util.BitSet bitSet20 = null;
        byte[] byteArray22 = new byte[] { (byte) 10 };
        byte[] byteArray24 = org.apache.commons.codec.net.QuotedPrintableCodec.encodeQuotedPrintable(bitSet20, byteArray22, false);
        java.lang.String str25 = base32_17.encodeAsString(byteArray24);
        boolean boolean26 = org.apache.commons.codec.binary.Base64.isBase64Standard(byteArray24);
        byte[] byteArray27 = quotedPrintableCodec14.encode(byteArray24);
        byte[] byteArray28 = base64_10.decode(byteArray27);
        byte[] byteArray30 = org.apache.commons.codec.binary.Base64.encodeBase64(byteArray27, false);
        // The following exception was thrown during execution in test generation
        try {
            byte[] byteArray31 = hex6.decode(byteArray27);
            org.junit.Assert.fail("Expected exception of type org.apache.commons.codec.DecoderException; message: Odd number of characters 5.");
        } catch (org.apache.commons.codec.DecoderException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(charset2);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "hi!" + "'", str4, "hi!");
        org.junit.Assert.assertNotNull(charset5);
        org.junit.Assert.assertNull(byteArray12);
        org.junit.Assert.assertNotNull(charset15);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(byteArray22);
        org.junit.Assert.assertArrayEquals(byteArray22, new byte[] { (byte) 10 });
        org.junit.Assert.assertNotNull(byteArray24);
        org.junit.Assert.assertArrayEquals(byteArray24, new byte[] { (byte) 61, (byte) 48, (byte) 65 });
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "HUYEC\000\000\000" + "'", str25, "HUYEC\000\000\000");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(byteArray27);
        org.junit.Assert.assertArrayEquals(byteArray27, new byte[] { (byte) 61, (byte) 51, (byte) 68, (byte) 48, (byte) 65 });
        org.junit.Assert.assertNotNull(byteArray28);
        org.junit.Assert.assertArrayEquals(byteArray28, new byte[] {});
        org.junit.Assert.assertNotNull(byteArray30);
        org.junit.Assert.assertArrayEquals(byteArray30, new byte[] { (byte) 80, (byte) 84, (byte) 78, (byte) 69, (byte) 77, (byte) 69, (byte) 69, (byte) 61 });
    }
}
