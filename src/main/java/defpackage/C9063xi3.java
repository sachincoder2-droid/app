package defpackage;

/* JADX INFO: renamed from: xi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9063xi3 extends W33 implements InterfaceC3003b53 {
    private static final C9063xi3 zzb;
    private int zzd;
    private C8904x73 zzf;
    private X23 zze = X23.P;
    private int zzg = 1;
    private float zzh = 0.75f;
    private boolean zzi = true;

    static {
        C9063xi3 c9063xi3 = new C9063xi3();
        zzb = c9063xi3;
        W33.h(C9063xi3.class, c9063xi3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ည\u0000\u0002ဉ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ဇ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new C9063xi3();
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
