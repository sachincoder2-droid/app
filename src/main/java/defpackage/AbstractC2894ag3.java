package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ag3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2894ag3 {
    public static C6986pz0 a;

    public static boolean a(Double d, double d2) {
        return d != null && d.doubleValue() == d2;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static int c(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static List d(EnumC2778aF1 enumC2778aF1) {
        int iOrdinal = enumC2778aF1.ordinal();
        if (iOrdinal == 0) {
            return AbstractC6820pM.i(new C9513zP1(enumC2778aF1, 1, "Hand the video to Instagram's reel editor (it opens with the video already loaded)"), new C9513zP1(enumC2778aF1, 2, "In Instagram's reel editor press 'Next' at the bottom right; add no music, text or stickers"), new C9513zP1(enumC2778aF1, 3, "On Instagram's 'New reel' screen tap 'Write a caption and add hashtags…' and type the caption exactly"), new C9513zP1(enumC2778aF1, 4, "Press Instagram's 'Share' button at the bottom right ONCE"), new C9513zP1(enumC2778aF1, 5, "Check that Instagram is uploading or showing the new reel"));
        }
        if (iOrdinal == 1) {
            return AbstractC6820pM.i(new C9513zP1(enumC2778aF1, 1, "Hand the video to Facebook's reel composer (it opens with the video already loaded)"), new C9513zP1(enumC2778aF1, 2, "In Facebook's reel composer press 'Next' until the screen with the description field shows; add no music, text, effects or stickers"), new C9513zP1(enumC2778aF1, 3, "In Facebook's reel composer tap the description field ('Describe your reel…') and type the caption exactly"), new C9513zP1(enumC2778aF1, 4, "Press Facebook's publish button ('Share now', 'Share' or 'Post') ONCE; never a 'Share to …' switch, Boost or Accounts Center"), new C9513zP1(enumC2778aF1, 5, "Check that Facebook is uploading or showing the new reel"));
        }
        throw new C6288nN();
    }

    public static void e(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
    }

    public static void f(Context context, C7131qW2 c7131qW2, C7520rz c7520rz) throws C0830Hz {
        Integer numC;
        if (c7520rz != null) {
            try {
                numC = c7520rz.c();
                if (numC == null) {
                    return;
                }
            } catch (IllegalStateException unused) {
                return;
            }
        } else {
            numC = null;
        }
        String str = Build.DEVICE;
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (c7520rz == null || numC.intValue() == 1)) {
                Iterator it = C7520rz.c.b(c7131qW2.m()).iterator();
                if (!it.hasNext()) {
                    throw new IllegalArgumentException("No available camera can be found");
                }
            }
            if (packageManager.hasSystemFeature("android.hardware.camera.front")) {
                if (c7520rz == null || numC.intValue() == 0) {
                    Iterator it2 = C7520rz.b.b(c7131qW2.m()).iterator();
                    if (!it2.hasNext()) {
                        throw new IllegalArgumentException("No available camera can be found");
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            c7131qW2.m().toString();
            throw new C0830Hz("Expected camera missing from device.", e);
        }
    }
}
