package defpackage;

/* JADX INFO: renamed from: q83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7034q83 extends W33 implements InterfaceC3003b53 {
    private static final C7034q83 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        C7034q83 c7034q83 = new C7034q83();
        zzb = c7034q83;
        W33.h(C7034q83.class, c7034q83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", JZ2.n, "zzf"});
        }
        if (i2 == 3) {
            return new C7034q83();
        }
        if (i2 == 4) {
            return new C7683sa3(23, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
