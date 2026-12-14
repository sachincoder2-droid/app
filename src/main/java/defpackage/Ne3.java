package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Ne3 extends W33 implements InterfaceC3003b53 {
    private static final Ne3 zzb;
    private int zzd;
    private C8487va3 zzj;
    private byte zzk = 2;
    private InterfaceC4604h43 zze = Y33.R;
    private InterfaceC4068f43 zzf = G33.R;
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        Ne3 ne3 = new Ne3();
        zzb = ne3;
        W33.h(Ne3.class, ne3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new Ne3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzk = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
