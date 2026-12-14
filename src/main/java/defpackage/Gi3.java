package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Gi3 extends W33 implements InterfaceC3003b53 {
    private static final Gi3 zzb;
    private int zzd;
    private C7678sZ2 zze;

    static {
        Gi3 gi3 = new Gi3();
        zzb = gi3;
        W33.h(Gi3.class, gi3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new Gi3();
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
