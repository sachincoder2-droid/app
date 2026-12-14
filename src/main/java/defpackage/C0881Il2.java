package defpackage;

/* JADX INFO: renamed from: Il2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0881Il2 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public C0881Il2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = AbstractC5868ln2.K(str2, '{', 0, false, 6) < 0;
    }

    public final String toString() {
        return this.a;
    }
}
