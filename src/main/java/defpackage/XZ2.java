package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class XZ2 extends W33 implements InterfaceC3003b53 {
    private static final XZ2 zzb;
    private int zzd;
    private byte zzg = 2;
    private String zze = "";
    private String zzf = "";

    static {
        XZ2 xz2 = new XZ2();
        zzb = xz2;
        W33.h(XZ2.class, xz2);
    }

    public static XZ2 n() {
        return zzb;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new XZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(7, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String o() {
        return this.zze;
    }

    public final String p() {
        return this.zzf;
    }
}
