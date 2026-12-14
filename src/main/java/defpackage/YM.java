package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YM {
    public final boolean a;
    public final long b = 1500;
    public final long c = 4000;
    public final boolean d = false;
    public long e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public YM(boolean z) {
        this.a = z;
    }

    public final long a() {
        return this.a ? this.c : this.b;
    }

    public final C6137mo b(int i, boolean z, String str, long j, C3464cp c3464cp) {
        int i2;
        boolean z2 = this.g;
        boolean z3 = this.d;
        if (z2 && !this.j && this.a && i == this.f && i != 0) {
            this.j = true;
            i2 = (z || z3) ? 2 : 3;
        } else {
            i2 = 1;
        }
        if (i2 == 1) {
            return new C6137mo(i2, (C6405no) null, false, "");
        }
        if (!z && z3 && c3464cp.c == 0) {
            float f = c3464cp.b;
            if (!Float.isNaN(f) && f <= 0.05f && c3464cp.a >= 900) {
                return new C6137mo(3, (C6405no) null, false, "noise");
            }
        }
        if (!z) {
            return new C6137mo(i2, (C6405no) null, false, i2 == 2 ? "words_unclear" : "no_words");
        }
        C6405no c6405noA = AbstractC6673oo.a(str);
        int i3 = c6405noA.a;
        if (i3 != 5 || z3) {
            return (i3 != 1 || j < 1500) ? new C6137mo(2, c6405noA, false, "words") : new C6137mo(3, c6405noA, true, "backchannel");
        }
        return new C6137mo(3, c6405noA, false, "no_words");
    }
}
