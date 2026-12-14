package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: vG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8403vG extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8403vG(int i, int i2, ZA2 za2) {
        super(3);
        this.Q = i;
        this.R = i2;
        this.S = za2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    String strValueOf = String.valueOf(this.Q);
                    ZA2 za2 = AbstractC0143Bj0.N;
                    long j = C0247Cj0.j;
                    DA2.b(strValueOf, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2, c7639sQ, 0, 1575936, 57338);
                    AbstractC5307jh3.o((ArrayList) ((List) this.S), c7639sQ, 8);
                    int i = this.R;
                    if (i > 0) {
                        DA2.b(AbstractC5952m63.j(R.string.toolsui_chess_material, new Object[]{String.valueOf(i)}, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0143Bj0.M, c7639sQ, 0, 1575936, 57338);
                    }
                }
                return UG2.a;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ2.b0(408240218);
                int i2 = this.Q;
                int i3 = this.R;
                AbstractC7158qc3.m(i2, i3);
                C2527Yh1 c2527Yh1 = C2527Yh1.b;
                if (i2 == 1 && i3 == Integer.MAX_VALUE) {
                    c7639sQ2.r(false);
                    return c2527Yh1;
                }
                GY gy = (GY) c7639sQ2.l(CQ.f);
                InterfaceC7175qg0 interfaceC7175qg0 = (InterfaceC7175qg0) c7639sQ2.l(CQ.i);
                EnumC8144uI0 enumC8144uI0 = (EnumC8144uI0) c7639sQ2.l(CQ.l);
                ZA2 za3 = (ZA2) this.S;
                boolean zG = c7639sQ2.g(za3) | c7639sQ2.g(enumC8144uI0);
                Object objQ = c7639sQ2.Q();
                C6536oI c6536oI = C6300nQ.a;
                if (zG || objQ == c6536oI) {
                    objQ = Va3.e(za3, enumC8144uI0);
                    c7639sQ2.l0(objQ);
                }
                ZA2 za4 = (ZA2) objQ;
                boolean zG2 = c7639sQ2.g(interfaceC7175qg0) | c7639sQ2.g(za4);
                Object objQ2 = c7639sQ2.Q();
                if (zG2 || objQ2 == c6536oI) {
                    C7192qj2 c7192qj2 = za4.a;
                    AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
                    C1794Rg0 c1794Rg0 = c7192qj2.c;
                    if (c1794Rg0 == null) {
                        c1794Rg0 = C1794Rg0.S;
                    }
                    C1378Ng0 c1378Ng0 = c7192qj2.d;
                    int i4 = c1378Ng0 != null ? c1378Ng0.a : 0;
                    C1482Og0 c1482Og0 = c7192qj2.e;
                    objQ2 = ((C7710sg0) interfaceC7175qg0).b(abstractC7442rg0, c1794Rg0, i4, c1482Og0 != null ? c1482Og0.a : 1);
                    c7639sQ2.l0(objQ2);
                }
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) objQ2;
                boolean zG3 = c7639sQ2.g(interfaceC2232Vl2.getValue()) | c7639sQ2.g(gy) | c7639sQ2.g(interfaceC7175qg0) | c7639sQ2.g(za3) | c7639sQ2.g(enumC8144uI0);
                Object objQ3 = c7639sQ2.Q();
                if (zG3 || objQ3 == c6536oI) {
                    objQ3 = Integer.valueOf((int) (AbstractC1456Nz2.a(za4, gy, interfaceC7175qg0, AbstractC1456Nz2.a, 1) & 4294967295L));
                    c7639sQ2.l0(objQ3);
                }
                int iIntValue = ((Number) objQ3).intValue();
                boolean zG4 = c7639sQ2.g(interfaceC2232Vl2.getValue()) | c7639sQ2.g(gy) | c7639sQ2.g(interfaceC7175qg0) | c7639sQ2.g(za3) | c7639sQ2.g(enumC8144uI0);
                Object objQ4 = c7639sQ2.Q();
                if (zG4 || objQ4 == c6536oI) {
                    StringBuilder sb = new StringBuilder();
                    String str = AbstractC1456Nz2.a;
                    sb.append(str);
                    sb.append('\n');
                    sb.append(str);
                    objQ4 = Integer.valueOf((int) (AbstractC1456Nz2.a(za4, gy, interfaceC7175qg0, sb.toString(), 2) & 4294967295L));
                    c7639sQ2.l0(objQ4);
                }
                int iIntValue2 = ((Number) objQ4).intValue() - iIntValue;
                Integer numValueOf = i2 == 1 ? null : Integer.valueOf(((i2 - 1) * iIntValue2) + iIntValue);
                Integer numValueOf2 = i3 != Integer.MAX_VALUE ? Integer.valueOf(((i3 - 1) * iIntValue2) + iIntValue) : null;
                InterfaceC3170bi1 interfaceC3170bi1G = d.g(c2527Yh1, numValueOf != null ? gy.z0(numValueOf.intValue()) : Float.NaN, numValueOf2 != null ? gy.z0(numValueOf2.intValue()) : Float.NaN);
                c7639sQ2.r(false);
                return interfaceC3170bi1G;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8403vG(int i, int i2, ArrayList arrayList) {
        super(3);
        this.Q = i;
        this.S = arrayList;
        this.R = i2;
    }
}
