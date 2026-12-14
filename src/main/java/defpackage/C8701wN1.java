package defpackage;

/* JADX INFO: renamed from: wN1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8701wN1 extends AbstractC6905pf3 {
    public final int a;
    public final String b;

    public C8701wN1(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8701wN1)) {
            return false;
        }
        C8701wN1 c8701wN1 = (C8701wN1) obj;
        return this.a == c8701wN1.a && AbstractC2894ag3.b(this.b, c8701wN1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("End(id=");
        sb.append(this.a);
        sb.append(", words=");
        return NK.h(sb, this.b, ")");
    }
}
