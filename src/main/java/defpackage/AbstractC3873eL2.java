package defpackage;

import android.util.Range;
import android.util.Rational;
import androidx.security.crypto.MasterKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: eL2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3873eL2 {
    public static final HashMap a;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        C0986Jm c0986Jm = C0986Jm.d;
        map2.put(1, c0986Jm);
        C0986Jm c0986Jm2 = C0986Jm.f;
        map2.put(2, c0986Jm2);
        C0986Jm c0986Jm3 = C0986Jm.g;
        map2.put(4096, c0986Jm3);
        map2.put(8192, c0986Jm3);
        HashMap map3 = new HashMap();
        map3.put(1, c0986Jm);
        map3.put(2, c0986Jm2);
        map3.put(4096, c0986Jm3);
        map3.put(8192, c0986Jm3);
        HashMap map4 = new HashMap();
        map4.put(1, c0986Jm);
        map4.put(4, c0986Jm2);
        map4.put(4096, c0986Jm3);
        map4.put(16384, c0986Jm3);
        map4.put(2, c0986Jm);
        map4.put(8, c0986Jm2);
        map4.put(8192, c0986Jm3);
        map4.put(32768, c0986Jm3);
        HashMap map5 = new HashMap();
        map5.put(Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE), c0986Jm2);
        map5.put(512, C0986Jm.e);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    public static C0986Jm a(int i, String str) {
        C0986Jm c0986Jm;
        Map map = (Map) a.get(str);
        if (map != null && (c0986Jm = (C0986Jm) map.get(Integer.valueOf(i))) != null) {
            return c0986Jm;
        }
        String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i));
        return C0986Jm.d;
    }

    public static C1090Km b(C2645Zl c2645Zl, W30 w30, C1297Mm c1297Mm) {
        C0878Il c0878Il;
        Re3.f("Dynamic range must be a fully specified dynamic range [provided dynamic range: " + w30 + "]", w30.b());
        int i = c2645Zl.c;
        String str = "video/avc";
        String str2 = i != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
        int i2 = w30.a;
        if (c1297Mm == null) {
            c0878Il = null;
        } else {
            Set setEmptySet = (Set) Z30.b.get(Integer.valueOf(i2));
            if (setEmptySet == null) {
                setEmptySet = Collections.emptySet();
            }
            Set setEmptySet2 = (Set) Z30.a.get(Integer.valueOf(w30.b));
            if (setEmptySet2 == null) {
                setEmptySet2 = Collections.emptySet();
            }
            Iterator it = c1297Mm.d.iterator();
            while (true) {
                if (it.hasNext()) {
                    c0878Il = (C0878Il) it.next();
                    if (setEmptySet.contains(Integer.valueOf(c0878Il.j)) && setEmptySet2.contains(Integer.valueOf(c0878Il.h))) {
                        String str3 = c0878Il.b;
                        if (!str2.equals(str3)) {
                            if (i == -1) {
                                w30.toString();
                            }
                        }
                        str2 = str3;
                    }
                } else {
                    c0878Il = null;
                }
            }
        }
        if (c0878Il == null) {
            if (i == -1) {
                if (i2 != 1) {
                    if (i2 == 3 || i2 == 4 || i2 == 5) {
                        str = "video/hevc";
                    } else {
                        if (i2 != 6) {
                            throw new UnsupportedOperationException("Unsupported dynamic range: " + w30 + "\nNo supported default mime type available.");
                        }
                        str = "video/dolby-vision";
                    }
                }
                str2 = str;
            }
            if (c1297Mm == null) {
                w30.toString();
            } else {
                w30.toString();
            }
        }
        if (str2 != null) {
            return new C1090Km(str2, -1, c0878Il != null ? c0878Il : null);
        }
        throw new NullPointerException("Null mimeType");
    }

    public static int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Range range) {
        Rational rational = new Rational(i2, i3);
        Rational rational2 = new Rational(i4, i5);
        Rational rational3 = new Rational(i6, i7);
        Rational rational4 = new Rational(i8, i9);
        int iDoubleValue = (int) (rational4.doubleValue() * rational3.doubleValue() * rational2.doubleValue() * rational.doubleValue() * ((double) i));
        if (AbstractC5045ii3.a(3, "VideoConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(iDoubleValue));
        }
        if (C1194Lm.f.equals(range)) {
            return iDoubleValue;
        }
        Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
        int iIntValue = num.intValue();
        if (AbstractC5045ii3.a(3, "VideoConfigUtil")) {
            String.format("\nClamped to range %s -> %dbps", range, num);
        }
        return iIntValue;
    }
}
