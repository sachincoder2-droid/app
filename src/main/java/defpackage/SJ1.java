package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SJ1 {
    public final boolean a;
    public boolean b;
    public boolean c;
    public final StringBuilder d = new StringBuilder();
    public String e = "";

    public SJ1(boolean z) {
        this.a = z;
    }

    public final synchronized String a(String str) {
        if (this.c) {
            str = this.e;
        }
        return str;
    }
}
