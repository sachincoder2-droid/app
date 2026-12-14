package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C73 extends W33 implements InterfaceC3003b53 {
    private static final C73 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C73 c73 = new C73();
        zzb = c73;
        W33.h(C73.class, c73);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C73();
        }
        if (i2 == 4) {
            return new C7683sa3(16, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
