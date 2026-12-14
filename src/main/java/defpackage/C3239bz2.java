package defpackage;

/* JADX INFO: renamed from: bz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3239bz2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ HO0 R;
    public final /* synthetic */ boolean S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3239bz2(String str, HO0 ho0, boolean z, int i) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = ho0;
        this.S = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        HO0 ho0 = this.R;
        String str = this.Q;
        boolean z = this.S;
        switch (this.P) {
            case 0:
                String str2 = (String) obj;
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                return z ? AbstractC1258Mc0.k(Lh3.c(str2, "/data/data/com.termux/files/usr"), "; ", Lh3.a(str2, ho0, "/data/data/com.termux/files/home"), "\n", str) : AbstractC3708dj.j(AbstractC6079mb1.f("export MAYA_RUN=", str2, "; { echo $$ > \"", AbstractC6079mb1.e("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-", str2, ".pid"), "\"; } 2>/dev/null\n"), str);
            default:
                String str3 = (String) obj;
                C2276Vw2 c2276Vw3 = C2276Vw2.a;
                return z ? AbstractC1258Mc0.k(Lh3.c(str3, "/data/data/com.termux/files/usr"), "; ", Lh3.a(str3, ho0, "/data/data/com.termux/files/home"), "; ", str) : str;
        }
    }
}
