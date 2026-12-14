package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class D83 extends W33 implements InterfaceC3003b53 {
    private static final D83 zzb;
    private int zzd;
    private int zze;
    private C5962m83 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private InterfaceC5138j43 zzf = C7822t53.R;
    private int zzg = -1;
    private String zzi = "";
    private InterfaceC4604h43 zzl = Y33.R;
    private String zzm = "";

    static {
        D83 d83 = new D83();
        zzb = d83;
        W33.h(D83.class, d83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", JZ2.n, "zzf", C7034q83.class, "zzg", "zzh", "zzi", "zzj", JZ2.o, "zzk", JZ2.p, "zzl", "zzm", "zzn", JZ2.q});
        }
        if (i2 == 3) {
            return new D83();
        }
        if (i2 == 4) {
            return new C7683sa3(24, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
