package defpackage;

/* JADX INFO: renamed from: c93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3290c93 extends W33 implements InterfaceC3003b53 {
    private static final C3290c93 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private X23 zzh = X23.P;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        C3290c93 c3290c93 = new C3290c93();
        zzb = c3290c93;
        W33.h(C3290c93.class, c3290c93);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            JZ2 jz2 = JZ2.v;
            JZ2 jz3 = JZ2.w;
            return new C8626w53(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", jz2, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", jz3, "zzn", jz3, "zzo"});
        }
        if (i2 == 3) {
            return new C3290c93();
        }
        if (i2 == 4) {
            return new C7683sa3(27, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
