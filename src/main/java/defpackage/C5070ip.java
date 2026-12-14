package defpackage;

/* JADX INFO: renamed from: ip, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5070ip extends W33 implements InterfaceC3003b53 {
    private static final C5070ip zzb;
    private int zzd;
    private C5426k83 zze;
    private C8750wZ2 zzf;
    private C7976tf3 zzg;

    static {
        C5070ip c5070ip = new C5070ip();
        zzb = c5070ip;
        W33.h(C5070ip.class, c5070ip);
    }

    public static Ja3 n() {
        return (Ja3) zzb.d();
    }

    public static /* synthetic */ void o(C5070ip c5070ip, C5426k83 c5426k83) {
        c5070ip.zze = c5426k83;
        c5070ip.zzd |= 1;
    }

    public static /* synthetic */ void p(C5070ip c5070ip, C8750wZ2 c8750wZ2) {
        c5070ip.zzf = c8750wZ2;
        c5070ip.zzd |= 2;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C5070ip();
        }
        if (i2 == 4) {
            return new Ja3(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
