package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AZ2 extends W33 implements InterfaceC3003b53 {
    private static final AZ2 zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        AZ2 az2 = new AZ2();
        zzb = az2;
        W33.h(AZ2.class, az2);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", JZ2.B, "zzf"});
        }
        if (i2 == 3) {
            return new AZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(3, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
