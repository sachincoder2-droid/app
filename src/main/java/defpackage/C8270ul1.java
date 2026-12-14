package defpackage;

/* JADX INFO: renamed from: ul1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8270ul1 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;

    public C8270ul1(int i, String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append("[");
        return NK.h(sb, this.c, "]");
    }
}
