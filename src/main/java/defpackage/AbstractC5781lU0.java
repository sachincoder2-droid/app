package defpackage;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;

/* JADX INFO: renamed from: lU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5781lU0 {
    public static final C8352v42 a = new C8352v42("MagnifierPositionInRoot");

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static InterfaceC3170bi1 b(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC4116fF1 interfaceC4116fF1) {
        return a() ? new MagnifierElement(interfaceC0139Bi0, null, interfaceC0139Bi1, Float.NaN, true, 9205357640488583168L, Float.NaN, Float.NaN, true, interfaceC4116fF1) : C2527Yh1.b;
    }
}
