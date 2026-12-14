package defpackage;

/* JADX INFO: renamed from: n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6231n9 implements InterfaceC8778wf1 {
    public final C1309Mp a;
    public final C1309Mp b;
    public final int c;

    public C6231n9(C1309Mp c1309Mp, C1309Mp c1309Mp2, int i) {
        this.a = c1309Mp;
        this.b = c1309Mp2;
        this.c = i;
    }

    @Override // defpackage.InterfaceC8778wf1
    public final int a(C2765aC0 c2765aC0, long j, int i) {
        int iA = this.b.a(0, c2765aC0.b());
        return c2765aC0.b + iA + (-this.a.a(0, i)) + this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6231n9)) {
            return false;
        }
        C6231n9 c6231n9 = (C6231n9) obj;
        return AbstractC2894ag3.b(this.a, c6231n9.a) && AbstractC2894ag3.b(this.b, c6231n9.b) && this.c == c6231n9.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vertical(menuAlignment=");
        sb.append(this.a);
        sb.append(", anchorAlignment=");
        sb.append(this.b);
        sb.append(", offset=");
        return AbstractC3708dj.k(sb, this.c, ')');
    }
}
