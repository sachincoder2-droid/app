package defpackage;

/* JADX INFO: renamed from: k83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5426k83 extends W33 implements InterfaceC3003b53 {
    private static final C5426k83 zzb;
    private int zzd;
    private D43 zzj;
    private C8904x73 zzl;
    private String zze = "";
    private X23 zzf = X23.P;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = 320;
    private int zzn = 4;
    private int zzo = 2;

    static {
        C5426k83 c5426k83 = new C5426k83();
        zzb = c5426k83;
        W33.h(C5426k83.class, c5426k83);
    }

    public static W63 n() {
        return (W63) zzb.d();
    }

    public static /* synthetic */ void o(C5426k83 c5426k83, D43 d43) {
        c5426k83.zzj = d43;
        c5426k83.zzd |= 32;
    }

    public static /* synthetic */ void p(C5426k83 c5426k83, X23 x23) {
        x23.getClass();
        c5426k83.zzd |= 2;
        c5426k83.zzf = x23;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new C5426k83();
        }
        if (i2 == 4) {
            return new W63(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
