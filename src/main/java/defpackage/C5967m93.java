package defpackage;

/* JADX INFO: renamed from: m93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5967m93 extends W33 implements InterfaceC3003b53 {
    private static final C5967m93 zzb;
    private int zzd;
    private int zze;

    static {
        C5967m93 c5967m93 = new C5967m93();
        zzb = c5967m93;
        W33.h(C5967m93.class, c5967m93);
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
            return new C5967m93();
        }
        if (i2 == 4) {
            return new C7683sa3(29, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
