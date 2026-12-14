package defpackage;

/* JADX INFO: renamed from: oz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6719oz1 extends AbstractC8058tz1 {
    public final String a;
    public final IA1 b;

    public C6719oz1(String str, IA1 ia1) {
        this.a = str;
        this.b = ia1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6719oz1)) {
            return false;
        }
        C6719oz1 c6719oz1 = (C6719oz1) obj;
        return AbstractC2894ag3.b(this.a, c6719oz1.a) && this.b == c6719oz1.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ended(text=" + this.a + ", state=" + this.b + ")";
    }
}
