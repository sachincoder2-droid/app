package defpackage;

/* JADX INFO: renamed from: i93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4897i93 extends W33 implements InterfaceC3003b53 {
    private static final C4897i93 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        C4897i93 c4897i93 = new C4897i93();
        zzb = c4897i93;
        W33.h(C4897i93.class, c4897i93);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", JZ2.x, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C4897i93();
        }
        if (i2 == 4) {
            return new C7683sa3(28, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
