package defpackage;

/* JADX INFO: renamed from: ba3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3132ba3 extends W33 implements InterfaceC3003b53 {
    private static final C3132ba3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        C3132ba3 c3132ba3 = new C3132ba3();
        zzb = c3132ba3;
        W33.h(C3132ba3.class, c3132ba3);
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
            return new C3132ba3();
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
