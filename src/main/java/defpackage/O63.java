package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class O63 {
    public static final Object a = new Object();
    public static volatile long b;

    public static final void a(C8263uj2 c8263uj2) {
        int i = c8263uj2.R;
        int[] iArr = c8263uj2.P;
        Object[] objArr = c8263uj2.Q;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        c8263uj2.O = false;
        c8263uj2.R = i2;
    }

    public static void b(C2919am1 c2919am1, String str, InterfaceC0763Hi0 interfaceC0763Hi0) {
        C8542vm1 c8542vm1 = c2919am1.g;
        c8542vm1.getClass();
        YP yp = new YP((ZP) c8542vm1.b(AbstractC4887i73.d(ZP.class)), interfaceC0763Hi0);
        yp.i(str);
        yp.Y = null;
        yp.Z = null;
        yp.a0 = null;
        yp.b0 = null;
        c2919am1.i.add(yp);
    }
}
