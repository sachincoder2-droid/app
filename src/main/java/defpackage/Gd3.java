package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Gd3 extends W33 implements InterfaceC3003b53 {
    private static final Gd3 zzb;
    private int zzd = 0;
    private Object zze;

    static {
        Gd3 gd3 = new Gd3();
        zzb = gd3;
        W33.h(Gd3.class, gd3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", Xg3.class, ej3.class, C9063xi3.class});
        }
        if (i2 == 3) {
            return new Gd3();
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
