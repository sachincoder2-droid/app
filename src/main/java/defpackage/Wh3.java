package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class Wh3 extends W33 implements InterfaceC3003b53 {
    private static final Wh3 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        Wh3 wh3 = new Wh3();
        zzb = wh3;
        W33.h(Wh3.class, wh3);
    }

    public static Wh3 n() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", JZ2.C, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new Wh3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String o() {
        return this.zzf;
    }

    public final String p() {
        return this.zzh;
    }

    public final String q() {
        return this.zzg;
    }

    public final int r() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
