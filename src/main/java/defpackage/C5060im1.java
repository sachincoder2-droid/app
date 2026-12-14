package defpackage;

/* JADX INFO: renamed from: im1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5060im1 {
    public final C4525gm1 a;
    public boolean b;
    public int c;
    public String d;
    public boolean e;
    public boolean f;

    public C5060im1() {
        C4525gm1 c4525gm1 = new C4525gm1();
        c4525gm1.a = -1;
        c4525gm1.e = -1;
        c4525gm1.f = -1;
        c4525gm1.g = -1;
        c4525gm1.h = -1;
        this.a = c4525gm1;
        this.c = -1;
    }

    public final void a(String str) {
        if (!(!AbstractC8011tn2.o(str))) {
            throw new IllegalArgumentException("Cannot pop up to an empty route".toString());
        }
        this.d = str;
        this.e = false;
    }
}
