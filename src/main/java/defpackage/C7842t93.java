package defpackage;

/* JADX INFO: renamed from: t93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7842t93 extends W33 implements InterfaceC3003b53 {
    private static final C7842t93 zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC5138j43 zzf = C7822t53.R;

    static {
        C7842t93 c7842t93 = new C7842t93();
        zzb = c7842t93;
        W33.h(C7842t93.class, c7842t93);
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", Ii3.class});
        }
        if (i2 == 3) {
            return new C7842t93();
        }
        if (i2 == 4) {
            return new C7683sa3(22, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
