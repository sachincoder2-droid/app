package defpackage;

/* JADX INFO: renamed from: x73, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8904x73 extends W33 implements InterfaceC3003b53 {
    private static final C8904x73 zzb;
    private int zzd;
    private int zze;
    private C4470ga3 zzf;
    private C9182y93 zzg;
    private D93 zzh;

    static {
        C8904x73 c8904x73 = new C8904x73();
        zzb = c8904x73;
        W33.h(C8904x73.class, c8904x73);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzd", "zze", JZ2.r, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C8904x73();
        }
        if (i2 == 4) {
            return new C7683sa3(15, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
