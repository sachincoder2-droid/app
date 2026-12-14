package defpackage;

/* JADX INFO: renamed from: sZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7678sZ2 extends W33 implements InterfaceC3003b53 {
    private static final C7678sZ2 zzb;
    private int zzd;
    private AZ2 zze;
    private boolean zzf;

    static {
        C7678sZ2 c7678sZ2 = new C7678sZ2();
        zzb = c7678sZ2;
        W33.h(C7678sZ2.class, c7678sZ2);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C7678sZ2();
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
