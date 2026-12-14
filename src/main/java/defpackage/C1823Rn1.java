package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: Rn1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1823Rn1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1823Rn1(S72 s72, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Context context, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = interfaceC6123mk1;
        this.W = interfaceC6123mk2;
        this.X = interfaceC6123mk3;
        this.Y = interfaceC6123mk4;
        this.Z = context;
        this.a0 = interfaceC6123mk5;
        this.b0 = interfaceC6123mk6;
        this.c0 = interfaceC6123mk7;
        this.d0 = interfaceC6123mk8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1823Rn1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1823Rn1(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007a A[PHI: r9
  0x007a: PHI (r9v7 java.lang.String) = (r9v4 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String), (r9v3 java.lang.String) binds: [B:25:0x0080, B:27:0x0083, B:29:0x0089, B:21:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        InterfaceC6123mk1 interfaceC6123mk2;
        boolean z;
        XU xu = XU.O;
        int i = this.T;
        InterfaceC6123mk1 interfaceC6123mk3 = this.b0;
        InterfaceC6123mk1 interfaceC6123mk4 = this.a0;
        S72 s72 = this.U;
        InterfaceC6123mk1 interfaceC6123mk5 = this.Y;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else if (i == 2) {
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
                Boolean bool = (Boolean) obj;
                bool.getClass();
                interfaceC6123mk1.setValue(bool);
                this.S = interfaceC6123mk3;
                this.T = 3;
                obj = s72.W(this);
                if (obj == xu) {
                    return xu;
                }
                interfaceC6123mk2 = interfaceC6123mk3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC6123mk2 = this.S;
                Gg3.i(obj);
            }
            Boolean bool2 = (Boolean) obj;
            bool2.getClass();
            interfaceC6123mk2.setValue(bool2);
            if (!((Boolean) interfaceC6123mk3.getValue()).booleanValue() && !((Boolean) interfaceC6123mk4.getValue()).booleanValue()) {
                byte[] bArr = AbstractC1123Ku0.a;
                z = AbstractC1123Ku0.g((List) interfaceC6123mk5.getValue());
            }
            this.c0.setValue(Boolean.valueOf(z));
            this.d0.setValue(Boolean.TRUE);
            return UG2.a;
        }
        Gg3.i(obj);
        this.T = 1;
        obj = AbstractC7301r83.d(s72.f, this);
        if (obj == xu) {
            return xu;
        }
        C4205fb1 c4205fb1 = (C4205fb1) obj;
        this.V.setValue(Boolean.valueOf(c4205fb1.p0));
        this.W.setValue(Boolean.valueOf(c4205fb1.q0));
        this.X.setValue(c4205fb1.r0);
        C3809e62 c3809e62 = S72.g;
        String str = c4205fb1.a0;
        if (str == null) {
            str = "hinglish";
        }
        c3809e62.getClass();
        QH0 qh0G = C3809e62.g(str);
        String str2 = qh0G.c;
        String str3 = qh0G.g;
        if (str3 == null || AbstractC8011tn2.o(str3)) {
            str3 = "hi-IN";
            if (qh0G.e || str2 == null || AbstractC8011tn2.o(str2)) {
                str2 = str3;
            }
        } else {
            str2 = str3;
        }
        interfaceC6123mk5.setValue(str2.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : AbstractC6820pM.i(str2, "en-IN"));
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C1719Qn1 c1719Qn1 = new C1719Qn1(null, interfaceC6123mk5, this.Z);
        this.S = interfaceC6123mk4;
        this.T = 2;
        obj = AbstractC5030if3.h(executorC8203uX, c1719Qn1, this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk1 = interfaceC6123mk4;
        Boolean bool3 = (Boolean) obj;
        bool3.getClass();
        interfaceC6123mk1.setValue(bool3);
        this.S = interfaceC6123mk3;
        this.T = 3;
        obj = s72.W(this);
        if (obj == xu) {
            return xu;
        }
        interfaceC6123mk2 = interfaceC6123mk3;
        Boolean bool4 = (Boolean) obj;
        bool4.getClass();
        interfaceC6123mk2.setValue(bool4);
        if (!((Boolean) interfaceC6123mk3.getValue()).booleanValue()) {
        }
        this.c0.setValue(Boolean.valueOf(z));
        this.d0.setValue(Boolean.TRUE);
        return UG2.a;
    }
}
