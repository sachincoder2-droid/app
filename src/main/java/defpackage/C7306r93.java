package defpackage;

/* JADX INFO: renamed from: r93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7306r93 extends W33 implements InterfaceC3003b53 {
    private static final C7306r93 zzb;
    private int zzd;
    private InterfaceC5138j43 zzf;
    private int zzg;
    private C9594zh3 zzh;
    private Ne3 zzi;
    private C8487va3 zzj;
    private int zzk;
    private InterfaceC5138j43 zzl;
    private byte zzm = 2;
    private int zze = 17;

    static {
        C7306r93 c7306r93 = new C7306r93();
        zzb = c7306r93;
        W33.h(C7306r93.class, c7306r93);
    }

    public C7306r93() {
        C7822t53 c7822t53 = C7822t53.R;
        this.zzf = c7822t53;
        this.zzl = c7822t53;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", JZ2.m, "zzf", NZ2.class, "zzg", "zzh", "zzi", "zzk", "zzl", VZ2.class, "zzj"});
        }
        if (i2 == 3) {
            return new C7306r93();
        }
        if (i2 == 4) {
            return new C7683sa3(14, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
