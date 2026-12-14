package defpackage;

/* JADX INFO: renamed from: h03, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4584h03 extends W33 implements InterfaceC3003b53 {
    private static final C4584h03 zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        C4584h03 c4584h03 = new C4584h03();
        zzb = c4584h03;
        W33.h(C4584h03.class, c4584h03);
    }

    public static C4584h03 n() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", JZ2.d, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new C4584h03();
        }
        if (i2 == 4) {
            return new C7683sa3(8, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String o() {
        return this.zzg;
    }

    public final String p() {
        return this.zze;
    }

    public final int q() {
        int i;
        int i2 = this.zzf;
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
