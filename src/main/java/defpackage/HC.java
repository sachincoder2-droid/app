package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class HC {
    public int c;
    public boolean e;
    public boolean f;
    public String g;
    public final int a = 6;
    public final C8791wi b = new C8791wi();
    public String d = "";

    public final synchronized void a(String str, boolean z) {
        this.g = str;
        if (z) {
            this.e = true;
        }
    }

    public final synchronized void b(String str, String str2, boolean z, boolean z2) {
        try {
            this.b.h(str);
            while (true) {
                C8791wi c8791wi = this.b;
                if (c8791wi.Q <= this.a) {
                    break;
                } else {
                    c8791wi.o();
                }
            }
            this.c++;
            this.d = str2;
            this.f = z2;
            if (z) {
                this.e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void c() {
        this.b.clear();
        this.c = 0;
        this.g = null;
        this.e = false;
        this.d = "";
    }

    public final synchronized void d() {
        this.b.clear();
        this.c = 0;
        if (this.g == null) {
            this.e = false;
        }
    }

    public final synchronized GC e() {
        boolean z = true;
        if (this.c == 0) {
            String str = this.g;
            return str != null ? new GC(str, 0, true) : null;
        }
        StringBuilder sb = new StringBuilder(this.f ? "[SYSTEM EVENT - dost ke saath carrom] " : "[SYSTEM EVENT - carrom, Boss ke saath] ");
        int i = this.c;
        if (i == 1) {
            sb.append((String) this.b.last());
            sb.append(' ');
            sb.append(this.d);
            sb.append(' ');
            sb.append("Ek chhoti mazedaar line bolo (pocket pe khushi, foul pe halki chhed-chhaad, queen pe josh), lamba commentary nahi.");
            sb.append(' ');
        } else {
            sb.append("Jab tum baat kar rahi thi, " + i + " shots ho gaye");
            int i2 = this.c;
            int i3 = this.b.Q;
            if (i2 > i3) {
                sb.append(" (aakhri " + i3 + ")");
            }
            sb.append(": ");
            int i4 = 0;
            for (Object obj : this.b) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                sb.append(i5 + ") " + ((String) obj) + " ");
                i4 = i5;
            }
            sb.append(this.d);
            sb.append(' ');
            sb.append("Ek-ek shot mat ginao: ek line me abhi ka haal, phir chup. ");
        }
        if (this.f) {
            sb.append("Ye sab sirf Boss ke phone pe hai, dost tak tumhari baat nahi jaati.");
            sb.append(' ');
        }
        sb.append("Koi tool mat chalao. ");
        sb.append("Score ya shot khud mat banao: jo yahan likha hai wahi sach hai.");
        String string = sb.toString();
        int i6 = this.c;
        if (this.g == null || !this.e) {
            z = false;
        }
        return new GC(string, i6, z);
    }

    public final synchronized void f(GC gc) {
        int i;
        try {
            int i2 = this.c - gc.b;
            if (i2 < 0) {
                i2 = 0;
            }
            this.c = i2;
            while (true) {
                C8791wi c8791wi = this.b;
                int i3 = c8791wi.Q;
                i = this.c;
                if (i3 <= i) {
                    break;
                } else {
                    c8791wi.o();
                }
            }
            if (gc.c) {
                this.g = null;
            }
            if (i == 0 && this.g == null) {
                this.e = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
