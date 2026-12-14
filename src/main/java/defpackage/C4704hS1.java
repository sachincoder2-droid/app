package defpackage;

/* JADX INFO: renamed from: hS1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4704hS1 extends AbstractC5506kS1 {
    public final String a;
    public final int b;

    public C4704hS1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4704hS1)) {
            return false;
        }
        C4704hS1 c4704hS1 = (C4704hS1) obj;
        return AbstractC2894ag3.b(this.a, c4704hS1.a) && this.b == c4704hS1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(word=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
