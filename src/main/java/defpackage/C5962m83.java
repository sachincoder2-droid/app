package defpackage;

/* JADX INFO: renamed from: m83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5962m83 extends W33 implements InterfaceC3003b53 {
    private static final C5962m83 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private InterfaceC5138j43 zzg = C7822t53.R;
    private int zzh;

    static {
        C5962m83 c5962m83 = new C5962m83();
        zzb = c5962m83;
        W33.h(C5962m83.class, c5962m83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zzd", "zze", JZ2.l, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C5962m83();
        }
        if (i2 == 4) {
            return new C7683sa3(21, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
