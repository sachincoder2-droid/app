package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class Vg3 {
    public static C6986pz0 a;

    public static final ZW1 a(InterfaceC2299Wc1 interfaceC2299Wc1) {
        Object objI = interfaceC2299Wc1.i();
        if (objI instanceof ZW1) {
            return (ZW1) objI;
        }
        return null;
    }

    public static final float b(ZW1 zw1) {
        if (zw1 != null) {
            return zw1.a;
        }
        return 0.0f;
    }

    public static final boolean c(HI0 hi0) {
        if (hi0.Q != null) {
            HI0 hi0S = hi0.s();
            if ((hi0S != null ? hi0S.Q : null) == null || hi0.l0.b) {
                return true;
            }
        }
        return false;
    }

    public static void d(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                throw new NullPointerException(AbstractC6494o8.j("at index ", i2));
            }
        }
    }
}
