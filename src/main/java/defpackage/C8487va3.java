package defpackage;

/* JADX INFO: renamed from: va3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8487va3 extends P33 {
    private static final C8487va3 zzd;
    private byte zze;

    static {
        C8487va3 c8487va3 = new C8487va3();
        zzd = c8487va3;
        W33.h(C8487va3.class, c8487va3);
    }

    public C8487va3() {
        this.zzb = C33.d;
        this.zze = (byte) 2;
    }

    public static C8487va3 o() {
        return zzd;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new C8626w53(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new C8487va3();
        }
        if (i2 == 4) {
            return new C7683sa3(0, zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
