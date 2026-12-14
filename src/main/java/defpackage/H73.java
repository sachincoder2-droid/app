package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class H73 extends W33 implements InterfaceC3003b53 {
    private static final H73 zzb;
    private int zzd;
    private int zze = -1;

    static {
        H73 h73 = new H73();
        zzb = h73;
        W33.h(H73.class, h73);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new H73();
        }
        if (i2 == 4) {
            return new C7683sa3(17, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
