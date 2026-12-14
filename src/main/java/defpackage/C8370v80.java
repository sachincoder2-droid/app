package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.security.crypto.MasterKey;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: v80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8370v80 {
    public static final C7834t80 T;
    public static final C7834t80[][] U;
    public static final C7834t80[] V;
    public static final C7834t80 W;
    public static final C7834t80 X;
    public static final HashMap[] Y;
    public static final HashMap[] Z;
    public static final HashSet a0;
    public static final HashMap b0;
    public static final Charset c0;
    public static final byte[] d0;
    public static final byte[] e0;
    public static final Pattern f0;
    public static final Pattern g0;
    public static final Pattern h0;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public byte[] l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public static final boolean s = Log.isLoggable("ExifInterface", 3);
    public static final List t = Arrays.asList(1, 6, 3, 8);
    public static final List u = Arrays.asList(2, 7, 4, 5);
    public static final int[] v = {8, 8, 8};
    public static final int[] w = {8};
    public static final byte[] x = {-1, -40, -1};
    public static final byte[] y = {102, 116, 121, 112};
    public static final byte[] z = {109, 105, 102, 49};
    public static final byte[] A = {104, 101, 105, 99};
    public static final byte[] B = {79, 76, 89, 77, 80, 0};
    public static final byte[] C = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] D = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] E = {101, 88, 73, 102};
    public static final byte[] F = {73, 72, 68, 82};
    public static final byte[] G = {73, 69, 78, 68};
    public static final byte[] H = {82, 73, 70, 70};
    public static final byte[] I = {87, 69, 66, 80};
    public static final byte[] J = {69, 88, 73, 70};
    public static final byte[] K = {-99, 1, 42};
    public static final byte[] L = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] M = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] N = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] O = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] P = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] Q = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] R = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] S = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C7834t80[] c7834t80Arr = {new C7834t80("NewSubfileType", 254, 4), new C7834t80("SubfileType", 255, 4), new C7834t80(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ImageWidth"), new C7834t80(257, 3, 4, "ImageLength"), new C7834t80("BitsPerSample", 258, 3), new C7834t80("Compression", 259, 3), new C7834t80("PhotometricInterpretation", 262, 3), new C7834t80("ImageDescription", 270, 2), new C7834t80("Make", 271, 2), new C7834t80("Model", 272, 2), new C7834t80(273, 3, 4, "StripOffsets"), new C7834t80("Orientation", 274, 3), new C7834t80("SamplesPerPixel", 277, 3), new C7834t80(278, 3, 4, "RowsPerStrip"), new C7834t80(279, 3, 4, "StripByteCounts"), new C7834t80("XResolution", 282, 5), new C7834t80("YResolution", 283, 5), new C7834t80("PlanarConfiguration", 284, 3), new C7834t80("ResolutionUnit", 296, 3), new C7834t80("TransferFunction", 301, 3), new C7834t80("Software", 305, 2), new C7834t80("DateTime", 306, 2), new C7834t80("Artist", 315, 2), new C7834t80("WhitePoint", 318, 5), new C7834t80("PrimaryChromaticities", 319, 5), new C7834t80("SubIFDPointer", 330, 4), new C7834t80("JPEGInterchangeFormat", 513, 4), new C7834t80("JPEGInterchangeFormatLength", 514, 4), new C7834t80("YCbCrCoefficients", 529, 5), new C7834t80("YCbCrSubSampling", 530, 3), new C7834t80("YCbCrPositioning", 531, 3), new C7834t80("ReferenceBlackWhite", 532, 5), new C7834t80("Copyright", 33432, 2), new C7834t80("ExifIFDPointer", 34665, 4), new C7834t80("GPSInfoIFDPointer", 34853, 4), new C7834t80("SensorTopBorder", 4, 4), new C7834t80("SensorLeftBorder", 5, 4), new C7834t80("SensorBottomBorder", 6, 4), new C7834t80("SensorRightBorder", 7, 4), new C7834t80("ISO", 23, 3), new C7834t80("JpgFromRaw", 46, 7), new C7834t80("Xmp", 700, 1)};
        C7834t80[] c7834t80Arr2 = {new C7834t80("ExposureTime", 33434, 5), new C7834t80("FNumber", 33437, 5), new C7834t80("ExposureProgram", 34850, 3), new C7834t80("SpectralSensitivity", 34852, 2), new C7834t80("PhotographicSensitivity", 34855, 3), new C7834t80("OECF", 34856, 7), new C7834t80("SensitivityType", 34864, 3), new C7834t80("StandardOutputSensitivity", 34865, 4), new C7834t80("RecommendedExposureIndex", 34866, 4), new C7834t80("ISOSpeed", 34867, 4), new C7834t80("ISOSpeedLatitudeyyy", 34868, 4), new C7834t80("ISOSpeedLatitudezzz", 34869, 4), new C7834t80("ExifVersion", 36864, 2), new C7834t80("DateTimeOriginal", 36867, 2), new C7834t80("DateTimeDigitized", 36868, 2), new C7834t80("OffsetTime", 36880, 2), new C7834t80("OffsetTimeOriginal", 36881, 2), new C7834t80("OffsetTimeDigitized", 36882, 2), new C7834t80("ComponentsConfiguration", 37121, 7), new C7834t80("CompressedBitsPerPixel", 37122, 5), new C7834t80("ShutterSpeedValue", 37377, 10), new C7834t80("ApertureValue", 37378, 5), new C7834t80("BrightnessValue", 37379, 10), new C7834t80("ExposureBiasValue", 37380, 10), new C7834t80("MaxApertureValue", 37381, 5), new C7834t80("SubjectDistance", 37382, 5), new C7834t80("MeteringMode", 37383, 3), new C7834t80("LightSource", 37384, 3), new C7834t80("Flash", 37385, 3), new C7834t80("FocalLength", 37386, 5), new C7834t80("SubjectArea", 37396, 3), new C7834t80("MakerNote", 37500, 7), new C7834t80("UserComment", 37510, 7), new C7834t80("SubSecTime", 37520, 2), new C7834t80("SubSecTimeOriginal", 37521, 2), new C7834t80("SubSecTimeDigitized", 37522, 2), new C7834t80("FlashpixVersion", 40960, 7), new C7834t80("ColorSpace", 40961, 3), new C7834t80(40962, 3, 4, "PixelXDimension"), new C7834t80(40963, 3, 4, "PixelYDimension"), new C7834t80("RelatedSoundFile", 40964, 2), new C7834t80("InteroperabilityIFDPointer", 40965, 4), new C7834t80("FlashEnergy", 41483, 5), new C7834t80("SpatialFrequencyResponse", 41484, 7), new C7834t80("FocalPlaneXResolution", 41486, 5), new C7834t80("FocalPlaneYResolution", 41487, 5), new C7834t80("FocalPlaneResolutionUnit", 41488, 3), new C7834t80("SubjectLocation", 41492, 3), new C7834t80("ExposureIndex", 41493, 5), new C7834t80("SensingMethod", 41495, 3), new C7834t80("FileSource", 41728, 7), new C7834t80("SceneType", 41729, 7), new C7834t80("CFAPattern", 41730, 7), new C7834t80("CustomRendered", 41985, 3), new C7834t80("ExposureMode", 41986, 3), new C7834t80("WhiteBalance", 41987, 3), new C7834t80("DigitalZoomRatio", 41988, 5), new C7834t80("FocalLengthIn35mmFilm", 41989, 3), new C7834t80("SceneCaptureType", 41990, 3), new C7834t80("GainControl", 41991, 3), new C7834t80("Contrast", 41992, 3), new C7834t80("Saturation", 41993, 3), new C7834t80("Sharpness", 41994, 3), new C7834t80("DeviceSettingDescription", 41995, 7), new C7834t80("SubjectDistanceRange", 41996, 3), new C7834t80("ImageUniqueID", 42016, 2), new C7834t80("CameraOwnerName", 42032, 2), new C7834t80("BodySerialNumber", 42033, 2), new C7834t80("LensSpecification", 42034, 5), new C7834t80("LensMake", 42035, 2), new C7834t80("LensModel", 42036, 2), new C7834t80("Gamma", 42240, 5), new C7834t80("DNGVersion", 50706, 1), new C7834t80(50720, 3, 4, "DefaultCropSize")};
        C7834t80[] c7834t80Arr3 = {new C7834t80("GPSVersionID", 0, 1), new C7834t80("GPSLatitudeRef", 1, 2), new C7834t80(2, 5, 10, "GPSLatitude"), new C7834t80("GPSLongitudeRef", 3, 2), new C7834t80(4, 5, 10, "GPSLongitude"), new C7834t80("GPSAltitudeRef", 5, 1), new C7834t80("GPSAltitude", 6, 5), new C7834t80("GPSTimeStamp", 7, 5), new C7834t80("GPSSatellites", 8, 2), new C7834t80("GPSStatus", 9, 2), new C7834t80("GPSMeasureMode", 10, 2), new C7834t80("GPSDOP", 11, 5), new C7834t80("GPSSpeedRef", 12, 2), new C7834t80("GPSSpeed", 13, 5), new C7834t80("GPSTrackRef", 14, 2), new C7834t80("GPSTrack", 15, 5), new C7834t80("GPSImgDirectionRef", 16, 2), new C7834t80("GPSImgDirection", 17, 5), new C7834t80("GPSMapDatum", 18, 2), new C7834t80("GPSDestLatitudeRef", 19, 2), new C7834t80("GPSDestLatitude", 20, 5), new C7834t80("GPSDestLongitudeRef", 21, 2), new C7834t80("GPSDestLongitude", 22, 5), new C7834t80("GPSDestBearingRef", 23, 2), new C7834t80("GPSDestBearing", 24, 5), new C7834t80("GPSDestDistanceRef", 25, 2), new C7834t80("GPSDestDistance", 26, 5), new C7834t80("GPSProcessingMethod", 27, 7), new C7834t80("GPSAreaInformation", 28, 7), new C7834t80("GPSDateStamp", 29, 2), new C7834t80("GPSDifferential", 30, 3), new C7834t80("GPSHPositioningError", 31, 5)};
        C7834t80[] c7834t80Arr4 = {new C7834t80("InteroperabilityIndex", 1, 2)};
        C7834t80[] c7834t80Arr5 = {new C7834t80("NewSubfileType", 254, 4), new C7834t80("SubfileType", 255, 4), new C7834t80(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ThumbnailImageWidth"), new C7834t80(257, 3, 4, "ThumbnailImageLength"), new C7834t80("BitsPerSample", 258, 3), new C7834t80("Compression", 259, 3), new C7834t80("PhotometricInterpretation", 262, 3), new C7834t80("ImageDescription", 270, 2), new C7834t80("Make", 271, 2), new C7834t80("Model", 272, 2), new C7834t80(273, 3, 4, "StripOffsets"), new C7834t80("ThumbnailOrientation", 274, 3), new C7834t80("SamplesPerPixel", 277, 3), new C7834t80(278, 3, 4, "RowsPerStrip"), new C7834t80(279, 3, 4, "StripByteCounts"), new C7834t80("XResolution", 282, 5), new C7834t80("YResolution", 283, 5), new C7834t80("PlanarConfiguration", 284, 3), new C7834t80("ResolutionUnit", 296, 3), new C7834t80("TransferFunction", 301, 3), new C7834t80("Software", 305, 2), new C7834t80("DateTime", 306, 2), new C7834t80("Artist", 315, 2), new C7834t80("WhitePoint", 318, 5), new C7834t80("PrimaryChromaticities", 319, 5), new C7834t80("SubIFDPointer", 330, 4), new C7834t80("JPEGInterchangeFormat", 513, 4), new C7834t80("JPEGInterchangeFormatLength", 514, 4), new C7834t80("YCbCrCoefficients", 529, 5), new C7834t80("YCbCrSubSampling", 530, 3), new C7834t80("YCbCrPositioning", 531, 3), new C7834t80("ReferenceBlackWhite", 532, 5), new C7834t80("Copyright", 33432, 2), new C7834t80("ExifIFDPointer", 34665, 4), new C7834t80("GPSInfoIFDPointer", 34853, 4), new C7834t80("DNGVersion", 50706, 1), new C7834t80(50720, 3, 4, "DefaultCropSize")};
        T = new C7834t80("StripOffsets", 273, 3);
        U = new C7834t80[][]{c7834t80Arr, c7834t80Arr2, c7834t80Arr3, c7834t80Arr4, c7834t80Arr5, c7834t80Arr, new C7834t80[]{new C7834t80("ThumbnailImage", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 7), new C7834t80("CameraSettingsIFDPointer", 8224, 4), new C7834t80("ImageProcessingIFDPointer", 8256, 4)}, new C7834t80[]{new C7834t80("PreviewImageStart", 257, 4), new C7834t80("PreviewImageLength", 258, 4)}, new C7834t80[]{new C7834t80("AspectFrame", 4371, 3)}, new C7834t80[]{new C7834t80("ColorSpace", 55, 3)}};
        V = new C7834t80[]{new C7834t80("SubIFDPointer", 330, 4), new C7834t80("ExifIFDPointer", 34665, 4), new C7834t80("GPSInfoIFDPointer", 34853, 4), new C7834t80("InteroperabilityIFDPointer", 40965, 4), new C7834t80("CameraSettingsIFDPointer", 8224, 1), new C7834t80("ImageProcessingIFDPointer", 8256, 1)};
        W = new C7834t80("JPEGInterchangeFormat", 513, 4);
        X = new C7834t80("JPEGInterchangeFormatLength", 514, 4);
        Y = new HashMap[10];
        Z = new HashMap[10];
        a0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        b0 = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        c0 = charsetForName;
        d0 = "Exif\u0000\u0000".getBytes(charsetForName);
        e0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C7834t80[][] c7834t80Arr6 = U;
            if (i >= c7834t80Arr6.length) {
                HashMap map = b0;
                C7834t80[] c7834t80Arr7 = V;
                map.put(Integer.valueOf(c7834t80Arr7[0].a), 5);
                map.put(Integer.valueOf(c7834t80Arr7[1].a), 1);
                map.put(Integer.valueOf(c7834t80Arr7[2].a), 2);
                map.put(Integer.valueOf(c7834t80Arr7[3].a), 3);
                map.put(Integer.valueOf(c7834t80Arr7[4].a), 7);
                map.put(Integer.valueOf(c7834t80Arr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                f0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                g0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                h0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            Y[i] = new HashMap();
            Z[i] = new HashMap();
            for (C7834t80 c7834t80 : c7834t80Arr6[i]) {
                Y[i].put(Integer.valueOf(c7834t80.a), c7834t80);
                Z[i].put(c7834t80.b, c7834t80);
            }
            i++;
        }
    }

    public C8370v80(String str) throws Throwable {
        boolean z2;
        C7834t80[][] c7834t80Arr = U;
        this.e = new HashMap[c7834t80Arr.length];
        this.f = new HashSet(c7834t80Arr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                try {
                    Os.lseek(fileInputStream2.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                y(fileInputStream2);
                c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static ByteOrder B(C7298r80 c7298r80) throws IOException {
        short s2 = c7298r80.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static double d(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d3 = ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d) + (d2 / 60.0d) + d;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d3;
            }
            return -d3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] e(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static void f(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, i);
            }
        }
    }

    public static void g(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int iMin = Math.min(i, 8192);
            int i2 = inputStream.read(bArr, 0, iMin);
            if (i2 != iMin) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i -= i2;
            outputStream.write(bArr, 0, i2);
        }
    }

    public static void h(C7298r80 c7298r80, C1122Ku c1122Ku, byte[] bArr, byte[] bArr2) throws IOException {
        while (true) {
            byte[] bArr3 = new byte[4];
            if (c7298r80.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = c0;
                sb.append(new String(bArr, charset));
                sb.append(bArr2 == null ? "" : " or ".concat(new String(bArr2, charset)));
                throw new IOException(sb.toString());
            }
            int i = c7298r80.readInt();
            c1122Ku.write(bArr3);
            c1122Ku.d(i);
            if (i % 2 == 1) {
                i++;
            }
            g(c7298r80, c1122Ku, i);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public static Pair v(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairV = v(strArrSplit[0]);
            if (((Integer) pairV.first).intValue() == 2) {
                return pairV;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairV2 = v(strArrSplit[i]);
                int iIntValue = (((Integer) pairV2.first).equals(pairV.first) || ((Integer) pairV2.second).equals(pairV.first)) ? ((Integer) pairV.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairV.second).intValue() == -1 || !(((Integer) pairV2.first).equals(pairV.second) || ((Integer) pairV2.second).equals(pairV.second))) ? -1 : ((Integer) pairV.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairV = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairV = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairV;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void A() throws Throwable {
        int i = 0;
        while (true) {
            HashMap[] mapArr = this.e;
            if (i >= mapArr.length) {
                return;
            }
            mapArr[i].size();
            for (Map.Entry entry : mapArr[i].entrySet()) {
                C7566s80 c7566s80 = (C7566s80) entry.getValue();
                c7566s80.toString();
                c7566s80.i(this.g);
            }
            i++;
        }
    }

    public final void C(int i, byte[] bArr) throws IOException {
        C7298r80 c7298r80 = new C7298r80(bArr);
        z(c7298r80, bArr.length);
        D(c7298r80, i);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:114:0x01df  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e2  */
    public final void D(C7298r80 c7298r80, int i) throws IOException {
        boolean z2;
        HashMap[] mapArr;
        long j;
        boolean z3;
        HashSet hashSet;
        int unsignedShort;
        long j2;
        int i2;
        Integer numValueOf = Integer.valueOf(c7298r80.R);
        HashSet hashSet2 = this.f;
        hashSet2.add(numValueOf);
        int i3 = c7298r80.R + 2;
        int i4 = c7298r80.Q;
        if (i3 > i4) {
            return;
        }
        short s2 = c7298r80.readShort();
        if ((s2 * 12) + c7298r80.R > i4 || s2 <= 0) {
            return;
        }
        short s3 = 0;
        while (true) {
            z2 = s;
            mapArr = this.e;
            if (s3 >= s2) {
                break;
            }
            int unsignedShort2 = c7298r80.readUnsignedShort();
            int unsignedShort3 = c7298r80.readUnsignedShort();
            int i5 = c7298r80.readInt();
            long j3 = ((long) c7298r80.R) + 4;
            C7834t80 c7834t80 = (C7834t80) Y[i].get(Integer.valueOf(unsignedShort2));
            if (z2) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(unsignedShort2), c7834t80 != null ? c7834t80.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i5));
            }
            if (c7834t80 != null && unsignedShort3 > 0) {
                int[] iArr = R;
                if (unsignedShort3 < iArr.length) {
                    int i6 = c7834t80.c;
                    if (i6 == 7 || unsignedShort3 == 7 || i6 == unsignedShort3 || (i2 = c7834t80.d) == unsignedShort3 || (((i6 == 4 || i2 == 4) && unsignedShort3 == 3) || (((i6 == 9 || i2 == 9) && unsignedShort3 == 8) || ((i6 == 12 || i2 == 12) && unsignedShort3 == 11)))) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = i6;
                        }
                        j = ((long) i5) * ((long) iArr[unsignedShort3]);
                        z3 = j >= 0 && j <= 2147483647L;
                    } else {
                        if (z2) {
                            String str = Q[unsignedShort3];
                        }
                        j = 0;
                    }
                } else {
                    j = 0;
                }
            } else {
                j = 0;
            }
            if (z3) {
                if (j > 4) {
                    int i7 = c7298r80.readInt();
                    if (this.d == 7) {
                        if ("MakerNote".equals(c7834t80.b)) {
                            this.o = i7;
                        } else if (i == 6 && "ThumbnailImage".equals(c7834t80.b)) {
                            this.p = i7;
                            this.q = i5;
                            C7566s80 c7566s80E = C7566s80.e(6, this.g);
                            C7566s80 c7566s80B = C7566s80.b(this.p, this.g);
                            C7566s80 c7566s80B2 = C7566s80.b(this.q, this.g);
                            mapArr[4].put("Compression", c7566s80E);
                            mapArr[4].put("JPEGInterchangeFormat", c7566s80B);
                            mapArr[4].put("JPEGInterchangeFormatLength", c7566s80B2);
                        }
                    }
                    long j4 = i7;
                    if (j4 + j <= i4) {
                        c7298r80.c(j4);
                    } else {
                        c7298r80.c(j3);
                    }
                } else {
                    unsignedShort3 = unsignedShort3;
                    i5 = i5;
                }
                Integer num = (Integer) b0.get(Integer.valueOf(unsignedShort2));
                if (num != null) {
                    int i8 = unsignedShort3;
                    if (i8 != 3) {
                        if (i8 == 4) {
                            j2 = ((long) c7298r80.readInt()) & 4294967295L;
                        } else if (i8 == 8) {
                            unsignedShort = c7298r80.readShort();
                        } else if (i8 == 9 || i8 == 13) {
                            unsignedShort = c7298r80.readInt();
                        } else {
                            j2 = -1;
                        }
                        if (z2) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), c7834t80.b);
                        }
                        if (j2 > 0 || j2 >= i4) {
                            hashSet = hashSet2;
                        } else {
                            hashSet = hashSet2;
                            if (!hashSet.contains(Integer.valueOf((int) j2))) {
                                c7298r80.c(j2);
                                D(c7298r80, num.intValue());
                            }
                        }
                        c7298r80.c(j3);
                    } else {
                        unsignedShort = c7298r80.readUnsignedShort();
                    }
                    j2 = unsignedShort;
                    if (z2) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(j2), c7834t80.b);
                    }
                    if (j2 > 0) {
                        hashSet = hashSet2;
                    } else {
                        hashSet = hashSet2;
                    }
                    c7298r80.c(j3);
                } else {
                    hashSet = hashSet2;
                    int i9 = c7298r80.R + this.n;
                    byte[] bArr = new byte[(int) j];
                    c7298r80.readFully(bArr);
                    C7566s80 c7566s80 = new C7566s80(i9, bArr, unsignedShort3, i5);
                    mapArr[i].put(c7834t80.b, c7566s80);
                    String str2 = c7834t80.b;
                    if ("DNGVersion".equals(str2)) {
                        this.d = 3;
                    }
                    if ((("Make".equals(str2) || "Model".equals(str2)) && c7566s80.i(this.g).contains("PENTAX")) || ("Compression".equals(str2) && c7566s80.h(this.g) == 65535)) {
                        this.d = 8;
                    }
                    if (c7298r80.R != j3) {
                        c7298r80.c(j3);
                    }
                }
                s3 = (short) (s3 + 1);
                hashSet2 = hashSet;
                s2 = s2;
            } else {
                c7298r80.c(j3);
            }
            hashSet = hashSet2;
            s3 = (short) (s3 + 1);
            hashSet2 = hashSet;
            s2 = s2;
        }
        HashSet hashSet3 = hashSet2;
        if (c7298r80.R + 4 <= i4) {
            int i10 = c7298r80.readInt();
            if (z2) {
                String.format("nextIfdOffset: %d", Integer.valueOf(i10));
            }
            long j5 = i10;
            if (j5 <= 0 || i10 >= i4 || hashSet3.contains(Integer.valueOf(i10))) {
                return;
            }
            c7298r80.c(j5);
            if (mapArr[4].isEmpty()) {
                D(c7298r80, 4);
            } else if (mapArr[5].isEmpty()) {
                D(c7298r80, 5);
            }
        }
    }

    public final void E(String str) {
        for (int i = 0; i < U.length; i++) {
            this.e[i].remove(str);
        }
    }

    public final void F(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws IOException {
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        C1122Ku c1122Ku = new C1122Ku(bufferedOutputStream, ByteOrder.BIG_ENDIAN, 1);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c1122Ku.c(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c1122Ku.c(-40);
        String strI = i("Xmp");
        HashMap[] mapArr = this.e;
        C7566s80 c7566s80 = (strI == null || !this.r) ? null : (C7566s80) mapArr[0].remove("Xmp");
        c1122Ku.c(-1);
        c1122Ku.c(-31);
        N(c1122Ku);
        if (c7566s80 != null) {
            mapArr[0].put("Xmp", c7566s80);
        }
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte b = dataInputStream.readByte();
            if (b == -39 || b == -38) {
                c1122Ku.c(-1);
                c1122Ku.c(b);
                f(dataInputStream, c1122Ku);
                return;
            }
            if (b != -31) {
                c1122Ku.c(-1);
                c1122Ku.c(b);
                int unsignedShort = dataInputStream.readUnsignedShort();
                c1122Ku.g((short) unsignedShort);
                int i = unsignedShort - 2;
                if (i < 0) {
                    throw new IOException("Invalid length");
                }
                while (i > 0) {
                    int i2 = dataInputStream.read(bArr, 0, Math.min(i, 4096));
                    if (i2 < 0) {
                        break;
                    }
                    c1122Ku.write(bArr, 0, i2);
                    i -= i2;
                }
            } else {
                int unsignedShort2 = dataInputStream.readUnsignedShort();
                int i3 = unsignedShort2 - 2;
                if (i3 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i3 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, d0)) {
                        int i4 = unsignedShort2 - 8;
                        if (dataInputStream.skipBytes(i4) != i4) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                c1122Ku.c(-1);
                c1122Ku.c(b);
                c1122Ku.g((short) unsignedShort2);
                if (i3 >= 6) {
                    i3 = unsignedShort2 - 8;
                    c1122Ku.write(bArr2);
                }
                while (i3 > 0) {
                    int i5 = dataInputStream.read(bArr, 0, Math.min(i3, 4096));
                    if (i5 < 0) {
                        break;
                    }
                    c1122Ku.write(bArr, 0, i5);
                    i3 -= i5;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void G(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        C1122Ku c1122Ku = new C1122Ku(bufferedOutputStream, byteOrder, 1);
        byte[] bArr = D;
        g(dataInputStream, c1122Ku, bArr.length);
        int i = this.n;
        if (i == 0) {
            int i2 = dataInputStream.readInt();
            c1122Ku.d(i2);
            g(dataInputStream, c1122Ku, i2 + 8);
        } else {
            g(dataInputStream, c1122Ku, (i - bArr.length) - 8);
            dataInputStream.skipBytes(dataInputStream.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                C1122Ku c1122Ku2 = new C1122Ku(byteArrayOutputStream2, byteOrder, 1);
                N(c1122Ku2);
                byte[] byteArray = ((ByteArrayOutputStream) c1122Ku2.P).toByteArray();
                c1122Ku.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                c1122Ku.d((int) crc32.getValue());
                c(byteArrayOutputStream2);
                f(dataInputStream, c1122Ku);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void H(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) throws Throwable {
        C1122Ku c1122Ku;
        int i;
        int i2;
        int i3;
        int i4;
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C7298r80 c7298r80 = new C7298r80(bufferedInputStream, byteOrder);
        C1122Ku c1122Ku2 = new C1122Ku(bufferedOutputStream, byteOrder, 1);
        byte[] bArr = H;
        g(c7298r80, c1122Ku2, bArr.length);
        byte[] bArr2 = I;
        c7298r80.skipBytes(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    C1122Ku c1122Ku3 = new C1122Ku(byteArrayOutputStream2, byteOrder, 1);
                    int i5 = this.n;
                    if (i5 != 0) {
                        g(c7298r80, c1122Ku3, (i5 - ((bArr.length + 4) + bArr2.length)) - 8);
                        c7298r80.skipBytes(4);
                        c7298r80.skipBytes(c7298r80.readInt());
                        N(c1122Ku3);
                    } else {
                        byte[] bArr3 = new byte[4];
                        if (c7298r80.read(bArr3) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        byte[] bArr4 = L;
                        boolean zEquals = Arrays.equals(bArr3, bArr4);
                        byte[] bArr5 = N;
                        byte[] bArr6 = M;
                        if (!zEquals) {
                            if (Arrays.equals(bArr3, bArr5) || Arrays.equals(bArr3, bArr6)) {
                                int i6 = c7298r80.readInt();
                                int i7 = i6 % 2 == 1 ? i6 + 1 : i6;
                                byte[] bArr7 = new byte[3];
                                boolean zEquals2 = Arrays.equals(bArr3, bArr5);
                                byte[] bArr8 = K;
                                if (zEquals2) {
                                    c7298r80.read(bArr7);
                                    byte[] bArr9 = new byte[3];
                                    c1122Ku = c1122Ku2;
                                    if (c7298r80.read(bArr9) != 3 || !Arrays.equals(bArr8, bArr9)) {
                                        throw new IOException("Encountered error while checking VP8 signature");
                                    }
                                    i = c7298r80.readInt();
                                    i2 = (i << 18) >> 18;
                                    i3 = (i << 2) >> 18;
                                    i7 -= 10;
                                    i4 = 0;
                                } else {
                                    c1122Ku = c1122Ku2;
                                    if (!Arrays.equals(bArr3, bArr6)) {
                                        i = 0;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                    } else {
                                        if (c7298r80.readByte() != 47) {
                                            throw new IOException("Encountered error while checking VP8L signature");
                                        }
                                        i = c7298r80.readInt();
                                        i2 = ((i << 18) >> 18) + 1;
                                        i3 = ((i << 4) >> 18) + 1;
                                        i4 = i & 8;
                                        i7 -= 5;
                                    }
                                }
                                c1122Ku3.write(bArr4);
                                c1122Ku3.d(10);
                                byte[] bArr10 = new byte[10];
                                byte b = (byte) (bArr10[0] | 8);
                                bArr10[0] = b;
                                bArr10[0] = (byte) (b | (i4 << 4));
                                int i8 = i2 - 1;
                                int i9 = i3 - 1;
                                bArr10[4] = (byte) i8;
                                bArr10[5] = (byte) (i8 >> 8);
                                bArr10[6] = (byte) (i8 >> 16);
                                bArr10[7] = (byte) i9;
                                bArr10[8] = (byte) (i9 >> 8);
                                bArr10[9] = (byte) (i9 >> 16);
                                c1122Ku3.write(bArr10);
                                c1122Ku3.write(bArr3);
                                c1122Ku3.d(i6);
                                if (Arrays.equals(bArr3, bArr5)) {
                                    c1122Ku3.write(bArr7);
                                    c1122Ku3.write(bArr8);
                                    c1122Ku3.d(i);
                                } else if (Arrays.equals(bArr3, bArr6)) {
                                    c1122Ku3.write(47);
                                    c1122Ku3.d(i);
                                }
                                g(c7298r80, c1122Ku3, i7);
                                N(c1122Ku3);
                            }
                            f(c7298r80, c1122Ku3);
                            C1122Ku c1122Ku4 = c1122Ku;
                            c1122Ku4.d(byteArrayOutputStream2.size() + bArr2.length);
                            c1122Ku4.write(bArr2);
                            byteArrayOutputStream2.writeTo(c1122Ku4);
                            c(byteArrayOutputStream2);
                        }
                        int i10 = c7298r80.readInt();
                        byte[] bArr11 = new byte[i10 % 2 == 1 ? i10 + 1 : i10];
                        c7298r80.read(bArr11);
                        byte b2 = (byte) (bArr11[0] | 8);
                        bArr11[0] = b2;
                        boolean z2 = ((b2 >> 1) & 1) == 1;
                        c1122Ku3.write(bArr4);
                        c1122Ku3.d(i10);
                        c1122Ku3.write(bArr11);
                        if (z2) {
                            h(c7298r80, c1122Ku3, O, null);
                            while (true) {
                                byte[] bArr12 = new byte[4];
                                bufferedInputStream.read(bArr12);
                                if (!Arrays.equals(bArr12, P)) {
                                    break;
                                }
                                int i11 = c7298r80.readInt();
                                c1122Ku3.write(bArr12);
                                c1122Ku3.d(i11);
                                if (i11 % 2 == 1) {
                                    i11++;
                                }
                                g(c7298r80, c1122Ku3, i11);
                            }
                            N(c1122Ku3);
                        } else {
                            h(c7298r80, c1122Ku3, bArr5, bArr6);
                            N(c1122Ku3);
                        }
                    }
                    c1122Ku = c1122Ku2;
                    f(c7298r80, c1122Ku3);
                    C1122Ku c1122Ku5 = c1122Ku;
                    c1122Ku5.d(byteArrayOutputStream2.size() + bArr2.length);
                    c1122Ku5.write(bArr2);
                    byteArrayOutputStream2.writeTo(c1122Ku5);
                    c(byteArrayOutputStream2);
                } catch (Exception e) {
                    e = e;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    c(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x0254  */
    /* JADX WARN: Code duplicated, block: B:104:0x0260 A[LOOP:7: B:102:0x025d->B:104:0x0260, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x028c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0298 A[LOOP:8: B:107:0x0295->B:109:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:111:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02bc A[LOOP:9: B:112:0x02b9->B:114:0x02bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02df  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x0309  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0173 A[LOOP:1: B:77:0x0170->B:79:0x0173, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x0192 A[LOOP:2: B:81:0x0190->B:82:0x0192, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b2 A[LOOP:3: B:85:0x01af->B:87:0x01b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2 A[LOOP:4: B:89:0x01f0->B:90:0x01f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0213  */
    /* JADX WARN: Code duplicated, block: B:96:0x021f A[LOOP:5: B:94:0x021c->B:96:0x021f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x023f A[LOOP:6: B:98:0x023d->B:99:0x023f, LOOP_END] */
    public final void I(String str, String str2) {
        C7834t80 c7834t80;
        int[] iArr;
        int i;
        int i2;
        C7566s80 c7566s80;
        String[] strArrSplit;
        int[] iArr2;
        int i3;
        String[] strArrSplit2;
        long[] jArr;
        int i4;
        int i5;
        String[] strArrSplit3;
        C8102u80[] c8102u80Arr;
        int i6;
        String[] strArrSplit4;
        int length;
        int[] iArr3;
        int i7;
        ByteBuffer byteBufferWrap;
        int i8;
        String[] strArrSplit5;
        int length2;
        C8102u80[] c8102u80Arr2;
        int i9;
        int i10;
        ByteBuffer byteBufferWrap2;
        int i11;
        String[] strArrSplit6;
        int length3;
        double[] dArr;
        int i12;
        ByteBuffer byteBufferWrap3;
        int i13;
        String str3 = str;
        String strReplaceAll = str2;
        int i14 = 0;
        int i15 = 1;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = g0.matcher(strReplaceAll).find();
            boolean zFind2 = h0.matcher(strReplaceAll).find();
            if (str2.length() != 19) {
                return;
            }
            if (!zFind && !zFind2) {
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i16 = 2;
        if (strReplaceAll != null && a0.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f0.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new C8102u80((long) (Double.parseDouble(strReplaceAll) * 10000.0d), 10000L).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i17 = 0;
        while (i17 < U.length) {
            if ((i17 != 4 || this.h) && (c7834t80 = (C7834t80) Z[i17].get(str3)) != null) {
                HashMap[] mapArr = this.e;
                if (strReplaceAll != null) {
                    Pair pairV = v(strReplaceAll);
                    int iIntValue = ((Integer) pairV.first).intValue();
                    int i18 = -1;
                    int i19 = c7834t80.c;
                    if (i19 != iIntValue && i19 != ((Integer) pairV.second).intValue()) {
                        int i20 = c7834t80.d;
                        if (i20 != -1 && (i20 == ((Integer) pairV.first).intValue() || i20 == ((Integer) pairV.second).intValue())) {
                            i19 = i20;
                        } else if (i19 != i15 && i19 != 7 && i19 != i16) {
                            if (s) {
                                String[] strArr = Q;
                                String str4 = strArr[i19];
                                if (i20 != -1) {
                                    String str5 = strArr[i20];
                                }
                                String str6 = strArr[((Integer) pairV.first).intValue()];
                                if (((Integer) pairV.second).intValue() != -1) {
                                    String str7 = strArr[((Integer) pairV.second).intValue()];
                                }
                            }
                        }
                        iArr = R;
                        switch (i19) {
                            case 1:
                                HashMap map = mapArr[i17];
                                i = 1;
                                if (strReplaceAll.length() == 1) {
                                    i2 = 0;
                                    if (strReplaceAll.charAt(0) < '0') {
                                    }
                                    map.put(str3, c7566s80);
                                } else {
                                    i2 = 0;
                                }
                                byte[] bytes = strReplaceAll.getBytes(c0);
                                c7566s80 = new C7566s80(bytes, 1, bytes.length);
                                map.put(str3, c7566s80);
                                break;
                            case 2:
                            case 7:
                                mapArr[i17].put(str3, C7566s80.a(strReplaceAll));
                                i2 = 0;
                                i = 1;
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                for (i3 = 0; i3 < strArrSplit.length; i3++) {
                                    iArr2[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                mapArr[i17].put(str3, C7566s80.f(iArr2, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i4 = 0; i4 < strArrSplit2.length; i4++) {
                                    jArr[i4] = Long.parseLong(strArrSplit2[i4]);
                                }
                                mapArr[i17].put(str3, C7566s80.c(jArr, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 5:
                                i5 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c8102u80Arr = new C8102u80[strArrSplit3.length];
                                i6 = 0;
                                while (i6 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i6].split("/", i5);
                                    c8102u80Arr[i6] = new C8102u80((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                    i6++;
                                    i5 = -1;
                                }
                                mapArr[i17].put(str3, C7566s80.d(c8102u80Arr, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                for (i7 = 0; i7 < strArrSplit4.length; i7++) {
                                    iArr3[i7] = Integer.parseInt(strArrSplit4[i7]);
                                }
                                HashMap map2 = mapArr[i17];
                                ByteOrder byteOrder = this.g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder);
                                for (i8 = 0; i8 < length; i8++) {
                                    byteBufferWrap.putInt(iArr3[i8]);
                                }
                                map2.put(str3, new C7566s80(byteBufferWrap.array(), 9, length));
                                i2 = 0;
                                i = 1;
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                c8102u80Arr2 = new C8102u80[length2];
                                i9 = i14;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i9].split("/", i18);
                                    c8102u80Arr2[i9] = new C8102u80((long) Double.parseDouble(strArrSplit8[i14]), (long) Double.parseDouble(strArrSplit8[i15]));
                                    i9++;
                                    i15 = 1;
                                    length2 = length2;
                                    i14 = 0;
                                    i18 = -1;
                                }
                                i10 = length2;
                                HashMap map3 = mapArr[i17];
                                ByteOrder byteOrder2 = this.g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * i10]);
                                byteBufferWrap2.order(byteOrder2);
                                for (i11 = 0; i11 < i10; i11++) {
                                    C8102u80 c8102u80 = c8102u80Arr2[i11];
                                    byteBufferWrap2.putInt((int) c8102u80.a);
                                    byteBufferWrap2.putInt((int) c8102u80.b);
                                }
                                map3.put(str3, new C7566s80(byteBufferWrap2.array(), 10, i10));
                                i2 = 0;
                                i = 1;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                for (i12 = i14; i12 < strArrSplit6.length; i12 += i15) {
                                    dArr[i12] = Double.parseDouble(strArrSplit6[i12]);
                                }
                                HashMap map4 = mapArr[i17];
                                ByteOrder byteOrder3 = this.g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder3);
                                for (i13 = i14; i13 < length3; i13 += i15) {
                                    byteBufferWrap3.putDouble(dArr[i13]);
                                }
                                map4.put(str3, new C7566s80(byteBufferWrap3.array(), 12, length3));
                                break;
                        }
                    } else {
                        iArr = R;
                        switch (i19) {
                            case 1:
                                HashMap map5 = mapArr[i17];
                                i = 1;
                                if (strReplaceAll.length() == 1) {
                                    i2 = 0;
                                    if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                        c7566s80 = new C7566s80(new byte[]{(byte) (strReplaceAll.charAt(0) - '0')}, 1, 1);
                                    }
                                    map5.put(str3, c7566s80);
                                } else {
                                    i2 = 0;
                                }
                                byte[] bytes2 = strReplaceAll.getBytes(c0);
                                c7566s80 = new C7566s80(bytes2, 1, bytes2.length);
                                map5.put(str3, c7566s80);
                                break;
                            case 2:
                            case 7:
                                mapArr[i17].put(str3, C7566s80.a(strReplaceAll));
                                i2 = 0;
                                i = 1;
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                iArr2 = new int[strArrSplit.length];
                                while (i3 < strArrSplit.length) {
                                    iArr2[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                mapArr[i17].put(str3, C7566s80.f(iArr2, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i4 < strArrSplit2.length) {
                                    jArr[i4] = Long.parseLong(strArrSplit2[i4]);
                                }
                                mapArr[i17].put(str3, C7566s80.c(jArr, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 5:
                                i5 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                c8102u80Arr = new C8102u80[strArrSplit3.length];
                                i6 = 0;
                                while (i6 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i6].split("/", i5);
                                    c8102u80Arr[i6] = new C8102u80((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                    i6++;
                                    i5 = -1;
                                }
                                mapArr[i17].put(str3, C7566s80.d(c8102u80Arr, this.g));
                                i2 = 0;
                                i = 1;
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length = strArrSplit4.length;
                                iArr3 = new int[length];
                                while (i7 < strArrSplit4.length) {
                                    iArr3[i7] = Integer.parseInt(strArrSplit4[i7]);
                                }
                                HashMap map6 = mapArr[i17];
                                ByteOrder byteOrder4 = this.g;
                                byteBufferWrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                                byteBufferWrap.order(byteOrder4);
                                while (i8 < length) {
                                    byteBufferWrap.putInt(iArr3[i8]);
                                }
                                map6.put(str3, new C7566s80(byteBufferWrap.array(), 9, length));
                                i2 = 0;
                                i = 1;
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit5.length;
                                c8102u80Arr2 = new C8102u80[length2];
                                i9 = i14;
                                while (i9 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i9].split("/", i18);
                                    c8102u80Arr2[i9] = new C8102u80((long) Double.parseDouble(strArrSplit10[i14]), (long) Double.parseDouble(strArrSplit10[i15]));
                                    i9++;
                                    i15 = 1;
                                    length2 = length2;
                                    i14 = 0;
                                    i18 = -1;
                                }
                                i10 = length2;
                                HashMap map7 = mapArr[i17];
                                ByteOrder byteOrder5 = this.g;
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[iArr[10] * i10]);
                                byteBufferWrap2.order(byteOrder5);
                                while (i11 < i10) {
                                    C8102u80 c8102u81 = c8102u80Arr2[i11];
                                    byteBufferWrap2.putInt((int) c8102u81.a);
                                    byteBufferWrap2.putInt((int) c8102u81.b);
                                }
                                map7.put(str3, new C7566s80(byteBufferWrap2.array(), 10, i10));
                                i2 = 0;
                                i = 1;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit6.length;
                                dArr = new double[length3];
                                while (i12 < strArrSplit6.length) {
                                    dArr[i12] = Double.parseDouble(strArrSplit6[i12]);
                                }
                                HashMap map8 = mapArr[i17];
                                ByteOrder byteOrder6 = this.g;
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                                byteBufferWrap3.order(byteOrder6);
                                while (i13 < length3) {
                                    byteBufferWrap3.putDouble(dArr[i13]);
                                }
                                map8.put(str3, new C7566s80(byteBufferWrap3.array(), 12, length3));
                                break;
                        }
                    }
                } else {
                    mapArr[i17].remove(str3);
                }
                i = i15;
                i2 = i14;
            } else {
                i = i15;
                i2 = i14;
            }
            i17 += i;
            i14 = i2;
            i15 = i;
            i16 = 2;
        }
    }

    public final void J(C7298r80 c7298r80) throws Throwable {
        C7566s80 c7566s80;
        HashMap map = this.e[4];
        C7566s80 c7566s81 = (C7566s80) map.get("Compression");
        if (c7566s81 == null) {
            this.m = 6;
            w(c7298r80, map);
            return;
        }
        int iH = c7566s81.h(this.g);
        this.m = iH;
        if (iH != 1) {
            if (iH == 6) {
                w(c7298r80, map);
                return;
            } else if (iH != 7) {
                return;
            }
        }
        C7566s80 c7566s82 = (C7566s80) map.get("BitsPerSample");
        if (c7566s82 != null) {
            int[] iArr = (int[]) c7566s82.j(this.g);
            int[] iArr2 = v;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (c7566s80 = (C7566s80) map.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int iH2 = c7566s80.h(this.g);
                if ((iH2 != 1 || !Arrays.equals(iArr, w)) && (iH2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            C7566s80 c7566s83 = (C7566s80) map.get("StripOffsets");
            C7566s80 c7566s84 = (C7566s80) map.get("StripByteCounts");
            if (c7566s83 == null || c7566s84 == null) {
                return;
            }
            long[] jArrE = e(c7566s83.j(this.g));
            long[] jArrE2 = e(c7566s84.j(this.g));
            if (jArrE == null || jArrE.length == 0 || jArrE2 == null || jArrE2.length == 0 || jArrE.length != jArrE2.length) {
                return;
            }
            long j = 0;
            for (long j2 : jArrE2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.i = true;
            this.h = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < jArrE.length; i4++) {
                int i5 = (int) jArrE[i4];
                int i6 = (int) jArrE2[i4];
                if (i4 < jArrE.length - 1 && i5 + i6 != jArrE[i4 + 1]) {
                    this.i = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    return;
                }
                long j3 = i7;
                if (c7298r80.skip(j3) != j3) {
                    return;
                }
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                if (c7298r80.read(bArr2) != i6) {
                    return;
                }
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.l = bArr;
            if (this.i) {
                this.j = (int) jArrE[0];
                this.k = i;
            }
        }
    }

    public final void K(int i, int i2) throws Throwable {
        HashMap[] mapArr = this.e;
        if (mapArr[i].isEmpty() || mapArr[i2].isEmpty()) {
            return;
        }
        C7566s80 c7566s80 = (C7566s80) mapArr[i].get("ImageLength");
        C7566s80 c7566s81 = (C7566s80) mapArr[i].get("ImageWidth");
        C7566s80 c7566s82 = (C7566s80) mapArr[i2].get("ImageLength");
        C7566s80 c7566s83 = (C7566s80) mapArr[i2].get("ImageWidth");
        if (c7566s80 == null || c7566s81 == null || c7566s82 == null || c7566s83 == null) {
            return;
        }
        int iH = c7566s80.h(this.g);
        int iH2 = c7566s81.h(this.g);
        int iH3 = c7566s82.h(this.g);
        int iH4 = c7566s83.h(this.g);
        if (iH >= iH3 || iH2 >= iH4) {
            return;
        }
        HashMap map = mapArr[i];
        mapArr[i] = mapArr[i2];
        mapArr[i2] = map;
    }

    public final void L(C7298r80 c7298r80, int i) throws Throwable {
        C7566s80 c7566s80E;
        C7566s80 c7566s80E2;
        HashMap[] mapArr = this.e;
        C7566s80 c7566s80 = (C7566s80) mapArr[i].get("DefaultCropSize");
        C7566s80 c7566s81 = (C7566s80) mapArr[i].get("SensorTopBorder");
        C7566s80 c7566s82 = (C7566s80) mapArr[i].get("SensorLeftBorder");
        C7566s80 c7566s83 = (C7566s80) mapArr[i].get("SensorBottomBorder");
        C7566s80 c7566s84 = (C7566s80) mapArr[i].get("SensorRightBorder");
        if (c7566s80 != null) {
            if (c7566s80.a == 5) {
                C8102u80[] c8102u80Arr = (C8102u80[]) c7566s80.j(this.g);
                if (c8102u80Arr == null || c8102u80Arr.length != 2) {
                    Arrays.toString(c8102u80Arr);
                    return;
                }
                c7566s80E = C7566s80.d(new C8102u80[]{c8102u80Arr[0]}, this.g);
                c7566s80E2 = C7566s80.d(new C8102u80[]{c8102u80Arr[1]}, this.g);
            } else {
                int[] iArr = (int[]) c7566s80.j(this.g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    c7566s80E = C7566s80.e(iArr[0], this.g);
                    c7566s80E2 = C7566s80.e(iArr[1], this.g);
                }
            }
            mapArr[i].put("ImageWidth", c7566s80E);
            mapArr[i].put("ImageLength", c7566s80E2);
            return;
        }
        if (c7566s81 != null && c7566s82 != null && c7566s83 != null && c7566s84 != null) {
            int iH = c7566s81.h(this.g);
            int iH2 = c7566s83.h(this.g);
            int iH3 = c7566s84.h(this.g);
            int iH4 = c7566s82.h(this.g);
            if (iH2 <= iH || iH3 <= iH4) {
                return;
            }
            C7566s80 c7566s80E3 = C7566s80.e(iH2 - iH, this.g);
            C7566s80 c7566s80E4 = C7566s80.e(iH3 - iH4, this.g);
            mapArr[i].put("ImageLength", c7566s80E3);
            mapArr[i].put("ImageWidth", c7566s80E4);
            return;
        }
        C7566s80 c7566s85 = (C7566s80) mapArr[i].get("ImageLength");
        C7566s80 c7566s86 = (C7566s80) mapArr[i].get("ImageWidth");
        if (c7566s85 == null || c7566s86 == null) {
            C7566s80 c7566s87 = (C7566s80) mapArr[i].get("JPEGInterchangeFormat");
            C7566s80 c7566s88 = (C7566s80) mapArr[i].get("JPEGInterchangeFormatLength");
            if (c7566s87 == null || c7566s88 == null) {
                return;
            }
            int iH5 = c7566s87.h(this.g);
            int iH6 = c7566s87.h(this.g);
            c7298r80.c(iH5);
            byte[] bArr = new byte[iH6];
            c7298r80.read(bArr);
            m(new C7298r80(bArr), iH5, i);
        }
    }

    public final void M() throws Throwable {
        K(0, 5);
        K(0, 4);
        K(5, 4);
        HashMap[] mapArr = this.e;
        C7566s80 c7566s80 = (C7566s80) mapArr[1].get("PixelXDimension");
        C7566s80 c7566s81 = (C7566s80) mapArr[1].get("PixelYDimension");
        if (c7566s80 != null && c7566s81 != null) {
            mapArr[0].put("ImageWidth", c7566s80);
            mapArr[0].put("ImageLength", c7566s81);
        }
        if (mapArr[4].isEmpty() && x(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        x(mapArr[4]);
    }

    public final void N(C1122Ku c1122Ku) throws IOException {
        HashMap[] mapArr;
        int[] iArr;
        C7834t80[][] c7834t80Arr = U;
        int[] iArr2 = new int[c7834t80Arr.length];
        int[] iArr3 = new int[c7834t80Arr.length];
        C7834t80[] c7834t80Arr2 = V;
        int i = 0;
        for (C7834t80 c7834t80 : c7834t80Arr2) {
            E(c7834t80.b);
        }
        C7834t80 c7834t81 = W;
        E(c7834t81.b);
        C7834t80 c7834t82 = X;
        E(c7834t82.b);
        int i2 = 0;
        while (true) {
            int length = c7834t80Arr.length;
            mapArr = this.e;
            if (i2 >= length) {
                break;
            }
            for (Object obj : mapArr[i2].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    mapArr[i2].remove(entry.getKey());
                }
            }
            i2++;
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(c7834t80Arr2[1].b, C7566s80.b(0L, this.g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(c7834t80Arr2[2].b, C7566s80.b(0L, this.g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(c7834t80Arr2[3].b, C7566s80.b(0L, this.g));
        }
        boolean z2 = this.h;
        String str = c7834t81.b;
        if (z2) {
            mapArr[4].put(str, C7566s80.b(0L, this.g));
            mapArr[4].put(c7834t82.b, C7566s80.b(this.k, this.g));
        }
        int i3 = 0;
        while (true) {
            int length2 = c7834t80Arr.length;
            iArr = R;
            if (i3 >= length2) {
                break;
            }
            Iterator it = mapArr[i3].entrySet().iterator();
            int i4 = i;
            while (it.hasNext()) {
                C7566s80 c7566s80 = (C7566s80) ((Map.Entry) it.next()).getValue();
                c7566s80.getClass();
                int i5 = iArr[c7566s80.a] * c7566s80.b;
                if (i5 > 4) {
                    i4 += i5;
                }
            }
            iArr3[i3] = iArr3[i3] + i4;
            i3++;
            i = 0;
        }
        int size = 8;
        for (int i6 = 0; i6 < c7834t80Arr.length; i6++) {
            if (!mapArr[i6].isEmpty()) {
                iArr2[i6] = size;
                size = (mapArr[i6].size() * 12) + 6 + iArr3[i6] + size;
            }
        }
        if (this.h) {
            mapArr[4].put(str, C7566s80.b(size, this.g));
            this.j = size;
            size += this.k;
        }
        if (this.d == 4) {
            size += 8;
        }
        if (s) {
            for (int i7 = 0; i7 < c7834t80Arr.length; i7++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i7), Integer.valueOf(iArr2[i7]), Integer.valueOf(mapArr[i7].size()), Integer.valueOf(iArr3[i7]), Integer.valueOf(size));
            }
        }
        if (!mapArr[1].isEmpty()) {
            mapArr[0].put(c7834t80Arr2[1].b, C7566s80.b(iArr2[1], this.g));
        }
        if (!mapArr[2].isEmpty()) {
            mapArr[0].put(c7834t80Arr2[2].b, C7566s80.b(iArr2[2], this.g));
        }
        if (!mapArr[3].isEmpty()) {
            mapArr[1].put(c7834t80Arr2[3].b, C7566s80.b(iArr2[3], this.g));
        }
        int i8 = this.d;
        if (i8 == 4) {
            c1122Ku.g((short) size);
            c1122Ku.write(d0);
        } else if (i8 == 13) {
            c1122Ku.d(size);
            c1122Ku.write(E);
        } else if (i8 == 14) {
            c1122Ku.write(J);
            c1122Ku.d(size);
        }
        c1122Ku.g(this.g == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c1122Ku.Q = this.g;
        c1122Ku.g((short) 42);
        c1122Ku.d((int) 8);
        for (int i9 = 0; i9 < c7834t80Arr.length; i9++) {
            if (!mapArr[i9].isEmpty()) {
                c1122Ku.g((short) mapArr[i9].size());
                int size2 = (mapArr[i9].size() * 12) + iArr2[i9] + 2 + 4;
                for (Map.Entry entry2 : mapArr[i9].entrySet()) {
                    int i10 = ((C7834t80) Z[i9].get(entry2.getKey())).a;
                    C7566s80 c7566s81 = (C7566s80) entry2.getValue();
                    c7566s81.getClass();
                    int i11 = c7566s81.a;
                    int i12 = iArr[i11];
                    int i13 = c7566s81.b;
                    int i14 = i12 * i13;
                    c1122Ku.g((short) i10);
                    c1122Ku.g((short) i11);
                    c1122Ku.d(i13);
                    if (i14 > 4) {
                        c1122Ku.d(size2);
                        size2 += i14;
                    } else {
                        c1122Ku.write(c7566s81.d);
                        if (i14 < 4) {
                            while (i14 < 4) {
                                c1122Ku.c(0);
                                i14++;
                            }
                        }
                    }
                }
                if (i9 != 0 || mapArr[4].isEmpty()) {
                    c1122Ku.d((int) 0);
                } else {
                    c1122Ku.d(iArr2[4]);
                }
                Iterator it2 = mapArr[i9].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((C7566s80) ((Map.Entry) it2.next()).getValue()).d;
                    if (bArr.length > 4) {
                        c1122Ku.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.h) {
            c1122Ku.write(t());
        }
        if (this.d == 14 && size % 2 == 1) {
            c1122Ku.c(0);
        }
        c1122Ku.Q = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String strI = i("DateTimeOriginal");
        HashMap[] mapArr = this.e;
        if (strI != null && i("DateTime") == null) {
            mapArr[0].put("DateTime", C7566s80.a(strI));
        }
        if (i("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", C7566s80.b(0L, this.g));
        }
        if (i("ImageLength") == null) {
            mapArr[0].put("ImageLength", C7566s80.b(0L, this.g));
        }
        if (i("Orientation") == null) {
            mapArr[0].put("Orientation", C7566s80.b(0L, this.g));
        }
        if (i("LightSource") == null) {
            mapArr[1].put("LightSource", C7566s80.b(0L, this.g));
        }
    }

    public final String i(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C7566s80 c7566s80K = k(str);
        if (c7566s80K != null) {
            if (!a0.contains(str)) {
                return c7566s80K.i(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = c7566s80K.a;
                if (i != 5 && i != 10) {
                    return null;
                }
                C8102u80[] c8102u80Arr = (C8102u80[]) c7566s80K.j(this.g);
                if (c8102u80Arr == null || c8102u80Arr.length != 3) {
                    Arrays.toString(c8102u80Arr);
                    return null;
                }
                C8102u80 c8102u80 = c8102u80Arr[0];
                Integer numValueOf = Integer.valueOf((int) (c8102u80.a / c8102u80.b));
                C8102u80 c8102u81 = c8102u80Arr[1];
                Integer numValueOf2 = Integer.valueOf((int) (c8102u81.a / c8102u81.b));
                C8102u80 c8102u82 = c8102u80Arr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (c8102u82.a / c8102u82.b)));
            }
            try {
                return Double.toString(c7566s80K.g(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int j(int i, String str) {
        C7566s80 c7566s80K = k(str);
        if (c7566s80K == null) {
            return i;
        }
        try {
            return c7566s80K.h(this.g);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final C7566s80 k(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < U.length; i++) {
            C7566s80 c7566s80 = (C7566s80) this.e[i].get(str);
            if (c7566s80 != null) {
                return c7566s80;
            }
        }
        return null;
    }

    public final void l(C7298r80 c7298r80) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(new C7031q80(c7298r80));
            String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
            String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
            String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
            String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(strExtractMetadata6)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(strExtractMetadata7)) {
                strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                strExtractMetadata = null;
                strExtractMetadata2 = null;
                strExtractMetadata3 = null;
            }
            HashMap[] mapArr = this.e;
            if (strExtractMetadata != null) {
                mapArr[0].put("ImageWidth", C7566s80.e(Integer.parseInt(strExtractMetadata), this.g));
            }
            if (strExtractMetadata2 != null) {
                mapArr[0].put("ImageLength", C7566s80.e(Integer.parseInt(strExtractMetadata2), this.g));
            }
            if (strExtractMetadata3 != null) {
                int i2 = Integer.parseInt(strExtractMetadata3);
                if (i2 == 90) {
                    i = 6;
                } else if (i2 != 180) {
                    i = i2 != 270 ? 1 : 8;
                } else {
                    i = 3;
                }
                mapArr[0].put("Orientation", C7566s80.e(i, this.g));
            }
            if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                int i3 = Integer.parseInt(strExtractMetadata4);
                int i4 = Integer.parseInt(strExtractMetadata5);
                if (i4 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c7298r80.c(i3);
                byte[] bArr = new byte[6];
                if (c7298r80.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i5 = i3 + 6;
                int i6 = i4 - 6;
                if (!Arrays.equals(bArr, d0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i6];
                if (c7298r80.read(bArr2) != i6) {
                    throw new IOException("Can't read exif");
                }
                this.n = i5;
                C(0, bArr2);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fc A[LOOP:2: B:65:0x00f2->B:70:0x00fc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:99:0x009b A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void m(defpackage.C7298r80 r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8370v80.m(r80, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:104:0x0129  */
    /* JADX WARN: Code duplicated, block: B:107:0x012f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137 A[LOOP:2: B:105:0x012a->B:110:0x0137, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x0146  */
    /* JADX WARN: Code duplicated, block: B:121:0x014e A[LOOP:3: B:116:0x0141->B:121:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0157  */
    /* JADX WARN: Code duplicated, block: B:128:0x0161 A[LOOP:4: B:123:0x0152->B:128:0x0161, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0167 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:157:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x014c A[EDGE_INSN: B:158:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:0x014c A[EDGE_INSN: B:160:0x014c->B:120:0x014c BREAK  A[LOOP:3: B:116:0x0141->B:121:0x014e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0107  */
    /* JADX WARN: Code duplicated, block: B:87:0x0109  */
    public final int n(BufferedInputStream bufferedInputStream) throws Throwable {
        C7298r80 c7298r80;
        C7298r80 c7298r81;
        C7298r80 c7298r82;
        C7298r80 c7298r83;
        boolean z2;
        C7298r80 c7298r84;
        C7298r80 c7298r85;
        boolean z3;
        int i;
        byte[] bArr;
        boolean z4;
        int i2;
        byte[] bArr2;
        int i3;
        byte[] bArr3;
        boolean z5;
        C7298r80 c7298r86;
        short s2;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i4 = 0;
        while (true) {
            byte[] bArr5 = x;
            if (i4 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i4] != bArr5[i4]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i5 = 0; i5 < bytes.length; i5++) {
                    if (bArr4[i5] != bytes[i5]) {
                        try {
                            c7298r81 = new C7298r80(bArr4);
                            try {
                                long j2 = c7298r81.readInt();
                                byte[] bArr6 = new byte[4];
                                c7298r81.read(bArr6);
                                if (Arrays.equals(bArr6, y)) {
                                    if (j2 == 1) {
                                        j2 = c7298r81.readLong();
                                        j = 16;
                                        if (j2 < 16) {
                                        }
                                    } else {
                                        j = 8;
                                    }
                                    long j3 = 5000;
                                    if (j2 > j3) {
                                        j2 = j3;
                                    }
                                    long j4 = j2 - j;
                                    if (j4 >= 8) {
                                        byte[] bArr7 = new byte[4];
                                        boolean z6 = false;
                                        boolean z7 = false;
                                        for (long j5 = 0; j5 < j4 / 4 && c7298r81.read(bArr7) == 4; j5++) {
                                            if (j5 != 1) {
                                                if (Arrays.equals(bArr7, z)) {
                                                    z6 = true;
                                                } else if (Arrays.equals(bArr7, A)) {
                                                    z7 = true;
                                                }
                                                if (z6 && z7) {
                                                    c7298r81.close();
                                                    return 12;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                                if (c7298r81 != null) {
                                }
                                c7298r83 = new C7298r80(bArr4);
                                try {
                                    ByteOrder byteOrderB = B(c7298r83);
                                    this.g = byteOrderB;
                                    c7298r83.P = byteOrderB;
                                    s2 = c7298r83.readShort();
                                    if (s2 != 20306) {
                                        z2 = true;
                                    } else {
                                        z2 = true;
                                    }
                                    c7298r83.close();
                                } catch (Exception unused2) {
                                    if (c7298r83 != null) {
                                        c7298r83.close();
                                    }
                                    z2 = false;
                                } catch (Throwable th) {
                                    th = th;
                                    c7298r82 = c7298r83;
                                    if (c7298r82 != null) {
                                        c7298r82.close();
                                    }
                                    throw th;
                                }
                                if (z2) {
                                    return 7;
                                }
                                try {
                                    c7298r86 = new C7298r80(bArr4);
                                    try {
                                        ByteOrder byteOrderB2 = B(c7298r86);
                                        this.g = byteOrderB2;
                                        c7298r86.P = byteOrderB2;
                                        if (c7298r86.readShort() == 85) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        c7298r86.close();
                                    } catch (Exception unused3) {
                                        c7298r85 = c7298r86;
                                        if (c7298r85 != null) {
                                            c7298r85.close();
                                        }
                                        z3 = false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        c7298r84 = c7298r86;
                                        if (c7298r84 != null) {
                                            c7298r84.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception unused4) {
                                    c7298r85 = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    c7298r84 = null;
                                }
                                if (z3) {
                                    return 10;
                                }
                                i = 0;
                                while (true) {
                                    bArr = D;
                                    if (i < bArr.length) {
                                        z4 = true;
                                        break;
                                    }
                                    if (bArr4[i] != bArr[i]) {
                                        z4 = false;
                                        break;
                                    }
                                    i++;
                                }
                                if (z4) {
                                    return 13;
                                }
                                i2 = 0;
                                while (true) {
                                    bArr2 = H;
                                    if (i2 < bArr2.length) {
                                        i3 = 0;
                                        while (true) {
                                            bArr3 = I;
                                            if (i3 < bArr3.length) {
                                                z5 = true;
                                                break;
                                            }
                                            if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                                break;
                                            }
                                            i3++;
                                        }
                                        if (z5) {
                                            return 14;
                                        }
                                        return 0;
                                    }
                                    if (bArr4[i2] != bArr2[i2]) {
                                        break;
                                    }
                                    i2++;
                                }
                                z5 = false;
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            } catch (Throwable th4) {
                                th = th4;
                                c7298r80 = c7298r81;
                                if (c7298r80 != null) {
                                    c7298r80.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused5) {
                            c7298r81 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            c7298r80 = null;
                        }
                        c7298r81.close();
                        try {
                            c7298r83 = new C7298r80(bArr4);
                            ByteOrder byteOrderB3 = B(c7298r83);
                            this.g = byteOrderB3;
                            c7298r83.P = byteOrderB3;
                            s2 = c7298r83.readShort();
                            if (s2 != 20306 || s2 == 21330) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c7298r83.close();
                        } catch (Exception unused6) {
                            c7298r83 = null;
                        } catch (Throwable th6) {
                            th = th6;
                            c7298r82 = null;
                        }
                        if (z2) {
                            return 7;
                        }
                        c7298r86 = new C7298r80(bArr4);
                        ByteOrder byteOrderB4 = B(c7298r86);
                        this.g = byteOrderB4;
                        c7298r86.P = byteOrderB4;
                        if (c7298r86.readShort() == 85) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        c7298r86.close();
                        if (z3) {
                            return 10;
                        }
                        i = 0;
                        while (true) {
                            bArr = D;
                            if (i < bArr.length) {
                                z4 = true;
                                break;
                            }
                            if (bArr4[i] != bArr[i]) {
                                z4 = false;
                                break;
                            }
                            i++;
                        }
                        if (z4) {
                            return 13;
                        }
                        i2 = 0;
                        while (true) {
                            bArr2 = H;
                            if (i2 < bArr2.length) {
                                i3 = 0;
                                while (true) {
                                    bArr3 = I;
                                    if (i3 < bArr3.length) {
                                        z5 = true;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i3 + 4] != bArr3[i3]) {
                                        break;
                                        break;
                                    }
                                    i3++;
                                }
                                if (z5) {
                                    return 14;
                                }
                                return 0;
                            }
                            if (bArr4[i2] != bArr2[i2]) {
                                break;
                                break;
                            }
                            i2++;
                        }
                        z5 = false;
                        if (z5) {
                            return 14;
                        }
                        return 0;
                    }
                }
                return 9;
            }
            i4++;
        }
    }

    public final void o(C7298r80 c7298r80) throws Throwable {
        int i;
        int i2;
        r(c7298r80);
        HashMap[] mapArr = this.e;
        C7566s80 c7566s80 = (C7566s80) mapArr[1].get("MakerNote");
        if (c7566s80 != null) {
            C7298r80 c7298r81 = new C7298r80(c7566s80.d);
            c7298r81.P = this.g;
            byte[] bArr = B;
            byte[] bArr2 = new byte[bArr.length];
            c7298r81.readFully(bArr2);
            c7298r81.c(0L);
            byte[] bArr3 = C;
            byte[] bArr4 = new byte[bArr3.length];
            c7298r81.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c7298r81.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c7298r81.c(12L);
            }
            D(c7298r81, 6);
            C7566s80 c7566s81 = (C7566s80) mapArr[7].get("PreviewImageStart");
            C7566s80 c7566s82 = (C7566s80) mapArr[7].get("PreviewImageLength");
            if (c7566s81 != null && c7566s82 != null) {
                mapArr[5].put("JPEGInterchangeFormat", c7566s81);
                mapArr[5].put("JPEGInterchangeFormatLength", c7566s82);
            }
            C7566s80 c7566s83 = (C7566s80) mapArr[8].get("AspectFrame");
            if (c7566s83 != null) {
                int[] iArr = (int[]) c7566s83.j(this.g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                C7566s80 c7566s80E = C7566s80.e(i5, this.g);
                C7566s80 c7566s80E2 = C7566s80.e(i6, this.g);
                mapArr[0].put("ImageWidth", c7566s80E);
                mapArr[0].put("ImageLength", c7566s80E2);
            }
        }
    }

    public final void p(C7298r80 c7298r80) throws Throwable {
        if (s) {
            Objects.toString(c7298r80);
        }
        c7298r80.mark(0);
        c7298r80.P = ByteOrder.BIG_ENDIAN;
        byte[] bArr = D;
        c7298r80.skipBytes(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i = c7298r80.readInt();
                byte[] bArr2 = new byte[4];
                if (c7298r80.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i2 = length + 8;
                if (i2 == 16 && !Arrays.equals(bArr2, F)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, G)) {
                    return;
                }
                if (Arrays.equals(bArr2, E)) {
                    byte[] bArr3 = new byte[i];
                    if (c7298r80.read(bArr3) != i) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int i3 = c7298r80.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i3) {
                        this.n = i2;
                        C(0, bArr3);
                        M();
                        J(new C7298r80(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i3 + ", calculated CRC value: " + crc32.getValue());
                }
                int i4 = i + 4;
                c7298r80.skipBytes(i4);
                length = i2 + i4;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void q(C7298r80 c7298r80) throws Throwable {
        if (s) {
            Objects.toString(c7298r80);
        }
        c7298r80.mark(0);
        c7298r80.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c7298r80.read(bArr);
        c7298r80.read(bArr2);
        c7298r80.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        c7298r80.c(i);
        c7298r80.read(bArr4);
        m(new C7298r80(bArr4), i, 5);
        c7298r80.c(i3);
        c7298r80.P = ByteOrder.BIG_ENDIAN;
        int i4 = c7298r80.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = c7298r80.readUnsignedShort();
            int unsignedShort2 = c7298r80.readUnsignedShort();
            if (unsignedShort == T.a) {
                short s2 = c7298r80.readShort();
                short s3 = c7298r80.readShort();
                C7566s80 c7566s80E = C7566s80.e(s2, this.g);
                C7566s80 c7566s80E2 = C7566s80.e(s3, this.g);
                HashMap[] mapArr = this.e;
                mapArr[0].put("ImageLength", c7566s80E);
                mapArr[0].put("ImageWidth", c7566s80E2);
                return;
            }
            c7298r80.skipBytes(unsignedShort2);
        }
    }

    public final void r(C7298r80 c7298r80) throws Throwable {
        z(c7298r80, c7298r80.O.available());
        D(c7298r80, 0);
        L(c7298r80, 0);
        L(c7298r80, 5);
        L(c7298r80, 4);
        M();
        if (this.d == 8) {
            HashMap[] mapArr = this.e;
            C7566s80 c7566s80 = (C7566s80) mapArr[1].get("MakerNote");
            if (c7566s80 != null) {
                C7298r80 c7298r81 = new C7298r80(c7566s80.d);
                c7298r81.P = this.g;
                c7298r81.c(6L);
                D(c7298r81, 9);
                C7566s80 c7566s81 = (C7566s80) mapArr[9].get("ColorSpace");
                if (c7566s81 != null) {
                    mapArr[1].put("ColorSpace", c7566s81);
                }
            }
        }
    }

    public final void s(C7298r80 c7298r80) throws Throwable {
        if (s) {
            Objects.toString(c7298r80);
        }
        r(c7298r80);
        HashMap[] mapArr = this.e;
        C7566s80 c7566s80 = (C7566s80) mapArr[0].get("JpgFromRaw");
        if (c7566s80 != null) {
            m(new C7298r80(c7566s80.d), (int) c7566s80.c, 5);
        }
        C7566s80 c7566s81 = (C7566s80) mapArr[0].get("ISO");
        C7566s80 c7566s82 = (C7566s80) mapArr[1].get("PhotographicSensitivity");
        if (c7566s81 == null || c7566s82 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", c7566s81);
    }

    /* JADX WARN: Code duplicated, block: B:60:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[SYNTHETIC] */
    public final byte[] t() throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Throwable th2;
        InputStream inputStream = null;
        if (!this.h) {
            return null;
        }
        byte[] bArr = this.l;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        c(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception unused) {
                    fileDescriptor = null;
                } catch (Throwable th3) {
                    inputStream = fileInputStream;
                    th = th3;
                    fileDescriptor = null;
                    c(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    try {
                        Os.close(fileDescriptor);
                        throw th;
                    } catch (Exception unused2) {
                        throw th;
                    }
                }
                c(fileInputStream);
                if (fileDescriptor != null) {
                    try {
                        Os.close(fileDescriptor);
                    } catch (Exception unused3) {
                    }
                }
                return null;
            }
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorDup = Os.dup(this.b);
                try {
                    Os.lseek(fileDescriptorDup, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = new FileInputStream(fileDescriptorDup);
                } catch (Exception unused4) {
                    fileDescriptor = fileDescriptorDup;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileDescriptor = fileDescriptorDup;
                    th = th2;
                    c(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    Os.close(fileDescriptor);
                    throw th;
                }
            }
            try {
                if (fileInputStream.skip(this.j + this.n) != this.j + this.n) {
                    throw new IOException("Corrupted image");
                }
                byte[] bArr2 = new byte[this.k];
                if (fileInputStream.read(bArr2) != this.k) {
                    throw new IOException("Corrupted image");
                }
                this.l = bArr2;
                c(fileInputStream);
                if (fileDescriptor != null) {
                    try {
                        Os.close(fileDescriptor);
                    } catch (Exception unused5) {
                    }
                }
                return bArr2;
            } catch (Exception unused6) {
            } catch (Throwable th5) {
                th2 = th5;
                inputStream = fileInputStream;
                th = th2;
                c(inputStream);
                if (fileDescriptor == null) {
                    throw th;
                }
                Os.close(fileDescriptor);
                throw th;
            }
        } catch (Exception unused7) {
            fileInputStream = null;
            fileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            fileDescriptor = null;
        }
    }

    public final void u(C7298r80 c7298r80) throws Throwable {
        if (s) {
            Objects.toString(c7298r80);
        }
        c7298r80.mark(0);
        c7298r80.P = ByteOrder.LITTLE_ENDIAN;
        c7298r80.skipBytes(H.length);
        int i = c7298r80.readInt() + 8;
        int iSkipBytes = c7298r80.skipBytes(I.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c7298r80.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i2 = c7298r80.readInt();
                int i3 = iSkipBytes + 8;
                if (Arrays.equals(J, bArr)) {
                    byte[] bArr2 = new byte[i2];
                    if (c7298r80.read(bArr2) == i2) {
                        this.n = i3;
                        C(0, bArr2);
                        J(new C7298r80(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (i2 % 2 == 1) {
                    i2++;
                }
                int i4 = i3 + i2;
                if (i4 == i) {
                    return;
                }
                if (i4 > i) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int iSkipBytes2 = c7298r80.skipBytes(i2);
                if (iSkipBytes2 != i2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                iSkipBytes = i3 + iSkipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void w(C7298r80 c7298r80, HashMap map) throws Throwable {
        C7566s80 c7566s80 = (C7566s80) map.get("JPEGInterchangeFormat");
        C7566s80 c7566s81 = (C7566s80) map.get("JPEGInterchangeFormatLength");
        if (c7566s80 == null || c7566s81 == null) {
            return;
        }
        int iH = c7566s80.h(this.g);
        int iH2 = c7566s81.h(this.g);
        if (this.d == 7) {
            iH += this.o;
        }
        int iMin = Math.min(iH2, c7298r80.Q - iH);
        if (iH <= 0 || iMin <= 0) {
            return;
        }
        this.h = true;
        if (this.a == null && this.c == null && this.b == null) {
            byte[] bArr = new byte[iMin];
            c7298r80.skip(iH);
            c7298r80.read(bArr);
            this.l = bArr;
        }
        this.j = iH;
        this.k = iMin;
    }

    public final boolean x(HashMap map) {
        C7566s80 c7566s80 = (C7566s80) map.get("ImageLength");
        C7566s80 c7566s81 = (C7566s80) map.get("ImageWidth");
        if (c7566s80 == null || c7566s81 == null) {
            return false;
        }
        return c7566s80.h(this.g) <= 512 && c7566s81.h(this.g) <= 512;
    }

    public final void y(InputStream inputStream) throws Throwable {
        boolean z2 = s;
        for (int i = 0; i < U.length; i++) {
            try {
                this.e[i] = new HashMap();
            } catch (IOException unused) {
                a();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    A();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.d = n(bufferedInputStream);
        C7298r80 c7298r80 = new C7298r80(bufferedInputStream);
        switch (this.d) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                r(c7298r80);
                break;
            case 4:
                m(c7298r80, 0, 0);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 7:
                o(c7298r80);
                break;
            case 9:
                q(c7298r80);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 10:
                s(c7298r80);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 12:
                l(c7298r80);
                break;
            case TYPE_UINT32_VALUE:
                p(c7298r80);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                u(c7298r80);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
        }
        c7298r80.c(this.n);
        J(c7298r80);
        a();
        if (!z2) {
            return;
        }
        A();
    }

    public final void z(C7298r80 c7298r80, int i) throws IOException {
        ByteOrder byteOrderB = B(c7298r80);
        this.g = byteOrderB;
        c7298r80.P = byteOrderB;
        int unsignedShort = c7298r80.readUnsignedShort();
        int i2 = this.d;
        if (i2 != 7 && i2 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i3 = c7298r80.readInt();
        if (i3 < 8 || i3 >= i) {
            throw new IOException(AbstractC6494o8.j("Invalid first Ifd offset: ", i3));
        }
        int i4 = i3 - 8;
        if (i4 > 0 && c7298r80.skipBytes(i4) != i4) {
            throw new IOException(AbstractC6494o8.j("Couldn't jump to first Ifd: ", i4));
        }
    }

    public C8370v80(ByteArrayInputStream byteArrayInputStream) throws Throwable {
        C7834t80[][] c7834t80Arr = U;
        this.e = new HashMap[c7834t80Arr.length];
        this.f = new HashSet(c7834t80Arr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.c = null;
        this.b = null;
        y(byteArrayInputStream);
    }
}
