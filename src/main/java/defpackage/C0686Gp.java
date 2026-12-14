package defpackage;

/* JADX INFO: renamed from: Gp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0686Gp {
    public final boolean a;
    public boolean b;
    public final Object c;

    public C0686Gp(C0582Fp c0582Fp, boolean z, boolean z2) {
        this.c = c0582Fp;
        this.a = z;
        this.b = z2;
    }

    public String a() {
        if (this.b) {
            return this.a ? "her" : "his";
        }
        this.b = true;
        return NK.h(new StringBuilder(), (String) this.c, "'s");
    }

    public boolean b() {
        if (!this.a) {
            C0582Fp c0582Fp = (C0582Fp) this.c;
            if (!c0582Fp.a || c0582Fp.e) {
                return true;
            }
        }
        return false;
    }

    public boolean c() {
        if (!this.a && !this.b) {
            C0582Fp c0582Fp = (C0582Fp) this.c;
            if (!c0582Fp.a || c0582Fp.b) {
                return true;
            }
        }
        return false;
    }

    public String d(String str) {
        C5911ly1 c5911ly1 = (C5911ly1) PU0.d(str, AbstractC0900Iq1.c);
        String str2 = (String) c5911ly1.O;
        String strR = (String) c5911ly1.P;
        if (!this.b) {
            strR = AbstractC8011tn2.r(str2, "{N}", (String) this.c, false);
        }
        this.b = true;
        return strR;
    }

    public String e() {
        C0582Fp c0582Fp = (C0582Fp) this.c;
        boolean z = c0582Fp.a;
        if (!z) {
            return "POWER saver off";
        }
        return AbstractC1329Mu.i(b() ? "character" : "orb", " hotword=", c() ? "on" : "off", AbstractC0094Ax.n("POWER saver on: guardian=", (!z || c0582Fp.d) ? "on" : "off", " screen=", (!z || c0582Fp.c) ? "on" : "off", " proactive=off hero="));
    }

    public C0686Gp(String str, boolean z) {
        this.c = str;
        this.a = z;
    }
}
