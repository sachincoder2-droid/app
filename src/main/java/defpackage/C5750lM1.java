package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: lM1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5750lM1 {
    public final String a;
    public final C6286nM1 b;
    public final boolean c;
    public final List d;
    public final int e;

    public C5750lM1(String str, C6286nM1 c6286nM1, boolean z, ArrayList arrayList, int i) {
        this.a = str;
        this.b = c6286nM1;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5750lM1)) {
            return false;
        }
        C5750lM1 c5750lM1 = (C5750lM1) obj;
        return AbstractC2894ag3.b(this.a, c5750lM1.a) && AbstractC2894ag3.b(this.b, c5750lM1.b) && this.c == c5750lM1.c && AbstractC2894ag3.b(this.d, c5750lM1.d) && this.e == c5750lM1.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + AbstractC9355yo2.e(this.d, AbstractC7055qD2.i((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Built(text=");
        sb.append(this.a);
        sb.append(", epoch=");
        sb.append(this.b);
        sb.append(", rebuilt=");
        sb.append(this.c);
        sb.append(", included=");
        sb.append(this.d);
        sb.append(", overflow=");
        return AbstractC3708dj.l(sb, this.e, ")");
    }
}
