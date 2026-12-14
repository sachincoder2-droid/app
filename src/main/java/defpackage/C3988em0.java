package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: em0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3988em0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5594km0 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3988em0(C5594km0 c5594km0, String str, List list, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5594km0;
        this.T = str;
        this.U = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3988em0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3988em0(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.S;
        c5594km0.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("=== REPO: ");
        String str = this.T;
        sb2.append(str);
        sb2.append(" ===\n");
        sb.append(sb2.toString());
        C3186bm0 c3186bm0F = c5594km0.f();
        Set set = C3186bm0.b;
        List listG = c3186bm0F.g(str, 400, "");
        AbstractC9355yo2.n("Project ki files (", listG.size(), "):\n", sb);
        sb.append(AbstractC6552oM.Q(AbstractC6552oM.l0(listG, 120), "\n", null, null, null, 62));
        if (listG.size() > 120) {
            sb.append("\n…");
        }
        sb.append("\n\n=== JIN FILES PE KAAM KARNA HAI ===\n");
        int length = 22000;
        for (String str2 : this.U) {
            String strH = c5594km0.f().h(str, str2);
            if (strH != null) {
                if (strH.length() > length) {
                    strH = AbstractC5868ln2.p0(length, strH);
                }
                sb.append(AbstractC6079mb1.f("\n----- ", str2, " -----\n", strH, "\n"));
                length -= strH.length();
                if (length <= 0) {
                    sb.append("\n(baaki files context me nahi aa payi)\n");
                    break;
                }
            }
        }
        return sb.toString();
    }
}
