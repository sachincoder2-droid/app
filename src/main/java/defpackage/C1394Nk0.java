package defpackage;

/* JADX INFO: renamed from: Nk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1394Nk0 extends AbstractC6565oP0 {
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final String g;

    public /* synthetic */ C1394Nk0(String str, String str2, String str3, String str4, Integer num, int i) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : num, false);
    }

    @Override // defpackage.AbstractC6565oP0
    public final String c() {
        return this.c;
    }

    @Override // defpackage.AbstractC6565oP0
    public final String d() {
        return this.g;
    }

    @Override // defpackage.AbstractC6565oP0
    public final Integer f() {
        return this.e;
    }

    @Override // defpackage.AbstractC6565oP0
    public final String g() {
        return this.d;
    }

    @Override // defpackage.AbstractC6565oP0
    public final boolean h() {
        return this.f;
    }

    public C1394Nk0(String str, String str2, String str3, String str4, Integer num, boolean z) {
        this.c = str;
        this.d = str3;
        this.e = num;
        this.f = z;
        String strV0 = AbstractC5868ln2.v0(AbstractC5868ln2.s0(str2).toString(), '/');
        this.g = AbstractC8011tn2.l(strV0, "/chat/completions", false) ? strV0 : strV0.concat("/chat/completions");
    }
}
