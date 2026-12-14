package defpackage;

/* JADX INFO: renamed from: wd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8766wd {
    public final C9570zd a;
    public final int b;

    public C8766wd(int i, C9570zd c9570zd) {
        this.a = c9570zd;
        this.b = i;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AnimationResult(endReason=");
        int i = this.b;
        if (i != 1) {
            str = i != 2 ? "null" : "Finished";
        } else {
            str = "BoundReached";
        }
        sb.append(str);
        sb.append(", endState=");
        sb.append(this.a);
        sb.append(')');
        return sb.toString();
    }
}
