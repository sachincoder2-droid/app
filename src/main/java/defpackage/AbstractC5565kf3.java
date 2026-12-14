package defpackage;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5565kf3 {
    public static C6986pz0 a;

    public static boolean a(String str) {
        int length;
        List listD0 = AbstractC5868ln2.d0(str, new char[]{':'}, 0, 6);
        if (listD0.size() == 4 && b(1, (String) listD0.get(0), 3) && b(6, (String) listD0.get(1), 20) && AbstractC2894ag3.b(listD0.get(2), "android") && 8 <= (length = ((String) listD0.get(3)).length()) && length < 65) {
            CharSequence charSequence = (CharSequence) listD0.get(3);
            for (int i = 0; i < charSequence.length(); i++) {
                char cCharAt = charSequence.charAt(i);
                if (('0' <= cCharAt && cCharAt < ':') || ('a' <= cCharAt && cCharAt < 'g')) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean b(int i, String str, int i2) {
        int length = str.length();
        if (i > length || length > i2) {
            return false;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if ('0' > cCharAt || cCharAt >= ':') {
                return false;
            }
        }
        return true;
    }

    public static String c(String str, String str2) {
        String strP0 = AbstractC5868ln2.p0(140, AbstractC6369nf3.f(str2));
        return strP0.length() == 0 ? "" : AbstractC1258Mc0.j("- ", str, ": ", strP0);
    }

    public static byte[] d(InterfaceC1446Nx0 interfaceC1446Nx0, Rect rect, int i, int i2) {
        if (interfaceC1446Nx0.h() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC1446Nx0.h());
        }
        LW1 lw1 = interfaceC1446Nx0.k()[0];
        LW1 lw2 = interfaceC1446Nx0.k()[1];
        LW1 lw3 = interfaceC1446Nx0.k()[2];
        ByteBuffer byteBufferA = lw1.A();
        ByteBuffer byteBufferA2 = lw2.A();
        ByteBuffer byteBufferA3 = lw3.A();
        byteBufferA.rewind();
        byteBufferA2.rewind();
        byteBufferA3.rewind();
        int iRemaining = byteBufferA.remaining();
        byte[] bArr = new byte[((interfaceC1446Nx0.a() * interfaceC1446Nx0.b()) / 2) + iRemaining];
        int iB = 0;
        for (int i3 = 0; i3 < interfaceC1446Nx0.a(); i3++) {
            byteBufferA.get(bArr, iB, interfaceC1446Nx0.b());
            iB += interfaceC1446Nx0.b();
            byteBufferA.position(Math.min(iRemaining, lw1.F() + (byteBufferA.position() - interfaceC1446Nx0.b())));
        }
        int iA = interfaceC1446Nx0.a() / 2;
        int iB2 = interfaceC1446Nx0.b() / 2;
        int iF = lw3.F();
        int iF2 = lw2.F();
        int iE = lw3.E();
        int iE2 = lw2.E();
        byte[] bArr2 = new byte[iF];
        byte[] bArr3 = new byte[iF2];
        for (int i4 = 0; i4 < iA; i4++) {
            byteBufferA3.get(bArr2, 0, Math.min(iF, byteBufferA3.remaining()));
            byteBufferA2.get(bArr3, 0, Math.min(iF2, byteBufferA2.remaining()));
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < iB2; i7++) {
                int i8 = iB + 1;
                bArr[iB] = bArr2[i5];
                iB += 2;
                bArr[i8] = bArr3[i6];
                i5 += iE;
                i6 += iE2;
            }
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, interfaceC1446Nx0.b(), interfaceC1446Nx0.a(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C8906x80[] c8906x80Arr = C6763p80.c;
        C6495o80 c6495o80 = new C6495o80(ByteOrder.BIG_ENDIAN);
        String strValueOf = String.valueOf(1);
        ArrayList arrayList = c6495o80.a;
        c6495o80.c("Orientation", strValueOf, arrayList);
        c6495o80.c("XResolution", "72/1", arrayList);
        c6495o80.c("YResolution", "72/1", arrayList);
        c6495o80.c("ResolutionUnit", String.valueOf(2), arrayList);
        c6495o80.c("YCbCrPositioning", String.valueOf(1), arrayList);
        c6495o80.c("Make", Build.MANUFACTURER, arrayList);
        c6495o80.c("Model", Build.MODEL, arrayList);
        if (interfaceC1446Nx0.p() != null) {
            interfaceC1446Nx0.p().a(c6495o80);
        }
        c6495o80.d(i2);
        c6495o80.c("ImageWidth", String.valueOf(interfaceC1446Nx0.b()), arrayList);
        c6495o80.c("ImageLength", String.valueOf(interfaceC1446Nx0.a()), arrayList);
        ArrayList list = Collections.list(new C6227n80(c6495o80));
        if (!((Map) list.get(1)).isEmpty()) {
            c6495o80.b("ExposureProgram", String.valueOf(0), list);
            c6495o80.b("ExifVersion", "0230", list);
            c6495o80.b("ComponentsConfiguration", "1,2,3,0", list);
            c6495o80.b("MeteringMode", String.valueOf(0), list);
            c6495o80.b("LightSource", String.valueOf(0), list);
            c6495o80.b("FlashpixVersion", "0100", list);
            c6495o80.b("FocalPlaneResolutionUnit", String.valueOf(2), list);
            c6495o80.b("FileSource", String.valueOf(3), list);
            c6495o80.b("SceneType", String.valueOf(1), list);
            c6495o80.b("CustomRendered", String.valueOf(0), list);
            c6495o80.b("SceneCaptureType", String.valueOf(0), list);
            c6495o80.b("Contrast", String.valueOf(0), list);
            c6495o80.b("Saturation", String.valueOf(0), list);
            c6495o80.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            c6495o80.b("GPSVersionID", "2300", list);
            c6495o80.b("GPSSpeedRef", "K", list);
            c6495o80.b("GPSTrackRef", "T", list);
            c6495o80.b("GPSImgDirectionRef", "T", list);
            c6495o80.b("GPSDestBearingRef", "T", list);
            c6495o80.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, interfaceC1446Nx0.b(), interfaceC1446Nx0.a()) : rect, i, new C8638w80(byteArrayOutputStream, new C6763p80(c6495o80.b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new C5914lz0("YuvImage failed to encode jpeg.");
    }
}
