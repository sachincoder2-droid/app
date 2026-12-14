package defpackage;

/* JADX INFO: renamed from: He, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0746He implements InterfaceC0850Ie {
    public final int a;
    public final String b;

    public C0746He(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0746He)) {
            return false;
        }
        C0746He c0746He = (C0746He) obj;
        return this.a == c0746He.a && AbstractC2894ag3.b(this.b, c0746He.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Other(code=");
        sb.append(this.a);
        sb.append(", detail=");
        return NK.h(sb, this.b, ")");
    }
}
