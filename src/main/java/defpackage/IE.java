package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IE extends AbstractC3702dh3 {
    public final C4625h9 a;
    public final int b;
    public final String c;
    public final List d;

    public IE(C4625h9 c4625h9, int i, String str, ArrayList arrayList) {
        this.a = c4625h9;
        this.b = i;
        this.c = str;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IE)) {
            return false;
        }
        IE ie = (IE) obj;
        return AbstractC2894ag3.b(this.a, ie.a) && this.b == ie.b && AbstractC2894ag3.b(this.c, ie.c) && AbstractC2894ag3.b(this.d, ie.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        return "Done(analysis=" + this.a + ", userColour=" + this.b + ", startFen=" + this.c + ", ucis=" + this.d + ")";
    }
}
