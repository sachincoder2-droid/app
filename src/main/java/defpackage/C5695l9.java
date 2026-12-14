package defpackage;

/* JADX INFO: renamed from: l9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5695l9 {
    public int a;

    public C5695l9(int i) {
        this.a = i;
    }

    public final boolean a() {
        return this.a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{ location = ");
        return AbstractC3708dj.l(sb, this.a, " }");
    }
}
