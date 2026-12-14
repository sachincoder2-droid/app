package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Lo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1203Lo0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC3170bi1 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1203Lo0(JN jn, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, boolean z, C4493gf1 c4493gf1, InterfaceC1967Sx1 interfaceC1967Sx1, C1703Qj1 c1703Qj1, int i) {
        super(2);
        this.U = jn;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.S = z;
        this.X = c4493gf1;
        this.Y = interfaceC1967Sx1;
        this.Z = c1703Qj1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                String str = (String) this.X;
                AbstractC8492vb3.i((ArrayList) ((List) this.U), (String) this.V, (InterfaceC0139Bi0) this.Z, (String) this.W, this.Q, this.R, str, (String) this.Y, this.S, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                C4493gf1 c4493gf1 = (C4493gf1) this.X;
                AbstractC5831lf1.b((JN) ((InterfaceC0555Fi0) this.U), this.Q, this.R, (InterfaceC0555Fi0) this.V, (InterfaceC0555Fi0) this.W, this.S, c4493gf1, (InterfaceC1967Sx1) this.Y, (C1703Qj1) this.Z, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.T | 1);
                E92 e92 = (E92) this.X;
                AbstractC7203qm1.d((JN) ((InterfaceC0555Fi0) this.U), this.S, this.Q, this.R, (InterfaceC0555Fi0) this.V, (InterfaceC0555Fi0) this.W, e92, (C4722hX) this.Y, (C1703Qj1) this.Z, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1203Lo0(JN jn, boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, InterfaceC0555Fi0 interfaceC0555Fi1, E92 e92, C4722hX c4722hX, C1703Qj1 c1703Qj1, int i) {
        super(2);
        this.U = jn;
        this.S = z;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.V = interfaceC0555Fi0;
        this.W = interfaceC0555Fi1;
        this.X = e92;
        this.Y = c4722hX;
        this.Z = c1703Qj1;
        this.T = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1203Lo0(ArrayList arrayList, String str, InterfaceC0139Bi0 interfaceC0139Bi0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC3170bi1 interfaceC3170bi1, String str3, String str4, boolean z, int i) {
        super(2);
        this.U = arrayList;
        this.V = str;
        this.Z = interfaceC0139Bi0;
        this.W = str2;
        this.Q = interfaceC0035Ai0;
        this.R = interfaceC3170bi1;
        this.X = str3;
        this.Y = str4;
        this.S = z;
        this.T = i;
    }
}
