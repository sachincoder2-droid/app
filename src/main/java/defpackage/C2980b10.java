package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: b10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2980b10 extends AbstractC4318g10 {
    public final String c;
    public final List d;

    public C2980b10(String str, ArrayList arrayList) {
        super(false, "not_found");
        this.c = str;
        this.d = arrayList;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        return AbstractC6079mb1.f("'", AbstractC5868ln2.s0(this.c).toString(), "' se koi document nahi mila. Mere banaye documents ye hain: ", C7191qj1.e(this.d), ". Boss se poochho inme se kaunsa badalna hai. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2980b10)) {
            return false;
        }
        C2980b10 c2980b10 = (C2980b10) obj;
        return AbstractC2894ag3.b(this.c, c2980b10.c) && AbstractC2894ag3.b(this.d, c2980b10.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "NotFound(query=" + this.c + ", existing=" + this.d + ")";
    }
}
