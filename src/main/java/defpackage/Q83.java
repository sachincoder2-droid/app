package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Q83 extends W33 implements InterfaceC3003b53 {
    private static final Q83 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzg = true;
    private String zzl = "";
    private String zzm = "";

    static {
        Q83 q83 = new Q83();
        zzb = q83;
        W33.h(Q83.class, q83);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            JZ2 jz2 = JZ2.u;
            JZ2 jz3 = JZ2.s;
            JZ2 jz4 = JZ2.t;
            return new C8626w53(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", jz2, "zzg", "zzh", jz3, "zzi", jz4, "zzj", jz4, "zzk", jz4, "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new Q83();
        }
        if (i2 == 4) {
            return new C7683sa3(26, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
