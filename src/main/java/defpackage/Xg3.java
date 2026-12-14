package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Xg3 extends W33 implements InterfaceC3003b53 {
    private static final Xg3 zzb;

    static {
        Xg3 xg3 = new Xg3();
        zzb = xg3;
        W33.h(Xg3.class, xg3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new Xg3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
