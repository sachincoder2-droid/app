package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class Nb3 extends W33 implements InterfaceC3003b53 {
    private static final Nb3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    static {
        Nb3 nb3 = new Nb3();
        zzb = nb3;
        W33.h(Nb3.class, nb3);
    }

    public static Nb3 t() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007ဇ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new Nb3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final int n() {
        return this.zzg;
    }

    public final int o() {
        return this.zzh;
    }

    public final int p() {
        return this.zzi;
    }

    public final int q() {
        return this.zzf;
    }

    public final int r() {
        return this.zzj;
    }

    public final int s() {
        return this.zze;
    }

    public final boolean u() {
        return this.zzk;
    }
}
