package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class CZ2 extends W33 implements InterfaceC3003b53 {
    private static final CZ2 zzb;
    private InterfaceC5138j43 zzd = C7822t53.R;

    static {
        CZ2 cz2 = new CZ2();
        zzb = cz2;
        W33.h(CZ2.class, cz2);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", C9018xZ2.class});
        }
        if (i2 == 3) {
            return new CZ2();
        }
        if (i2 == 4) {
            return new C7683sa3(1, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
