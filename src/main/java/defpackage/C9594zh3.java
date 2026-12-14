package defpackage;

/* JADX INFO: renamed from: zh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9594zh3 extends W33 implements InterfaceC3003b53 {
    private static final C9594zh3 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private C8487va3 zzg;
    private byte zzh = 2;

    static {
        C9594zh3 c9594zh3 = new C9594zh3();
        zzb = c9594zh3;
        W33.h(C9594zh3.class, c9594zh3);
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
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new C9594zh3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
