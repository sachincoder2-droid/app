package defpackage;

/* JADX INFO: renamed from: tf3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7976tf3 extends W33 implements InterfaceC3003b53 {
    private static final C7976tf3 zzb;
    private InterfaceC5138j43 zzd;
    private InterfaceC5138j43 zze;

    static {
        C7976tf3 c7976tf3 = new C7976tf3();
        zzb = c7976tf3;
        W33.h(C7976tf3.class, c7976tf3);
    }

    public C7976tf3() {
        C7822t53 c7822t53 = C7822t53.R;
        this.zzd = c7822t53;
        this.zze = c7822t53;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", Gd3.class, "zze", Gd3.class});
        }
        if (i2 == 3) {
            return new C7976tf3();
        }
        if (i2 == 4) {
            return new C8378v93(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
