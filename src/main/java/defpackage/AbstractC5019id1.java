package defpackage;

import java.util.List;

/* JADX INFO: renamed from: id1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5019id1 {
    public static final List a = AbstractC6820pM.i(EnumC4751hd1.MIC, EnumC4751hd1.RECOGNITION);

    public static int a(String str) {
        if (AbstractC2894ag3.b(str, "recognition")) {
            return 360;
        }
        return AbstractC2894ag3.b(str, "unprocessed") ? 300 : 320;
    }

    public static C2449Xo b(String str) {
        int iA = a(str);
        return new C2449Xo(4, 150, 7, 0.4f, 3, 40, 300, Math.max(280, iA - 20), 20, Math.max(200, iA), 3, 0.5f, false, 30, 280, 100, 60, 40, 220, 6.0f, 0.5f, 1200L, 50L, 400, 1, 2, 600, 300, 30000, 2000, 50, 10);
    }

    public static int c(int i, float f, boolean z) {
        if (i < 0) {
            return -1;
        }
        return AbstractC9316yf3.i(i, 0, 999) + (Math.round(AbstractC9316yf3.h(f, 0.0f, 1.0f) * 100.0f) * 1000) + ((!z ? 1 : 0) * 1000000);
    }
}
