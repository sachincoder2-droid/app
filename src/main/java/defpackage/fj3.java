package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fj3 extends W33 implements InterfaceC3003b53 {
    private static final fj3 zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        fj3 fj3Var = new fj3();
        zzb = fj3Var;
        W33.h(fj3.class, fj3Var);
    }

    public static fj3 p() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new fj3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double n() {
        return this.zze;
    }

    public final double o() {
        return this.zzf;
    }
}
