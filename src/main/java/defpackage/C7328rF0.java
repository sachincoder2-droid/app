package defpackage;

/* JADX INFO: renamed from: rF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7328rF0 {
    public final C9126xy1 a;
    public final C9126xy1 b;
    public final C9126xy1 c;
    public final C9126xy1 d;
    public final C8322uy1 e;
    public final C9126xy1 f;

    public C7328rF0() {
        H53 h53 = H53.Y;
        this.a = T03.h("", h53);
        Boolean bool = Boolean.FALSE;
        this.b = T03.h(bool, h53);
        this.c = T03.h(bool, h53);
        this.d = T03.h(null, h53);
        this.e = R03.d(0);
        this.f = T03.h(bool, h53);
    }

    public final C5453kF0 a() {
        return (C5453kF0) this.d.getValue();
    }

    public final boolean b() {
        C5453kF0 c5453kF0A;
        if (!AbstractC8011tn2.o(c())) {
            C3809e62 c3809e62 = S72.g;
            String strC = c();
            c3809e62.getClass();
            if (C3809e62.b(strC) == null && !((Boolean) this.c.getValue()).booleanValue() && !((Boolean) this.f.getValue()).booleanValue() && (c5453kF0A = a()) != null) {
                switch (c5453kF0A.a) {
                    case OK:
                    case NO_INTERNET:
                    case BUSY:
                    case UNKNOWN:
                        return true;
                    case WRONG_TEXT:
                    case REJECTED:
                    case NOT_ALLOWED:
                        break;
                    default:
                        throw new C6288nN();
                }
            }
        }
        return false;
    }

    public final String c() {
        return (String) this.a.getValue();
    }

    public final boolean d() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    public final void e(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }
}
