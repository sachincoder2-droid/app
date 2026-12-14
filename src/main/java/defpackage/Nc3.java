package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Nc3 extends W33 implements InterfaceC3003b53 {
    private static final Nc3 zzb;
    private int zzd;
    private InterfaceC5138j43 zze = C7822t53.R;
    private String zzf = "";

    static {
        Nc3 nc3 = new Nc3();
        zzb = nc3;
        W33.h(Nc3.class, nc3);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new Nc3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
