package defpackage;

import android.location.Location;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: k80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5423k80 {
    public static final C9565zc b = new C9565zc(2);
    public static final C9565zc c = new C9565zc(3);
    public static final C9565zc d = new C9565zc(4);
    public static final List e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    public static final List f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");
    public final C8370v80 a;

    public C5423k80(C8370v80 c8370v80) {
        this.a = c8370v80;
    }

    public final void a(C5423k80 c5423k80) {
        ArrayList<String> arrayList = new ArrayList(e);
        arrayList.removeAll(f);
        for (String str : arrayList) {
            String strI = this.a.i(str);
            C8370v80 c8370v80 = c5423k80.a;
            String strI2 = c8370v80.i(str);
            if (strI != null && !strI.equals(strI2)) {
                c8370v80.I(str, strI);
            }
        }
    }

    public final int b() {
        switch (this.a.j(0, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public final void c(int i) {
        int i2 = i % 90;
        C8370v80 c8370v80 = this.a;
        if (i2 != 0) {
            Locale locale = Locale.US;
            c8370v80.I("Orientation", String.valueOf(0));
            return;
        }
        int i3 = i % 360;
        int iJ = c8370v80.j(0, "Orientation");
        while (i3 < 0) {
            i3 += 90;
            switch (iJ) {
                case 2:
                    iJ = 5;
                    break;
                case 3:
                case 8:
                    iJ = 6;
                    break;
                case 4:
                    iJ = 7;
                    break;
                case 5:
                    iJ = 4;
                    break;
                case 6:
                    iJ = 1;
                    break;
                case 7:
                    iJ = 2;
                    break;
                default:
                    iJ = 8;
                    break;
            }
        }
        while (i3 > 0) {
            i3 -= 90;
            switch (iJ) {
                case 2:
                    iJ = 7;
                    break;
                case 3:
                    iJ = 8;
                    break;
                case 4:
                    iJ = 5;
                    break;
                case 5:
                    iJ = 2;
                    break;
                case 6:
                    iJ = 3;
                    break;
                case 7:
                    iJ = 4;
                    break;
                case 8:
                    iJ = 1;
                    break;
                default:
                    iJ = 6;
                    break;
            }
        }
        c8370v80.I("Orientation", String.valueOf(iJ));
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0116 A[Catch: all -> 0x0126, Exception -> 0x0129, TryCatch #18 {Exception -> 0x0129, all -> 0x0126, blocks: (B:73:0x0112, B:75:0x0116, B:82:0x0134, B:81:0x012c), top: B:128:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x012c A[Catch: all -> 0x0126, Exception -> 0x0129, TryCatch #18 {Exception -> 0x0129, all -> 0x0126, blocks: (B:73:0x0112, B:75:0x0116, B:82:0x0134, B:81:0x012c), top: B:128:0x0112 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x016e  */
    public final void d() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        FileInputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        Object obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C9565zc c9565zc = d;
        String strE = NK.e(jCurrentTimeMillis, (SimpleDateFormat) c9565zc.get());
        C8370v80 c8370v80 = this.a;
        c8370v80.I("DateTime", strE);
        try {
            c8370v80.I("SubSecTime", Long.toString(jCurrentTimeMillis - ((SimpleDateFormat) c9565zc.get()).parse(strE).getTime()));
        } catch (ParseException unused) {
        }
        int i = c8370v80.d;
        if (i != 4 && i != 13 && i != 14) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG, PNG, or WebP formats.");
        }
        if (c8370v80.b == null && c8370v80.a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        int i2 = c8370v80.m;
        Closeable closeable = null;
        c8370v80.l = (i2 == 6 || i2 == 7) ? c8370v80.t() : null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (c8370v80.a != null) {
                fileInputStream = new FileInputStream(c8370v80.a);
            } else {
                Os.lseek(c8370v80.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(c8370v80.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    C8370v80.f(fileInputStream, fileOutputStream);
                    C8370v80.c(fileInputStream);
                    C8370v80.c(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (c8370v80.a != null) {
                                        fileOutputStream2 = new FileOutputStream(c8370v80.a);
                                    } else {
                                        Os.lseek(c8370v80.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(c8370v80.b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                            try {
                                                int i3 = c8370v80.d;
                                                if (i3 == 4) {
                                                    c8370v80.F(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 13) {
                                                    c8370v80.G(bufferedInputStream, bufferedOutputStream);
                                                } else if (i3 == 14) {
                                                    c8370v80.H(bufferedInputStream, bufferedOutputStream);
                                                }
                                                C8370v80.c(bufferedInputStream);
                                                C8370v80.c(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                c8370v80.l = null;
                                            } catch (Exception e2) {
                                                e = e2;
                                                closeable = fileInputStream3;
                                                try {
                                                    try {
                                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                        try {
                                                            if (c8370v80.a == null) {
                                                                Os.lseek(c8370v80.b, 0L, OsConstants.SEEK_SET);
                                                                fileOutputStream3 = new FileOutputStream(c8370v80.b);
                                                            } else {
                                                                fileOutputStream3 = new FileOutputStream(c8370v80.a);
                                                            }
                                                            fileOutputStream2 = fileOutputStream3;
                                                            C8370v80.f(fileInputStream2, fileOutputStream2);
                                                            C8370v80.c(fileInputStream2);
                                                            C8370v80.c(fileOutputStream2);
                                                            throw new IOException("Failed to save new file", e);
                                                        } catch (Exception e3) {
                                                            e = e3;
                                                            closeable = fileInputStream2;
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            closeable = fileInputStream2;
                                                            C8370v80.c(closeable);
                                                            C8370v80.c(fileOutputStream2);
                                                            throw th;
                                                        }
                                                    } catch (Exception e4) {
                                                        e = e4;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            closeable = bufferedInputStream;
                                            C8370v80.c(closeable);
                                            C8370v80.c(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        obj = null;
                                        closeable = fileInputStream3;
                                        fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                        if (c8370v80.a == null) {
                                            Os.lseek(c8370v80.b, 0L, OsConstants.SEEK_SET);
                                            fileOutputStream3 = new FileOutputStream(c8370v80.b);
                                        } else {
                                            fileOutputStream3 = new FileOutputStream(c8370v80.a);
                                        }
                                        fileOutputStream2 = fileOutputStream3;
                                        C8370v80.f(fileInputStream2, fileOutputStream2);
                                        C8370v80.c(fileInputStream2);
                                        C8370v80.c(fileOutputStream2);
                                        throw new IOException("Failed to save new file", e);
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    fileOutputStream2 = null;
                                    obj = null;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                C8370v80.c(closeable);
                                C8370v80.c(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e8) {
                            e = e8;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e9) {
                    e = e9;
                    closeable = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        C8370v80.c(closeable);
                        C8370v80.c(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    closeable = fileInputStream;
                    C8370v80.c(closeable);
                    C8370v80.c(fileOutputStream);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0190  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [long] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r15v9, types: [android.location.Location] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final String toString() {
        double[] dArr;
        double d2;
        double dG;
        long time;
        ?? r5;
        ?? r10;
        long time2;
        ?? r12;
        byte b2;
        long time3;
        Locale locale = Locale.ENGLISH;
        C8370v80 c8370v80 = this.a;
        Integer numValueOf = Integer.valueOf(c8370v80.j(0, "ImageWidth"));
        Integer numValueOf2 = Integer.valueOf(c8370v80.j(0, "ImageLength"));
        Integer numValueOf3 = Integer.valueOf(b());
        int iJ = c8370v80.j(0, "Orientation");
        ?? ValueOf = Boolean.valueOf(iJ == 4 || iJ == 5 || iJ == 7);
        Boolean boolValueOf = Boolean.valueOf(c8370v80.j(0, "Orientation") == 2);
        String strI = c8370v80.i("GPSProcessingMethod");
        String strI2 = c8370v80.i("GPSLatitude");
        String strI3 = c8370v80.i("GPSLatitudeRef");
        String strI4 = c8370v80.i("GPSLongitude");
        String strI5 = c8370v80.i("GPSLongitudeRef");
        if (strI2 == null || strI3 == null || strI4 == null || strI5 == null) {
            dArr = null;
        } else {
            try {
                dArr = new double[]{C8370v80.d(strI2, strI3), C8370v80.d(strI4, strI5)};
            } catch (IllegalArgumentException unused) {
                dArr = null;
            }
        }
        C7566s80 c7566s80K = c8370v80.k("GPSAltitude");
        double dG2 = -1.0d;
        if (c7566s80K != null) {
            try {
                dG2 = c7566s80K.g(c8370v80.g);
            } catch (NumberFormatException unused2) {
            }
        }
        int iJ2 = c8370v80.j(-1, "GPSAltitudeRef");
        if (dG2 < 0.0d || iJ2 < 0) {
            d2 = 0.0d;
        } else {
            d2 = dG2 * ((double) (iJ2 == 1 ? -1 : 1));
        }
        C7566s80 c7566s80K2 = c8370v80.k("GPSSpeed");
        if (c7566s80K2 == null) {
            dG = 0.0d;
        } else {
            try {
                dG = c7566s80K2.g(c8370v80.g);
            } catch (NumberFormatException unused3) {
                dG = 0.0d;
            }
        }
        String strI6 = c8370v80.i("GPSSpeedRef");
        if (strI6 == null) {
            strI6 = "K";
        }
        String strI7 = c8370v80.i("GPSDateStamp");
        String strI8 = c8370v80.i("GPSTimeStamp");
        C9565zc c9565zc = d;
        long j = -1;
        if (strI7 == null && strI8 == null) {
            r5 = ValueOf;
            r10 = -1;
        } else {
            try {
                if (strI8 == null) {
                    time2 = ((SimpleDateFormat) b.get()).parse(strI7).getTime();
                } else if (strI7 == null) {
                    time2 = ((SimpleDateFormat) c.get()).parse(strI8).getTime();
                } else {
                    String strG = NK.g(strI7, " ", strI8);
                    if (strG == null) {
                        time = -1;
                    } else {
                        try {
                            time = ((SimpleDateFormat) c9565zc.get()).parse(strG).getTime();
                        } catch (ParseException unused4) {
                            time = -1;
                        }
                    }
                    r5 = ValueOf;
                    r10 = time;
                }
                r5 = ValueOf;
                ValueOf = time2;
                r10 = ValueOf;
            } catch (ParseException unused5) {
                r5 = ValueOf;
                r10 = -1;
            }
        }
        if (dArr == null) {
            r12 = 0;
        } else {
            if (strI == null) {
                strI = "k80";
            }
            ?? location = new Location(strI);
            location.setLatitude(dArr[0]);
            location.setLongitude(dArr[1]);
            if (d2 != 0.0d) {
                location.setAltitude(d2);
            }
            if (dG != 0.0d) {
                int iHashCode = strI6.hashCode();
                if (iHashCode != 75) {
                    if (iHashCode != 77) {
                        if (iHashCode == 78 && strI6.equals("N")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                    } else if (strI6.equals("M")) {
                        b2 = 0;
                    } else {
                        b2 = -1;
                    }
                } else if (strI6.equals("K")) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
                if (b2 != 0) {
                    dG *= b2 != 1 ? 0.621371d : 1.15078d;
                }
                location.setSpeed((float) (dG / 2.23694d));
            }
            if (r10 != -1) {
                location.setTime(r10);
            }
            r12 = location;
        }
        String strI9 = c8370v80.i("DateTimeOriginal");
        if (strI9 == null) {
            time3 = -1;
        } else {
            try {
                time3 = ((SimpleDateFormat) c9565zc.get()).parse(strI9).getTime();
            } catch (ParseException unused6) {
                time3 = -1;
            }
        }
        if (time3 != -1) {
            String strI10 = c8370v80.i("SubSecTimeOriginal");
            if (strI10 != null) {
                try {
                    long j2 = Long.parseLong(strI10);
                    while (j2 > 1000) {
                        j2 /= 10;
                    }
                    time3 += j2;
                } catch (NumberFormatException unused7) {
                }
            }
            j = time3;
        }
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", numValueOf, numValueOf2, numValueOf3, r5, boolValueOf, r12, Long.valueOf(j), c8370v80.i("ImageDescription"));
    }
}
