package defpackage;

/* JADX INFO: renamed from: uH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8141uH1 extends AbstractC3944ec3 {
    public final String a;
    public final String b;

    public C8141uH1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8141uH1)) {
            return false;
        }
        C8141uH1 c8141uH1 = (C8141uH1) obj;
        return AbstractC2894ag3.b(this.a, c8141uH1.a) && AbstractC2894ag3.b(this.b, c8141uH1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QueueMatched(game=");
        sb.append(this.a);
        sb.append(", room=");
        return NK.h(sb, this.b, ")");
    }
}
