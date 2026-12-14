package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class C7 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7(Object obj, Object obj2, int i, int i2) {
        super(0);
        this.P = i2;
        this.R = obj;
        this.S = obj2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        switch (this.P) {
            case 0:
                H7 h7 = (H7) this.R;
                F6 f6 = (F6) this.S;
                int i = this.Q;
                h7.getClass();
                try {
                    SJ1 sj1 = f6.G;
                    synchronized (sj1) {
                        try {
                            if (sj1.a && !sj1.b && !sj1.c) {
                                sj1.b = true;
                                if (Boolean.valueOf(H7.N(h7, f6, i, "start")).booleanValue()) {
                                    sj1.c = true;
                                    sj1.d.setLength(0);
                                    sj1.e = H7.L(h7, f6, i, "start");
                                }
                                break;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    nu1 = UG2.a;
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                Throwable thA = OU1.a(nu1);
                if (thA != null) {
                    PU1.g("AGENTIC pre-tool text check failed (", thA.getClass().getSimpleName(), ") - left as it was", h7.r);
                }
                return UG2.a;
            default:
                Pattern pattern = ((LQ1) this.R).O;
                CharSequence charSequence = (CharSequence) this.S;
                return AbstractC3697dg3.a(pattern.matcher(charSequence), this.Q, charSequence);
        }
    }
}
