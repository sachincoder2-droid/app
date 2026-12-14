package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TJ1 {
    public final String a;
    public final int b;
    public int c = 1;
    public int d;

    public TJ1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final synchronized int a() {
        int i;
        try {
            int iC = AbstractC0094Ax.C(this.c);
            i = 1;
            if (iC == 0) {
                this.c = 4;
            } else if (iC != 1) {
                i = 3;
                if (iC != 2) {
                    if (iC != 3) {
                        throw new C6288nN();
                    }
                    i = 4;
                }
            } else {
                this.c = 4;
                i = 2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public final synchronized boolean b() {
        return this.c == 4;
    }

    public final synchronized boolean c() {
        return this.c == 3;
    }
}
