package defpackage;

/* JADX INFO: renamed from: wZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8750wZ2 extends W33 implements InterfaceC3003b53 {
    private static final C8750wZ2 zzb;
    private int zzd;
    private String zze = "";
    private X23 zzf;
    private String zzg;
    private X23 zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        C8750wZ2 c8750wZ2 = new C8750wZ2();
        zzb = c8750wZ2;
        W33.h(C8750wZ2.class, c8750wZ2);
    }

    public C8750wZ2() {
        V23 v23 = X23.P;
        this.zzf = v23;
        this.zzg = "";
        this.zzh = v23;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static C8482vZ2 n() {
        return (C8482vZ2) zzb.d();
    }

    public static /* synthetic */ void o(C8750wZ2 c8750wZ2, X23 x23) {
        x23.getClass();
        c8750wZ2.zzd |= 2;
        c8750wZ2.zzf = x23;
    }

    public static /* synthetic */ void p(C8750wZ2 c8750wZ2, X23 x23) {
        x23.getClass();
        c8750wZ2.zzd |= 8;
        c8750wZ2.zzh = x23;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new C8750wZ2();
        }
        if (i2 == 4) {
            return new C8482vZ2(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
