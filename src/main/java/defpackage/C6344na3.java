package defpackage;

/* JADX INFO: renamed from: na3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6344na3 extends W33 implements InterfaceC3003b53 {
    private static final C6344na3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        C6344na3 c6344na3 = new C6344na3();
        zzb = c6344na3;
        W33.h(C6344na3.class, c6344na3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", JZ2.A, "zzg"});
        }
        if (i2 == 3) {
            return new C6344na3();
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
