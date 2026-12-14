package defpackage;

import java.util.List;

/* JADX INFO: renamed from: wU2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8730wU2 {
    public final String a;
    public final List b;

    public C8730wU2(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8730wU2)) {
            return false;
        }
        C8730wU2 c8730wU2 = (C8730wU2) obj;
        return AbstractC2894ag3.b(this.a, c8730wU2.a) && AbstractC2894ag3.b(this.b, c8730wU2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WhiteboardState(title=" + this.a + ", elements=" + this.b + ")";
    }

    public /* synthetic */ C8730wU2() {
        this("", Q50.O);
    }
}
