package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class K83 extends W33 implements InterfaceC3003b53 {
    private static final K83 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        K83 k83 = new K83();
        zzb = k83;
        W33.h(K83.class, k83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new K83();
        }
        if (i2 == 4) {
            return new C7683sa3(25, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
