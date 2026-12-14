package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class V00 extends AbstractC4318g10 {
    public final String c;
    public final List d;

    public V00(String str, ArrayList arrayList) {
        super(false, "ambiguous");
        this.c = str;
        this.d = arrayList;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return AbstractC6079mb1.f("'", AbstractC5868ln2.s0(this.c).toString(), "' se ek se zyada document milte hain: ", C7191qj1.e(this.d), ". Boss se poochho kaunsa badalna hai, phir wahi naam dekar dobara bulao. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V00)) {
            return false;
        }
        V00 v00 = (V00) obj;
        return AbstractC2894ag3.b(this.c, v00.c) && AbstractC2894ag3.b(this.d, v00.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(query=" + this.c + ", candidates=" + this.d + ")";
    }
}
