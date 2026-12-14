package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VZ2 extends W33 implements InterfaceC3003b53 {
    private static final VZ2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        VZ2 vz2 = new VZ2();
        zzb = vz2;
        W33.h(VZ2.class, vz2);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new VZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(6, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
