package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class NZ2 extends W33 implements InterfaceC3003b53 {
    private static final NZ2 zzb;
    private int zzd;
    private Gi3 zzj;
    private C8487va3 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private InterfaceC4604h43 zzg = Y33.R;
    private String zzh = "";
    private String zzi = "";

    static {
        NZ2 nz2 = new NZ2();
        zzb = nz2;
        W33.h(NZ2.class, nz2);
        C8487va3 c8487va3O = C8487va3.o();
        EnumC5689l73 enumC5689l73 = EnumC5689l73.P;
        if (c8487va3O == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", JZ2.b, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new NZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(4, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
