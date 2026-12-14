package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O00 extends AbstractC7534s13 {
    public final String d;
    public final List e;

    public O00(String str, ArrayList arrayList) {
        this.d = str;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O00)) {
            return false;
        }
        O00 o00 = (O00) obj;
        return AbstractC2894ag3.b(this.d, o00.d) && AbstractC2894ag3.b(this.e, o00.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "None(query=" + this.d + ", existing=" + this.e + ")";
    }
}
