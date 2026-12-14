package defpackage;

import androidx.security.crypto.MasterKey;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: p80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6763p80 {
    public static final C8906x80[] c;
    public static final C8906x80[][] d;
    public static final HashSet e;
    public final List a;
    public final ByteOrder b;

    static {
        C8906x80[] c8906x80Arr = {new C8906x80(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ImageWidth"), new C8906x80(257, 3, 4, "ImageLength"), new C8906x80("Make", 271, 2), new C8906x80("Model", 272, 2), new C8906x80("Orientation", 274, 3), new C8906x80("XResolution", 282, 5), new C8906x80("YResolution", 283, 5), new C8906x80("ResolutionUnit", 296, 3), new C8906x80("Software", 305, 2), new C8906x80("DateTime", 306, 2), new C8906x80("YCbCrPositioning", 531, 3), new C8906x80("SubIFDPointer", 330, 4), new C8906x80("ExifIFDPointer", 34665, 4), new C8906x80("GPSInfoIFDPointer", 34853, 4)};
        C8906x80[] c8906x80Arr2 = {new C8906x80("ExposureTime", 33434, 5), new C8906x80("FNumber", 33437, 5), new C8906x80("ExposureProgram", 34850, 3), new C8906x80("PhotographicSensitivity", 34855, 3), new C8906x80("SensitivityType", 34864, 3), new C8906x80("ExifVersion", 36864, 2), new C8906x80("DateTimeOriginal", 36867, 2), new C8906x80("DateTimeDigitized", 36868, 2), new C8906x80("ComponentsConfiguration", 37121, 7), new C8906x80("ShutterSpeedValue", 37377, 10), new C8906x80("ApertureValue", 37378, 5), new C8906x80("BrightnessValue", 37379, 10), new C8906x80("ExposureBiasValue", 37380, 10), new C8906x80("MaxApertureValue", 37381, 5), new C8906x80("MeteringMode", 37383, 3), new C8906x80("LightSource", 37384, 3), new C8906x80("Flash", 37385, 3), new C8906x80("FocalLength", 37386, 5), new C8906x80("SubSecTime", 37520, 2), new C8906x80("SubSecTimeOriginal", 37521, 2), new C8906x80("SubSecTimeDigitized", 37522, 2), new C8906x80("FlashpixVersion", 40960, 7), new C8906x80("ColorSpace", 40961, 3), new C8906x80(40962, 3, 4, "PixelXDimension"), new C8906x80(40963, 3, 4, "PixelYDimension"), new C8906x80("InteroperabilityIFDPointer", 40965, 4), new C8906x80("FocalPlaneResolutionUnit", 41488, 3), new C8906x80("SensingMethod", 41495, 3), new C8906x80("FileSource", 41728, 7), new C8906x80("SceneType", 41729, 7), new C8906x80("CustomRendered", 41985, 3), new C8906x80("ExposureMode", 41986, 3), new C8906x80("WhiteBalance", 41987, 3), new C8906x80("SceneCaptureType", 41990, 3), new C8906x80("Contrast", 41992, 3), new C8906x80("Saturation", 41993, 3), new C8906x80("Sharpness", 41994, 3)};
        C8906x80[] c8906x80Arr3 = {new C8906x80("GPSVersionID", 0, 1), new C8906x80("GPSLatitudeRef", 1, 2), new C8906x80(2, 5, 10, "GPSLatitude"), new C8906x80("GPSLongitudeRef", 3, 2), new C8906x80(4, 5, 10, "GPSLongitude"), new C8906x80("GPSAltitudeRef", 5, 1), new C8906x80("GPSAltitude", 6, 5), new C8906x80("GPSTimeStamp", 7, 5), new C8906x80("GPSSpeedRef", 12, 2), new C8906x80("GPSTrackRef", 14, 2), new C8906x80("GPSImgDirectionRef", 16, 2), new C8906x80("GPSDestBearingRef", 23, 2), new C8906x80("GPSDestDistanceRef", 25, 2)};
        c = new C8906x80[]{new C8906x80("SubIFDPointer", 330, 4), new C8906x80("ExifIFDPointer", 34665, 4), new C8906x80("GPSInfoIFDPointer", 34853, 4), new C8906x80("InteroperabilityIFDPointer", 40965, 4)};
        d = new C8906x80[][]{c8906x80Arr, c8906x80Arr2, c8906x80Arr3, new C8906x80[]{new C8906x80("InteroperabilityIndex", 1, 2)}};
        e = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public C6763p80(ByteOrder byteOrder, ArrayList arrayList) {
        Re3.f("Malformed attributes list. Number of IFDs mismatch.", arrayList.size() == 4);
        this.b = byteOrder;
        this.a = arrayList;
    }

    public final Map a(int i) {
        Re3.d(i, 0, 4, AbstractC1329Mu.g("Invalid IFD index: ", i, ". Index should be between [0, EXIF_TAGS.length] "));
        return (Map) this.a.get(i);
    }
}
