package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class Bd3 extends W33 implements InterfaceC3003b53 {
    private static final Bd3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private Nb3 zzj;
    private Nb3 zzk;

    static {
        Bd3 bd3 = new Bd3();
        zzb = bd3;
        W33.h(Bd3.class, bd3);
    }

    public static Bd3 p() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new Bd3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final Nb3 n() {
        Nb3 nb3 = this.zzk;
        return nb3 == null ? Nb3.t() : nb3;
    }

    public final Nb3 o() {
        Nb3 nb3 = this.zzj;
        return nb3 == null ? Nb3.t() : nb3;
    }

    public final String q() {
        return this.zzf;
    }

    public final String r() {
        return this.zzg;
    }

    public final String s() {
        return this.zzh;
    }

    public final String t() {
        return this.zzi;
    }

    public final String u() {
        return this.zze;
    }
}
