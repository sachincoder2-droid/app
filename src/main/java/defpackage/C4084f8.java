package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: f8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4084f8 {
    public final C5412k6 a;
    public final String b;
    public final C3816e8 c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String g;
    public final boolean h;
    public final boolean i;

    public C4084f8(C5412k6 c5412k6, String str, C3816e8 c3816e8, String str2, String str3, boolean z, String str4, boolean z2, boolean z3) {
        this.a = c5412k6;
        this.b = str;
        this.c = c3816e8;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.g = str4;
        this.h = z2;
        this.i = z3;
    }

    public final C4084f8 a(String str) {
        Set set = PH0.a;
        boolean zContains = PH0.a.contains(str);
        return zContains == this.h ? this : new C4084f8(this.a, this.b, this.c, this.d, this.e, this.f, this.g, zContains, this.i);
    }

    public final boolean b() {
        return AbstractC2894ag3.b(AbstractC5868ln2.v0(AbstractC5868ln2.s0(this.a.b).toString(), '/'), "maya-plan://agentic");
    }

    public final String c() {
        C5412k6 c5412k6 = this.a;
        return AbstractC6552oM.Q(AbstractC6820pM.i(c5412k6.b, this.f ? "auto:free" : c5412k6.c, c5412k6.d, Boolean.valueOf(c5412k6.e), Integer.valueOf(this.b.hashCode()), Boolean.valueOf(this.d.length() > 0), c5412k6.l, c5412k6.m, Boolean.valueOf(c5412k6.n), this.c.b), "|", null, null, null, 62);
    }

    public final String d() {
        C5412k6 c5412k6 = this.a;
        return AbstractC6552oM.Q(AbstractC6820pM.i(Boolean.valueOf(c5412k6.f), c5412k6.g), "|", null, null, null, 62);
    }

    public final String e() {
        return AbstractC1258Mc0.k(c(), "|", d(), "|", h());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4084f8)) {
            return false;
        }
        C4084f8 c4084f8 = (C4084f8) obj;
        return AbstractC2894ag3.b(this.a, c4084f8.a) && AbstractC2894ag3.b(this.b, c4084f8.b) && AbstractC2894ag3.b(this.c, c4084f8.c) && AbstractC2894ag3.b(this.d, c4084f8.d) && AbstractC2894ag3.b(this.e, c4084f8.e) && this.f == c4084f8.f && AbstractC2894ag3.b(this.g, c4084f8.g) && this.h == c4084f8.h && this.i == c4084f8.i;
    }

    public final String f() {
        return this.f ? "" : this.a.c;
    }

    public final int g() {
        C5412k6 c5412k6 = this.a;
        String str = c5412k6.h;
        int i = 0;
        for (int i2 : AbstractC0094Ax.D(6)) {
            if (AbstractC6494o8.a(i2).equals(str)) {
                i = i2;
                break;
            }
        }
        if (i == 0) {
            i = 1;
        }
        if ((i == 2 || i == 3) && !this.h) {
            return 1;
        }
        if ((i == 2 || i == 3) && this.g.length() > 0) {
            return 3;
        }
        if (i == 3) {
            return 1;
        }
        if (i == 2 && AbstractC8011tn2.o(this.e)) {
            return 1;
        }
        if (i == 5) {
            C0432Ed1 c0432Ed1 = C2679Zt1.h;
            if (!AbstractC5868ln2.x(c5412k6.b, "openrouter.ai", true)) {
                return 1;
            }
        }
        if (i == 4 || i == 5) {
            return 1;
        }
        if (i != 6 || (this.i && b())) {
            return i;
        }
        return 1;
    }

    public final String h() {
        String str;
        int iG = g();
        C5412k6 c5412k6 = this.a;
        String strQ = AbstractC6552oM.Q(AbstractC6820pM.i(AbstractC6494o8.a(iG), c5412k6.i, c5412k6.j, Integer.valueOf(this.e.hashCode()), this.g), "|", null, null, null, 62);
        if (g() == 6) {
            str = "|" + c5412k6.k;
        } else {
            str = "";
        }
        return AbstractC3708dj.j(strQ, str);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC7055qD2.i(AbstractC9355yo2.d(AbstractC9355yo2.d((this.c.hashCode() + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31)) * 31, this.d, 31), this.e, 31), 31, this.f), this.g, 31), 31, this.h);
    }

    public final String toString() {
        String str = this.a.c;
        int iG = g();
        String str2 = this.b.length() == 0 ? "none" : "set";
        String str3 = this.d.length() == 0 ? "none" : "set";
        String str4 = this.e.length() == 0 ? "none" : "set";
        StringBuilder sbB = AbstractC2868ab2.b("AgenticSetup(model=", str, " voice=");
        sbB.append(AbstractC6494o8.a(iG));
        sbB.append(" llmKey=");
        sbB.append(str2);
        sbB.append(" rules=");
        sbB.append(this.c);
        sbB.append(" deepgram=");
        sbB.append(str3);
        sbB.append(" hunterTts=");
        sbB.append(str4);
        sbB.append(" ultraAllowed=");
        sbB.append(this.i);
        sbB.append(" autoModel=");
        sbB.append(this.f);
        sbB.append(" localPack=");
        sbB.append(this.g);
        sbB.append(" hunterReads=");
        return PU1.e(sbB, this.h, ")");
    }

    public /* synthetic */ C4084f8(C5412k6 c5412k6, String str, C3816e8 c3816e8, String str2, boolean z, String str3, boolean z2, int i) {
        this(c5412k6, str, c3816e8, "", str2, (i & 32) != 0 ? false : z, str3, true, z2);
    }
}
