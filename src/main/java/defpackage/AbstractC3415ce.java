package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: renamed from: ce, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3415ce {
    public static final CM a(Bitmap bitmap) {
        CM cmB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        if (colorSpace != null && (cmB = FM.b(colorSpace)) != null) {
            return cmB;
        }
        float[] fArr = GM.a;
        return GM.c;
    }

    public static final Bitmap b(int i, int i2, int i3, boolean z, CM cm) {
        return Bitmap.createBitmap((DisplayMetrics) null, i, i2, AbstractC3934ea3.e(i3), z, FM.a(cm));
    }
}
