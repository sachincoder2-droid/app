package defpackage;

/* JADX INFO: renamed from: a83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2750a83 extends W33 implements InterfaceC3003b53 {
    private static final C2750a83 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        C2750a83 c2750a83 = new C2750a83();
        zzb = c2750a83;
        W33.h(C2750a83.class, c2750a83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", JZ2.j, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C2750a83();
        }
        if (i2 == 4) {
            return new C7683sa3(20, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
