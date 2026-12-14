package defpackage;

/* JADX INFO: renamed from: o23, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6468o23 extends W33 implements InterfaceC3003b53 {
    private static final C6468o23 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C6468o23 c6468o23 = new C6468o23();
        zzb = c6468o23;
        W33.h(C6468o23.class, c6468o23);
    }

    public static C6468o23 n() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", JZ2.f, "zzf"});
        }
        if (i2 == 3) {
            return new C6468o23();
        }
        if (i2 == 4) {
            return new C7683sa3(11, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String o() {
        return this.zzf;
    }

    public final int p() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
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
