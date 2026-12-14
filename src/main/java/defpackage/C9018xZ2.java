package defpackage;

/* JADX INFO: renamed from: xZ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C9018xZ2 extends W33 implements InterfaceC3003b53 {
    private static final C9018xZ2 zzb;
    private int zzd;
    private int zze;
    private X23 zzf = X23.P;

    static {
        C9018xZ2 c9018xZ2 = new C9018xZ2();
        zzb = c9018xZ2;
        W33.h(C9018xZ2.class, c9018xZ2);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C9018xZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(2, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
