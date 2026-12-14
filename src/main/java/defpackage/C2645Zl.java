package defpackage;

/* JADX INFO: renamed from: Zl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2645Zl {
    public final C1194Lm a;
    public final C7464rl b;
    public final int c;

    public C2645Zl(C1194Lm c1194Lm, C7464rl c7464rl, int i) {
        this.a = c1194Lm;
        this.b = c7464rl;
        this.c = i;
    }

    public static C7398rW2 a() {
        C7398rW2 c7398rW2 = new C7398rW2(9, false);
        c7398rW2.R = -1;
        c7398rW2.Q = C7464rl.a().m();
        c7398rW2.P = C1194Lm.a().d();
        return c7398rW2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2645Zl)) {
            return false;
        }
        C2645Zl c2645Zl = (C2645Zl) obj;
        return this.a.equals(c2645Zl.a) && this.b.equals(c2645Zl.b) && this.c == c2645Zl.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSpec{videoSpec=");
        sb.append(this.a);
        sb.append(", audioSpec=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return AbstractC3708dj.l(sb, this.c, "}");
    }
}
