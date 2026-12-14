package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W00 extends AbstractC4318g10 {
    public final String c;
    public final U00 d;
    public final boolean e;

    public W00(String str, U00 u00, boolean z) {
        super(true, null);
        this.c = str;
        this.d = u00;
        this.e = z;
    }

    @Override // defpackage.AbstractC4318g10
    public final String a() {
        String str = this.e ? " aur khol diya" : " (khul nahi paaya; Documents me hai)";
        ArrayList arrayList = new ArrayList();
        U00 u00 = this.d;
        List list = u00.a;
        if (!list.isEmpty()) {
            arrayList.add("nayi/badli " + list.size() + " line: " + C7191qj1.I((ArrayList) list, 4));
        }
        List list2 = u00.b;
        if (!list2.isEmpty()) {
            arrayList.add("hatayi " + list2.size() + " line: " + C7191qj1.I((ArrayList) list2, 3));
        }
        String strConcat = AbstractC6552oM.Q(arrayList, "; ", null, null, null, 62).concat(".");
        StringBuilder sb = new StringBuilder("'");
        AbstractC0707Gu0.p(sb, this.c, "' badal diya, usi naam se", str, ". File me sach me ye badla: ");
        return NK.h(sb, strConcat, " Boss ko sirf yahi badlav batao; jo yahan nahi likha wo badla nahi.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W00)) {
            return false;
        }
        W00 w00 = (W00) obj;
        return AbstractC2894ag3.b(this.c, w00.c) && AbstractC2894ag3.b(this.d, w00.d) && this.e == w00.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + (this.c.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Done(fileName=");
        sb.append(this.c);
        sb.append(", change=");
        sb.append(this.d);
        sb.append(", opened=");
        return PU1.e(sb, this.e, ")");
    }
}
