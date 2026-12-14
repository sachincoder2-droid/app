package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D93 extends W33 implements InterfaceC3003b53 {
    private static final D93 zzb;
    private int zzd;
    private InterfaceC5138j43 zze = C7822t53.R;
    private I93 zzf;
    private C73 zzg;

    static {
        D93 d93 = new D93();
        zzb = d93;
        W33.h(D93.class, d93);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", C4470ga3.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new D93();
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
