package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Q00 extends AbstractC7534s13 {
    public final String d;
    public final List e;

    public Q00(String str, ArrayList arrayList) {
        this.d = str;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q00)) {
            return false;
        }
        Q00 q00 = (Q00) obj;
        return AbstractC2894ag3.b(this.d, q00.d) && AbstractC2894ag3.b(this.e, q00.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Several(query=" + this.d + ", candidates=" + this.e + ")";
    }
}
