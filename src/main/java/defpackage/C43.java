package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class C43 extends W33 implements InterfaceC3003b53 {
    private static final C43 zzb;
    private int zzd;
    private InterfaceC5138j43 zzf;
    private InterfaceC5138j43 zzg;
    private InterfaceC5138j43 zzh;
    private C8487va3 zzi;
    private C43 zzj;
    private Gi3 zzk;
    private byte zzl = 2;
    private String zze = "";

    static {
        C43 c43 = new C43();
        zzb = c43;
        W33.h(C43.class, c43);
        C8487va3 c8487va3O = C8487va3.o();
        EnumC5689l73 enumC5689l73 = EnumC5689l73.P;
        if (c8487va3O == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    public C43() {
        C7822t53 c7822t53 = C7822t53.R;
        this.zzf = c7822t53;
        this.zzg = c7822t53;
        this.zzh = c7822t53;
    }

    @Override // defpackage.W33
    public final Object m(int i, W33 w33) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return new C8626w53(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", C7306r93.class, "zzh", C7306r93.class, "zzg", Nc3.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C43();
        }
        if (i2 == 4) {
            return new C7683sa3(12, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = w33 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
