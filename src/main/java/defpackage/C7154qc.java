package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7154qc extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7154qc(InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, C6613ob c6613ob, C0482Eq c0482Eq) {
        super(1);
        this.R = interfaceC0035Ai0;
        this.Q = z;
        this.S = c6613ob;
        this.T = c0482Eq;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                JI0 ji0 = (JI0) obj;
                ji0.b();
                if (((Boolean) ((InterfaceC0035Ai0) this.R).a()).booleanValue()) {
                    boolean z = this.Q;
                    C0482Eq c0482Eq = (C0482Eq) this.T;
                    C6613ob c6613ob = (C6613ob) this.S;
                    if (z) {
                        C4898iA c4898iA = ji0.O;
                        long jB0 = c4898iA.b0();
                        C7398rW2 c7398rW2 = c4898iA.P;
                        long jC = c7398rW2.C();
                        c7398rW2.t().o();
                        try {
                            ((LW1) c7398rW2.P).J(-1.0f, 1.0f, jB0);
                            ji0.E(c6613ob, 0L, 1.0f, C6892pd0.a, c0482Eq, 3);
                        } finally {
                            AbstractC3708dj.p(c7398rW2, jC);
                        }
                    } else {
                        ji0.E(c6613ob, 0L, 1.0f, C6892pd0.a, c0482Eq, 3);
                    }
                }
                return UG2.a;
            default:
                boolean z2 = this.Q;
                C1647Pv1 c1647Pv1 = (C1647Pv1) this.R;
                if (!z2) {
                    c1647Pv1.a = 0.0f;
                    c1647Pv1.b = 0.0f;
                    return new C2501Yb(4);
                }
                JB2 jb2 = new JB2(((Context) this.S).getApplicationContext(), c1647Pv1);
                C9138y1 c9138y1 = new C9138y1(jb2, 3);
                C6825pN0 c6825pN0 = (C6825pN0) this.T;
                c6825pN0.a(c9138y1);
                if (c6825pN0.d.a(EnumC3344cN0.S)) {
                    jb2.a();
                }
                return new C6695ot1(c6825pN0, c9138y1, jb2, c1647Pv1, 1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7154qc(boolean z, C1647Pv1 c1647Pv1, Context context, C6825pN0 c6825pN0) {
        super(1);
        this.Q = z;
        this.R = c1647Pv1;
        this.S = context;
        this.T = c6825pN0;
    }
}
