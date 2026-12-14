package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5129j3 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5129j3(EnumC8344v3 enumC8344v3, EnumC8612w3 enumC8612w3, CC0 cc0, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0, C7003q22 c7003q22, C8878x22 c8878x22, C8653wB1 c8653wB1, int i) {
        super(2);
        this.S = enumC8344v3;
        this.T = enumC8612w3;
        this.U = cc0;
        this.V = interfaceC0139Bi0;
        this.Q = interfaceC0035Ai0;
        this.X = c7003q22;
        this.W = c8878x22;
        this.Y = c8653wB1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.R | 1);
                C7003q22 c7003q22 = (C7003q22) ((InterfaceC0035Ai0) this.X);
                C8878x22 c8878x22 = (C8878x22) ((InterfaceC0139Bi0) this.W);
                C8653wB1 c8653wB1 = (C8653wB1) ((InterfaceC0035Ai0) this.Y);
                G83.a((EnumC8344v3) this.S, (EnumC8612w3) this.T, (CC0) this.U, (InterfaceC0139Bi0) this.V, (InterfaceC0035Ai0) this.Q, c7003q22, c8878x22, c8653wB1, (C7639sQ) obj, iE);
                break;
            case 1:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.R | 1);
                InterfaceC3170bi1 interfaceC3170bi1 = (InterfaceC3170bi1) this.W;
                String str = (String) this.X;
                Db3.a((String) this.S, (C4804hp0) this.T, (C4804hp0) this.U, (String) this.V, interfaceC3170bi1, str, (String) this.Y, (InterfaceC0035Ai0) this.Q, (C7639sQ) obj, iE2);
                break;
            default:
                ((Number) obj2).intValue();
                int iE3 = Gf3.e(this.R | 1);
                HV0 hv0 = (HV0) ((InterfaceC0555Fi0) this.X);
                JV0 jv0 = (JV0) ((InterfaceC0139Bi0) this.V);
                C8135uG c8135uG = (C8135uG) ((InterfaceC0763Hi0) this.Y);
                C1562Pa0 c1562Pa0 = (C1562Pa0) ((InterfaceC0139Bi0) this.W);
                AbstractC9264yU0.o((List) this.S, (Map) this.T, (List) this.U, (C3644dV0) this.Q, hv0, jv0, c8135uG, c1562Pa0, (C7639sQ) obj, iE3);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5129j3(String str, C4804hp0 c4804hp0, C4804hp0 c4804hp1, String str2, InterfaceC3170bi1 interfaceC3170bi1, String str3, String str4, InterfaceC0035Ai0 interfaceC0035Ai0, int i) {
        super(2);
        this.S = str;
        this.T = c4804hp0;
        this.U = c4804hp1;
        this.V = str2;
        this.W = interfaceC3170bi1;
        this.X = str3;
        this.Y = str4;
        this.Q = interfaceC0035Ai0;
        this.R = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5129j3(List list, Map map, List list2, C3644dV0 c3644dV0, HV0 hv0, JV0 jv0, C8135uG c8135uG, C1562Pa0 c1562Pa0, int i) {
        super(2);
        this.S = list;
        this.T = map;
        this.U = list2;
        this.Q = c3644dV0;
        this.X = hv0;
        this.V = jv0;
        this.Y = c8135uG;
        this.W = c1562Pa0;
        this.R = i;
    }
}
