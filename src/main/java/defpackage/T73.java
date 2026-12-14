package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class T73 extends W33 implements InterfaceC3003b53 {
    private static final T73 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        T73 t73 = new T73();
        zzb = t73;
        W33.h(T73.class, t73);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", JZ2.i, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new T73();
        }
        if (i2 == 4) {
            return new C7683sa3(19, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
