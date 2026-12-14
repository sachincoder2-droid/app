package defpackage;

/* JADX INFO: renamed from: rn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7475rn2 extends AbstractC7208qn2 {
    public static Double i(String str) {
        try {
            if (RZ1.a.e(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
