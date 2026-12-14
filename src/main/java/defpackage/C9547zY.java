package defpackage;

/* JADX INFO: renamed from: zY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9547zY {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    public C9547zY(int i, int i2, int i3, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9547zY)) {
            return false;
        }
        C9547zY c9547zY = (C9547zY) obj;
        return AbstractC2894ag3.b(this.a, c9547zY.a) && this.b == c9547zY.b && this.c == c9547zY.c && this.d == c9547zY.d && AbstractC2894ag3.b(this.e, c9547zY.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Bubble(text=");
        sb.append(this.a);
        sb.append(", left=");
        sb.append(this.b);
        sb.append(", right=");
        sb.append(this.c);
        sb.append(", top=");
        sb.append(this.d);
        sb.append(", statusHint=");
        return NK.h(sb, this.e, ")");
    }
}
