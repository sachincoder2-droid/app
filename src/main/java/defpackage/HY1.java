package defpackage;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class HY1 {
    public static volatile boolean c;
    public static final HY1 a = new HY1();
    public static final C3208br2 b = new C3208br2(C0828Hy1.m0);
    public static final HashMap d = new HashMap();

    public static boolean a(MediaCodecInfo mediaCodecInfo) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isHardwareAccelerated();
        }
        String lowerCase = mediaCodecInfo.getName().toLowerCase(Locale.ROOT);
        return (AbstractC8011tn2.u(lowerCase, "omx.google.", false) || AbstractC8011tn2.u(lowerCase, "c2.android.", false)) ? false : true;
    }
}
