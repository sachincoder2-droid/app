package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Pw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1649Pw {
    public final Jf3 a;
    public final List b;
    public final EnumC1400Nl2 c;

    public C1649Pw(Jf3 jf3, List list, EnumC1400Nl2 enumC1400Nl2) {
        this.a = jf3;
        this.b = list;
        this.c = enumC1400Nl2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1649Pw)) {
            return false;
        }
        C1649Pw c1649Pw = (C1649Pw) obj;
        return AbstractC2894ag3.b(this.a, c1649Pw.a) && AbstractC2894ag3.b(this.b, c1649Pw.b) && this.c == c1649Pw.c;
    }

    public final int hashCode() {
        int iE = AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
        EnumC1400Nl2 enumC1400Nl2 = this.c;
        return iE + (enumC1400Nl2 == null ? 0 : enumC1400Nl2.hashCode());
    }

    public final String toString() {
        return "CallStep(state=" + this.a + ", effects=" + this.b + ", outcome=" + this.c + ")";
    }

    public /* synthetic */ C1649Pw(Jf3 jf3, List list, int i) {
        this(jf3, (i & 2) != 0 ? Q50.O : list, (EnumC1400Nl2) null);
    }
}
